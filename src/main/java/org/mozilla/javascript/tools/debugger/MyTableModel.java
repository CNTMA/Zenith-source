package org.mozilla.javascript.tools.debugger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.table.AbstractTableModel;

class MyTableModel extends AbstractTableModel {
   private static final long serialVersionUID = 2971618907207577000L;
   private SwingGui debugGui;
   private List<String> expressions;
   private List<String> values;

   public MyTableModel(SwingGui var1) {
      this.debugGui = var1;
      this.expressions = Collections.synchronizedList(new ArrayList<>());
      this.values = Collections.synchronizedList(new ArrayList<>());
      this.expressions.add("");
      this.values.add("");
   }

   @Override
   public int getColumnCount() {
      return 2;
   }

   @Override
   public int getRowCount() {
      return this.expressions.size();
   }

   @Override
   public String getColumnName(int var1) {
      switch (var1) {
         case 0:
            return "Expression";
         case 1:
            return "Value";
         default:
            return null;
      }
   }

   @Override
   public boolean isCellEditable(int var1, int var2) {
      return true;
   }

   @Override
   public Object getValueAt(int var1, int var2) {
      switch (var2) {
         case 0:
            return this.expressions.get(var1);
         case 1:
            return this.values.get(var1);
         default:
            return "";
      }
   }

   @Override
   public void setValueAt(Object var1, int var2, int var3) {
      switch (var3) {
         case 0:
            String var4 = var1.toString();
            this.expressions.set(var2, var4);
            String var5 = "";
            if (var4.length() > 0) {
               var5 = this.debugGui.dim.eval(var4);
               if (var5 == null) {
                  var5 = "";
               }
            }

            this.values.set(var2, var5);
            this.updateModel();
            if (var2 + 1 == this.expressions.size()) {
               this.expressions.add("");
               this.values.add("");
               this.fireTableRowsInserted(var2 + 1, var2 + 1);
            }
            break;
         case 1:
            this.fireTableDataChanged();
      }
   }

   void updateModel() {
      for (int var1 = 0; var1 < this.expressions.size(); var1++) {
         String var2 = this.expressions.get(var1);
         String var3 = "";
         if (var2.length() > 0) {
            var3 = this.debugGui.dim.eval(var2);
            if (var3 == null) {
               var3 = "";
            }
         } else {
            var3 = "";
         }

         var3 = var3.replace('\n', ' ');
         this.values.set(var1, var3);
      }

      this.fireTableDataChanged();
   }
}
