package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.List;

public class XmlLiteral extends AstNode {
   private List<XmlFragment> fragments = new ArrayList<>();

   public XmlLiteral() {
      this.type = 149;
   }

   public XmlLiteral(int var1) {
      super(var1);
      this.type = 149;
   }

   public XmlLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 149;
   }

   public List<XmlFragment> getFragments() {
      return this.fragments;
   }

   public void setFragments(List<XmlFragment> var1) {
      this.assertNotNull(var1);
      this.fragments.clear();

      for (XmlFragment var3 : var1) {
         this.addFragment(var3);
      }
   }

   public void addFragment(XmlFragment var1) {
      this.assertNotNull(var1);
      this.fragments.add(var1);
      var1.setParent(this);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder(250);

      for (XmlFragment var4 : this.fragments) {
         var2.append(var4.toSource(0));
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         for (XmlFragment var3 : this.fragments) {
            var3.visit(var1);
         }
      }
   }
}
