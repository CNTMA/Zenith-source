package org.mozilla.javascript.tools.debugger.treetable;

import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.event.TreeExpansionEvent;
import javax.swing.event.TreeExpansionListener;
import javax.swing.event.TreeModelEvent;
import javax.swing.event.TreeModelListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.tree.TreePath;

public class TreeTableModelAdapter extends AbstractTableModel {
   private static final long serialVersionUID = 48741114609209052L;
   JTree tree;
   TreeTableModel treeTableModel;

   public TreeTableModelAdapter(TreeTableModel var1, JTree var2) {
      this.tree = var2;
      this.treeTableModel = var1;
      var2.addTreeExpansionListener(new TreeExpansionListener() {
         @Override
         public void treeExpanded(TreeExpansionEvent var1) {
            TreeTableModelAdapter.this.fireTableDataChanged();
         }

         @Override
         public void treeCollapsed(TreeExpansionEvent var1) {
            TreeTableModelAdapter.this.fireTableDataChanged();
         }
      });
      var1.addTreeModelListener(new TreeModelListener() {
         @Override
         public void treeNodesChanged(TreeModelEvent var1) {
            TreeTableModelAdapter.this.delayedFireTableDataChanged();
         }

         @Override
         public void treeNodesInserted(TreeModelEvent var1) {
            TreeTableModelAdapter.this.delayedFireTableDataChanged();
         }

         @Override
         public void treeNodesRemoved(TreeModelEvent var1) {
            TreeTableModelAdapter.this.delayedFireTableDataChanged();
         }

         @Override
         public void treeStructureChanged(TreeModelEvent var1) {
            TreeTableModelAdapter.this.delayedFireTableDataChanged();
         }
      });
   }

   @Override
   public int getColumnCount() {
      return this.treeTableModel.getColumnCount();
   }

   @Override
   public String getColumnName(int var1) {
      return this.treeTableModel.getColumnName(var1);
   }

   @Override
   public Class<?> getColumnClass(int var1) {
      return this.treeTableModel.getColumnClass(var1);
   }

   @Override
   public int getRowCount() {
      return this.tree.getRowCount();
   }

   protected Object nodeForRow(int var1) {
      TreePath var2 = this.tree.getPathForRow(var1);
      return var2.getLastPathComponent();
   }

   @Override
   public Object getValueAt(int var1, int var2) {
      return this.treeTableModel.getValueAt(this.nodeForRow(var1), var2);
   }

   @Override
   public boolean isCellEditable(int var1, int var2) {
      return this.treeTableModel.isCellEditable(this.nodeForRow(var1), var2);
   }

   @Override
   public void setValueAt(Object var1, int var2, int var3) {
      this.treeTableModel.setValueAt(var1, this.nodeForRow(var2), var3);
   }

   protected void delayedFireTableDataChanged() {
      SwingUtilities.invokeLater(new Runnable() {
         @Override
         public void run() {
            TreeTableModelAdapter.this.fireTableDataChanged();
         }
      });
   }
}
