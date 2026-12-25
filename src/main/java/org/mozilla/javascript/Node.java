package org.mozilla.javascript;

import java.math.BigInteger;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.mozilla.javascript.ast.Comment;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.NumberLiteral;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;

public class Node implements Iterable<Node> {
   public static final int FUNCTION_PROP = 1;
   public static final int LOCAL_PROP = 2;
   public static final int LOCAL_BLOCK_PROP = 3;
   public static final int REGEXP_PROP = 4;
   public static final int CASEARRAY_PROP = 5;
   public static final int TARGETBLOCK_PROP = 6;
   public static final int VARIABLE_PROP = 7;
   public static final int ISNUMBER_PROP = 8;
   public static final int DIRECTCALL_PROP = 9;
   public static final int SPECIALCALL_PROP = 10;
   public static final int SKIP_INDEXES_PROP = 11;
   public static final int OBJECT_IDS_PROP = 12;
   public static final int INCRDECR_PROP = 13;
   public static final int CATCH_SCOPE_PROP = 14;
   public static final int LABEL_ID_PROP = 15;
   public static final int MEMBER_TYPE_PROP = 16;
   public static final int NAME_PROP = 17;
   public static final int CONTROL_BLOCK_PROP = 18;
   public static final int PARENTHESIZED_PROP = 19;
   public static final int GENERATOR_END_PROP = 20;
   public static final int DESTRUCTURING_ARRAY_LENGTH = 21;
   public static final int DESTRUCTURING_NAMES = 22;
   public static final int DESTRUCTURING_PARAMS = 23;
   public static final int JSDOC_PROP = 24;
   public static final int EXPRESSION_CLOSURE_PROP = 25;
   public static final int SHORTHAND_PROPERTY_NAME = 26;
   public static final int ARROW_FUNCTION_PROP = 27;
   public static final int TEMPLATE_LITERAL_PROP = 28;
   public static final int TRAILING_COMMA = 29;
   public static final int LAST_PROP = 29;
   public static final int BOTH = 0;
   public static final int LEFT = 1;
   public static final int RIGHT = 2;
   public static final int NON_SPECIALCALL = 0;
   public static final int SPECIALCALL_EVAL = 1;
   public static final int SPECIALCALL_WITH = 2;
   public static final int DECR_FLAG = 1;
   public static final int POST_FLAG = 2;
   public static final int PROPERTY_FLAG = 1;
   public static final int ATTRIBUTE_FLAG = 2;
   public static final int DESCENDANTS_FLAG = 4;
   private static final Node NOT_SET = new Node(-1);
   public static final int END_UNREACHED = 0;
   public static final int END_DROPS_OFF = 1;
   public static final int END_RETURNS = 2;
   public static final int END_RETURNS_VALUE = 4;
   public static final int END_YIELDS = 8;
   protected int type = -1;
   protected Node next;
   protected Node first;
   protected Node last;
   protected int lineno = -1;
   protected Node.PropListItem propListHead;

   public Node(int var1) {
      this.type = var1;
   }

   public Node(int var1, Node var2) {
      this.type = var1;
      this.first = this.last = var2;
      var2.next = null;
   }

   public Node(int var1, Node var2, Node var3) {
      this.type = var1;
      this.first = var2;
      this.last = var3;
      var2.next = var3;
      var3.next = null;
   }

   public Node(int var1, Node var2, Node var3, Node var4) {
      this.type = var1;
      this.first = var2;
      this.last = var4;
      var2.next = var3;
      var3.next = var4;
      var4.next = null;
   }

   public Node(int var1, int var2) {
      this.type = var1;
      this.lineno = var2;
   }

   public Node(int var1, Node var2, int var3) {
      this(var1, var2);
      this.lineno = var3;
   }

   public Node(int var1, Node var2, Node var3, int var4) {
      this(var1, var2, var3);
      this.lineno = var4;
   }

   public Node(int var1, Node var2, Node var3, Node var4, int var5) {
      this(var1, var2, var3, var4);
      this.lineno = var5;
   }

   public static Node newNumber(double var0) {
      NumberLiteral var2 = new NumberLiteral();
      var2.setNumber(var0);
      return var2;
   }

   public static Node newString(String var0) {
      return newString(41, var0);
   }

