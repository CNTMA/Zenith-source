package org.mozilla.javascript.tools.debugger.treetable;

import java.util.EventObject;
import javax.swing.CellEditor;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.EventListenerList;

public class AbstractCellEditor implements CellEditor {
   protected EventListenerList listenerList = new EventListenerList();

   @Override
   public Object getCellEditorValue() {
      return null;
   }

   @Override
   public boolean isCellEditable(EventObject var1) {
      return true;
   }

   @Override
   public boolean shouldSelectCell(EventObject var1) {
      return false;
   }

   @Override
   public boolean stopCellEditing() {
      return true;
   }

   @Override
   public void cancelCellEditing() {
   }

   @Override
   public void addCellEditorListener(CellEditorListener var1) {
      this.listenerList.add(CellEditorListener.class, var1);
   }

   @Override
   public void removeCellEditorListener(CellEditorListener var1) {
      this.listenerList.remove(CellEditorListener.class, var1);
   }

   protected void fireEditingStopped() {
      Object[] var1 = this.listenerList.getListenerList();

      for (int var2 = var1.length - 2; var2 >= 0; var2 -= 2) {
         if (var1[var2] == CellEditorListener.class) {
            ((CellEditorListener)var1[var2 + 1]).editingStopped(new ChangeEvent(this));
         }
      }
   }

   protected void fireEditingCanceled() {
      Object[] var1 = this.listenerList.getListenerList();

      for (int var2 = var1.length - 2; var2 >= 0; var2 -= 2) {
         if (var1[var2] == CellEditorListener.class) {
            ((CellEditorListener)var1[var2 + 1]).editingCanceled(new ChangeEvent(this));
         }
      }
   }
}
