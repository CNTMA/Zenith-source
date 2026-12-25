package org.mozilla.javascript.ast;

import org.mozilla.javascript.Node;
import org.mozilla.javascript.Token;

public class Symbol {
   private int declType;
   private int index = -1;
   private String name;
   private Node node;
   private Scope containingTable;

   public Symbol() {
   }

   public Symbol(int var1, String var2) {
      this.setName(var2);
      this.setDeclType(var1);
   }

   public int getDeclType() {
      return this.declType;
   }

   public void setDeclType(int var1) {
      if (var1 != 113 && var1 != 90 && var1 != 126 && var1 != 157 && var1 != 158) {
         throw new IllegalArgumentException("Invalid declType: " + var1);
      }

      this.declType = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public Node getNode() {
      return this.node;
   }

   public int getIndex() {
      return this.index;
   }

   public void setIndex(int var1) {
      this.index = var1;
   }

   public void setNode(Node var1) {
      this.node = var1;
   }

   public Scope getContainingTable() {
      return this.containingTable;
   }

   public void setContainingTable(Scope var1) {
      this.containingTable = var1;
   }

   public String getDeclTypeName() {
      return Token.typeToName(this.declType);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Symbol (");
      var1.append(this.getDeclTypeName());
      var1.append(") name=");
      var1.append(this.name);
      if (this.node != null) {
         var1.append(" line=");
         var1.append(this.node.getLineno());
      }

      return var1.toString();
   }
}