   public static Node newString(int var0, String var1) {
      Name var2 = new Name();
      var2.setIdentifier(var1);
      var2.setType(var0);
      return var2;
   }

   public int getType() {
      return this.type;
   }

   public Node setType(int var1) {
      this.type = var1;
      return this;
   }

   public String getJsDoc() {
      Comment var1 = this.getJsDocNode();
      return var1 != null ? var1.getValue() : null;
   }

   public Comment getJsDocNode() {
      return (Comment)this.getProp(24);
   }

   public void setJsDocNode(Comment var1) {
      this.putProp(24, var1);
   }

   public boolean hasChildren() {
      return this.first != null;
   }

   public Node getFirstChild() {
      return this.first;
   }

   public Node getLastChild() {
      return this.last;
   }

   public Node getNext() {
      return this.next;
   }

   public Node getChildBefore(Node var1) {
      if (var1 == this.first) {
         return null;
      }

      Node var2 = this.first;

      while (var2.next != var1) {
         var2 = var2.next;
         if (var2 == null) {
            throw new RuntimeException("node is not a child");
         }
      }

      return var2;
   }

   public Node getLastSibling() {
      Node var1 = this;

      while (var1.next != null) {
         var1 = var1.next;
      }

      return var1;
   }

   public void addChildToFront(Node var1) {
      var1.next = this.first;
      this.first = var1;
      if (this.last == null) {
         this.last = var1;
      }
   }

   public void addChildToBack(Node var1) {
      var1.next = null;
      if (this.last == null) {
         this.first = this.last = var1;
      } else {
         this.last.next = var1;
         this.last = var1;
      }
   }

   public void addChildrenToFront(Node var1) {
      Node var2 = var1.getLastSibling();
      var2.next = this.first;
      this.first = var1;
      if (this.last == null) {
         this.last = var2;
      }
   }

   public void addChildrenToBack(Node var1) {
      if (this.last != null) {
         this.last.next = var1;
      }

      this.last = var1.getLastSibling();
      if (this.first == null) {
         this.first = var1;
      }
   }

   public void addChildBefore(Node var1, Node var2) {
      if (var1.next != null) {
         throw new RuntimeException("newChild had siblings in addChildBefore");
      }

      if (this.first == var2) {
         var1.next = this.first;
         this.first = var1;
      } else {
         Node var3 = this.getChildBefore(var2);
         this.addChildAfter(var1, var3);
      }
   }

   public void addChildAfter(Node var1, Node var2) {
      if (var1.next != null) {
         throw new RuntimeException("newChild had siblings in addChildAfter");
      }

      var1.next = var2.next;
      var2.next = var1;
      if (this.last == var2) {
         this.last = var1;
      }
   }

   public void removeChild(Node var1) {
      Node var2 = this.getChildBefore(var1);
      if (var2 == null) {
         this.first = this.first.next;
      } else {
         var2.next = var1.next;
      }

      if (var1 == this.last) {
         this.last = var2;
      }

      var1.next = null;
   }

   public void replaceChild(Node var1, Node var2) {
      var2.next = var1.next;
      if (var1 == this.first) {
         this.first = var2;
      } else {
         Node var3 = this.getChildBefore(var1);
         var3.next = var2;
      }

      if (var1 == this.last) {
         this.last = var2;
      }

      var1.next = null;
   }

   public void replaceChildAfter(Node var1, Node var2) {
      Node var3 = var1.next;
      var2.next = var3.next;
      var1.next = var2;
      if (var3 == this.last) {
         this.last = var2;
      }

      var3.next = null;
   }

   public void removeChildren() {
      this.first = this.last = null;
   }

   @Override
   public Iterator<Node> iterator() {
      return new Node.NodeIterator();
   }

   private static final String propToString(int var0) {
      return null;
   }

   private Node.PropListItem lookupProperty(int var1) {
      Node.PropListItem var2 = this.propListHead;

      while (var2 != null && var1 != var2.type) {
         var2 = var2.next;
      }

      return var2;
   }

   private Node.PropListItem ensureProperty(int var1) {
      Node.PropListItem var2 = this.lookupProperty(var1);
      if (var2 == null) {
         var2 = new Node.PropListItem();
         var2.type = var1;
         var2.next = this.propListHead;
         this.propListHead = var2;
      }

      return var2;
   }

