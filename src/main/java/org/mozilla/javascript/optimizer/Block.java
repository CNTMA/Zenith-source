package org.mozilla.javascript.optimizer;

import java.util.BitSet;
import java.util.HashMap;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.ast.Jump;

class Block {
   private Block[] itsSuccessors;
   private Block[] itsPredecessors;
   private int itsStartNodeIndex;
   private int itsEndNodeIndex;
   private int itsBlockID;
   private BitSet itsLiveOnEntrySet;
   private BitSet itsLiveOnExitSet;
   private BitSet itsUseBeforeDefSet;
   private BitSet itsNotDefSet;
   static final boolean DEBUG = false;
   private static int debug_blockCount;

   Block(int var1, int var2) {
      this.itsStartNodeIndex = var1;
      this.itsEndNodeIndex = var2;
   }

   static void runFlowAnalyzes(OptFunctionNode var0, Node[] var1) {
      int var2 = var0.fnode.getParamCount();
      int var3 = var0.fnode.getParamAndVarCount();
      int[] var4 = new int[var3];

      for (int var5 = 0; var5 != var2; var5++) {
         var4[var5] = 3;
      }

      for (int var7 = var2; var7 != var3; var7++) {
         var4[var7] = 0;
      }

      Block[] var8 = buildBlocks(var1);
      reachingDefDataFlow(var0, var1, var8, var4);
      typeFlow(var0, var1, var8, var4);

      for (int var6 = var2; var6 != var3; var6++) {
         if (var4[var6] == 1) {
            var0.setIsNumberVar(var6);
         }
      }
   }

   private static Block[] buildBlocks(Node[] var0) {
      HashMap var1 = new HashMap();
      ObjArray var2 = new ObjArray();
      int var3 = 0;

      for (int var4 = 0; var4 < var0.length; var4++) {
         switch (var0[var4].getType()) {
            case 5:
            case 6:
            case 7:
               Block.FatBlock var13 = newFatBlock(var3, var4);
               if (var0[var3].getType() == 135) {
                  var1.put(var0[var3], var13);
               }

               var2.add(var13);
               var3 = var4 + 1;
               break;
            case 135:
               if (var4 != var3) {
                  Block.FatBlock var5 = newFatBlock(var3, var4 - 1);
                  if (var0[var3].getType() == 135) {
                     var1.put(var0[var3], var5);
                  }

                  var2.add(var5);
                  var3 = var4;
               }
         }
      }

      if (var3 != var0.length) {
         Block.FatBlock var10 = newFatBlock(var3, var0.length - 1);
         if (var0[var3].getType() == 135) {
            var1.put(var0[var3], var10);
         }

         var2.add(var10);
      }

      for (int var11 = 0; var11 < var2.size(); var11++) {
         Block.FatBlock var14 = (Block.FatBlock)var2.get(var11);
         Node var6 = var0[var14.realBlock.itsEndNodeIndex];
         int var7 = var6.getType();
         if (var7 != 5 && var11 < var2.size() - 1) {
            Block.FatBlock var8 = (Block.FatBlock)var2.get(var11 + 1);
            var14.addSuccessor(var8);
            var8.addPredecessor(var14);
         }

         if (var7 == 7 || var7 == 6 || var7 == 5) {
            Node var18 = ((Jump)var6).target;
            Block.FatBlock var9 = (Block.FatBlock)var1.get(var18);
            var18.putProp(6, var9.realBlock);
            var14.addSuccessor(var9);
            var9.addPredecessor(var14);
         }
      }

      Block[] var12 = new Block[var2.size()];

      for (int var15 = 0; var15 < var2.size(); var15++) {
         Block.FatBlock var16 = (Block.FatBlock)var2.get(var15);
         Block var17 = var16.realBlock;
         var17.itsSuccessors = var16.getSuccessors();
         var17.itsPredecessors = var16.getPredecessors();
         var17.itsBlockID = var15;
         var12[var15] = var17;
      }

      return var12;
   }

   private static Block.FatBlock newFatBlock(int var0, int var1) {
      Block.FatBlock var2 = new Block.FatBlock();
      var2.realBlock = new Block(var0, var1);
      return var2;
   }

   private static String toString(Block[] var0, Node[] var1) {
      return null;
   }

