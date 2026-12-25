package org.apache.bcel.generic;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.util.ByteSequence;
import org.apache.commons.lang3.ArrayUtils;

public class InstructionList implements Iterable<InstructionHandle> {
   private InstructionHandle start;
   private InstructionHandle end;
   private int length;
   private int[] bytePositions;
   private List<InstructionListObserver> observers;

   public static InstructionHandle findHandle(InstructionHandle[] var0, int[] var1, int var2, int var3) {
      int var4 = 0;
      int var5 = var2 - 1;

      do {
         int var6 = var4 + var5 >>> 1;
         int var7 = var1[var6];
         if (var7 == var3) {
            return var0[var6];
         }

         if (var3 < var7) {
            var5 = var6 - 1;
         } else {
            var4 = var6 + 1;
         }
      } while (var4 <= var5);

      return null;
   }

   public InstructionList() {
   }

   public InstructionList(BranchInstruction var1) {
      this.append(var1);
   }

   public InstructionList(byte[] var1) {
      int var2 = 0;

      int[] var3;
      InstructionHandle[] var4;
      try (ByteSequence var5 = new ByteSequence(var1)) {
         var4 = new InstructionHandle[var1.length];
         var3 = new int[var1.length];

         while (var5.available() > 0) {
            int var7 = var5.getIndex();
            var3[var2] = var7;
            Instruction var8 = Instruction.readInstruction(var5);
            InstructionHandle var9;
            if (var8 instanceof BranchInstruction) {
               var9 = this.append((BranchInstruction)var8);
            } else {
               var9 = this.append(var8);
            }

            var9.setPosition(var7);
            var4[var2] = var9;
            var2++;
         }
      } catch (IOException var20) {
         throw new ClassGenException(var20.toString(), var20);
      }

      this.bytePositions = Arrays.copyOf(var3, var2);

      for (int var21 = 0; var21 < var2; var21++) {
         if (var4[var21] instanceof BranchHandle) {
            BranchInstruction var22 = (BranchInstruction)var4[var21].getInstruction();
            int var23 = var22.getPosition() + var22.getIndex();
            InstructionHandle var25 = findHandle(var4, var3, var2, var23);
            if (var25 == null) {
               throw new ClassGenException("Couldn't find target for branch: " + var22);
            }

            var22.setTarget(var25);
            if (var22 instanceof Select) {
               Select var27 = (Select)var22;
               int[] var10 = var27.getIndices();

               for (int var11 = 0; var11 < var10.length; var11++) {
                  var23 = var22.getPosition() + var10[var11];
                  var25 = findHandle(var4, var3, var2, var23);
                  if (var25 == null) {
                     throw new ClassGenException("Couldn't find target for switch: " + var22);
                  }

                  var27.setTarget(var11, var25);
               }
            }
         }
      }
   }

   public InstructionList(CompoundInstruction var1) {
      this.append(var1.getInstructionList());
   }

   public InstructionList(Instruction var1) {
      this.append(var1);
   }

   public void addObserver(InstructionListObserver var1) {
      if (this.observers == null) {
         this.observers = new ArrayList<>();
      }

      this.observers.add(var1);
   }

   public BranchHandle append(BranchInstruction var1) {
      BranchHandle var2 = BranchHandle.getBranchHandle(var1);
      this.append(var2);
      return var2;
   }

   public InstructionHandle append(CompoundInstruction var1) {
      return this.append(var1.getInstructionList());
   }

   public InstructionHandle append(Instruction var1) {
      InstructionHandle var2 = InstructionHandle.getInstructionHandle(var1);
      this.append(var2);
      return var2;
   }

   public InstructionHandle append(Instruction var1, CompoundInstruction var2) {
      return this.append(var1, var2.getInstructionList());
   }

   public InstructionHandle append(Instruction var1, Instruction var2) {
      return this.append(var1, new InstructionList(var2));
   }

