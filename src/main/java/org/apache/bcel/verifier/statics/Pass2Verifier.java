package org.apache.bcel.verifier.statics;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import org.apache.bcel.Constants;
import org.apache.bcel.Repository;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.ClassFormatException;
import org.apache.bcel.classfile.Code;
import org.apache.bcel.classfile.CodeException;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantFieldref;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantInterfaceMethodref;
import org.apache.bcel.classfile.ConstantLong;
import org.apache.bcel.classfile.ConstantMethodref;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantString;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.ConstantValue;
import org.apache.bcel.classfile.Deprecated;
import org.apache.bcel.classfile.DescendingVisitor;
import org.apache.bcel.classfile.EmptyVisitor;
import org.apache.bcel.classfile.ExceptionTable;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.InnerClass;
import org.apache.bcel.classfile.InnerClasses;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.LineNumber;
import org.apache.bcel.classfile.LineNumberTable;
import org.apache.bcel.classfile.LocalVariable;
import org.apache.bcel.classfile.LocalVariableTable;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.Node;
import org.apache.bcel.classfile.SourceFile;
import org.apache.bcel.classfile.Synthetic;
import org.apache.bcel.classfile.Unknown;
import org.apache.bcel.classfile.Utility;
import org.apache.bcel.generic.ArrayType;
import org.apache.bcel.generic.ObjectType;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.PassVerifier;
import org.apache.bcel.verifier.VerificationResult;
import org.apache.bcel.verifier.Verifier;
import org.apache.bcel.verifier.VerifierFactory;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.ClassConstraintException;
import org.apache.bcel.verifier.exc.LocalVariableInfoInconsistentException;

public final class Pass2Verifier extends PassVerifier implements Constants {
   private LocalVariablesInfo[] localVariablesInfos;
   private final Verifier myOwner;

   private static String tostring(Node var0) {
      return new StringRepresentation(var0).toString();
   }

   private static boolean validClassMethodName(String var0) {
      return validMethodName(var0, false);
   }

   private static boolean validClassName(String var0) {
      Objects.requireNonNull(var0, "name");
      return true;
   }

   private static boolean validFieldName(String var0) {
      return validJavaIdentifier(var0);
   }

   private static boolean validInterfaceMethodName(String var0) {
      return var0.startsWith("<") ? false : validJavaLangMethodName(var0);
   }

