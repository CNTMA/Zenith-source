package org.mozilla.javascript.ast;

import org.mozilla.javascript.Node;

public class Jump extends AstNode {
   public Node target;
   private Node target2;
   private Jump jumpNode;

   public Jump() {
      this.type = -1;
   }

   public Jump(int var1) {
      this.type = var1;
   }

   public Jump(int var1, int var2) {
      this(var1);
      this.setLineno(var2);
   }

   public Jump(int var1, Node var2) {
      this(var1);
      this.addChildToBack(var2);
   }

   public Jump(int var1, Node var2, int var3) {
      this(var1, var2);
      this.setLineno(var3);
   }

   public Jump getJumpStatement() {
      if (this.type != 124 && this.type != 125) {
         codeBug();
      }

      return this.jumpNode;
   }

   public void setJumpStatement(Jump var1) {
      if (this.type != 124 && this.type != 125) {
         codeBug();
      }

      if (var1 == null) {
         codeBug();
      }

      if (this.jumpNode != null) {
         codeBug();
      }

      this.jumpNode = var1;
   }

   public Node getDefault() {
      if (this.type != 118) {
         codeBug();
      }

      return this.target2;
   }

   public void setDefault(Node var1) {
      if (this.type != 118) {
         codeBug();
      }

      if (var1.getType() != 135) {
         codeBug();
      }

      if (this.target2 != null) {
         codeBug();
      }

      this.target2 = var1;
   }

   public Node getFinally() {
      if (this.type != 84) {
         codeBug();
      }

      return this.target2;
   }

   public void setFinally(Node var1) {
      if (this.type != 84) {
         codeBug();
      }

      if (var1.getType() != 135) {
         codeBug();
      }

      if (this.target2 != null) {
         codeBug();
      }

      this.target2 = var1;
   }

   public Jump getLoop() {
      if (this.type != 134) {
         codeBug();
      }

      return this.jumpNode;
   }

   public void setLoop(Jump var1) {
      if (this.type != 134) {
         codeBug();
      }

      if (var1 == null) {
         codeBug();
      }

      if (this.jumpNode != null) {
         codeBug();
      }

      this.jumpNode = var1;
   }

   public Node getContinue() {
      if (this.type != 136) {
         codeBug();
      }

      return this.target2;
   }

   public void setContinue(Node var1) {
      if (this.type != 136) {
         codeBug();
      }

      if (var1.getType() != 135) {
         codeBug();
      }

      if (this.target2 != null) {
         codeBug();
      }

      this.target2 = var1;
   }

   @Override
   public void visit(NodeVisitor var1) {
      throw new UnsupportedOperationException(this.toString());
   }

   @Override
   public String toSource(int var1) {
      throw new UnsupportedOperationException(this.toString());
   }
}
