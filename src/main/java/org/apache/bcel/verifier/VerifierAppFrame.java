package org.apache.bcel.verifier;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextPane;
import javax.swing.KeyStroke;
import javax.swing.event.ListSelectionEvent;
import org.apache.bcel.Repository;
import org.apache.bcel.classfile.JavaClass;
import org.apache.commons.lang3.ArrayUtils;

public class VerifierAppFrame extends JFrame {
   private static final long serialVersionUID = -542458133073307640L;
   private static final String JUSTICE_VERSION = "JustIce by Enver Haase";
   private JPanel contentPane;
   private final JSplitPane jSplitPane1 = new JSplitPane();
   private final JPanel jPanel1 = new JPanel();
   private final JPanel jPanel2 = new JPanel();
   private final JSplitPane jSplitPane2 = new JSplitPane();
   private final JPanel jPanel3 = new JPanel();
   private final JList<String> classNamesJList = new JList<>();
   private final GridLayout gridLayout1 = new GridLayout();
   private final JPanel messagesPanel = new JPanel();
   private final GridLayout gridLayout2 = new GridLayout();
   private final JMenuBar jMenuBar1 = new JMenuBar();
   private final JMenu jMenu1 = new JMenu();
   private final JScrollPane jScrollPane1 = new JScrollPane();
   private final JScrollPane messagesScrollPane = new JScrollPane();
   private final JScrollPane jScrollPane3 = new JScrollPane();
   private final GridLayout gridLayout4 = new GridLayout();
   private final JScrollPane jScrollPane4 = new JScrollPane();
   private final CardLayout cardLayout1 = new CardLayout();
   private String currentClass;
   private final GridLayout gridLayout3 = new GridLayout();
   private final JTextPane pass1TextPane = new JTextPane();
   private final JTextPane pass2TextPane = new JTextPane();
   private final JTextPane messagesTextPane = new JTextPane();
   private final JMenuItem newFileMenuItem = new JMenuItem();
   private final JSplitPane jSplitPane3 = new JSplitPane();
   private final JSplitPane jSplitPane4 = new JSplitPane();
   private final JScrollPane jScrollPane2 = new JScrollPane();
   private final JScrollPane jScrollPane5 = new JScrollPane();
   private final JScrollPane jScrollPane6 = new JScrollPane();
   private final JScrollPane jScrollPane7 = new JScrollPane();
   private final JList<String> pass3aJList = new JList<>();
   private final JList<String> pass3bJList = new JList<>();
   private final JTextPane pass3aTextPane = new JTextPane();
   private final JTextPane pass3bTextPane = new JTextPane();
   private final JMenu jMenu2 = new JMenu();
   private final JMenuItem whatisMenuItem = new JMenuItem();
   private final JMenuItem aboutMenuItem = new JMenuItem();

