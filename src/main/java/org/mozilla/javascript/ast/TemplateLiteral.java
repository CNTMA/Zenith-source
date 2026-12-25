package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TemplateLiteral extends AstNode {
   private List<AstNode> elements;

   public TemplateLiteral() {
      this.type = 170;
   }

   public TemplateLiteral(int var1) {
      super(var1);
      this.type = 170;
   }

   public TemplateLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 170;
   }

   public List<TemplateCharacters> getTemplateStrings() {
      if (this.elements == null) {
         return Collections.emptyList();
      }

      ArrayList var1 = new ArrayList();

      for (AstNode var3 : this.elements) {
         if (var3.getType() == 171) {
            var1.add((TemplateCharacters)var3);
         }
      }

      return Collections.unmodifiableList(var1);
   }

   public List<AstNode> getSubstitutions() {
      if (this.elements == null) {
         return Collections.emptyList();
      }

      ArrayList var1 = new ArrayList();

      for (AstNode var3 : this.elements) {
         if (var3.getType() != 171) {
            var1.add(var3);
         }
      }

      return Collections.unmodifiableList(var1);
   }

   public List<AstNode> getElements() {
      return this.elements == null ? Collections.emptyList() : this.elements;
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

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("`");

      for (AstNode var4 : this.getElements()) {
         if (var4.getType() == 171) {
            var2.append(var4.toSource(0));
         } else {
            var2.append("${").append(var4.toSource(0)).append("}");
         }
      }

      var2.append("`");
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
