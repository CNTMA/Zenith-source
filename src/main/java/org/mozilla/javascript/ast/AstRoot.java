package org.mozilla.javascript.ast;

import java.util.SortedSet;
import java.util.TreeSet;
import org.mozilla.javascript.Node;

public class AstRoot extends ScriptNode {
   private SortedSet<Comment> comments;

   public AstRoot() {
      this.type = 140;
   }

   public AstRoot(int var1) {
      super(var1);
      this.type = 140;
   }

   public SortedSet<Comment> getComments() {
      return this.comments;
   }

   public void setComments(SortedSet<Comment> var1) {
      if (var1 == null) {
         this.comments = null;
      } else {
         if (this.comments != null) {
            this.comments.clear();
         }

         for (Comment var3 : var1) {
            this.addComment(var3);
         }
      }
   }

   public void addComment(Comment var1) {
      this.assertNotNull(var1);
      if (this.comments == null) {
         this.comments = new TreeSet<>(new AstNode.PositionComparator());
      }

      this.comments.add(var1);
      var1.setParent(this);
   }

   public void visitComments(NodeVisitor var1) {
      if (this.comments != null) {
         for (Comment var3 : this.comments) {
            var1.visit(var3);
         }
      }
   }

   public void visitAll(NodeVisitor var1) {
      this.visit(var1);
      this.visitComments(var1);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();

      for (Node var4 : this) {
         var2.append(((AstNode)var4).toSource(var1));
         if (var4.getType() == 165) {
            var2.append("\n");
         }
      }

      return var2.toString();
   }

   @Override
   public String debugPrint() {
      AstNode.DebugPrintVisitor var1 = new AstNode.DebugPrintVisitor(new StringBuilder(1000));
      this.visitAll(var1);
      return var1.toString();
   }

   public void checkParentLinks() {
      this.visit(new NodeVisitor() {
         @Override
         public boolean visit(AstNode var1) {
            int var2 = var1.getType();
            if (var2 == 140) {
               return true;
            } else if (var1.getParent() == null) {
               throw new IllegalStateException("No parent for node: " + var1 + "\n" + var1.toSource(0));
            } else {
               return true;
            }
         }
      });
   }
}
