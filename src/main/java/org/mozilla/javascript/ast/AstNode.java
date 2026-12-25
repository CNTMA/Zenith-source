package org.mozilla.javascript.ast;

import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.Token;

public abstract class AstNode extends Node implements Comparable<AstNode> {
   protected int position = -1;
   protected int length = 1;
   protected AstNode parent;
   protected AstNode inlineComment;
   private static Map<Integer, String> operatorNames = new HashMap<>();
   private static final int MAX_INDENT = 42;
   private static final String[] INDENTATIONS = new String[43];

   public AstNode() {
      super(-1);
   }

   public AstNode(int var1) {
      this();
      this.position = var1;
   }

   public AstNode(int var1, int var2) {
      this();
      this.position = var1;
      this.length = var2;
   }

   public int getPosition() {
      return this.position;
   }

   public void setPosition(int var1) {
      this.position = var1;
   }

   public int getAbsolutePosition() {
      int var1 = this.position;

      for (AstNode var2 = this.parent; var2 != null; var2 = var2.getParent()) {
         var1 += var2.getPosition();
      }

      return var1;
   }

   public int getLength() {
      return this.length;
   }

   public void setLength(int var1) {
      this.length = var1;
   }

   public void setBounds(int var1, int var2) {
      this.setPosition(var1);
      this.setLength(var2 - var1);
   }

   public void setRelative(int var1) {
      this.position -= var1;
   }

   public AstNode getParent() {
      return this.parent;
   }

   public void setParent(AstNode var1) {
      if (var1 != this.parent) {
         if (this.parent != null) {
            this.setRelative(-this.parent.getAbsolutePosition());
         }

         this.parent = var1;
         if (var1 != null) {
            this.setRelative(var1.getAbsolutePosition());
         }
      }
   }

   public void addChild(AstNode var1) {
      this.assertNotNull(var1);
      int var2 = var1.getPosition() + var1.getLength();
      this.setLength(var2 - this.getPosition());
      this.addChildToBack(var1);
      var1.setParent(this);
   }

   public AstRoot getAstRoot() {
      AstNode var1 = this;

      while (var1 != null && !(var1 instanceof AstRoot)) {
         var1 = var1.getParent();
      }

      return (AstRoot)var1;
   }

   public abstract String toSource(int var1);

   public String toSource() {
      return this.toSource(0);
   }

   public String makeIndent(int var1) {
      var1 = Math.min(42, Math.max(0, var1));
      return INDENTATIONS[var1];
   }

   public String shortName() {
      String var1 = this.getClass().getName();
      int var2 = var1.lastIndexOf(".");
      return var1.substring(var2 + 1);
   }

   public static String operatorToString(int var0) {
      String var1 = operatorNames.get(var0);
      if (var1 == null) {
         throw new IllegalArgumentException("Invalid operator: " + var0);
      } else {
         return var1;
      }
   }

   public abstract void visit(NodeVisitor var1);

   @Override
   public boolean hasSideEffects() {
      switch (this.getType()) {
         case -1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 30:
         case 31:
         case 35:
         case 37:
         case 38:
         case 50:
         case 51:
         case 56:
         case 57:
         case 65:
         case 69:
         case 70:
         case 71:
         case 73:
         case 84:
         case 85:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 110:
         case 111:
         case 113:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 133:
         case 134:
         case 135:
         case 136:
         case 138:
         case 139:
         case 143:
         case 144:
         case 145:
         case 146:
         case 157:
         case 158:
         case 162:
         case 163:
         case 169:
            return true;
         case 0:
         case 1:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 32:
         case 33:
         case 34:
         case 36:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 52:
         case 53:
         case 54:
         case 55:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 66:
         case 67:
         case 68:
         case 72:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 112:
         case 119:
         case 120:
         case 130:
         case 131:
         case 132:
         case 137:
         case 140:
         case 141:
         case 142:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 159:
         case 160:
         case 161:
         case 164:
         case 165:
         case 166:
         case 167:
         case 168:
         default:
            return false;
      }
   }

