package org.mozilla.javascript.tools.debugger.treetable;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.util.EventObject;
import javax.swing.JTable;
import javax.swing.JTree;
import javax.swing.ListSelectionModel;
import javax.swing.LookAndFeel;
import javax.swing.UIManager;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeSelectionModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreePath;

public class JTreeTable extends JTable {
   private static final long serialVersionUID = -2103973006456695515L;
   protected JTreeTable.TreeTableCellRenderer tree;

   public JTreeTable(TreeTableModel var1) {
      this.tree = new JTreeTable.TreeTableCellRenderer(var1);
      super.setModel(new TreeTableModelAdapter(var1, this.tree));
      JTreeTable.ListToTreeSelectionModelWrapper var2 = new JTreeTable.ListToTreeSelectionModelWrapper();
      this.tree.setSelectionModel(var2);
      this.setSelectionModel(var2.getListSelectionModel());
      this.setDefaultRenderer(TreeTableModel.class, this.tree);
      this.setDefaultEditor(TreeTableModel.class, new JTreeTable.TreeTableCellEditor());
      this.setShowGrid(false);
      this.setIntercellSpacing(new Dimension(0, 0));
      if (this.tree.getRowHeight() < 1) {
         this.setRowHeight(18);
      }
   }

   @Override
   public void updateUI() {
      super.updateUI();
      if (this.tree != null) {
         this.tree.updateUI();
      }

      LookAndFeel.installColorsAndFont(this, "Tree.background", "Tree.foreground", "Tree.font");
   }

   @Override
   public int getEditingRow() {
      return this.getColumnClass(this.editingColumn) == TreeTableModel.class ? -1 : this.editingRow;
   }

   @Override
   public void setRowHeight(int var1) {
      super.setRowHeight(var1);
      if (this.tree != null && this.tree.getRowHeight() != var1) {
         this.tree.setRowHeight(this.getRowHeight());
      }
   }

   public JTree getTree() {
      return this.tree;
   }

   public class ListToTreeSelectionModelWrapper extends DefaultTreeSelectionModel {
      private static final long serialVersionUID = 8168140829623071131L;
      protected boolean updatingListSelectionModel;

      public ListToTreeSelectionModelWrapper() {
         this.getListSelectionModel().addListSelectionListener(this.createListSelectionListener());
      }

      public ListSelectionModel getListSelectionModel() {
         return this.listSelectionModel;
      }

      @Override
      public void resetRowSelection() {
         if (!this.updatingListSelectionModel) {
            this.updatingListSelectionModel = true;

            try {
               super.resetRowSelection();
            } finally {
               this.updatingListSelectionModel = false;
            }
         }
      }

      protected ListSelectionListener createListSelectionListener() {
         return new JTreeTable.ListToTreeSelectionModelWrapper.ListSelectionHandler();
      }

      protected void updateSelectedPathsFromSelectedRows() {
         if (!this.updatingListSelectionModel) {
            this.updatingListSelectionModel = true;

            try {
               int var1 = this.listSelectionModel.getMinSelectionIndex();
               int var2 = this.listSelectionModel.getMaxSelectionIndex();
               this.clearSelection();
               if (var1 != -1 && var2 != -1) {
                  for (int var3 = var1; var3 <= var2; var3++) {
                     if (this.listSelectionModel.isSelectedIndex(var3)) {
                        TreePath var4 = JTreeTable.this.tree.getPathForRow(var3);
                        if (var4 != null) {
                           this.addSelectionPath(var4);
                        }
                     }
                  }
               }
            } finally {
               this.updatingListSelectionModel = false;
            }
         }
      }

      class ListSelectionHandler implements ListSelectionListener {
         @Override
         public void valueChanged(ListSelectionEvent var1) {
            ListToTreeSelectionModelWrapper.this.updateSelectedPathsFromSelectedRows();
         }
      }
   }

   public class TreeTableCellEditor extends AbstractCellEditor implements TableCellEditor {
      @Override
      public Component getTableCellEditorComponent(JTable var1, Object var2, boolean var3, int var4, int var5) {
         return JTreeTable.this.tree;
      }

      @Override
      public boolean isCellEditable(EventObject var1) {
         if (var1 instanceof MouseEvent) {
            for (int var2 = JTreeTable.this.getColumnCount() - 1; var2 >= 0; var2--) {
               if (JTreeTable.this.getColumnClass(var2) == TreeTableModel.class) {
                  MouseEvent var3 = (MouseEvent)var1;
                  MouseEvent var4 = new MouseEvent(
                     JTreeTable.this.tree,
                     var3.getID(),
                     var3.getWhen(),
                     var3.getModifiersEx(),
                     var3.getX() - JTreeTable.this.getCellRect(0, var2, true).x,
                     var3.getY(),
                     var3.getClickCount(),
                     var3.isPopupTrigger(),
                     var3.getButton()
                  );
                  JTreeTable.this.tree.dispatchEvent(var4);
                  break;
               }
            }
         }

         return false;
      }
   }

   public class TreeTableCellRenderer extends JTree implements TableCellRenderer {
      private static final long serialVersionUID = -193867880014600717L;
      protected int visibleRow;

      public TreeTableCellRenderer(TreeModel var2) {
         super(var2);
         this.setBorder(null);
      }

      @Override
      public void updateUI() {
         super.updateUI();
         TreeCellRenderer var1 = this.getCellRenderer();
         if (var1 instanceof DefaultTreeCellRenderer) {
            DefaultTreeCellRenderer var2 = (DefaultTreeCellRenderer)var1;
            var2.setTextSelectionColor(UIManager.getColor("Table.selectionForeground"));
            var2.setBackgroundSelectionColor(UIManager.getColor("Table.selectionBackground"));
         }
      }

      @Override
      public void setRowHeight(int var1) {
         if (var1 > 0) {
            super.setRowHeight(var1);
            if (JTreeTable.this.getRowHeight() != var1) {
               JTreeTable.this.setRowHeight(this.getRowHeight());
            }
         }
      }

      @Override
      public void setBounds(int var1, int var2, int var3, int var4) {
         super.setBounds(var1, 0, var3, JTreeTable.this.getHeight());
      }

      @Override
      public void paint(Graphics var1) {
         var1.translate(0, -this.visibleRow * this.getRowHeight());
         super.paint(var1);
      }

      @Override
      public Component getTableCellRendererComponent(JTable var1, Object var2, boolean var3, boolean var4, int var5, int var6) {
         if (var3) {
            this.setBackground(var1.getSelectionBackground());
         } else {
            this.setBackground(var1.getBackground());
         }

         this.visibleRow = var5;
         return this;
      }
   }
}