   public void removeProp(int var1) {
      Node.PropListItem var2 = this.propListHead;
      if (var2 != null) {
         Node.PropListItem var3 = null;

         while (var2.type != var1) {
            var3 = var2;
            var2 = var2.next;
            if (var2 == null) {
               return;
            }
         }

         if (var3 == null) {
            this.propListHead = var2.next;
         } else {
            var3.next = var2.next;
         }
      }
   }

   public Object getProp(int var1) {
      Node.PropListItem var2 = this.lookupProperty(var1);
      return var2 == null ? null : var2.objectValue;
   }

   public int getIntProp(int var1, int var2) {
      Node.PropListItem var3 = this.lookupProperty(var1);
      return var3 == null ? var2 : var3.intValue;
   }

   public int getExistingIntProp(int var1) {
      Node.PropListItem var2 = this.lookupProperty(var1);
      if (var2 == null) {
         Kit.codeBug();
      }

      return var2.intValue;
   }

   public void putProp(int var1, Object var2) {
      if (var2 == null) {
         this.removeProp(var1);
      } else {
         Node.PropListItem var3 = this.ensureProperty(var1);
         var3.objectValue = var2;
      }
   }

   public void putIntProp(int var1, int var2) {
      Node.PropListItem var3 = this.ensureProperty(var1);
      var3.intValue = var2;
   }

   public int getLineno() {
      return this.lineno;
   }

   public void setLineno(int var1) {
      this.lineno = var1;
   }

   public final double getDouble() {
      return ((NumberLiteral)this).getNumber();
   }

   public final void setDouble(double var1) {
      ((NumberLiteral)this).setNumber(var1);
   }

   public BigInteger getBigInt() {
      throw new UnsupportedOperationException("Can only be called when Token.BIGINT");
   }

   public void setBigInt(BigInteger var1) {
      throw new UnsupportedOperationException("Can only be called when Token.BIGINT");
   }

   public final String getString() {
      return ((Name)this).getIdentifier();
   }

   public final void setString(String var1) {
      if (var1 == null) {
         Kit.codeBug();
      }

      ((Name)this).setIdentifier(var1);
   }

   public Scope getScope() {
      return ((Name)this).getScope();
   }

   public void setScope(Scope var1) {
      if (var1 == null) {
         Kit.codeBug();
      }

      if (!(this instanceof Name)) {
         throw Kit.codeBug();
      }

      ((Name)this).setScope(var1);
   }

   public static Node newTarget() {
      return new Node(135);
   }

   public final int labelId() {
      if (this.type != 135 && this.type != 73 && this.type != 169) {
         Kit.codeBug();
      }

      return this.getIntProp(15, -1);
   }

   public void labelId(int var1) {
      if (this.type != 135 && this.type != 73 && this.type != 169) {
         Kit.codeBug();
      }

      this.putIntProp(15, var1);
   }

   public boolean hasConsistentReturnUsage() {
      int var1 = this.endCheck();
      return (var1 & 4) == 0 || (var1 & 11) == 0;
   }

   private int endCheckIf() {
      int var3 = 0;
      Node var1 = this.next;
      Node var2 = ((Jump)this).target;
      var3 = var1.endCheck();
      if (var2 != null) {
         var3 |= var2.endCheck();
      } else {
         var3 |= 1;
      }

      return var3;
   }

   private int endCheckSwitch() {
      return 0;
   }

   private int endCheckTry() {
      return 0;
   }

   private int endCheckLoop() {
      int var2 = 0;
      Node var1 = this.first;

      while (var1.next != this.last) {
         var1 = var1.next;
      }

      if (var1.type != 6) {
         return 1;
      }

      var2 = ((Jump)var1).target.next.endCheck();
      if (var1.first.type == 45) {
         var2 &= -2;
      }

      return var2 | this.getIntProp(18, 0);
   }

   private int endCheckBlock() {
      int var2 = 1;

      for (Node var1 = this.first; (var2 & 1) != 0 && var1 != null; var1 = var1.next) {
         var2 &= -2;
         var2 |= var1.endCheck();
      }

      return var2;
   }

