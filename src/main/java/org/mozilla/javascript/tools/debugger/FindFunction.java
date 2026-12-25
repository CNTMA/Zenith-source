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
import java.util.Arrays;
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

class FindFunction extends JDialog implements ActionListener {
   private static final long serialVersionUID = 559491015232880916L;
   private String value;
   private JList<String> list;
   private SwingGui debugGui;
   private JButton setButton;
   private JButton cancelButton;

   public FindFunction(SwingGui var1, String var2, String var3) {
      super(var1, var2, true);
      this.debugGui = var1;
      this.cancelButton = new JButton("Cancel");
      this.setButton = new JButton("Select");
      this.cancelButton.addActionListener(this);
      this.setButton.addActionListener(this);
      this.getRootPane().setDefaultButton(this.setButton);
      this.list = new JList<>(new DefaultListModel<>());
      DefaultListModel var4 = (DefaultListModel)this.list.getModel();
      var4.clear();
      String[] var5 = var1.dim.functionNames();
      Arrays.sort(var5);

      for (int var6 = 0; var6 < var5.length; var6++) {
         var4.addElement(var5[var6]);
      }

      this.list.setSelectedIndex(0);
      this.setButton.setEnabled(var5.length > 0);
      this.list.setSelectionMode(1);
      this.list.addMouseListener(new FindFunction.MouseHandler());
      JScrollPane var11 = new JScrollPane(this.list);
      var11.setPreferredSize(new Dimension(320, 240));
      var11.setMinimumSize(new Dimension(250, 80));
      var11.setAlignmentX(0.0F);
      JPanel var7 = new JPanel();
      var7.setLayout(new BoxLayout(var7, 1));
      JLabel var8 = new JLabel(var3);
      var8.setLabelFor(this.list);
      var7.add(var8);
      var7.add(Box.createRigidArea(new Dimension(0, 5)));
      var7.add(var11);
      var7.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
      JPanel var9 = new JPanel();
      var9.setLayout(new BoxLayout(var9, 0));
      var9.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
      var9.add(Box.createHorizontalGlue());
      var9.add(this.cancelButton);
      var9.add(Box.createRigidArea(new Dimension(10, 0)));
      var9.add(this.setButton);
      Container var10 = this.getContentPane();
      var10.add(var7, "Center");
      var10.add(var9, "South");
      this.pack();
      this.addKeyListener(new KeyAdapter() {
         @Override
         public void keyPressed(KeyEvent var1) {
            int var2x = var1.getKeyCode();
            if (var2x == 27) {
               var1.consume();
               FindFunction.this.value = null;
               FindFunction.this.setVisible(false);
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
         if (this.list.getSelectedIndex() < 0) {
            return;
         }

         try {
            this.value = this.list.getSelectedValue();
         } catch (ArrayIndexOutOfBoundsException var7) {
            return;
         }

         this.setVisible(false);
         Dim.FunctionSource var3 = this.debugGui.dim.functionSourceByName(this.value);
         if (var3 != null) {
            Dim.SourceInfo var4 = var3.sourceInfo();
            String var5 = var4.url();
            int var6 = var3.firstLine();
            this.debugGui.showFileWindow(var5, var6);
         }
      }
   }

   class MouseHandler extends MouseAdapter {
      @Override
      public void mouseClicked(MouseEvent var1) {
         if (var1.getClickCount() == 2) {
            FindFunction.this.setButton.doClick();
         }
      }
   }
}