   public InstructionHandle append(Instruction var1, InstructionList var2) {
      InstructionHandle var3;
      if ((var3 = this.findInstruction2(var1)) == null) {
         throw new ClassGenException("Instruction " + var1 + " is not contained in this list.");
      } else {
         return this.append(var3, var2);
      }
   }

   private void append(InstructionHandle var1) {
      if (this.isEmpty()) {
         this.start = this.end = var1;
         var1.setNext(var1.setPrev(null));
      } else {
         this.end.setNext(var1);
         var1.setPrev(this.end);
         var1.setNext(null);
         this.end = var1;
      }

      this.length++;
   }

   public BranchHandle append(InstructionHandle var1, BranchInstruction var2) {
      BranchHandle var3 = BranchHandle.getBranchHandle(var2);
      InstructionList var4 = new InstructionList();
      var4.append(var3);
      this.append(var1, var4);
      return var3;
   }

   public InstructionHandle append(InstructionHandle var1, CompoundInstruction var2) {
      return this.append(var1, var2.getInstructionList());
   }

   public InstructionHandle append(InstructionHandle var1, Instruction var2) {
      return this.append(var1, new InstructionList(var2));
   }

   public InstructionHandle append(InstructionHandle var1, InstructionList var2) {
      if (var2 == null) {
         throw new ClassGenException("Appending null InstructionList");
      }

      if (var2.isEmpty()) {
         return var1;
      }

      InstructionHandle var3 = var1.getNext();
      InstructionHandle var4 = var2.start;
      var1.setNext(var2.start);
      var2.start.setPrev(var1);
      var2.end.setNext(var3);
      if (var3 != null) {
         var3.setPrev(var2.end);
      } else {
         this.end = var2.end;
      }

      this.length = this.length + var2.length;
      var2.clear();
      return var4;
   }

   public InstructionHandle append(InstructionList var1) {
      if (var1 == null) {
         throw new ClassGenException("Appending null InstructionList");
      } else if (var1.isEmpty()) {
         return null;
      } else if (this.isEmpty()) {
         this.start = var1.start;
         this.end = var1.end;
         this.length = var1.length;
         var1.clear();
         return this.start;
      } else {
         return this.append(this.end, var1);
      }
   }

   private void clear() {
      this.start = this.end = null;
      this.length = 0;
   }

   public boolean contains(Instruction var1) {
      return this.findInstruction1(var1) != null;
   }

   public boolean contains(InstructionHandle var1) {
      if (var1 == null) {
         return false;
      }

      for (InstructionHandle var2 = this.start; var2 != null; var2 = var2.getNext()) {
         if (var2 == var1) {
            return true;
         }
      }

      return false;
   }

   public InstructionList copy() {
      HashMap var1 = new HashMap();
      InstructionList var2 = new InstructionList();

      for (InstructionHandle var3 = this.start; var3 != null; var3 = var3.getNext()) {
         Instruction var4 = var3.getInstruction();
         Instruction var5 = var4.copy();
         if (var5 instanceof BranchInstruction) {
            var1.put(var3, var2.append((BranchInstruction)var5));
         } else {
            var1.put(var3, var2.append(var5));
         }
      }

      InstructionHandle var13 = this.start;

      for (InstructionHandle var14 = var2.start; var13 != null; var14 = var14.getNext()) {
         Instruction var15 = var13.getInstruction();
         Instruction var6 = var14.getInstruction();
         if (var15 instanceof BranchInstruction) {
            BranchInstruction var7 = (BranchInstruction)var15;
            BranchInstruction var8 = (BranchInstruction)var6;
            InstructionHandle var9 = var7.getTarget();
            var8.setTarget((InstructionHandle)var1.get(var9));
            if (var7 instanceof Select) {
               InstructionHandle[] var10 = ((Select)var7).getTargets();
               InstructionHandle[] var11 = ((Select)var8).getTargets();

               for (int var12 = 0; var12 < var10.length; var12++) {
                  var11[var12] = (InstructionHandle)var1.get(var10[var12]);
               }
            }
         }

         var13 = var13.getNext();
      }

      return var2;
   }