   private int endCheckLabel() {
      int var1 = 0;
      var1 = this.next.endCheck();
      return var1 | this.getIntProp(18, 0);
   }

   private int endCheckBreak() {
      Jump var1 = ((Jump)this).getJumpStatement();
      var1.putIntProp(18, 1);
      return 0;
   }

   private int endCheck() {
      switch (this.type) {
         case 4:
            if (this.first != null) {
               return 4;
            }

            return 2;
         case 50:
         case 125:
            return 0;
         case 73:
         case 169:
            return 8;
         case 124:
            return this.endCheckBreak();
         case 133:
         case 145:
            if (this.first == null) {
               return 1;
            } else {
               switch (this.first.type) {
                  case 7:
                     return this.first.endCheckIf();
                  case 84:
                     return this.first.endCheckTry();
                  case 118:
                     return this.first.endCheckSwitch();
                  case 134:
                     return this.first.endCheckLabel();
                  default:
                     return this.endCheckBlock();
               }
            }
         case 135:
            if (this.next != null) {
               return this.next.endCheck();
            }

            return 1;
         case 136:
            return this.endCheckLoop();
         case 137:
            if (this.first != null) {
               return this.first.endCheck();
            }

            return 1;
         default:
            return 1;
      }
   }

   public boolean hasSideEffects() {
      switch (this.type) {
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
         case 105:
         case 107:
         case 112:
         case 113:
         case 114:
         case 115:
         case 119:
         case 120:
         case 130:
         case 131:
         case 132:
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
         case 92:
         case 137:
            if (this.last != null) {
               return this.last.hasSideEffects();
            }

            return true;
         case 106:
            if (this.first == null || this.first.next == null || this.first.next.next == null) {
               Kit.codeBug();
            }

            return this.first.next.hasSideEffects() && this.first.next.next.hasSideEffects();
         case 108:
         case 109:
            if (this.first == null || this.last == null) {
               Kit.codeBug();
            }

            return this.first.hasSideEffects() || this.last.hasSideEffects();
      }
   }

   public void resetTargets() {
      if (this.type == 129) {
         this.resetTargets_r();
      } else {
         Kit.codeBug();
      }
   }

   private void resetTargets_r() {
      if (this.type == 135 || this.type == 73 || this.type == 169) {
         this.labelId(-1);
      }

      for (Node var1 = this.first; var1 != null; var1 = var1.next) {
         var1.resetTargets_r();
      }
   }

   @Override
   public String toString() {
      return String.valueOf(this.type);
   }

   private void toString(ObjToIntMap var1, StringBuilder var2) {
   }

   public String toStringTree(ScriptNode var1) {
      return null;
   }

   private static void toStringTreeHelper(ScriptNode var0, Node var1, ObjToIntMap var2, int var3, StringBuilder var4) {
   }

   private static void generatePrintIds(Node var0, ObjToIntMap var1) {
   }

   private static void appendPrintId(Node var0, ObjToIntMap var1, StringBuilder var2) {
   }

   public class NodeIterator implements Iterator<Node> {
      private Node cursor;
      private Node prev = Node.NOT_SET;
      private Node prev2;
      private boolean removed = false;

      public NodeIterator() {
         this.cursor = Node.this.first;
      }

      @Override
      public boolean hasNext() {
         return this.cursor != null;
      }

      public Node next() {
         if (this.cursor == null) {
            throw new NoSuchElementException();
         }

         this.removed = false;
         this.prev2 = this.prev;
         this.prev = this.cursor;
         this.cursor = this.cursor.next;
         return this.prev;
      }

      @Override
      public void remove() {
         if (this.prev == Node.NOT_SET) {
            throw new IllegalStateException("next() has not been called");
         }

         if (this.removed) {
            throw new IllegalStateException("remove() already called for current element");
         }

         if (this.prev == Node.this.first) {
            Node.this.first = this.prev.next;
         } else if (this.prev == Node.this.last) {
            this.prev2.next = null;
            Node.this.last = this.prev2;
         } else {
            this.prev2.next = this.cursor;
         }
      }
   }

   private static class PropListItem {
      Node.PropListItem next;
      int type;
      int intValue;
      Object objectValue;

      private PropListItem() {
      }
   }
}
