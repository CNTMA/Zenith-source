package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ObjectLiteral extends AstNode implements DestructuringForm {
   private static final List<ObjectProperty> NO_ELEMS = Collections.unmodifiableList(new ArrayList<>());
   private List<ObjectProperty> elements;
   boolean isDestructuring;

   public ObjectLiteral() {
      this.type = 67;
   }

   public ObjectLiteral(int var1) {
      super(var1);
      this.type = 67;
   }

   public ObjectLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 67;
   }

   public List<ObjectProperty> getElements() {
      return this.elements != null ? this.elements : NO_ELEMS;
   }

   public void setElements(List<ObjectProperty> var1) {
      if (var1 == null) {
         this.elements = null;
      } else {
         if (this.elements != null) {
            this.elements.clear();
         }

         for (ObjectProperty var3 : var1) {
            this.addElement(var3);
         }
      }
   }

   public void addElement(ObjectProperty var1) {
      this.assertNotNull(var1);
      if (this.elements == null) {
         this.elements = new ArrayList<>();
      }

      this.elements.add(var1);
      var1.setParent(this);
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
      var2.append("{");
      if (this.elements != null) {
         this.printList(this.elements, var2);
      }

      var2.append("}");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         for (ObjectProperty var3 : this.getElements()) {
            var3.visit(var1);
         }
      }
   }
}