   public void delete(Instruction var1) throws TargetLostException {
      InstructionHandle var2;
      if ((var2 = this.findInstruction1(var1)) == null) {
         throw new ClassGenException("Instruction " + var1 + " is not contained in this list.");
      }

      this.delete(var2);
   }

   public void delete(Instruction var1, Instruction var2) throws TargetLostException {
      InstructionHandle var3;
      if ((var3 = this.findInstruction1(var1)) == null) {
         throw new ClassGenException("Instruction " + var1 + " is not contained in this list.");
      }

      InstructionHandle var4;
      if ((var4 = this.findInstruction2(var2)) == null) {
         throw new ClassGenException("Instruction " + var2 + " is not contained in this list.");
      }

      this.delete(var3, var4);
   }

   public void delete(InstructionHandle var1) throws TargetLostException {
      this.remove(var1.getPrev(), var1.getNext());
   }

   public void delete(InstructionHandle var1, InstructionHandle var2) throws TargetLostException {
      this.remove(var1.getPrev(), var2.getNext());
   }

   public void dispose() {
      for (InstructionHandle var1 = this.end; var1 != null; var1 = var1.getPrev()) {
         var1.dispose();
      }

      this.clear();
   }

   public InstructionHandle findHandle(int var1) {
      int[] var2 = this.bytePositions;
      InstructionHandle var3 = this.start;

      for (int var4 = 0; var4 < this.length; var4++) {
         if (var2[var4] == var1) {
            return var3;
         }

         var3 = var3.getNext();
      }

      return null;
   }

   private InstructionHandle findInstruction1(Instruction var1) {
      for (InstructionHandle var2 = this.start; var2 != null; var2 = var2.getNext()) {
         if (var2.getInstruction() == var1) {
            return var2;
         }
      }

      return null;
   }

   private InstructionHandle findInstruction2(Instruction var1) {
      for (InstructionHandle var2 = this.end; var2 != null; var2 = var2.getPrev()) {
         if (var2.getInstruction() == var1) {
            return var2;
         }
      }

      return null;
   }

   public byte[] getByteCode() {
      this.setPositions();
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      DataOutputStream var2 = new DataOutputStream(var1);

      try {
         for (InstructionHandle var3 = this.start; var3 != null; var3 = var3.getNext()) {
            Instruction var4 = var3.getInstruction();
            var4.dump(var2);
         }

         var2.flush();
      } catch (IOException var5) {
         System.err.println(var5);
         return ArrayUtils.EMPTY_BYTE_ARRAY;
      }

      return var1.toByteArray();
   }

   public InstructionHandle getEnd() {
      return this.end;
   }

   public InstructionHandle[] getInstructionHandles() {
      InstructionHandle[] var1 = new InstructionHandle[this.length];
      InstructionHandle var2 = this.start;

      for (int var3 = 0; var3 < this.length; var3++) {
         var1[var3] = var2;
         var2 = var2.getNext();
      }

      return var1;
   }

   public int[] getInstructionPositions() {
      return this.bytePositions;
   }

   public Instruction[] getInstructions() {
      ArrayList var1 = new ArrayList();

      try (ByteSequence var2 = new ByteSequence(this.getByteCode())) {
         while (var2.available() > 0) {
            var1.add(Instruction.readInstruction(var2));
         }
      } catch (IOException var15) {
         throw new ClassGenException(var15.toString(), var15);
      }

      return var1.toArray(Instruction.EMPTY_ARRAY);
   }

   public int getLength() {
      return this.length;
   }

   public InstructionHandle getStart() {
      return this.start;
   }

   public BranchHandle insert(BranchInstruction var1) {
      BranchHandle var2 = BranchHandle.getBranchHandle(var1);
      this.insert(var2);
      return var2;
   }

