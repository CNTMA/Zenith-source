package org.mozilla.javascript.tools.debugger;

import java.util.Arrays;
import java.util.Comparator;
import javax.swing.event.TreeModelListener;
import javax.swing.tree.TreePath;
import org.mozilla.javascript.tools.debugger.treetable.TreeTableModel;

class VariableModel implements TreeTableModel {
   private static final String[] cNames = new String[]{" Name", " Value"};
   private static final Class<?>[] cTypes = new Class[]{TreeTableModel.class, String.class};
   private static final VariableModel.VariableNode[] CHILDLESS = new VariableModel.VariableNode[0];
   private Dim debugger;
   private VariableModel.VariableNode root;

   public VariableModel() {
   }

   public VariableModel(Dim var1, Object var2) {
      this.debugger = var1;
      this.root = new VariableModel.VariableNode(var2, "this");
   }

   @Override
   public Object getRoot() {
      return this.debugger == null ? null : this.root;
   }

   @Override
   public int getChildCount(Object var1) {
      if (this.debugger == null) {
         return 0;
      }

      VariableModel.VariableNode var2 = (VariableModel.VariableNode)var1;
      return this.children(var2).length;
   }

   @Override
   public Object getChild(Object var1, int var2) {
      if (this.debugger == null) {
         return null;
      }

      VariableModel.VariableNode var3 = (VariableModel.VariableNode)var1;
      return this.children(var3)[var2];
   }

   @Override
   public boolean isLeaf(Object var1) {
      if (this.debugger == null) {
         return true;
      }

      VariableModel.VariableNode var2 = (VariableModel.VariableNode)var1;
      return this.children(var2).length == 0;
   }

   @Override
   public int getIndexOfChild(Object var1, Object var2) {
      if (this.debugger == null) {
         return -1;
      }

      VariableModel.VariableNode var3 = (VariableModel.VariableNode)var1;
      VariableModel.VariableNode var4 = (VariableModel.VariableNode)var2;
      VariableModel.VariableNode[] var5 = this.children(var3);

      for (int var6 = 0; var6 != var5.length; var6++) {
         if (var5[var6] == var4) {
            return var6;
         }
      }

      return -1;
   }

   @Override
   public boolean isCellEditable(Object var1, int var2) {
      return var2 == 0;
   }

   @Override
   public void setValueAt(Object var1, Object var2, int var3) {
   }

   @Override
   public void addTreeModelListener(TreeModelListener var1) {
   }

   @Override
   public void removeTreeModelListener(TreeModelListener var1) {
   }

   @Override
   public void valueForPathChanged(TreePath var1, Object var2) {
   }

   @Override
   public int getColumnCount() {
      return cNames.length;
   }

   @Override
   public String getColumnName(int var1) {
      return cNames[var1];
   }

   @Override
   public Class<?> getColumnClass(int var1) {
      return cTypes[var1];
   }

   @Override
   public Object getValueAt(Object var1, int var2) {
      if (this.debugger == null) {
         return null;
      }

      VariableModel.VariableNode var3 = (VariableModel.VariableNode)var1;
      switch (var2) {
         case 0:
            return var3.toString();
         case 1:
            String var4;
            try {
               var4 = this.debugger.objectToString(this.getValue(var3));
            } catch (RuntimeException var9) {
               var4 = var9.getMessage();
               if (var4 == null) {
                  var4 = var9.toString();
               }
            }

            StringBuilder var5 = new StringBuilder();
            int var6 = var4.length();

            for (int var7 = 0; var7 < var6; var7++) {
               char var8 = var4.charAt(var7);
               if (Character.isISOControl(var8)) {
                  var8 = ' ';
               }

               var5.append(var8);
            }

            return var5.toString();
         default:
            return null;
      }
   }

   private VariableModel.VariableNode[] children(VariableModel.VariableNode var1) {
      if (var1.children != null) {
         return var1.children;
      }

      Object var3 = this.getValue(var1);
      Object[] var4 = this.debugger.getObjectIds(var3);
      VariableModel.VariableNode[] var2;
      if (var4 != null && var4.length != 0) {
         Arrays.sort(var4, new Comparator<Object>() {
            @Override
            public int compare(Object var1, Object var2x) {
               if (var1 instanceof String) {
                  return var2x instanceof Integer ? -1 : ((String)var1).compareToIgnoreCase((String)var2x);
               }

               if (var2x instanceof String) {
                  return 1;
               }

               int var3x = (Integer)var1;
               int var4x = (Integer)var2x;
               return var3x - var4x;
            }
         });
         var2 = new VariableModel.VariableNode[var4.length];

         for (int var5 = 0; var5 != var4.length; var5++) {
            var2[var5] = new VariableModel.VariableNode(var3, var4[var5]);
         }
      } else {
         var2 = CHILDLESS;
      }

      var1.children = var2;
      return var2;
   }

   public Object getValue(VariableModel.VariableNode var1) {
      try {
         return this.debugger.getObjectProperty(var1.object, var1.id);
      } catch (Exception var3) {
         return "undefined";
      }
   }

   private static class VariableNode {
      private Object object;
      private Object id;
      private VariableModel.VariableNode[] children;

      public VariableNode(Object var1, Object var2) {
         this.object = var1;
         this.id = var2;
      }

      @Override
      public String toString() {
         return this.id instanceof String ? (String)this.id : "[" + (Integer)this.id + "]";
      }
   }
}