   private static void reachingDefDataFlow(OptFunctionNode var0, Node[] var1, Block[] var2, int[] var3) {
      for (Block var7 : var2) {
         var7.initLiveOnEntrySets(var0, var1);
      }

      boolean[] var14 = new boolean[var2.length];
      boolean[] var15 = new boolean[var2.length];
      int var16 = var2.length - 1;
      boolean var17 = false;
      var14[var16] = true;

      while (true) {
         if (var14[var16] || !var15[var16]) {
            var15[var16] = true;
            var14[var16] = false;
            if (var2[var16].doReachedUseDataFlow()) {
               Block[] var8 = var2[var16].itsPredecessors;
               if (var8 != null) {
                  for (Block var12 : var8) {
                     int var13 = var12.itsBlockID;
                     var14[var13] = true;
                     var17 |= var13 > var16;
                  }
               }
            }
         }

         if (var16 == 0) {
            if (!var17) {
               var2[0].markAnyTypeVariables(var3);
               return;
            }

            var16 = var2.length - 1;
            var17 = false;
         } else {
            var16--;
         }
      }
   }

   private static void typeFlow(OptFunctionNode var0, Node[] var1, Block[] var2, int[] var3) {
      boolean[] var4 = new boolean[var2.length];
      boolean[] var5 = new boolean[var2.length];
      int var6 = 0;
      boolean var7 = false;
      var4[var6] = true;

      while (true) {
         if (var4[var6] || !var5[var6]) {
            var5[var6] = true;
            var4[var6] = false;
            if (var2[var6].doTypeFlow(var0, var1, var3)) {
               Block[] var8 = var2[var6].itsSuccessors;
               if (var8 != null) {
                  for (Block var12 : var8) {
                     int var13 = var12.itsBlockID;
                     var4[var13] = true;
                     var7 |= var13 < var6;
                  }
               }
            }
         }

         if (var6 == var2.length - 1) {
            if (!var7) {
               return;
            }

            var6 = 0;
            var7 = false;
         } else {
            var6++;
         }
      }
   }

   private static boolean assignType(int[] var0, int var1, int var2) {
      int var3 = var0[var1];
      return var3 != (var0[var1] |= var2);
   }

   private void markAnyTypeVariables(int[] var1) {
      for (int var2 = 0; var2 != var1.length; var2++) {
         if (this.itsLiveOnEntrySet.get(var2)) {
            assignType(var1, var2, 3);
         }
      }
   }

   private void lookForVariableAccess(OptFunctionNode var1, Node var2) {
      switch (var2.getType()) {
         case 55:
            int var8 = var1.getVarIndex(var2);
            if (!this.itsNotDefSet.get(var8)) {
               this.itsUseBeforeDefSet.set(var8);
            }
            break;
         case 56:
         case 160:
            Node var7 = var2.getFirstChild();
            Node var9 = var7.getNext();
            this.lookForVariableAccess(var1, var9);
            this.itsNotDefSet.set(var1.getVarIndex(var2));
            break;
         case 110:
         case 111:
            Node var6 = var2.getFirstChild();
            if (var6.getType() == 55) {
               int var4 = var1.getVarIndex(var6);
               if (!this.itsNotDefSet.get(var4)) {
                  this.itsUseBeforeDefSet.set(var4);
               }

               this.itsNotDefSet.set(var4);
            } else {
               this.lookForVariableAccess(var1, var6);
            }
            break;
         case 141:
            int var5 = var1.fnode.getIndexForNameNode(var2);
            if (var5 > -1 && !this.itsNotDefSet.get(var5)) {
               this.itsUseBeforeDefSet.set(var5);
            }
            break;
         default:
            for (Node var3 = var2.getFirstChild(); var3 != null; var3 = var3.getNext()) {
               this.lookForVariableAccess(var1, var3);
            }
      }
   }

   private void initLiveOnEntrySets(OptFunctionNode var1, Node[] var2) {
      int var3 = var1.getVarCount();
      this.itsUseBeforeDefSet = new BitSet(var3);
      this.itsNotDefSet = new BitSet(var3);
      this.itsLiveOnEntrySet = new BitSet(var3);
      this.itsLiveOnExitSet = new BitSet(var3);

      for (int var4 = this.itsStartNodeIndex; var4 <= this.itsEndNodeIndex; var4++) {
         Node var5 = var2[var4];
         this.lookForVariableAccess(var1, var5);
      }

      this.itsNotDefSet.flip(0, var3);
   }

   private boolean doReachedUseDataFlow() {
      this.itsLiveOnExitSet.clear();
      if (this.itsSuccessors != null) {
         for (Block var4 : this.itsSuccessors) {
            this.itsLiveOnExitSet.or(var4.itsLiveOnEntrySet);
         }
      }

      return updateEntrySet(this.itsLiveOnEntrySet, this.itsLiveOnExitSet, this.itsUseBeforeDefSet, this.itsNotDefSet);
   }

   private static boolean updateEntrySet(BitSet var0, BitSet var1, BitSet var2, BitSet var3) {
      int var4 = var0.cardinality();
      var0.or(var1);
      var0.and(var3);
      var0.or(var2);
      return var0.cardinality() != var4;
   }