   private static boolean validJavaIdentifier(String var0) {
      if (!var0.isEmpty() && Character.isJavaIdentifierStart(var0.charAt(0))) {
         for (int var1 = 1; var1 < var0.length(); var1++) {
            if (!Character.isJavaIdentifierPart(var0.charAt(var1))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean validJavaLangMethodName(String var0) {
      return validJavaIdentifier(var0);
   }

   private static boolean validMethodName(String var0, boolean var1) {
      if (validJavaLangMethodName(var0)) {
         return true;
      } else {
         return !var1 ? var0.equals("<init>") : var0.equals("<init>") || var0.equals("<clinit>");
      }
   }

   public Pass2Verifier(Verifier var1) {
      this.myOwner = var1;
   }

   private void constantPoolEntriesSatisfyStaticConstraints() {
      try {
         JavaClass var1 = Repository.lookupClass(this.myOwner.getClassName());
         new Pass2Verifier.CPESSC_Visitor(var1);
      } catch (ClassNotFoundException var2) {
         throw new AssertionViolatedException("Missing class: " + var2, var2);
      }
   }

   @Override
   public VerificationResult do_verify() {
      try {
         VerificationResult var1 = this.myOwner.doPass1();
         if (var1.equals(VerificationResult.VR_OK)) {
            this.localVariablesInfos = new LocalVariablesInfo[Repository.lookupClass(this.myOwner.getClassName()).getMethods().length];
            VerificationResult var2 = VerificationResult.VR_OK;

            try {
               this.constantPoolEntriesSatisfyStaticConstraints();
               this.fieldAndMethodRefsAreValid();
               this.everyClassHasAnAccessibleSuperclass();
               this.finalMethodsAreNotOverridden();
            } catch (ClassConstraintException var4) {
               var2 = new VerificationResult(2, var4.getMessage());
            }

            return var2;
         } else {
            return VerificationResult.VR_NOTYET;
         }
      } catch (ClassNotFoundException var5) {
         throw new AssertionViolatedException("Missing class: " + var5, var5);
      }
   }

   private void everyClassHasAnAccessibleSuperclass() {
      try {
         HashSet var1 = new HashSet();
         JavaClass var2 = Repository.lookupClass(this.myOwner.getClassName());
         int var3 = -1;

         while (var3 != 0) {
            var3 = var2.getSuperclassNameIndex();
            if (var3 == 0) {
               if (var2 != Repository.lookupClass(Type.OBJECT.getClassName())) {
                  throw new ClassConstraintException("Superclass of '" + var2.getClassName() + "' missing but not " + Type.OBJECT.getClassName() + " itself!");
               }
            } else {
               String var4 = var2.getSuperclassName();
               if (!var1.add(var4)) {
                  throw new ClassConstraintException("Circular superclass hierarchy detected.");
               }

               Verifier var5 = VerifierFactory.getVerifier(var4);
               VerificationResult var6 = var5.doPass1();
               if (var6 != VerificationResult.VR_OK) {
                  throw new ClassConstraintException("Could not load in ancestor class '" + var4 + "'.");
               }

               var2 = Repository.lookupClass(var4);
               if (var2.isFinal()) {
                  throw new ClassConstraintException("Ancestor class '" + var4 + "' has the FINAL access modifier and must therefore not be subclassed.");
               }
            }
         }
      } catch (ClassNotFoundException var7) {
         throw new AssertionViolatedException("Missing class: " + var7, var7);
      }
   }

   private void fieldAndMethodRefsAreValid() {
      try {
         JavaClass var1 = Repository.lookupClass(this.myOwner.getClassName());
         DescendingVisitor var2 = new DescendingVisitor(var1, new Pass2Verifier.FAMRAV_Visitor(var1));
         var2.visit();
      } catch (ClassNotFoundException var3) {
         throw new AssertionViolatedException("Missing class: " + var3, var3);
      }
   }

   private void finalMethodsAreNotOverridden() {
      try {
         HashMap var1 = new HashMap();
         JavaClass var2 = Repository.lookupClass(this.myOwner.getClassName());

         for (int var3 = -1; var3 != 0; var2 = Repository.lookupClass(var2.getSuperclassName())) {
            var3 = var2.getSuperclassNameIndex();
            Method[] var4 = var2.getMethods();

            for (Method var8 : var4) {
               String var9 = var8.getName() + var8.getSignature();
               if (var1.containsKey(var9)) {
                  if (var8.isFinal()) {
                     if (!var8.isPrivate()) {
                        throw new ClassConstraintException(
                           "Method '"
                              + var9
                              + "' in class '"
                              + (String)var1.get(var9)
                              + "' overrides the final (not-overridable) definition in class '"
                              + var2.getClassName()
                              + "'."
                        );
                     }

                     this.addMessage(
                        "Method '"
                           + var9
                           + "' in class '"
                           + (String)var1.get(var9)
                           + "' overrides the final (not-overridable) definition in class '"
                           + var2.getClassName()
                           + "'. This is okay, as the original definition was private; however this constraint leverage was introduced by JLS 8.4.6 (not vmspec2) and the behavior of the Sun verifiers."
                     );
                  } else if (!var8.isStatic()) {
                     var1.put(var9, var2.getClassName());
                  }
               } else if (!var8.isStatic()) {
                  var1.put(var9, var2.getClassName());
               }
            }
         }
      } catch (ClassNotFoundException var10) {
         throw new AssertionViolatedException("Missing class: " + var10, var10);
      }
   }

   public LocalVariablesInfo getLocalVariablesInfo(int var1) {
      if (this.verify() != VerificationResult.VR_OK) {
         return null;
      } else if (var1 >= 0 && var1 < this.localVariablesInfos.length) {
         return this.localVariablesInfos[var1];
      } else {
         throw new AssertionViolatedException("Method number out of range.");
      }
   }

   private final class CPESSC_Visitor extends EmptyVisitor {
      private final Class<?> CONST_Class;
      private final Class<?> CONST_String;
      private final Class<?> CONST_Integer;
      private final Class<?> CONST_Float;
      private final Class<?> CONST_Long;
      private final Class<?> CONST_Double;
      private final Class<?> CONST_NameAndType;
      private final Class<?> CONST_Utf8;
      private final JavaClass jc;
      private final ConstantPool cp;
      private final int cplen;
      private final DescendingVisitor carrier;
      private final Set<String> fieldNames = new HashSet<>();
      private final Set<String> fieldNamesAndDesc = new HashSet<>();
      private final Set<String> methodNamesAndDesc = new HashSet<>();

      private CPESSC_Visitor(JavaClass var2) {
         this.jc = var2;
         this.cp = var2.getConstantPool();
         this.cplen = this.cp.getLength();
         this.CONST_Class = ConstantClass.class;
         this.CONST_String = ConstantString.class;
         this.CONST_Integer = ConstantInteger.class;
         this.CONST_Float = ConstantFloat.class;
         this.CONST_Long = ConstantLong.class;
         this.CONST_Double = ConstantDouble.class;
         this.CONST_NameAndType = ConstantNameAndType.class;
         this.CONST_Utf8 = ConstantUtf8.class;
         this.carrier = new DescendingVisitor(var2, this);
         this.carrier.visit();
      }

      private void checkIndex(Node var1, int var2, Class<?> var3) {
         if (var2 >= 0 && var2 < this.cplen) {
            Constant var4 = this.cp.getConstant(var2);
            if (!var3.isInstance(var4)) {
               throw new ClassConstraintException(
                  "Illegal constant '"
                     + Pass2Verifier.tostring(var4)
                     + "' at index '"
                     + var2
                     + "'. '"
                     + Pass2Verifier.tostring(var1)
                     + "' expects a '"
                     + var3
                     + "'."
               );
            }
         } else {
            throw new ClassConstraintException("Invalid index '" + var2 + "' used by '" + Pass2Verifier.tostring(var1) + "'.");
         }
      }

      @Override
      public void visitCode(Code var1) {
         try {
            this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
            String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
            if (!var2.equals("Code")) {
               throw new ClassConstraintException("The Code attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'Code' but '" + var2 + "'.");
            }

            if (!(this.carrier.predecessor() instanceof Method)) {
               Pass2Verifier.this.addMessage(
                  "Code attribute '"
                     + Pass2Verifier.tostring(var1)
                     + "' is not declared in a method_info structure but in '"
                     + this.carrier.predecessor()
                     + "'. Ignored."
               );
            } else {
               Method var3 = (Method)this.carrier.predecessor();
               if (var1.getCode().length == 0) {
                  throw new ClassConstraintException(
                     "Code array of Code attribute '" + Pass2Verifier.tostring(var1) + "' (method '" + var3 + "') must not be empty."
                  );
               }

               CodeException[] var4 = var1.getExceptionTable();

               for (CodeException var8 : var4) {
                  int var9 = var8.getCatchType();
                  if (var9 != 0) {
                     this.checkIndex(var1, var9, this.CONST_Class);
                     ConstantClass var10 = this.cp.getConstant(var9);
                     this.checkIndex(var10, var10.getNameIndex(), this.CONST_Utf8);
                     String var11 = Utility.pathToPackage(this.cp.<ConstantUtf8>getConstant(var10.getNameIndex()).getBytes());
                     Verifier var12 = VerifierFactory.getVerifier(var11);
                     VerificationResult var13 = var12.doPass1();
                     if (var13 != VerificationResult.VR_OK) {
                        throw new ClassConstraintException(
                           "Code attribute '"
                              + Pass2Verifier.tostring(var1)
                              + "' (method '"
                              + var3
                              + "') has an exception_table entry '"
                              + Pass2Verifier.tostring(var8)
                              + "' that references '"
                              + var11
                              + "' as an Exception but it does not pass verification pass 1: "
                              + var13
                        );
                     }

                     JavaClass var14 = Repository.lookupClass(var11);
                     JavaClass var15 = Repository.lookupClass(Type.THROWABLE.getClassName());

                     for (JavaClass var16 = Repository.lookupClass(Type.OBJECT.getClassName());
                        var14 != var16 && var14 != var15;
                        var14 = Repository.lookupClass(var14.getSuperclassName())
                     ) {
                        var12 = VerifierFactory.getVerifier(var14.getSuperclassName());
                        var13 = var12.doPass1();
                        if (var13 != VerificationResult.VR_OK) {
                           throw new ClassConstraintException(
                              "Code attribute '"
                                 + Pass2Verifier.tostring(var1)
                                 + "' (method '"
                                 + var3
                                 + "') has an exception_table entry '"
                                 + Pass2Verifier.tostring(var8)
                                 + "' that references '"
                                 + var11
                                 + "' as an Exception but '"
                                 + var14.getSuperclassName()
                                 + "' in the ancestor hierachy does not pass verification pass 1: "
                                 + var13
                           );
                        }
                     }

                     if (var14 != var15) {
                        throw new ClassConstraintException(
                           "Code attribute '"
                              + Pass2Verifier.tostring(var1)
                              + "' (method '"
                              + var3
                              + "') has an exception_table entry '"
                              + Pass2Verifier.tostring(var8)
                              + "' that references '"
                              + var11
                              + "' as an Exception but it is not a subclass of '"
                              + var15.getClassName()
                              + "'."
                        );
                     }
                  }
               }

               int var27 = -1;
               Method[] var28 = Repository.lookupClass(Pass2Verifier.this.myOwner.getClassName()).getMethods();

               for (int var29 = 0; var29 < var28.length; var29++) {
                  if (var3 == var28[var29]) {
                     var27 = var29;
                     break;
                  }
               }

               if (var27 < 0) {
                  for (int var30 = 0; var30 < var28.length; var30++) {
                     if (var3.getName().equals(var28[var30].getName())) {
                        var27 = var30;
                        break;
                     }
                  }
               }

               if (var27 < 0) {
                  throw new AssertionViolatedException("Could not find a known BCEL Method object in the corresponding BCEL JavaClass object.");
               }

               Pass2Verifier.this.localVariablesInfos[var27] = new LocalVariablesInfo(var1.getMaxLocals());
               int var31 = 0;
               Attribute[] var32 = var1.getAttributes();

               for (Attribute var37 : var32) {
                  if (!(var37 instanceof LineNumberTable) && !(var37 instanceof LocalVariableTable)) {
                     Pass2Verifier.this.addMessage(
                        "Attribute '"
                           + Pass2Verifier.tostring(var37)
                           + "' as an attribute of Code attribute '"
                           + Pass2Verifier.tostring(var1)
                           + "' (method '"
                           + var3
                           + "') is unknown and will therefore be ignored."
                     );
                  } else {
                     Pass2Verifier.this.addMessage(
                        "Attribute '"
                           + Pass2Verifier.tostring(var37)
                           + "' as an attribute of Code attribute '"
                           + Pass2Verifier.tostring(var1)
                           + "' (method '"
                           + var3
                           + "') will effectively be ignored and is only useful for debuggers and such."
                     );
                  }

                  if (var37 instanceof LocalVariableTable) {
                     LocalVariableTable var39 = (LocalVariableTable)var37;
                     this.checkIndex(var39, var39.getNameIndex(), this.CONST_Utf8);
                     String var40 = this.cp.<ConstantUtf8>getConstant(var39.getNameIndex()).getBytes();
                     if (!var40.equals("LocalVariableTable")) {
                        throw new ClassConstraintException(
                           "The LocalVariableTable attribute '"
                              + Pass2Verifier.tostring(var39)
                              + "' is not correctly named 'LocalVariableTable' but '"
                              + var40
                              + "'."
                        );
                     }

                     for (LocalVariable var18 : var39.getLocalVariableTable()) {
                        this.checkIndex(var39, var18.getNameIndex(), this.CONST_Utf8);
                        String var19 = this.cp.<ConstantUtf8>getConstant(var18.getNameIndex()).getBytes();
                        if (!Pass2Verifier.validJavaIdentifier(var19)) {
                           throw new ClassConstraintException(
                              "LocalVariableTable '"
                                 + Pass2Verifier.tostring(var39)
                                 + "' references a local variable by the name '"
                                 + var19
                                 + "' which is not a legal Java simple name."
                           );
                        }

                        this.checkIndex(var39, var18.getSignatureIndex(), this.CONST_Utf8);
                        String var20 = this.cp.<ConstantUtf8>getConstant(var18.getSignatureIndex()).getBytes();

                        Type var21;
                        try {
                           var21 = Type.getType(var20);
                        } catch (ClassFormatException var24) {
                           throw new ClassConstraintException(
                              "Illegal descriptor (==signature) '"
                                 + var20
                                 + "' used by LocalVariable '"
                                 + Pass2Verifier.tostring(var18)
                                 + "' referenced by '"
                                 + Pass2Verifier.tostring(var39)
                                 + "'.",
                              var24
                           );
                        }

                        int var22 = var18.getIndex();
                        if ((var21 != Type.LONG && var21 != Type.DOUBLE ? var22 : var22 + 1) >= var1.getMaxLocals()) {
                           throw new ClassConstraintException(
                              "LocalVariableTable attribute '"
                                 + Pass2Verifier.tostring(var39)
                                 + "' references a LocalVariable '"
                                 + Pass2Verifier.tostring(var18)
                                 + "' with an index that exceeds the surrounding Code attribute's max_locals value of '"
                                 + var1.getMaxLocals()
                                 + "'."
                           );
                        }

                        try {
                           Pass2Verifier.this.localVariablesInfos[var27].add(var22, var19, var18.getStartPC(), var18.getLength(), var21);
                        } catch (LocalVariableInfoInconsistentException var25) {
                           throw new ClassConstraintException(
                              "Conflicting information in LocalVariableTable '"
                                 + Pass2Verifier.tostring(var39)
                                 + "' found in Code attribute '"
                                 + Pass2Verifier.tostring(var1)
                                 + "' (method '"
                                 + Pass2Verifier.tostring(var3)
                                 + "'). "
                                 + var25.getMessage(),
                              var25
                           );
                        }
                     }

                     if (!var3.isStatic() && ++var31 > var1.getMaxLocals()) {
                        throw new ClassConstraintException(
                           "Number of LocalVariableTable attributes of Code attribute '"
                              + Pass2Verifier.tostring(var1)
                              + "' (method '"
                              + Pass2Verifier.tostring(var3)
                              + "') exceeds number of local variable slots '"
                              + var1.getMaxLocals()
                              + "' ('There may be at most one LocalVariableTable attribute per local variable in the Code attribute.')."
                        );
                     }
                  }
               }
            }
         } catch (ClassNotFoundException var26) {
            throw new AssertionViolatedException("Missing class: " + var26, var26);
         }
      }

      @Override
      public void visitCodeException(CodeException var1) {
      }

      @Override
      public void visitConstantClass(ConstantClass var1) {
         if (var1.getTag() != 7) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }

         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
      }

      @Override
      public void visitConstantDouble(ConstantDouble var1) {
         if (var1.getTag() != 6) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }
      }

      @Override
      public void visitConstantFieldref(ConstantFieldref var1) {
         if (var1.getTag() != 9) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }

         this.checkIndex(var1, var1.getClassIndex(), this.CONST_Class);
         this.checkIndex(var1, var1.getNameAndTypeIndex(), this.CONST_NameAndType);
      }

      @Override
      public void visitConstantFloat(ConstantFloat var1) {
         if (var1.getTag() != 4) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }
      }

      @Override
      public void visitConstantInteger(ConstantInteger var1) {
         if (var1.getTag() != 3) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }
      }