   public InstructionHandle insert(CompoundInstruction var1) {
      return this.insert(var1.getInstructionList());
   }

   public InstructionHandle insert(Instruction var1) {
      InstructionHandle var2 = InstructionHandle.getInstructionHandle(var1);
      this.insert(var2);
      return var2;
   }

   public InstructionHandle insert(Instruction var1, CompoundInstruction var2) {
      return this.insert(var1, var2.getInstructionList());
   }

   public InstructionHandle insert(Instruction var1, Instruction var2) {
      return this.insert(var1, new InstructionList(var2));
   }

   public InstructionHandle insert(Instruction var1, InstructionList var2) {
      InstructionHandle var3;
      if ((var3 = this.findInstruction1(var1)) == null) {
         throw new ClassGenException("Instruction " + var1 + " is not contained in this list.");
      } else {
         return this.insert(var3, var2);
      }
   }

   private void insert(InstructionHandle var1) {
      if (this.isEmpty()) {
         this.start = this.end = var1;
         var1.setNext(var1.setPrev(null));
      } else {
         this.start.setPrev(var1);
         var1.setNext(this.start);
         var1.setPrev(null);
         this.start = var1;
      }

      this.length++;
   }

   public BranchHandle insert(InstructionHandle var1, BranchInstruction var2) {
      BranchHandle var3 = BranchHandle.getBranchHandle(var2);
      InstructionList var4 = new InstructionList();
      var4.append(var3);
      this.insert(var1, var4);
      return var3;
   }

   public InstructionHandle insert(InstructionHandle var1, CompoundInstruction var2) {
      return this.insert(var1, var2.getInstructionList());
   }

   public InstructionHandle insert(InstructionHandle var1, Instruction var2) {
      return this.insert(var1, new InstructionList(var2));
   }

   public InstructionHandle insert(InstructionHandle var1, InstructionList var2) {
      if (var2 == null) {
         throw new ClassGenException("Inserting null InstructionList");
      }

      if (var2.isEmpty()) {
         return var1;
      }

      InstructionHandle var3 = var1.getPrev();
      InstructionHandle var4 = var2.start;
      var1.setPrev(var2.end);
      var2.end.setNext(var1);
      var2.start.setPrev(var3);
      if (var3 != null) {
         var3.setNext(var2.start);
      } else {
         this.start = var2.start;
      }

      this.length = this.length + var2.length;
      var2.clear();
      return var4;
   }

   public InstructionHandle insert(InstructionList var1) {
      if (this.isEmpty()) {
         this.append(var1);
         return this.start;
      } else {
         return this.insert(this.start, var1);
      }
   }

   public boolean isEmpty() {
      return this.start == null;
   }

   @Override
   public Iterator<InstructionHandle> iterator() {
      return new Iterator<InstructionHandle>() {
         private InstructionHandle ih = InstructionList.this.start;

         @Override
         public boolean hasNext() {
            return this.ih != null;
         }

         public InstructionHandle next() throws NoSuchElementException {
            if (this.ih == null) {
               throw new NoSuchElementException();
            }

            InstructionHandle var1 = this.ih;
            this.ih = this.ih.getNext();
            return var1;
         }

         @Override
         public void remove() {
            throw new UnsupportedOperationException();
         }
      };
   }

   public void move(InstructionHandle var1, InstructionHandle var2) {
      this.move(var1, var1, var2);
   }

