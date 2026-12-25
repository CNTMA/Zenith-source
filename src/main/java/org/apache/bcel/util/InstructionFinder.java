package org.apache.bcel.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.bcel.Const;
import org.apache.bcel.generic.ClassGenException;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.InstructionList;

public class InstructionFinder {
   private static final int OFFSET = 32767;
   private static final int NO_OPCODES = 256;
   private static final Map<String, String> map = new HashMap<>();
   private final InstructionList il;
   private String ilString;
   private InstructionHandle[] handles;

   private static String compilePattern(String var0) {
      String var1 = var0.toLowerCase(Locale.ENGLISH);
      StringBuilder var2 = new StringBuilder();
      int var3 = var0.length();

      for (int var4 = 0; var4 < var3; var4++) {
         char var5 = var1.charAt(var4);
         if (!Character.isLetterOrDigit(var5)) {
            if (!Character.isWhitespace(var5)) {
               var2.append(var5);
            }
         } else {
            StringBuilder var6 = new StringBuilder();

            while ((Character.isLetterOrDigit(var5) || var5 == '_') && var4 < var3) {
               var6.append(var5);
               if (++var4 >= var3) {
                  break;
               }

               var5 = var1.charAt(var4);
            }

            var4--;
            var2.append(mapName(var6.toString()));
         }
      }

      return var2.toString();
   }

   private static char makeChar(short var0) {
      return (char)(var0 + 32767);
   }

   private static String mapName(String var0) {
      String var1 = map.get(var0);
      if (var1 != null) {
         return var1;
      }

      for (short var2 = 0; var2 < 256; var2++) {
         if (var0.equals(Const.getOpcodeName(var2))) {
            return String.valueOf(makeChar(var2));
         }
      }

      throw new IllegalArgumentException("Instruction unknown: " + var0);
   }

   private static String precompile(short var0, short var1, short var2) {
      StringBuilder var3 = new StringBuilder("(");

      for (short var4 = var0; var4 <= var1; var4++) {
         var3.append(makeChar(var4));
         var3.append('|');
      }

      var3.append(makeChar(var2));
      var3.append(")");
      return var3.toString();
   }

   public InstructionFinder(InstructionList var1) {
      this.il = var1;
      this.reread();
   }

   public final InstructionList getInstructionList() {
      return this.il;
   }

   private InstructionHandle[] getMatch(int var1, int var2) {
      return Arrays.copyOfRange(this.handles, var1, var1 + var2);
   }

   public final void reread() {
      int var1 = this.il.getLength();
      char[] var2 = new char[var1];
      this.handles = this.il.getInstructionHandles();

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = makeChar(this.handles[var3].getInstruction().getOpcode());
      }

