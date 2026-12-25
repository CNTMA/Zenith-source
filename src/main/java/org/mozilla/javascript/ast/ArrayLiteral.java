package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayLiteral extends AstNode implements DestructuringForm {
   private static final List<AstNode> NO_ELEMS = Collections.unmodifiableList(new ArrayList<>());
   private List<AstNode> elements;
   private int destructuringLength;
   private int skipCount;
   private boolean isDestructuring;

   public ArrayLiteral() {
      this.type = 66;
   }

   public ArrayLiteral(int var1) {
      super(var1);
      this.type = 66;
   }

   public ArrayLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 66;
   }

   public List<AstNode> getElements() {
      return this.elements != null ? this.elements : NO_ELEMS;
   }

   public void setElements(List<AstNode> var1) {
      if (var1 == null) {
         this.elements = null;
      } else {
         if (this.elements != null) {
            this.elements.clear();
         }

         for (AstNode var3 : var1) {
            this.addElement(var3);
         }
      }
   }

   public void addElement(AstNode var1) {
      this.assertNotNull(var1);
      if (this.elements == null) {
         this.elements = new ArrayList<>();
      }

      this.elements.add(var1);
      var1.setParent(this);
   }

   public int getSize() {
      return this.elements == null ? 0 : this.elements.size();
   }

   public AstNode getElement(int var1) {
      if (this.elements == null) {
         throw new IndexOutOfBoundsException("no elements");
      } else {
         return this.elements.get(var1);
      }
   }

   public int getDestructuringLength() {
      return this.destructuringLength;
   }

   public void setDestructuringLength(int var1) {
      this.destructuringLength = var1;
   }

   public int getSkipCount() {
      return this.skipCount;
   }

   public void setSkipCount(int var1) {
      this.skipCount = var1;
   }

   @Override
   public void setIsDestructuring(boolean var1) {
      this.isDestructuring = var1;
   }

   @Override
   public boolean isDestructuring() {
      return this.isDestructuring;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("[");
      if (this.elements != null) {
         this.printList(this.elements, var2);
      }

      var2.append("]");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         for (AstNode var3 : this.getElements()) {
            var3.visit(var1);
         }
      }
   }
}
