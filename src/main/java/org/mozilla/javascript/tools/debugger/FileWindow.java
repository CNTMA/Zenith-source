package org.mozilla.javascript.tools.debugger;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComponent;
import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import javax.swing.text.BadLocationException;

class FileWindow extends JInternalFrame implements ActionListener {
   private static final long serialVersionUID = -6212382604952082370L;
   private SwingGui debugGui;
   private Dim.SourceInfo sourceInfo;
   FileTextArea textArea;
   private FileHeader fileHeader;
   private JScrollPane p;
   int currentPos;

   void load() {
      String var1 = this.getUrl();
      if (var1 != null) {
         RunProxy var2 = new RunProxy(this.debugGui, 2);
         var2.fileName = var1;
         var2.text = this.sourceInfo.source();
         new Thread(var2).start();
      }
   }

   public int getPosition(int var1) {
      int var2 = -1;

      try {
         var2 = this.textArea.getLineStartOffset(var1);
      } catch (BadLocationException var4) {
      }

      return var2;
   }

   public boolean isBreakPoint(int var1) {
      return this.sourceInfo.breakableLine(var1) && this.sourceInfo.breakpoint(var1);
   }

   public void toggleBreakPoint(int var1) {
      if (!this.isBreakPoint(var1)) {
         this.setBreakPoint(var1);
      } else {
         this.clearBreakPoint(var1);
      }
   }

   public void setBreakPoint(int var1) {
      if (this.sourceInfo.breakableLine(var1)) {
         boolean var2 = this.sourceInfo.breakpoint(var1, true);
         if (var2) {
            this.fileHeader.repaint();
         }
      }
   }

   public void clearBreakPoint(int var1) {
      if (this.sourceInfo.breakableLine(var1)) {
         boolean var2 = this.sourceInfo.breakpoint(var1, false);
         if (var2) {
            this.fileHeader.repaint();
         }
      }
   }

   public FileWindow(SwingGui var1, Dim.SourceInfo var2) {
      super(SwingGui.getShortName(var2.url()), true, true, true, true);
      this.debugGui = var1;
      this.sourceInfo = var2;
      this.updateToolTip();
      this.currentPos = -1;
      this.textArea = new FileTextArea(this);
      this.textArea.setRows(24);
      this.textArea.setColumns(80);
      this.p = new JScrollPane();
      this.fileHeader = new FileHeader(this);
      this.p.setViewportView(this.textArea);
      this.p.setRowHeaderView(this.fileHeader);
      this.setContentPane(this.p);
      this.pack();
      this.updateText(var2);
      this.textArea.select(0);
   }

   private void updateToolTip() {
      int var1 = this.getComponentCount() - 1;
      if (var1 > 1) {
         var1 = 1;
      } else if (var1 < 0) {
         return;
      }

      Component var2 = this.getComponent(var1);
      if (var2 != null && var2 instanceof JComponent) {
         ((JComponent)var2).setToolTipText(this.getUrl());
      }
   }

   public String getUrl() {
      return this.sourceInfo.url();
   }

   public void updateText(Dim.SourceInfo var1) {
      this.sourceInfo = var1;
      String var2 = var1.source();
      if (!this.textArea.getText().equals(var2)) {
         this.textArea.setText(var2);
         int var3 = 0;
         if (this.currentPos != -1) {
            var3 = this.currentPos;
         }

         this.textArea.select(var3);
      }

      this.fileHeader.update();
      this.fileHeader.repaint();
   }

   public void setPosition(int var1) {
      this.textArea.select(var1);
      this.currentPos = var1;
      this.fileHeader.repaint();
   }

   public void select(int var1, int var2) {
      int var3 = this.textArea.getDocument().getLength();
      this.textArea.select(var3, var3);
      this.textArea.select(var1, var2);
   }

   @Override
   public void dispose() {
      this.debugGui.removeWindow(this);
      super.dispose();
   }

   @Override
   public void actionPerformed(ActionEvent var1) {
      String var2 = var1.getActionCommand();
      if (!var2.equals("Cut")) {
         if (var2.equals("Copy")) {
            this.textArea.copy();
         } else if (var2.equals("Paste")) {
         }
      }
   }
}