   public void move(InstructionHandle var1, InstructionHandle var2, InstructionHandle var3) {
      if (var1 != null && var2 != null) {
         if (var3 != var1 && var3 != var2) {
            for (InstructionHandle var4 = var1; var4 != var2.getNext(); var4 = var4.getNext()) {
               if (var4 == null) {
                  throw new ClassGenException("Invalid range: From " + var1 + " to " + var2);
               }

               if (var4 == var3) {
                  throw new ClassGenException("Invalid range: From " + var1 + " to " + var2 + " contains target " + var3);
               }
            }

            InstructionHandle var6 = var1.getPrev();
            InstructionHandle var5 = var2.getNext();
            if (var6 != null) {
               var6.setNext(var5);
            } else {
               this.start = var5;
            }

            if (var5 != null) {
               var5.setPrev(var6);
            } else {
               this.end = var6;
            }

            var1.setPrev(var2.setNext(null));
            if (var3 == null) {
               if (this.start != null) {
                  this.start.setPrev(var2);
               }

               var2.setNext(this.start);
               this.start = var1;
            } else {
               var5 = var3.getNext();
               var3.setNext(var1);
               var1.setPrev(var3);
               var2.setNext(var5);
               if (var5 != null) {
                  var5.setPrev(var2);
               } else {
                  this.end = var2;
               }
            }
         } else {
            throw new ClassGenException("Invalid range: From " + var1 + " to " + var2 + " contains target " + var3);
         }
      } else {
         throw new ClassGenException("Invalid null handle: From " + var1 + " to " + var2);
      }
   }

   public void redirectBranches(InstructionHandle var1, InstructionHandle var2) {
      for (InstructionHandle var3 = this.start; var3 != null; var3 = var3.getNext()) {
         Instruction var4 = var3.getInstruction();
         if (var4 instanceof BranchInstruction) {
            BranchInstruction var5 = (BranchInstruction)var4;
            InstructionHandle var6 = var5.getTarget();
            if (var6 == var1) {
               var5.setTarget(var2);
            }

            if (var5 instanceof Select) {
               InstructionHandle[] var7 = ((Select)var5).getTargets();

               for (int var8 = 0; var8 < var7.length; var8++) {
                  if (var7[var8] == var1) {
                     ((Select)var5).setTarget(var8, var2);
                  }
               }
            }
         }
      }
   }

   public void redirectExceptionHandlers(CodeExceptionGen[] var1, InstructionHandle var2, InstructionHandle var3) {
      for (CodeExceptionGen var7 : var1) {
         if (var7.getStartPC() == var2) {
            var7.setStartPC(var3);
         }

         if (var7.getEndPC() == var2) {
            var7.setEndPC(var3);
         }

         if (var7.getHandlerPC() == var2) {
            var7.setHandlerPC(var3);
         }
      }
   }

   public void redirectLocalVariables(LocalVariableGen[] var1, InstructionHandle var2, InstructionHandle var3) {
      for (LocalVariableGen var7 : var1) {
         InstructionHandle var8 = var7.getStart();
         InstructionHandle var9 = var7.getEnd();
         if (var8 == var2) {
            var7.setStart(var3);
         }

         if (var9 == var2) {
            var7.setEnd(var3);
         }
      }
   }

   private void remove(InstructionHandle var1, InstructionHandle var2) throws TargetLostException {
      InstructionHandle var3;
      InstructionHandle var4;
      if (var1 == null && var2 == null) {
         var3 = this.start;
         var4 = this.end;
         this.start = this.end = null;
      } else {
         if (var1 == null) {
            var3 = this.start;
            this.start = var2;
         } else {
            var3 = var1.getNext();
            var1.setNext(var2);
         }

         if (var2 == null) {
            var4 = this.end;
            this.end = var1;
         } else {
            var4 = var2.getPrev();
            var2.setPrev(var1);
         }
      }

      var3.setPrev(null);
      var4.setNext(null);
      ArrayList var5 = new ArrayList();

      for (InstructionHandle var6 = var3; var6 != null; var6 = var6.getNext()) {
         var6.getInstruction().dispose();
      }

      StringBuilder var9 = new StringBuilder("{ ");
      InstructionHandle var7 = var3;

      while (var7 != null) {
         var2 = var7.getNext();
         this.length--;
         if (var7.hasTargeters()) {
            var5.add(var7);
            var9.append(var7.toString(true)).append(" ");
            var7.setNext(var7.setPrev(null));
         } else {
            var7.dispose();
         }

         var7 = var2;
      }

      var9.append("}");
      if (!var5.isEmpty()) {
         throw new TargetLostException(var5.toArray(InstructionHandle.EMPTY_ARRAY), var9.toString());
      }
   }