   protected void assertNotNull(Object var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("arg cannot be null");
      }
   }

   protected <T extends AstNode> void printList(List<T> var1, StringBuilder var2) {
      int var3 = var1.size();
      int var4 = 0;

      for (AstNode var6 : var1) {
         var2.append(var6.toSource(0));
         if (var4++ < var3 - 1) {
            var2.append(", ");
         } else if (var6 instanceof EmptyExpression) {
            var2.append(",");
         }
      }
   }

   public static RuntimeException codeBug() throws RuntimeException {
      throw Kit.codeBug();
   }

   public FunctionNode getEnclosingFunction() {
      AstNode var1 = this.getParent();

      while (var1 != null && !(var1 instanceof FunctionNode)) {
         var1 = var1.getParent();
      }

      return (FunctionNode)var1;
   }

   public Scope getEnclosingScope() {
      AstNode var1 = this.getParent();

      while (var1 != null && !(var1 instanceof Scope)) {
         var1 = var1.getParent();
      }

      return (Scope)var1;
   }

   public int compareTo(AstNode var1) {
      if (this.equals(var1)) {
         return 0;
      } else {
         int var2 = this.getAbsolutePosition();
         int var3 = var1.getAbsolutePosition();
         if (var2 < var3) {
            return -1;
         } else if (var3 < var2) {
            return 1;
         } else {
            int var4 = this.getLength();
            int var5 = var1.getLength();
            if (var4 < var5) {
               return -1;
            } else {
               return var5 < var4 ? 1 : this.hashCode() - var1.hashCode();
            }
         }
      }
   }

   public int depth() {
      return this.parent == null ? 0 : 1 + this.parent.depth();
   }

   @Override
   public int getLineno() {
      if (this.lineno != -1) {
         return this.lineno;
      } else {
         return this.parent != null ? this.parent.getLineno() : -1;
      }
   }

   public String debugPrint() {
      AstNode.DebugPrintVisitor var1 = new AstNode.DebugPrintVisitor(new StringBuilder(1000));
      this.visit(var1);
      return var1.toString();
   }

   public AstNode getInlineComment() {
      return this.inlineComment;
   }

   public void setInlineComment(AstNode var1) {
      this.inlineComment = var1;
   }

   static {
      operatorNames.put(52, "in");
      operatorNames.put(32, "typeof");
      operatorNames.put(53, "instanceof");
      operatorNames.put(31, "delete");
      operatorNames.put(92, ",");
      operatorNames.put(107, ":");
      operatorNames.put(108, "||");
      operatorNames.put(109, "&&");
      operatorNames.put(110, "++");
      operatorNames.put(111, "--");
      operatorNames.put(9, "|");
      operatorNames.put(10, "^");
      operatorNames.put(11, "&");
      operatorNames.put(12, "==");
      operatorNames.put(13, "!=");
      operatorNames.put(14, "<");
      operatorNames.put(16, ">");
      operatorNames.put(15, "<=");
      operatorNames.put(17, ">=");
      operatorNames.put(18, "<<");
      operatorNames.put(19, ">>");
      operatorNames.put(20, ">>>");
      operatorNames.put(21, "+");
      operatorNames.put(22, "-");
      operatorNames.put(23, "*");
      operatorNames.put(24, "/");
      operatorNames.put(25, "%");
      operatorNames.put(75, "**");
      operatorNames.put(26, "!");
      operatorNames.put(27, "~");
      operatorNames.put(28, "+");
      operatorNames.put(29, "-");
      operatorNames.put(46, "===");
      operatorNames.put(47, "!==");
      operatorNames.put(93, "=");
      operatorNames.put(94, "|=");
      operatorNames.put(96, "&=");
      operatorNames.put(97, "<<=");
      operatorNames.put(98, ">>=");
      operatorNames.put(99, ">>>=");
      operatorNames.put(100, "+=");
      operatorNames.put(101, "-=");
      operatorNames.put(102, "*=");
      operatorNames.put(103, "/=");
      operatorNames.put(104, "%=");
      operatorNames.put(95, "^=");
      operatorNames.put(105, "**=");
      operatorNames.put(130, "void");
      StringBuilder var0 = new StringBuilder();
      INDENTATIONS[0] = var0.toString();

      for (int var1 = 1; var1 <= 42; var1++) {
         var0.append("  ");
         INDENTATIONS[var1] = var0.toString();
      }
   }

   protected static class DebugPrintVisitor implements NodeVisitor {
      private StringBuilder buffer;
      private static final int DEBUG_INDENT = 2;

      public DebugPrintVisitor(StringBuilder var1) {
         this.buffer = var1;
      }

      @Override
      public String toString() {
         return this.buffer.toString();
      }

      private static String makeIndent(int var0) {
         StringBuilder var1 = new StringBuilder(2 * var0);

         for (int var2 = 0; var2 < 2 * var0; var2++) {
            var1.append(" ");
         }

         return var1.toString();
      }

      @Override
      public boolean visit(AstNode var1) {
         int var2 = var1.getType();
         String var3 = Token.typeToName(var2);
         this.buffer.append(var1.getAbsolutePosition()).append("\t");
         this.buffer.append(makeIndent(var1.depth()));
         this.buffer.append(var3).append(" ");
         this.buffer.append(var1.getPosition()).append(" ");
         this.buffer.append(var1.getLength());
         if (var2 == 39) {
            this.buffer.append(" ").append(((Name)var1).getIdentifier());
         } else if (var2 == 41) {
            this.buffer.append(" ").append(((StringLiteral)var1).getValue(true));
         }

         this.buffer.append("\n");
         return true;
      }
   }

   public static class PositionComparator implements Serializable, Comparator<AstNode> {
      private static final long serialVersionUID = 1L;

      public int compare(AstNode var1, AstNode var2) {
         return var1.position - var2.position;
      }
   }
}
