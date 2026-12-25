package org.mozilla.javascript.tools.debugger;

import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.util.EventObject;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;
import org.mozilla.javascript.tools.debugger.treetable.JTreeTable;
import org.mozilla.javascript.tools.debugger.treetable.TreeTableModel;
import org.mozilla.javascript.tools.debugger.treetable.TreeTableModelAdapter;

class MyTreeTable extends JTreeTable {
   private static final long serialVersionUID = 3457265548184453049L;

   public MyTreeTable(VariableModel var1) {
      super(var1);
   }

   public JTree resetTree(TreeTableModel var1) {
      this.tree = new JTreeTable.TreeTableCellRenderer(var1);
      super.setModel(new TreeTableModelAdapter(var1, this.tree));
      JTreeTable.ListToTreeSelectionModelWrapper var2 = new JTreeTable.ListToTreeSelectionModelWrapper();
      this.tree.setSelectionModel(var2);
      this.setSelectionModel(var2.getListSelectionModel());
      if (this.tree.getRowHeight() < 1) {
         this.setRowHeight(18);
      } else if (this.tree.getRowHeight() != this.getRowHeight()) {
         this.tree.setRowHeight(this.getRowHeight());
      }

      this.setDefaultRenderer(TreeTableModel.class, this.tree);
      this.setDefaultEditor(TreeTableModel.class, new JTreeTable.TreeTableCellEditor());
      this.setShowGrid(true);
      this.setIntercellSpacing(new Dimension(1, 1));
      this.tree.setRootVisible(false);
      this.tree.setShowsRootHandles(true);
      DefaultTreeCellRenderer var3 = (DefaultTreeCellRenderer)this.tree.getCellRenderer();
      var3.setOpenIcon(null);
      var3.setClosedIcon(null);
      var3.setLeafIcon(null);
      return this.tree;
   }

   public boolean isCellEditable(EventObject var1) {
      if (!(var1 instanceof MouseEvent)) {
         return var1 == null;
      }

      MouseEvent var2 = (MouseEvent)var1;
      if (var2.getButton() == 1 && var2.getModifiersEx() == 0) {
         int var3 = this.rowAtPoint(var2.getPoint());

         for (int var4 = this.getColumnCount() - 1; var4 >= 0; var4--) {
            if (TreeTableModel.class == this.getColumnClass(var4)) {
               MouseEvent var5 = new MouseEvent(
                  this.tree,
                  var2.getID(),
                  var2.getWhen(),
                  var2.getModifiersEx(),
                  var2.getX() - this.getCellRect(var3, var4, true).x,
                  var2.getY(),
                  var2.getClickCount(),
                  var2.isPopupTrigger(),
                  var2.getButton()
               );
               this.tree.dispatchEvent(var5);
               break;
            }
         }
      }

      return var2.getClickCount() >= 3;
   }
}