   public void removeObserver(InstructionListObserver var1) {
      if (this.observers != null) {
         this.observers.remove(var1);
      }
   }

   public void replaceConstantPool(ConstantPoolGen var1, ConstantPoolGen var2) {
      for (InstructionHandle var3 = this.start; var3 != null; var3 = var3.getNext()) {
         Instruction var4 = var3.getInstruction();
         if (var4 instanceof CPInstruction) {
            CPInstruction var5 = (CPInstruction)var4;
            Constant var6 = var1.getConstant(var5.getIndex());
            var5.setIndex(var2.addConstant(var6, var1));
         }
      }
   }

   public void setPositions() {
      this.setPositions(false);
   }

   public void setPositions(boolean var1) {
      byte var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int[] var6 = new int[this.length];
      if (var1) {
         for (InstructionHandle var7 = this.start; var7 != null; var7 = var7.getNext()) {
            Instruction var8 = var7.getInstruction();
            if (var8 instanceof BranchInstruction) {
               Instruction var9 = ((BranchInstruction)var8).getTarget().getInstruction();
               if (!this.contains(var9)) {
                  throw new ClassGenException("Branch target of " + Const.getOpcodeName(var8.getOpcode()) + ":" + var9 + " not in instruction list");
               }

               if (var8 instanceof Select) {
                  InstructionHandle[] var10 = ((Select)var8).getTargets();

                  for (InstructionHandle var14 : var10) {
                     var9 = var14.getInstruction();
                     if (!this.contains(var9)) {
                        throw new ClassGenException("Branch target of " + Const.getOpcodeName(var8.getOpcode()) + ":" + var9 + " not in instruction list");
                     }
                  }
               }

               if (!(var7 instanceof BranchHandle)) {
                  throw new ClassGenException("Branch instruction " + Const.getOpcodeName(var8.getOpcode()) + ":" + var9 + " not contained in BranchHandle.");
               }
            }
         }
      }

      for (InstructionHandle var17 = this.start; var17 != null; var17 = var17.getNext()) {
         Instruction var20 = var17.getInstruction();
         var17.setPosition(var4);
         var6[var5++] = var4;
         switch (var20.getOpcode()) {
            case 167:
            case 168:
               var2 += 2;
            case 169:
            default:
               break;
            case 170:
            case 171:
               var2 += 3;
         }

         var4 += var20.getLength();
      }

      for (InstructionHandle var18 = this.start; var18 != null; var18 = var18.getNext()) {
         var3 += var18.updatePosition(var3, var2);
      }

      var5 = 0;
      var4 = 0;

      for (InstructionHandle var19 = this.start; var19 != null; var19 = var19.getNext()) {
         Instruction var21 = var19.getInstruction();
         var19.setPosition(var4);
         var6[var5++] = var4;
         var4 += var21.getLength();
      }

      this.bytePositions = new int[var5];
      System.arraycopy(var6, 0, this.bytePositions, 0, var5);
   }

   public int size() {
      return this.length;
   }

   @Override
   public String toString() {
      return this.toString(true);
   }

   public String toString(boolean var1) {
      StringBuilder var2 = new StringBuilder();

      for (InstructionHandle var3 = this.start; var3 != null; var3 = var3.getNext()) {
         var2.append(var3.toString(var1)).append("\n");
      }

      return var2.toString();
   }

   public void update() {
      if (this.observers != null) {
         for (InstructionListObserver var2 : this.observers) {
            var2.notify(this);
         }
      }
   }
}
