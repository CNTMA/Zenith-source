package org.apache.bcel.generic;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.bcel.classfile.Utility;

public class InstructionHandle {
   public static final InstructionHandle[] EMPTY_ARRAY = new InstructionHandle[0];
   static final InstructionTargeter[] EMPTY_INSTRUCTION_TARGETER_ARRAY = new InstructionTargeter[0];
   private InstructionHandle next;
   private InstructionHandle prev;
   private Instruction instruction;
   @Deprecated
   protected int i_position = -1;
   private Set<InstructionTargeter> targeters;
   private Map<Object, Object> attributes;

   static InstructionHandle getInstructionHandle(Instruction var0) {
      return new InstructionHandle(var0);
   }

   protected InstructionHandle(Instruction var1) {
      this.setInstruction(var1);
   }

   public void accept(Visitor var1) {
      this.instruction.accept(var1);
   }

   public void addAttribute(Object var1, Object var2) {
      if (this.attributes == null) {
         this.attributes = new HashMap<>(3);
      }

      this.attributes.put(var1, var2);
   }

   @Deprecated
   protected void addHandle() {
   }

   public void addTargeter(InstructionTargeter var1) {
      if (this.targeters == null) {
         this.targeters = new HashSet<>();
      }

      this.targeters.add(var1);
   }

   void dispose() {
      this.next = this.prev = null;
      this.instruction.dispose();
      this.instruction = null;
      this.i_position = -1;
      this.attributes = null;
      this.removeAllTargeters();
   }

   public Object getAttribute(Object var1) {
      return this.attributes != null ? this.attributes.get(var1) : null;
   }

   public Collection<Object> getAttributes() {
      if (this.attributes == null) {
         this.attributes = new HashMap<>(3);
      }

      return this.attributes.values();
   }

   public final Instruction getInstruction() {
      return this.instruction;
   }

   public final InstructionHandle getNext() {
      return this.next;
   }

   public int getPosition() {
      return this.i_position;
   }

   public final InstructionHandle getPrev() {
      return this.prev;
   }

   public InstructionTargeter[] getTargeters() {
      if (!this.hasTargeters()) {
         return EMPTY_INSTRUCTION_TARGETER_ARRAY;
      }

      InstructionTargeter[] var1 = new InstructionTargeter[this.targeters.size()];
      this.targeters.toArray(var1);
      return var1;
   }

   public boolean hasTargeters() {
      return this.targeters != null && !this.targeters.isEmpty();
   }

   public void removeAllTargeters() {
      if (this.targeters != null) {
         this.targeters.clear();
      }
   }

   public void removeAttribute(Object var1) {
      if (this.attributes != null) {
         this.attributes.remove(var1);
      }
   }

   public void removeTargeter(InstructionTargeter var1) {
      if (this.targeters != null) {
         this.targeters.remove(var1);
      }
   }

   public void setInstruction(Instruction var1) {
      if (var1 == null) {
         throw new ClassGenException("Assigning null to handle");
      }

      if (this.getClass() != BranchHandle.class && var1 instanceof BranchInstruction) {
         throw new ClassGenException("Assigning branch instruction " + var1 + " to plain handle");
      }

      if (this.instruction != null) {
         this.instruction.dispose();
      }

      this.instruction = var1;
   }

   final InstructionHandle setNext(InstructionHandle var1) {
      this.next = var1;
      return var1;
   }

   void setPosition(int var1) {
      this.i_position = var1;
   }

   final InstructionHandle setPrev(InstructionHandle var1) {
      this.prev = var1;
      return var1;
   }

   public Instruction swapInstruction(Instruction var1) {
      Instruction var2 = this.instruction;
      this.instruction = var1;
      return var2;
   }

   @Override
   public String toString() {
      return this.toString(true);
   }

   public String toString(boolean var1) {
      return Utility.format(this.i_position, 4, false, ' ') + ": " + this.instruction.toString(var1);
   }

   protected int updatePosition(int var1, int var2) {
      this.i_position += var1;
      return 0;
   }
}
