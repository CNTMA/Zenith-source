package org.mozilla.javascript.tools.debugger;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

class MoreWindows extends JDialog implements ActionListener {
   private static final long serialVersionUID = 5177066296457377546L;
   private String value;
   private JList<String> list;
   private SwingGui swingGui;
   private JButton setButton;
   private JButton cancelButton;

   MoreWindows(SwingGui var1, Map<String, FileWindow> var2, String var3, String var4) {
      super(var1, var3, true);
      this.swingGui = var1;
      this.cancelButton = new JButton("Cancel");
      this.setButton = new JButton("Select");
      this.cancelButton.addActionListener(this);
      this.setButton.addActionListener(this);
      this.getRootPane().setDefaultButton(this.setButton);
      this.list = new JList<>(new DefaultListModel<>());
      DefaultListModel var5 = (DefaultListModel)this.list.getModel();
      var5.clear();

      for (String var7 : var2.keySet()) {
         var5.addElement(var7);
      }

      this.list.setSelectedIndex(0);
      this.setButton.setEnabled(true);
      this.list.setSelectionMode(1);
      this.list.addMouseListener(new MoreWindows.MouseHandler());
      JScrollPane var11 = new JScrollPane(this.list);
      var11.setPreferredSize(new Dimension(320, 240));
      var11.setMinimumSize(new Dimension(250, 80));
      var11.setAlignmentX(0.0F);
      JPanel var12 = new JPanel();
      var12.setLayout(new BoxLayout(var12, 1));
      JLabel var8 = new JLabel(var4);
      var8.setLabelFor(this.list);
      var12.add(var8);
      var12.add(Box.createRigidArea(new Dimension(0, 5)));
      var12.add(var11);
      var12.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
      JPanel var9 = new JPanel();
      var9.setLayout(new BoxLayout(var9, 0));
      var9.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
      var9.add(Box.createHorizontalGlue());
      var9.add(this.cancelButton);
      var9.add(Box.createRigidArea(new Dimension(10, 0)));
      var9.add(this.setButton);
      Container var10 = this.getContentPane();
      var10.add(var12, "Center");
      var10.add(var9, "South");
      this.pack();
      this.addKeyListener(new KeyAdapter() {
         @Override
         public void keyPressed(KeyEvent var1) {
            int var2x = var1.getKeyCode();
            if (var2x == 27) {
               var1.consume();
               MoreWindows.this.value = null;
               MoreWindows.this.setVisible(false);
            }
         }
      });
   }

   public String showDialog(Component var1) {
      this.value = null;
      this.setLocationRelativeTo(var1);
      this.setVisible(true);
      return this.value;
   }

   @Override
   public void actionPerformed(ActionEvent var1) {
      String var2 = var1.getActionCommand();
      if (var2.equals("Cancel")) {
         this.setVisible(false);
         this.value = null;
      } else if (var2.equals("Select")) {
         this.value = this.list.getSelectedValue();
         this.setVisible(false);
         this.swingGui.showFileWindow(this.value, -1);
      }
   }

   private class MouseHandler extends MouseAdapter {
      private MouseHandler() {
      }

      @Override
      public void mouseClicked(MouseEvent var1) {
         if (var1.getClickCount() == 2) {
            MoreWindows.this.setButton.doClick();
         }
      }
   }
}