   private static int findExpressionType(OptFunctionNode var0, Node var1, int[] var2) {
      switch (var1.getType()) {
         case 8:
         case 35:
         case 37:
         case 56:
         case 92:
         case 160:
            return findExpressionType(var0, var1.getLastChild(), var2);
         case 9:
         case 10:
         case 11:
         case 18:
         case 19:
         case 20:
         case 22:
         case 23:
         case 24:
         case 25:
         case 27:
         case 28:
         case 29:
         case 75:
         case 110:
         case 111:
            return 1;
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 26:
         case 31:
         case 44:
         case 45:
         case 46:
         case 47:
         case 52:
         case 53:
         case 70:
            return 3;
         case 21:
            Node var8 = var1.getFirstChild();
            int var10 = findExpressionType(var0, var8, var2);
            int var12 = findExpressionType(var0, var8.getNext(), var2);
            return var10 | var12;
         case 30:
         case 38:
         case 71:
            return 3;
         case 32:
         case 41:
         case 141:
            return 3;
         case 33:
         case 36:
         case 39:
         case 43:
            return 3;
         case 34:
         case 49:
         case 50:
         case 51:
         case 54:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 68:
         case 69:
         case 72:
         case 73:
         case 74:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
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
         case 105:
         case 107:
         case 112:
         case 113:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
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
         case 157:
         case 158:
         case 159:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 167:
         case 168:
         case 169:
         default:
            return 3;
         case 40:
            return 1;
         case 42:
         case 48:
         case 66:
         case 67:
         case 83:
         case 161:
         case 170:
            return 3;
         case 55:
            return var2[var0.getVarIndex(var1)];
         case 106:
            Node var7 = var1.getFirstChild().getNext();
            Node var9 = var7.getNext();
            int var11 = findExpressionType(var0, var7, var2);
            int var6 = findExpressionType(var0, var9, var2);
            return var11 | var6;
         case 108:
         case 109:
            Node var3 = var1.getFirstChild();
            int var4 = findExpressionType(var0, var3, var2);
            int var5 = findExpressionType(var0, var3.getNext(), var2);
            return var4 | var5;
         case 130:
            return 3;
      }
   }

   private static boolean findDefPoints(OptFunctionNode var0, Node var1, int[] var2) {
      boolean var3 = false;
      Node var4 = var1.getFirstChild();

      for (Node var5 = var4; var5 != null; var5 = var5.getNext()) {
         var3 |= findDefPoints(var0, var5, var2);
      }

      switch (var1.getType()) {
         case 56:
         case 160:
            Node var9 = var4.getNext();
            int var6 = findExpressionType(var0, var9, var2);
            int var7 = var0.getVarIndex(var1);
            if (var1.getType() != 56 || !var0.fnode.getParamAndVarConst()[var7]) {
               var3 |= assignType(var2, var7, var6);
            }
            break;
         case 110:
         case 111:
            if (var4.getType() == 55) {
               int var8 = var0.getVarIndex(var4);
               if (!var0.fnode.getParamAndVarConst()[var8]) {
                  var3 |= assignType(var2, var8, 1);
               }
            }
      }

      return var3;
   }

   private boolean doTypeFlow(OptFunctionNode var1, Node[] var2, int[] var3) {
      boolean var4 = false;

      for (int var5 = this.itsStartNodeIndex; var5 <= this.itsEndNodeIndex; var5++) {
         Node var6 = var2[var5];
         if (var6 != null) {
            var4 |= findDefPoints(var1, var6, var3);
         }
      }

      return var4;
   }

   private void printLiveOnEntrySet(OptFunctionNode var1) {
   }

   private static class FatBlock {
      private ObjToIntMap successors = new ObjToIntMap();
      private ObjToIntMap predecessors = new ObjToIntMap();
      Block realBlock;

      private FatBlock() {
      }

      private static Block[] reduceToArray(ObjToIntMap var0) {
         Block[] var1 = null;
         if (!var0.isEmpty()) {
            var1 = new Block[var0.size()];
            int var2 = 0;
            ObjToIntMap.Iterator var3 = var0.newIterator();
            var3.start();

            while (!var3.done()) {
               Block.FatBlock var4 = (Block.FatBlock)var3.getKey();
               var1[var2++] = var4.realBlock;
               var3.next();
            }
         }

         return var1;
      }

      void addSuccessor(Block.FatBlock var1) {
         this.successors.put(var1, 0);
      }

      void addPredecessor(Block.FatBlock var1) {
         this.predecessors.put(var1, 0);
      }

      Block[] getSuccessors() {
         return reduceToArray(this.successors);
      }

      Block[] getPredecessors() {
         return reduceToArray(this.predecessors);
      }
   }
}