      @Override
      public void visitConstantInterfaceMethodref(ConstantInterfaceMethodref var1) {
         if (var1.getTag() != 11) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }

         this.checkIndex(var1, var1.getClassIndex(), this.CONST_Class);
         this.checkIndex(var1, var1.getNameAndTypeIndex(), this.CONST_NameAndType);
      }

      @Override
      public void visitConstantLong(ConstantLong var1) {
         if (var1.getTag() != 5) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }
      }

      @Override
      public void visitConstantMethodref(ConstantMethodref var1) {
         if (var1.getTag() != 10) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }

         this.checkIndex(var1, var1.getClassIndex(), this.CONST_Class);
         this.checkIndex(var1, var1.getNameAndTypeIndex(), this.CONST_NameAndType);
      }

      @Override
      public void visitConstantNameAndType(ConstantNameAndType var1) {
         if (var1.getTag() != 12) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }

         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         this.checkIndex(var1, var1.getSignatureIndex(), this.CONST_Utf8);
      }

      @Override
      public void visitConstantPool(ConstantPool var1) {
      }

      @Override
      public void visitConstantString(ConstantString var1) {
         if (var1.getTag() != 8) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }

         this.checkIndex(var1, var1.getStringIndex(), this.CONST_Utf8);
      }

      @Override
      public void visitConstantUtf8(ConstantUtf8 var1) {
         if (var1.getTag() != 1) {
            throw new ClassConstraintException("Wrong constant tag in '" + Pass2Verifier.tostring(var1) + "'.");
         }
      }

      @Override
      public void visitConstantValue(ConstantValue var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
         if (!var2.equals("ConstantValue")) {
            throw new ClassConstraintException(
               "The ConstantValue attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'ConstantValue' but '" + var2 + "'."
            );
         }

         Object var3 = this.carrier.predecessor();
         if (var3 instanceof Field) {
            Field var4 = (Field)var3;
            Type var5 = Type.getType(this.cp.<ConstantUtf8>getConstant(var4.getSignatureIndex()).getBytes());
            int var6 = var1.getConstantValueIndex();
            if (var6 >= 0 && var6 < this.cplen) {
               Constant var7 = this.cp.getConstant(var6);
               if ((!this.CONST_Long.isInstance(var7) || !var5.equals(Type.LONG)) && (!this.CONST_Float.isInstance(var7) || !var5.equals(Type.FLOAT))) {
                  if (!this.CONST_Double.isInstance(var7) || !var5.equals(Type.DOUBLE)) {
                     if (!this.CONST_Integer.isInstance(var7)
                        || !var5.equals(Type.INT)
                           && !var5.equals(Type.SHORT)
                           && !var5.equals(Type.CHAR)
                           && !var5.equals(Type.BYTE)
                           && !var5.equals(Type.BOOLEAN)) {
                        if (!this.CONST_String.isInstance(var7) || !var5.equals(Type.STRING)) {
                           throw new ClassConstraintException(
                              "Illegal type of ConstantValue '"
                                 + var1
                                 + "' embedding Constant '"
                                 + var7
                                 + "'. It is referenced by field '"
                                 + Pass2Verifier.tostring(var4)
                                 + "' expecting a different type: '"
                                 + var5
                                 + "'."
                           );
                        }
                     }
                  }
               }
            } else {
               throw new ClassConstraintException("Invalid index '" + var6 + "' used by '" + Pass2Verifier.tostring(var1) + "'.");
            }
         }
      }

      @Override
      public void visitDeprecated(Deprecated var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
         if (!var2.equals("Deprecated")) {
            throw new ClassConstraintException(
               "The Deprecated attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'Deprecated' but '" + var2 + "'."
            );
         }
      }

      @Override
      public void visitExceptionTable(ExceptionTable var1) {
         try {
            this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
            String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
            if (!var2.equals("Exceptions")) {
               throw new ClassConstraintException(
                  "The Exceptions attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'Exceptions' but '" + var2 + "'."
               );
            }

            int[] var3 = var1.getExceptionIndexTable();

            for (int var7 : var3) {
               this.checkIndex(var1, var7, this.CONST_Class);
               ConstantClass var8 = this.cp.getConstant(var7);
               this.checkIndex(var8, var8.getNameIndex(), this.CONST_Utf8);
               String var9 = Utility.pathToPackage(this.cp.<ConstantUtf8>getConstant(var8.getNameIndex()).getBytes());
               Verifier var10 = VerifierFactory.getVerifier(var9);
               VerificationResult var11 = var10.doPass1();
               if (var11 != VerificationResult.VR_OK) {
                  throw new ClassConstraintException(
                     "Exceptions attribute '"
                        + Pass2Verifier.tostring(var1)
                        + "' references '"
                        + var9
                        + "' as an Exception but it does not pass verification pass 1: "
                        + var11
                  );
               }

               JavaClass var12 = Repository.lookupClass(var9);
               JavaClass var13 = Repository.lookupClass(Type.THROWABLE.getClassName());

               for (JavaClass var14 = Repository.lookupClass(Type.OBJECT.getClassName());
                  var12 != var14 && var12 != var13;
                  var12 = Repository.lookupClass(var12.getSuperclassName())
               ) {
                  var10 = VerifierFactory.getVerifier(var12.getSuperclassName());
                  var11 = var10.doPass1();
                  if (var11 != VerificationResult.VR_OK) {
                     throw new ClassConstraintException(
                        "Exceptions attribute '"
                           + Pass2Verifier.tostring(var1)
                           + "' references '"
                           + var9
                           + "' as an Exception but '"
                           + var12.getSuperclassName()
                           + "' in the ancestor hierachy does not pass verification pass 1: "
                           + var11
                     );
                  }
               }

               if (var12 != var13) {
                  throw new ClassConstraintException(
                     "Exceptions attribute '"
                        + Pass2Verifier.tostring(var1)
                        + "' references '"
                        + var9
                        + "' as an Exception but it is not a subclass of '"
                        + var13.getClassName()
                        + "'."
                  );
               }
            }
         } catch (ClassNotFoundException var15) {
            throw new AssertionViolatedException("Missing class: " + var15, var15);
         }
      }

      @Override
      public void visitField(Field var1) {
         if (this.jc.isClass()) {
            int var2 = 0;
            if (var1.isPrivate()) {
               var2++;
            }

            if (var1.isProtected()) {
               var2++;
            }

            if (var1.isPublic()) {
               var2++;
            }

            if (var2 > 1) {
               throw new ClassConstraintException(
                  "Field '" + Pass2Verifier.tostring(var1) + "' must only have at most one of its ACC_PRIVATE, ACC_PROTECTED, ACC_PUBLIC modifiers set."
               );
            }

            if (var1.isFinal() && var1.isVolatile()) {
               throw new ClassConstraintException(
                  "Field '" + Pass2Verifier.tostring(var1) + "' must only have at most one of its ACC_FINAL, ACC_VOLATILE modifiers set."
               );
            }
         } else {
            if (!var1.isPublic()) {
               throw new ClassConstraintException("Interface field '" + Pass2Verifier.tostring(var1) + "' must have the ACC_PUBLIC modifier set but hasn't!");
            }

            if (!var1.isStatic()) {
               throw new ClassConstraintException("Interface field '" + Pass2Verifier.tostring(var1) + "' must have the ACC_STATIC modifier set but hasn't!");
            }

            if (!var1.isFinal()) {
               throw new ClassConstraintException("Interface field '" + Pass2Verifier.tostring(var1) + "' must have the ACC_FINAL modifier set but hasn't!");
            }
         }

         if ((var1.getAccessFlags() & -224) > 0) {
            Pass2Verifier.this.addMessage(
               "Field '"
                  + Pass2Verifier.tostring(var1)
                  + "' has access flag(s) other than ACC_PUBLIC, ACC_PRIVATE, ACC_PROTECTED, ACC_STATIC, ACC_FINAL, ACC_VOLATILE, ACC_TRANSIENT set (ignored)."
            );
         }

         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var11 = var1.getName();
         if (!Pass2Verifier.validFieldName(var11)) {
            throw new ClassConstraintException("Field '" + Pass2Verifier.tostring(var1) + "' has illegal name '" + var1.getName() + "'.");
         }

         this.checkIndex(var1, var1.getSignatureIndex(), this.CONST_Utf8);
         String var3 = this.cp.<ConstantUtf8>getConstant(var1.getSignatureIndex()).getBytes();

         try {
            Type.getType(var3);
         } catch (ClassFormatException var10) {
            throw new ClassConstraintException("Illegal descriptor (==signature) '" + var3 + "' used by '" + Pass2Verifier.tostring(var1) + "'.", var10);
         }

         String var4 = var11 + var3;
         if (this.fieldNamesAndDesc.contains(var4)) {
            throw new ClassConstraintException("No two fields (like '" + Pass2Verifier.tostring(var1) + "') are allowed have same names and descriptors!");
         }

         if (this.fieldNames.contains(var11)) {
            Pass2Verifier.this.addMessage("More than one field of name '" + var11 + "' detected (but with different type descriptors). This is very unusual.");
         }

         this.fieldNamesAndDesc.add(var4);
         this.fieldNames.add(var11);
         Attribute[] var5 = var1.getAttributes();

         for (Attribute var9 : var5) {
            if (!(var9 instanceof ConstantValue) && !(var9 instanceof Synthetic) && !(var9 instanceof Deprecated)) {
               Pass2Verifier.this.addMessage(
                  "Attribute '"
                     + Pass2Verifier.tostring(var9)
                     + "' as an attribute of Field '"
                     + Pass2Verifier.tostring(var1)
                     + "' is unknown and will therefore be ignored."
               );
            }

            if (!(var9 instanceof ConstantValue)) {
               Pass2Verifier.this.addMessage(
                  "Attribute '"
                     + Pass2Verifier.tostring(var9)
                     + "' as an attribute of Field '"
                     + Pass2Verifier.tostring(var1)
                     + "' is not a ConstantValue and is therefore only of use for debuggers and such."
               );
            }
         }
      }

      @Override
      public void visitInnerClass(InnerClass var1) {
      }

      @Override
      public void visitInnerClasses(InnerClasses var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
         if (!var2.equals("InnerClasses")) {
            throw new ClassConstraintException(
               "The InnerClasses attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'InnerClasses' but '" + var2 + "'."
            );
         }

         var1.forEach(
            var2x -> {
               this.checkIndex(var1, var2x.getInnerClassIndex(), this.CONST_Class);
               int var3 = var2x.getOuterClassIndex();
               if (var3 != 0) {
                  this.checkIndex(var1, var3, this.CONST_Class);
               }

               int var4 = var2x.getInnerNameIndex();
               if (var4 != 0) {
                  this.checkIndex(var1, var4, this.CONST_Utf8);
               }

               int var5 = var2x.getInnerAccessFlags();
               var5 &= -1568;
               if (var5 != 0) {
                  Pass2Verifier.this.addMessage(
                     "Unknown access flag for inner class '"
                        + Pass2Verifier.tostring(var2x)
                        + "' set (InnerClasses attribute '"
                        + Pass2Verifier.tostring(var1)
                        + "')."
                  );
               }
            }
         );
      }

      @Override
      public void visitJavaClass(JavaClass var1) {
         Attribute[] var2 = var1.getAttributes();
         boolean var3 = false;
         boolean var4 = false;
         boolean var5 = new Pass2Verifier.InnerClassDetector(this.jc).innerClassReferenced();

         for (Attribute var9 : var2) {
            if (!(var9 instanceof SourceFile) && !(var9 instanceof Deprecated) && !(var9 instanceof InnerClasses) && !(var9 instanceof Synthetic)) {
               Pass2Verifier.this.addMessage(
                  "Attribute '"
                     + Pass2Verifier.tostring(var9)
                     + "' as an attribute of the ClassFile structure '"
                     + Pass2Verifier.tostring(var1)
                     + "' is unknown and will therefore be ignored."
               );
            }

            if (var9 instanceof SourceFile) {
               if (var3) {
                  throw new ClassConstraintException(
                     "A ClassFile structure (like '" + Pass2Verifier.tostring(var1) + "') may have no more than one SourceFile attribute."
                  );
               }

               var3 = true;
            }

            if (var9 instanceof InnerClasses) {
               if (!var4) {
                  var4 = true;
               } else if (var5) {
                  throw new ClassConstraintException(
                     "A Classfile structure (like '"
                        + Pass2Verifier.tostring(var1)
                        + "') must have exactly one InnerClasses attribute if at least one Inner Class is referenced (which is the case). More than one InnerClasses attribute was found."
                  );
               }

               if (!var5) {
                  Pass2Verifier.this.addMessage(
                     "No referenced Inner Class found, but InnerClasses attribute '"
                        + Pass2Verifier.tostring(var9)
                        + "' found. Strongly suggest removal of that attribute."
                  );
               }
            }
         }

         if (var5 && !var4) {
            Pass2Verifier.this.addMessage(
               "A Classfile structure (like '"
                  + Pass2Verifier.tostring(var1)
                  + "') must have exactly one InnerClasses attribute if at least one Inner Class is referenced (which is the case). No InnerClasses attribute was found."
            );
         }
      }

      @Override
      public void visitLineNumber(LineNumber var1) {
      }

      @Override
      public void visitLineNumberTable(LineNumberTable var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
         if (!var2.equals("LineNumberTable")) {
            throw new ClassConstraintException(
               "The LineNumberTable attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'LineNumberTable' but '" + var2 + "'."
            );
         }
      }

      @Override
      public void visitLocalVariable(LocalVariable var1) {
      }

      @Override
      public void visitLocalVariableTable(LocalVariableTable var1) {
      }

      @Override
      public void visitMethod(Method var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var2 = var1.getName();
         if (!Pass2Verifier.validMethodName(var2, true)) {
            throw new ClassConstraintException("Method '" + Pass2Verifier.tostring(var1) + "' has illegal name '" + var2 + "'.");
         }

         this.checkIndex(var1, var1.getSignatureIndex(), this.CONST_Utf8);
         String var3 = this.cp.<ConstantUtf8>getConstant(var1.getSignatureIndex()).getBytes();

         Type var4;
         Type[] var5;
         try {
            var4 = Type.getReturnType(var3);
            var5 = Type.getArgumentTypes(var3);
         } catch (ClassFormatException var14) {
            throw new ClassConstraintException("Illegal descriptor (==signature) '" + var3 + "' used by Method '" + Pass2Verifier.tostring(var1) + "'.", var14);
         }

         Type var6 = var4;
         if (var6 instanceof ArrayType) {
            var6 = ((ArrayType)var6).getBasicType();
         }

         if (var6 instanceof ObjectType) {
            Verifier var7 = VerifierFactory.getVerifier(((ObjectType)var6).getClassName());
            VerificationResult var8 = var7.doPass1();
            if (var8 != VerificationResult.VR_OK) {
               throw new ClassConstraintException(
                  "Method '" + Pass2Verifier.tostring(var1) + "' has a return type that does not pass verification pass 1: '" + var8 + "'."
               );
            }
         }

         for (Type var10 : var5) {
            var6 = var10;
            if (var6 instanceof ArrayType) {
               var6 = ((ArrayType)var6).getBasicType();
            }

            if (var6 instanceof ObjectType) {
               Verifier var11 = VerifierFactory.getVerifier(((ObjectType)var6).getClassName());
               VerificationResult var12 = var11.doPass1();
               if (var12 != VerificationResult.VR_OK) {
                  throw new ClassConstraintException(
                     "Method '" + Pass2Verifier.tostring(var1) + "' has an argument type that does not pass verification pass 1: '" + var12 + "'."
                  );
               }
            }
         }

         if (var2.equals("<clinit>") && var5.length != 0) {
            throw new ClassConstraintException(
               "Method '"
                  + Pass2Verifier.tostring(var1)
                  + "' has illegal name '"
                  + var2
                  + "'. Its name resembles the class or interface initialization method which it isn't because of its arguments (==descriptor)."
            );
         }

         if (this.jc.isClass()) {
            int var17 = 0;
            if (var1.isPrivate()) {
               var17++;
            }

            if (var1.isProtected()) {
               var17++;
            }

            if (var1.isPublic()) {
               var17++;
            }

            if (var17 > 1) {
               throw new ClassConstraintException(
                  "Method '" + Pass2Verifier.tostring(var1) + "' must only have at most one of its ACC_PRIVATE, ACC_PROTECTED, ACC_PUBLIC modifiers set."
               );
            }

            if (var1.isAbstract()) {
               if (var1.isFinal()) {
                  throw new ClassConstraintException("Abstract method '" + Pass2Verifier.tostring(var1) + "' must not have the ACC_FINAL modifier set.");
               }

               if (var1.isNative()) {
                  throw new ClassConstraintException("Abstract method '" + Pass2Verifier.tostring(var1) + "' must not have the ACC_NATIVE modifier set.");
               }

               if (var1.isPrivate()) {
                  throw new ClassConstraintException("Abstract method '" + Pass2Verifier.tostring(var1) + "' must not have the ACC_PRIVATE modifier set.");
               }

               if (var1.isStatic()) {
                  throw new ClassConstraintException("Abstract method '" + Pass2Verifier.tostring(var1) + "' must not have the ACC_STATIC modifier set.");
               }

               if (var1.isStrictfp()) {
                  throw new ClassConstraintException("Abstract method '" + Pass2Verifier.tostring(var1) + "' must not have the ACC_STRICT modifier set.");
               }

               if (var1.isSynchronized()) {
                  throw new ClassConstraintException("Abstract method '" + Pass2Verifier.tostring(var1) + "' must not have the ACC_SYNCHRONIZED modifier set.");
               }
            }

            if (var2.equals("<init>") && (var1.isStatic() || var1.isFinal() || var1.isSynchronized() || var1.isNative() || var1.isAbstract())) {
               throw new ClassConstraintException(
                  "Instance initialization method '"
                     + Pass2Verifier.tostring(var1)
                     + "' must not have any of the ACC_STATIC, ACC_FINAL, ACC_SYNCHRONIZED, ACC_NATIVE, ACC_ABSTRACT modifiers set."
               );
            }
         } else if (!var2.equals("<clinit>")) {
            if (this.jc.getMajor() >= 52) {
               if (var1.isPublic() == var1.isPrivate()) {
                  throw new ClassConstraintException(
                     "Interface method '" + Pass2Verifier.tostring(var1) + "' must have exactly one of its ACC_PUBLIC and ACC_PRIVATE modifiers set."
                  );
               }

               if (var1.isProtected() || var1.isFinal() || var1.isSynchronized() || var1.isNative()) {
                  throw new ClassConstraintException(
                     "Interface method '"
                        + Pass2Verifier.tostring(var1)
                        + "' must not have any of the ACC_PROTECTED, ACC_FINAL, ACC_SYNCHRONIZED, or ACC_NATIVE modifiers set."
                  );
               }
            } else {
               if (!var1.isPublic()) {
                  throw new ClassConstraintException(
                     "Interface method '" + Pass2Verifier.tostring(var1) + "' must have the ACC_PUBLIC modifier set but hasn't!"
                  );
               }

               if (!var1.isAbstract()) {
                  throw new ClassConstraintException(
                     "Interface method '" + Pass2Verifier.tostring(var1) + "' must have the ACC_ABSTRACT modifier set but hasn't!"
                  );
               }

               if (var1.isPrivate() || var1.isProtected() || var1.isStatic() || var1.isFinal() || var1.isSynchronized() || var1.isNative() || var1.isStrictfp()
                  )
                {
                  throw new ClassConstraintException(
                     "Interface method '"
                        + Pass2Verifier.tostring(var1)
                        + "' must not have any of the ACC_PRIVATE, ACC_PROTECTED, ACC_STATIC, ACC_FINAL, ACC_SYNCHRONIZED, ACC_NATIVE, ACC_ABSTRACT, ACC_STRICT modifiers set."
                  );
               }
            }
         }

         if ((var1.getAccessFlags() & -3392) > 0) {
            Pass2Verifier.this.addMessage(
               "Method '"
                  + Pass2Verifier.tostring(var1)
                  + "' has access flag(s) other than ACC_PUBLIC, ACC_PRIVATE, ACC_PROTECTED, ACC_STATIC, ACC_FINAL, ACC_SYNCHRONIZED, ACC_NATIVE, ACC_ABSTRACT, ACC_STRICT set (ignored)."
            );
         }

         String var18 = var2 + var3;
         if (this.methodNamesAndDesc.contains(var18)) {
            throw new ClassConstraintException("No two methods (like '" + Pass2Verifier.tostring(var1) + "') are allowed have same names and desciptors!");
         }

         this.methodNamesAndDesc.add(var18);
         Attribute[] var20 = var1.getAttributes();
         int var21 = 0;

         for (Attribute var13 : var20) {
            if (!(var13 instanceof Code) && !(var13 instanceof ExceptionTable) && !(var13 instanceof Synthetic) && !(var13 instanceof Deprecated)) {
               Pass2Verifier.this.addMessage(
                  "Attribute '"
                     + Pass2Verifier.tostring(var13)
                     + "' as an attribute of Method '"
                     + Pass2Verifier.tostring(var1)
                     + "' is unknown and will therefore be ignored."
               );
            }

            if (!(var13 instanceof Code) && !(var13 instanceof ExceptionTable)) {
               Pass2Verifier.this.addMessage(
                  "Attribute '"
                     + Pass2Verifier.tostring(var13)
                     + "' as an attribute of Method '"
                     + Pass2Verifier.tostring(var1)
                     + "' is neither Code nor Exceptions and is therefore only of use for debuggers and such."
               );
            }

            if (var13 instanceof Code && (var1.isNative() || var1.isAbstract())) {
               throw new ClassConstraintException(
                  "Native or abstract methods like '"
                     + Pass2Verifier.tostring(var1)
                     + "' must not have a Code attribute like '"
                     + Pass2Verifier.tostring(var13)
                     + "'."
               );
            }

            if (var13 instanceof Code) {
               var21++;
            }
         }

         if (!var1.isNative() && !var1.isAbstract() && var21 != 1) {
            throw new ClassConstraintException(
               "Non-native, non-abstract methods like '" + Pass2Verifier.tostring(var1) + "' must have exactly one Code attribute (found: " + var21 + ")."
            );
         }
      }

      @Override
      public void visitSourceFile(SourceFile var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
         if (!var2.equals("SourceFile")) {
            throw new ClassConstraintException(
               "The SourceFile attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'SourceFile' but '" + var2 + "'."
            );
         }

         this.checkIndex(var1, var1.getSourceFileIndex(), this.CONST_Utf8);
         String var3 = this.cp.<ConstantUtf8>getConstant(var1.getSourceFileIndex()).getBytes();
         String var4 = var3.toLowerCase(Locale.ENGLISH);
         if (var3.indexOf(47) != -1 || var3.indexOf(92) != -1 || var3.indexOf(58) != -1 || var4.lastIndexOf(".java") == -1) {
            Pass2Verifier.this.addMessage(
               "SourceFile attribute '"
                  + Pass2Verifier.tostring(var1)
                  + "' has a funny name: remember not to confuse certain parsers working on javap's output. Also, this name ('"
                  + var3
                  + "') is considered an unqualified (simple) file name only."
            );
         }
      }

      @Override
      public void visitSynthetic(Synthetic var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         String var2 = this.cp.<ConstantUtf8>getConstant(var1.getNameIndex()).getBytes();
         if (!var2.equals("Synthetic")) {
            throw new ClassConstraintException(
               "The Synthetic attribute '" + Pass2Verifier.tostring(var1) + "' is not correctly named 'Synthetic' but '" + var2 + "'."
            );
         }
      }

      @Override
      public void visitUnknown(Unknown var1) {
         this.checkIndex(var1, var1.getNameIndex(), this.CONST_Utf8);
         Pass2Verifier.this.addMessage("Unknown attribute '" + Pass2Verifier.tostring(var1) + "'. This attribute is not known in any context!");
      }
   }

   private final class FAMRAV_Visitor extends EmptyVisitor {
      private final ConstantPool cp;

      private FAMRAV_Visitor(JavaClass var2) {
         this.cp = var2.getConstantPool();
      }

      @Override
      public void visitConstantFieldref(ConstantFieldref var1) {
         if (var1.getTag() != 9) {
            throw new ClassConstraintException("ConstantFieldref '" + Pass2Verifier.tostring(var1) + "' has wrong tag!");
         }

         int var2 = var1.getNameAndTypeIndex();
         ConstantNameAndType var3 = this.cp.getConstant(var2);
         String var4 = this.cp.<ConstantUtf8>getConstant(var3.getNameIndex()).getBytes();
         if (!Pass2Verifier.validFieldName(var4)) {
            throw new ClassConstraintException("Invalid field name '" + var4 + "' referenced by '" + Pass2Verifier.tostring(var1) + "'.");
         }

         int var5 = var1.getClassIndex();
         ConstantClass var6 = this.cp.getConstant(var5);
         String var7 = this.cp.<ConstantUtf8>getConstant(var6.getNameIndex()).getBytes();
         if (!Pass2Verifier.validClassName(var7)) {
            throw new ClassConstraintException("Illegal class name '" + var7 + "' used by '" + Pass2Verifier.tostring(var1) + "'.");
         }

         String var8 = this.cp.<ConstantUtf8>getConstant(var3.getSignatureIndex()).getBytes();

         try {
            Type.getType(var8);
         } catch (ClassFormatException var10) {
            throw new ClassConstraintException("Illegal descriptor (==signature) '" + var8 + "' used by '" + Pass2Verifier.tostring(var1) + "'.", var10);
         }
      }

      @Override
      public void visitConstantInterfaceMethodref(ConstantInterfaceMethodref var1) {
         if (var1.getTag() != 11) {
            throw new ClassConstraintException("ConstantInterfaceMethodref '" + Pass2Verifier.tostring(var1) + "' has wrong tag!");
         }

         int var2 = var1.getNameAndTypeIndex();
         ConstantNameAndType var3 = this.cp.getConstant(var2);
         String var4 = this.cp.<ConstantUtf8>getConstant(var3.getNameIndex()).getBytes();
         if (!Pass2Verifier.validInterfaceMethodName(var4)) {
            throw new ClassConstraintException("Invalid (interface) method name '" + var4 + "' referenced by '" + Pass2Verifier.tostring(var1) + "'.");
         }

         int var5 = var1.getClassIndex();
         ConstantClass var6 = this.cp.getConstant(var5);
         String var7 = this.cp.<ConstantUtf8>getConstant(var6.getNameIndex()).getBytes();
         if (!Pass2Verifier.validClassName(var7)) {
            throw new ClassConstraintException("Illegal class name '" + var7 + "' used by '" + Pass2Verifier.tostring(var1) + "'.");
         }

         String var8 = this.cp.<ConstantUtf8>getConstant(var3.getSignatureIndex()).getBytes();

         try {
            Type var9 = Type.getReturnType(var8);
            if (var4.equals("<clinit>") && var9 != Type.VOID) {
               Pass2Verifier.this.addMessage(
                  "Class or interface initialization method '<clinit>' usually has VOID return type instead of '"
                     + var9
                     + "'. Note this is really not a requirement of The Java Virtual Machine Specification, Second Edition."
               );
            }
         } catch (ClassFormatException var10) {
            throw new ClassConstraintException("Illegal descriptor (==signature) '" + var8 + "' used by '" + Pass2Verifier.tostring(var1) + "'.", var10);
         }
      }

      @Override
      public void visitConstantMethodref(ConstantMethodref var1) {
         if (var1.getTag() != 10) {
            throw new ClassConstraintException("ConstantMethodref '" + Pass2Verifier.tostring(var1) + "' has wrong tag!");
         }

         int var2 = var1.getNameAndTypeIndex();
         ConstantNameAndType var3 = this.cp.getConstant(var2);
         String var4 = this.cp.<ConstantUtf8>getConstant(var3.getNameIndex()).getBytes();
         if (!Pass2Verifier.validClassMethodName(var4)) {
            throw new ClassConstraintException("Invalid (non-interface) method name '" + var4 + "' referenced by '" + Pass2Verifier.tostring(var1) + "'.");
         }

         int var5 = var1.getClassIndex();
         ConstantClass var6 = this.cp.getConstant(var5);
         String var7 = this.cp.<ConstantUtf8>getConstant(var6.getNameIndex()).getBytes();
         if (!Pass2Verifier.validClassName(var7)) {
            throw new ClassConstraintException("Illegal class name '" + var7 + "' used by '" + Pass2Verifier.tostring(var1) + "'.");
         }

         String var8 = this.cp.<ConstantUtf8>getConstant(var3.getSignatureIndex()).getBytes();

         try {
            Type var9 = Type.getReturnType(var8);
            if (var4.equals("<init>") && var9 != Type.VOID) {
               throw new ClassConstraintException("Instance initialization method must have VOID return type.");
            }
         } catch (ClassFormatException var10) {
            throw new ClassConstraintException("Illegal descriptor (==signature) '" + var8 + "' used by '" + Pass2Verifier.tostring(var1) + "'.", var10);
         }
      }
   }

   private static class InnerClassDetector extends EmptyVisitor {
      private boolean hasInnerClass;
      private final JavaClass jc;
      private final ConstantPool cp;

      public InnerClassDetector(JavaClass var1) {
         this.jc = var1;
         this.cp = this.jc.getConstantPool();
         new DescendingVisitor(this.jc, this).visit();
      }

      public boolean innerClassReferenced() {
         return this.hasInnerClass;
      }

      @Override
      public void visitConstantClass(ConstantClass var1) {
         Constant var2 = this.cp.getConstant(var1.getNameIndex());
         if (var2 instanceof ConstantUtf8) {
            String var3 = ((ConstantUtf8)var2).getBytes();
            if (var3.startsWith(this.jc.getClassName().replace('.', '/') + "$")) {
               this.hasInnerClass = true;
            }
         }
      }
   }
}