   public VerifierAppFrame() {
      this.enableEvents(64L);

      try {
         this.jbInit();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   void aboutMenuItem_actionPerformed(ActionEvent var1) {
      JOptionPane.showMessageDialog(
         this,
         "JustIce is a Java class file verifier.\nIt was implemented by Enver Haase in 2001, 2002.\n<https://commons.apache.org/bcel/>",
         "JustIce by Enver Haase",
         1
      );
   }

   synchronized void classNamesJList_valueChanged(ListSelectionEvent var1) {
      if (!var1.getValueIsAdjusting()) {
         this.currentClass = this.classNamesJList.getSelectedValue();

         try {
            this.verify();
         } catch (ClassNotFoundException var3) {
            var3.printStackTrace();
         }

         this.classNamesJList.setSelectedValue(this.currentClass, true);
      }
   }

   JList<String> getClassNamesJList() {
      return this.classNamesJList;
   }

   private void jbInit() {
      this.contentPane = (JPanel)this.getContentPane();
      this.contentPane.setLayout(this.cardLayout1);
      this.setJMenuBar(this.jMenuBar1);
      this.setSize(new Dimension(708, 451));
      this.setTitle("JustIce");
      this.jPanel1.setMinimumSize(new Dimension(100, 100));
      this.jPanel1.setPreferredSize(new Dimension(100, 100));
      this.jPanel1.setLayout(this.gridLayout1);
      this.jSplitPane2.setOrientation(0);
      this.jPanel2.setLayout(this.gridLayout2);
      this.jPanel3.setMinimumSize(new Dimension(200, 100));
      this.jPanel3.setPreferredSize(new Dimension(400, 400));
      this.jPanel3.setLayout(this.gridLayout4);
      this.messagesPanel.setMinimumSize(new Dimension(100, 100));
      this.messagesPanel.setLayout(this.gridLayout3);
      this.jPanel2.setMinimumSize(new Dimension(200, 100));
      this.jMenu1.setText("File");
      this.jScrollPane1.getViewport().setBackground(Color.red);
      this.messagesScrollPane.getViewport().setBackground(Color.red);
      this.messagesScrollPane.setPreferredSize(new Dimension(10, 10));
      this.classNamesJList.addListSelectionListener(this::classNamesJList_valueChanged);
      this.classNamesJList.setSelectionMode(0);
      this.jScrollPane3.setBorder(BorderFactory.createLineBorder(Color.black));
      this.jScrollPane3.setPreferredSize(new Dimension(100, 100));
      this.gridLayout4.setRows(4);
      this.gridLayout4.setColumns(1);
      this.gridLayout4.setHgap(1);
      this.jScrollPane4.setBorder(BorderFactory.createLineBorder(Color.black));
      this.jScrollPane4.setPreferredSize(new Dimension(100, 100));
      this.pass1TextPane.setBorder(BorderFactory.createRaisedBevelBorder());
      this.pass1TextPane.setToolTipText("");
      this.pass1TextPane.setEditable(false);
      this.pass2TextPane.setBorder(BorderFactory.createRaisedBevelBorder());
      this.pass2TextPane.setEditable(false);
      this.messagesTextPane.setBorder(BorderFactory.createRaisedBevelBorder());
      this.messagesTextPane.setEditable(false);
      this.newFileMenuItem.setText("New...");
      this.newFileMenuItem.setAccelerator(KeyStroke.getKeyStroke(78, 2, true));
      this.newFileMenuItem.addActionListener(this::newFileMenuItem_actionPerformed);
      this.pass3aTextPane.setEditable(false);
      this.pass3bTextPane.setEditable(false);
      this.pass3aJList.addListSelectionListener(this::pass3aJList_valueChanged);
      this.pass3bJList.addListSelectionListener(this::pass3bJList_valueChanged);
      this.jMenu2.setText("Help");
      this.whatisMenuItem.setText("What is...");
      this.whatisMenuItem.addActionListener(this::whatisMenuItem_actionPerformed);
      this.aboutMenuItem.setText("About");
      this.aboutMenuItem.addActionListener(this::aboutMenuItem_actionPerformed);
      this.jSplitPane2.add(this.messagesPanel, "bottom");
      this.messagesPanel.add(this.messagesScrollPane, null);
      this.messagesScrollPane.getViewport().add(this.messagesTextPane, null);
      this.jSplitPane2.add(this.jPanel3, "top");
      this.jPanel3.add(this.jScrollPane3, null);
      this.jScrollPane3.getViewport().add(this.pass1TextPane, null);
      this.jPanel3.add(this.jScrollPane4, null);
      this.jPanel3.add(this.jSplitPane3, null);
      this.jSplitPane3.add(this.jScrollPane2, "left");
      this.jScrollPane2.getViewport().add(this.pass3aJList, null);
      this.jSplitPane3.add(this.jScrollPane5, "right");
      this.jScrollPane5.getViewport().add(this.pass3aTextPane, null);
      this.jPanel3.add(this.jSplitPane4, null);
      this.jSplitPane4.add(this.jScrollPane6, "left");
      this.jScrollPane6.getViewport().add(this.pass3bJList, null);
      this.jSplitPane4.add(this.jScrollPane7, "right");
      this.jScrollPane7.getViewport().add(this.pass3bTextPane, null);
      this.jScrollPane4.getViewport().add(this.pass2TextPane, null);
      this.jSplitPane1.add(this.jPanel2, "top");
      this.jPanel2.add(this.jScrollPane1, null);
      this.jSplitPane1.add(this.jPanel1, "bottom");
      this.jPanel1.add(this.jSplitPane2, null);
      this.jScrollPane1.getViewport().add(this.classNamesJList, null);
      this.jMenuBar1.add(this.jMenu1);
      this.jMenuBar1.add(this.jMenu2);
      this.contentPane.add(this.jSplitPane1, "jSplitPane1");
      this.jMenu1.add(this.newFileMenuItem);
      this.jMenu2.add(this.whatisMenuItem);
      this.jMenu2.add(this.aboutMenuItem);
      this.jSplitPane2.setDividerLocation(300);
      this.jSplitPane3.setDividerLocation(150);
      this.jSplitPane4.setDividerLocation(150);
   }

   void newFileMenuItem_actionPerformed(ActionEvent var1) {
      String var2 = JOptionPane.showInputDialog("Please enter the fully qualified name of a class or interface to verify:");
      if (var2 != null && !var2.isEmpty()) {
         VerifierFactory.getVerifier(var2);
         this.classNamesJList.setSelectedValue(var2, true);
      }
   }

   synchronized void pass3aJList_valueChanged(ListSelectionEvent var1) {
      if (!var1.getValueIsAdjusting()) {
         Verifier var2 = VerifierFactory.getVerifier(this.currentClass);
         StringBuilder var3 = new StringBuilder();
         boolean var4 = true;
         boolean var5 = false;

         for (int var6 = 0; var6 < this.pass3aJList.getModel().getSize(); var6++) {
            if (this.pass3aJList.isSelectedIndex(var6)) {
               VerificationResult var7 = var2.doPass3a(var6);
               if (var7.getStatus() == 2) {
                  var4 = false;
                  var5 = true;
               }

               JavaClass var8 = null;

               try {
                  var8 = Repository.lookupClass(var2.getClassName());
                  var3.append("Method '").append(var8.getMethods()[var6]).append("': ").append(var7.getMessage().replace('\n', ' ')).append("\n\n");
               } catch (ClassNotFoundException var10) {
                  var10.printStackTrace();
               }
            }
         }

         this.pass3aTextPane.setText(var3.toString());
         this.pass3aTextPane.setBackground(var4 ? Color.green : (var5 ? Color.red : Color.yellow));
      }
   }

   synchronized void pass3bJList_valueChanged(ListSelectionEvent var1) {
      if (!var1.getValueIsAdjusting()) {
         Verifier var2 = VerifierFactory.getVerifier(this.currentClass);
         StringBuilder var3 = new StringBuilder();
         boolean var4 = true;
         boolean var5 = false;

         for (int var6 = 0; var6 < this.pass3bJList.getModel().getSize(); var6++) {
            if (this.pass3bJList.isSelectedIndex(var6)) {
               VerificationResult var7 = var2.doPass3b(var6);
               if (var7.getStatus() == 2) {
                  var4 = false;
                  var5 = true;
               }

               JavaClass var8 = null;

               try {
                  var8 = Repository.lookupClass(var2.getClassName());
                  var3.append("Method '").append(var8.getMethods()[var6]).append("': ").append(var7.getMessage().replace('\n', ' ')).append("\n\n");
               } catch (ClassNotFoundException var10) {
                  var10.printStackTrace();
               }
            }
         }

         this.pass3bTextPane.setText(var3.toString());
         this.pass3bTextPane.setBackground(var4 ? Color.green : (var5 ? Color.red : Color.yellow));
      }
   }

   @Override
   protected void processWindowEvent(WindowEvent var1) {
      super.processWindowEvent(var1);
      if (var1.getID() == 201) {
         System.exit(0);
      }
   }

   private void verify() throws ClassNotFoundException {
      this.setTitle("PLEASE WAIT");
      Verifier var1 = VerifierFactory.getVerifier(this.currentClass);
      var1.flush();
      VerificationResult var2 = var1.doPass1();
      if (var2.getStatus() == 2) {
         this.pass1TextPane.setText(var2.getMessage());
         this.pass1TextPane.setBackground(Color.red);
         this.pass2TextPane.setText("");
         this.pass2TextPane.setBackground(Color.yellow);
         this.pass3aTextPane.setText("");
         this.pass3aJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
         this.pass3aTextPane.setBackground(Color.yellow);
         this.pass3bTextPane.setText("");
         this.pass3bJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
         this.pass3bTextPane.setBackground(Color.yellow);
      } else {
         this.pass1TextPane.setBackground(Color.green);
         this.pass1TextPane.setText(var2.getMessage());
         var2 = var1.doPass2();
         if (var2.getStatus() == 2) {
            this.pass2TextPane.setText(var2.getMessage());
            this.pass2TextPane.setBackground(Color.red);
            this.pass3aTextPane.setText("");
            this.pass3aTextPane.setBackground(Color.yellow);
            this.pass3aJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
            this.pass3bTextPane.setText("");
            this.pass3bTextPane.setBackground(Color.yellow);
            this.pass3bJList.setListData(ArrayUtils.EMPTY_STRING_ARRAY);
         } else {
            this.pass2TextPane.setText(var2.getMessage());
            this.pass2TextPane.setBackground(Color.green);
            JavaClass var3 = Repository.lookupClass(this.currentClass);
            String[] var4 = new String[var3.getMethods().length];
            Arrays.setAll(var4, var1x -> var3.getMethods()[var1x].toString().replace('\n', ' ').replace('\t', ' '));
            this.pass3aJList.setListData(var4);
            this.pass3aJList.setSelectionInterval(0, var3.getMethods().length - 1);
            this.pass3bJList.setListData(var4);
            this.pass3bJList.setSelectionInterval(0, var3.getMethods().length - 1);
         }
      }

      String[] var7 = var1.getMessages();
      this.messagesTextPane.setBackground(var7.length == 0 ? Color.green : Color.yellow);
      StringBuilder var8 = new StringBuilder();

      for (int var5 = 0; var5 < var7.length; var5++) {
         var7[var5] = var7[var5].replace('\n', ' ');
         var8.append(var7[var5]).append("\n\n");
      }

      this.messagesTextPane.setText(var8.toString());
      this.setTitle(this.currentClass + " - " + "JustIce by Enver Haase");
   }

   void whatisMenuItem_actionPerformed(ActionEvent var1) {
      JOptionPane.showMessageDialog(
         this,
         "The upper four boxes to the right reflect verification passes according to The Java Virtual Machine Specification.\nThese are (in that order): Pass one, Pass two, Pass three (before data flow analysis), Pass three (data flow analysis).\nThe bottom box to the right shows (warning) messages; warnings do not cause a class to be rejected.",
         "JustIce by Enver Haase",
         1
      );
   }
}