      this.ilString = new String(var2);
   }

   public final Iterator<InstructionHandle[]> search(String var1) {
      return this.search(var1, this.il.getStart(), null);
   }

   public final Iterator<InstructionHandle[]> search(String var1, InstructionFinder.CodeConstraint var2) {
      return this.search(var1, this.il.getStart(), var2);
   }

   public final Iterator<InstructionHandle[]> search(String var1, InstructionHandle var2) {
      return this.search(var1, var2, null);
   }

   public final Iterator<InstructionHandle[]> search(String var1, InstructionHandle var2, InstructionFinder.CodeConstraint var3) {
      String var4 = compilePattern(var1);
      int var5 = -1;

      for (int var6 = 0; var6 < this.handles.length; var6++) {
         if (this.handles[var6] == var2) {
            var5 = var6;
            break;
         }
      }

      if (var5 == -1) {
         throw new ClassGenException("Instruction handle " + var2 + " not found in instruction list.");
      }

      Pattern var13 = Pattern.compile(var4);
      ArrayList var7 = new ArrayList();
      Matcher var8 = var13.matcher(this.ilString);

      while (var5 < this.ilString.length() && var8.find(var5)) {
         int var9 = var8.start();
         int var10 = var8.end();
         int var11 = var10 - var9;
         InstructionHandle[] var12 = this.getMatch(var9, var11);
         if (var3 == null || var3.checkCode(var12)) {
            var7.add(var12);
         }

         var5 = var10;
      }

      return var7.iterator();
   }

   static {
      map.put(
         "arithmeticinstruction",
         "(irem|lrem|iand|ior|ineg|isub|lneg|fneg|fmul|ldiv|fadd|lxor|frem|idiv|land|ixor|ishr|fsub|lshl|fdiv|iadd|lor|dmul|lsub|ishl|imul|lmul|lushr|dneg|iushr|lshr|ddiv|drem|dadd|ladd|dsub)"
      );
      map.put("invokeinstruction", "(invokevirtual|invokeinterface|invokestatic|invokespecial|invokedynamic)");
      map.put("arrayinstruction", "(baload|aastore|saload|caload|fastore|lastore|iaload|castore|iastore|aaload|bastore|sastore|faload|laload|daload|dastore)");
      map.put("gotoinstruction", "(goto|goto_w)");
      map.put("conversioninstruction", "(d2l|l2d|i2s|d2i|l2i|i2b|l2f|d2f|f2i|i2d|i2l|f2d|i2c|f2l|i2f)");
      map.put("localvariableinstruction", "(fstore|iinc|lload|dstore|dload|iload|aload|astore|istore|fload|lstore)");
      map.put("loadinstruction", "(fload|dload|lload|iload|aload)");
      map.put("fieldinstruction", "(getfield|putstatic|getstatic|putfield)");
      map.put(
         "cpinstruction",
         "(ldc2_w|invokeinterface|invokedynamic|multianewarray|putstatic|instanceof|getstatic|checkcast|getfield|invokespecial|ldc_w|invokestatic|invokevirtual|putfield|ldc|new|anewarray)"
      );
      map.put("stackinstruction", "(dup2|swap|dup2_x2|pop|pop2|dup|dup2_x1|dup_x2|dup_x1)");
      map.put(
         "branchinstruction",
         "(ifle|if_acmpne|if_icmpeq|if_acmpeq|ifnonnull|goto_w|iflt|ifnull|if_icmpne|tableswitch|if_icmple|ifeq|if_icmplt|jsr_w|if_icmpgt|ifgt|jsr|goto|ifne|ifge|lookupswitch|if_icmpge)"
      );
      map.put("returninstruction", "(lreturn|ireturn|freturn|dreturn|areturn|return)");
      map.put("storeinstruction", "(istore|fstore|dstore|astore|lstore)");
      map.put("select", "(tableswitch|lookupswitch)");
      map.put(
         "ifinstruction", "(ifeq|ifgt|if_icmpne|if_icmpeq|ifge|ifnull|ifne|if_icmple|if_icmpge|if_acmpeq|if_icmplt|if_acmpne|ifnonnull|iflt|if_icmpgt|ifle)"
      );
      map.put("jsrinstruction", "(jsr|jsr_w)");
      map.put("variablelengthinstruction", "(tableswitch|jsr|goto|lookupswitch)");
      map.put("unconditionalbranch", "(goto|jsr|jsr_w|athrow|goto_w)");
      map.put("constantpushinstruction", "(dconst|bipush|sipush|fconst|iconst|lconst)");
      map.put(
         "typedinstruction",
         "(imul|lsub|aload|fload|lor|new|aaload|fcmpg|iand|iaload|lrem|idiv|d2l|isub|dcmpg|dastore|ret|f2d|f2i|drem|iinc|i2c|checkcast|frem|lreturn|astore|lushr|daload|dneg|fastore|istore|lshl|ldiv|lstore|areturn|ishr|ldc_w|invokeinterface|invokedynamic|aastore|lxor|ishl|l2d|i2f|return|faload|sipush|iushr|caload|instanceof|invokespecial|putfield|fmul|ireturn|laload|d2f|lneg|ixor|i2l|fdiv|lastore|multianewarray|i2b|getstatic|i2d|putstatic|fcmpl|saload|ladd|irem|dload|jsr_w|dconst|dcmpl|fsub|freturn|ldc|aconst_null|castore|lmul|ldc2_w|dadd|iconst|f2l|ddiv|dstore|land|jsr|anewarray|dmul|bipush|dsub|sastore|d2i|i2s|lshr|iadd|l2i|lload|bastore|fstore|fneg|iload|fadd|baload|fconst|ior|ineg|dreturn|l2f|lconst|getfield|invokevirtual|invokestatic|iastore)"
      );
      map.put("popinstruction", "(fstore|dstore|pop|pop2|astore|putstatic|istore|lstore)");
      map.put("allocationinstruction", "(multianewarray|new|anewarray|newarray)");
      map.put(
         "indexedinstruction",
         "(lload|lstore|fload|ldc2_w|invokeinterface|invokedynamic|multianewarray|astore|dload|putstatic|instanceof|getstatic|checkcast|getfield|invokespecial|dstore|istore|iinc|ldc_w|ret|fstore|invokestatic|iload|putfield|invokevirtual|ldc|new|aload|anewarray)"
      );
      map.put("pushinstruction", "(dup|lload|dup2|bipush|fload|ldc2_w|sipush|lconst|fconst|dload|getstatic|ldc_w|aconst_null|dconst|iload|ldc|iconst|aload)");
      map.put(
         "stackproducer",
         "(imul|lsub|aload|fload|lor|new|aaload|fcmpg|iand|iaload|lrem|idiv|d2l|isub|dcmpg|dup|f2d|f2i|drem|i2c|checkcast|frem|lushr|daload|dneg|lshl|ldiv|ishr|ldc_w|invokeinterface|invokedynamic|lxor|ishl|l2d|i2f|faload|sipush|iushr|caload|instanceof|invokespecial|fmul|laload|d2f|lneg|ixor|i2l|fdiv|getstatic|i2b|swap|i2d|dup2|fcmpl|saload|ladd|irem|dload|jsr_w|dconst|dcmpl|fsub|ldc|arraylength|aconst_null|tableswitch|lmul|ldc2_w|iconst|dadd|f2l|ddiv|land|jsr|anewarray|dmul|bipush|dsub|d2i|newarray|i2s|lshr|iadd|lload|l2i|fneg|iload|fadd|baload|fconst|lookupswitch|ior|ineg|lconst|l2f|getfield|invokevirtual|invokestatic)"
      );
      map.put(
         "stackconsumer",
         "(imul|lsub|lor|iflt|fcmpg|if_icmpgt|iand|ifeq|if_icmplt|lrem|ifnonnull|idiv|d2l|isub|dcmpg|dastore|if_icmpeq|f2d|f2i|drem|i2c|checkcast|frem|lreturn|astore|lushr|pop2|monitorexit|dneg|fastore|istore|lshl|ldiv|lstore|areturn|if_icmpge|ishr|monitorenter|invokeinterface|invokedynamic|aastore|lxor|ishl|l2d|i2f|return|iushr|instanceof|invokespecial|fmul|ireturn|d2f|lneg|ixor|pop|i2l|ifnull|fdiv|lastore|i2b|if_acmpeq|ifge|swap|i2d|putstatic|fcmpl|ladd|irem|dcmpl|fsub|freturn|ifgt|castore|lmul|dadd|f2l|ddiv|dstore|land|if_icmpne|if_acmpne|dmul|dsub|sastore|ifle|d2i|i2s|lshr|iadd|l2i|bastore|fstore|fneg|fadd|ior|ineg|ifne|dreturn|l2f|if_icmple|getfield|invokevirtual|invokestatic|iastore)"
      );
      map.put(
         "exceptionthrower",
         "(irem|lrem|laload|putstatic|baload|dastore|areturn|getstatic|ldiv|anewarray|iastore|castore|idiv|saload|lastore|fastore|putfield|lreturn|caload|getfield|return|aastore|freturn|newarray|instanceof|multianewarray|athrow|faload|iaload|aaload|dreturn|monitorenter|checkcast|bastore|arraylength|new|invokevirtual|sastore|ldc_w|ireturn|invokespecial|monitorexit|invokeinterface|invokedynamic|ldc|invokestatic|daload)"
      );
      map.put(
         "loadclass",
         "(multianewarray|invokeinterface|invokedynamic|instanceof|invokespecial|putfield|checkcast|putstatic|invokevirtual|new|getstatic|invokestatic|getfield|anewarray)"
      );
      map.put(
         "instructiontargeter",
         "(ifle|if_acmpne|if_icmpeq|if_acmpeq|ifnonnull|goto_w|iflt|ifnull|if_icmpne|tableswitch|if_icmple|ifeq|if_icmplt|jsr_w|if_icmpgt|ifgt|jsr|goto|ifne|ifge|lookupswitch|if_icmpge)"
      );
      map.put("if_icmp", "(if_icmpne|if_icmpeq|if_icmple|if_icmpge|if_icmplt|if_icmpgt)");
      map.put("if_acmp", "(if_acmpeq|if_acmpne)");
      map.put("if", "(ifeq|ifne|iflt|ifge|ifgt|ifle)");
      map.put("iconst", precompile((short)3, (short)8, (short)2));
      map.put("lconst", new String(new char[]{'(', makeChar((short)9), '|', makeChar((short)10), ')'}));
      map.put("dconst", new String(new char[]{'(', makeChar((short)14), '|', makeChar((short)15), ')'}));
      map.put("fconst", new String(new char[]{'(', makeChar((short)11), '|', makeChar((short)12), '|', makeChar((short)13), ')'}));
      map.put("lload", precompile((short)30, (short)33, (short)22));
      map.put("iload", precompile((short)26, (short)29, (short)21));
      map.put("dload", precompile((short)38, (short)41, (short)24));
      map.put("fload", precompile((short)34, (short)37, (short)23));
      map.put("aload", precompile((short)42, (short)45, (short)25));
      map.put("lstore", precompile((short)63, (short)66, (short)55));
      map.put("istore", precompile((short)59, (short)62, (short)54));
      map.put("dstore", precompile((short)71, (short)74, (short)57));
      map.put("fstore", precompile((short)67, (short)70, (short)56));
      map.put("astore", precompile((short)75, (short)78, (short)58));
      map.forEach((var0x, var1x) -> {
         char var2 = var1x.charAt(1);
         if (var2 < 32767) {
            map.put(var0x, compilePattern(var1x));
         }
      });
      StringBuilder var0 = new StringBuilder("(");

      for (short var1 = 0; var1 < 256; var1++) {
         if (Const.getNoOfOperands(var1) != -1) {
            var0.append(makeChar(var1));
            if (var1 < 255) {
               var0.append('|');
            }
         }
      }

      var0.append(')');
      map.put("instruction", var0.toString());
   }

   public interface CodeConstraint {
      boolean checkCode(InstructionHandle[] var1);
   }
}
