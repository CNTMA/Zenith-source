package org.apache.bcel.verifier;

import java.awt.Color;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import org.apache.bcel.Repository;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Utility;

public class VerifyDialog extends JDialog {
   private static final long serialVersionUID = -6374807677043142313L;
   private static int classesToVerify;
   private JPanel ivjJDialogContentPane;
   private JPanel ivjPass1Panel;
   private JPanel ivjPass2Panel;
   private JPanel ivjPass3Panel;
   private JButton ivjPass1Button;
   private JButton ivjPass2Button;
   private JButton ivjPass3Button;
   private final VerifyDialog.IvjEventHandler ivjEventHandler = new VerifyDialog.IvjEventHandler();
   private String className = "java.lang.Object";
   private JButton ivjFlushButton;

   public static void main(String[] var0) {
      classesToVerify = var0.length;

      for (String var4 : var0) {
         try {
            VerifyDialog var5 = new VerifyDialog(var4);
            var5.setModal(true);
            var5.addWindowListener(new WindowAdapter() {
               @Override
               public void windowClosing(WindowEvent var1) {
                  VerifyDialog.classesToVerify--;
                  if (VerifyDialog.classesToVerify == 0) {
                     System.exit(0);
                  }
               }
            });
            var5.setVisible(true);
         } catch (Throwable var6) {
            System.err.println("Exception occurred in main() of JDialog");
            var6.printStackTrace(System.out);
         }
      }
   }

   public VerifyDialog() {
      this.initialize();
   }

   public VerifyDialog(Dialog var1) {
      super(var1);
   }

   public VerifyDialog(Dialog var1, boolean var2) {
      super(var1, var2);
   }

   public VerifyDialog(Dialog var1, String var2) {
      super(var1, var2);
   }

   public VerifyDialog(Dialog var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   public VerifyDialog(Frame var1) {
      super(var1);
   }

   public VerifyDialog(Frame var1, boolean var2) {
      super(var1, var2);
   }

   public VerifyDialog(Frame var1, String var2) {
      super(var1, var2);
   }

   public VerifyDialog(Frame var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   public VerifyDialog(String var1) {
      int var2 = var1.lastIndexOf(".class");
      if (var2 != -1) {
         var1 = var1.substring(0, var2);
      }

      var1 = Utility.pathToPackage(var1);
      this.className = var1;
      this.initialize();
   }

   private void connEtoC1(ActionEvent var1) {
      try {
         this.pass1Button_ActionPerformed(var1);
      } catch (Throwable var3) {
         this.handleException(var3);
      }
   }

   private void connEtoC2(ActionEvent var1) {
      try {
         this.pass2Button_ActionPerformed(var1);
      } catch (Throwable var3) {
         this.handleException(var3);
      }
   }

   private void connEtoC3(ActionEvent var1) {
      try {
         this.pass4Button_ActionPerformed(var1);
      } catch (Throwable var3) {
         this.handleException(var3);
      }
   }

   private void connEtoC4(ActionEvent var1) {
      try {
         this.flushButton_ActionPerformed(var1);
      } catch (Throwable var3) {
         this.handleException(var3);
      }
   }

   public void flushButton_ActionPerformed(ActionEvent var1) {
      VerifierFactory.getVerifier(this.className).flush();
      Repository.removeClass(this.className);
      this.getPass1Panel().setBackground(Color.gray);
      this.getPass1Panel().repaint();
      this.getPass2Panel().setBackground(Color.gray);
      this.getPass2Panel().repaint();
      this.getPass3Panel().setBackground(Color.gray);
      this.getPass3Panel().repaint();
   }

   private JButton getFlushButton() {
      if (this.ivjFlushButton == null) {
         try {
            this.ivjFlushButton = new JButton();
            this.ivjFlushButton.setName("FlushButton");
            this.ivjFlushButton.setText("Flush: Forget old verification results");
            this.ivjFlushButton.setBackground(SystemColor.controlHighlight);
            this.ivjFlushButton.setBounds(60, 215, 300, 30);
            this.ivjFlushButton.setForeground(Color.red);
            this.ivjFlushButton.setActionCommand("FlushButton");
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjFlushButton;
   }

   private JPanel getJDialogContentPane() {
      if (this.ivjJDialogContentPane == null) {
         try {
            this.ivjJDialogContentPane = new JPanel();
            this.ivjJDialogContentPane.setName("JDialogContentPane");
            this.ivjJDialogContentPane.setLayout(null);
            this.getJDialogContentPane().add(this.getPass1Panel(), this.getPass1Panel().getName());
            this.getJDialogContentPane().add(this.getPass3Panel(), this.getPass3Panel().getName());
            this.getJDialogContentPane().add(this.getPass2Panel(), this.getPass2Panel().getName());
            this.getJDialogContentPane().add(this.getPass1Button(), this.getPass1Button().getName());
            this.getJDialogContentPane().add(this.getPass2Button(), this.getPass2Button().getName());
            this.getJDialogContentPane().add(this.getPass3Button(), this.getPass3Button().getName());
            this.getJDialogContentPane().add(this.getFlushButton(), this.getFlushButton().getName());
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjJDialogContentPane;
   }

   private JButton getPass1Button() {
      if (this.ivjPass1Button == null) {
         try {
            this.ivjPass1Button = new JButton();
            this.ivjPass1Button.setName("Pass1Button");
            this.ivjPass1Button.setText("Pass1: Verify binary layout of .class file");
            this.ivjPass1Button.setBackground(SystemColor.controlHighlight);
            this.ivjPass1Button.setBounds(100, 40, 300, 30);
            this.ivjPass1Button.setActionCommand("Button1");
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjPass1Button;
   }

   private JPanel getPass1Panel() {
      if (this.ivjPass1Panel == null) {
         try {
            this.ivjPass1Panel = new JPanel();
            this.ivjPass1Panel.setName("Pass1Panel");
            this.ivjPass1Panel.setLayout(null);
            this.ivjPass1Panel.setBackground(SystemColor.controlShadow);
            this.ivjPass1Panel.setBounds(30, 30, 50, 50);
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjPass1Panel;
   }

   private JButton getPass2Button() {
      if (this.ivjPass2Button == null) {
         try {
            this.ivjPass2Button = new JButton();
            this.ivjPass2Button.setName("Pass2Button");
            this.ivjPass2Button.setText("Pass 2: Verify static .class file constraints");
            this.ivjPass2Button.setBackground(SystemColor.controlHighlight);
            this.ivjPass2Button.setBounds(100, 100, 300, 30);
            this.ivjPass2Button.setActionCommand("Button2");
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjPass2Button;
   }

   private JPanel getPass2Panel() {
      if (this.ivjPass2Panel == null) {
         try {
            this.ivjPass2Panel = new JPanel();
            this.ivjPass2Panel.setName("Pass2Panel");
            this.ivjPass2Panel.setLayout(null);
            this.ivjPass2Panel.setBackground(SystemColor.controlShadow);
            this.ivjPass2Panel.setBounds(30, 90, 50, 50);
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjPass2Panel;
   }

   private JButton getPass3Button() {
      if (this.ivjPass3Button == null) {
         try {
            this.ivjPass3Button = new JButton();
            this.ivjPass3Button.setName("Pass3Button");
            this.ivjPass3Button.setText("Passes 3a+3b: Verify code arrays");
            this.ivjPass3Button.setBackground(SystemColor.controlHighlight);
            this.ivjPass3Button.setBounds(100, 160, 300, 30);
            this.ivjPass3Button.setActionCommand("Button2");
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjPass3Button;
   }

   private JPanel getPass3Panel() {
      if (this.ivjPass3Panel == null) {
         try {
            this.ivjPass3Panel = new JPanel();
            this.ivjPass3Panel.setName("Pass3Panel");
            this.ivjPass3Panel.setLayout(null);
            this.ivjPass3Panel.setBackground(SystemColor.controlShadow);
            this.ivjPass3Panel.setBounds(30, 150, 50, 50);
         } catch (Throwable var2) {
            this.handleException(var2);
         }
      }

      return this.ivjPass3Panel;
   }

   private void handleException(Throwable var1) {
      System.out.println("--------- UNCAUGHT EXCEPTION ---------");
      var1.printStackTrace(System.out);
      if (var1 instanceof ThreadDeath) {
         throw (ThreadDeath)var1;
      }

      if (var1 instanceof VirtualMachineError) {
         throw (VirtualMachineError)var1;
      }
   }

   private void initConnections() {
      this.getPass1Button().addActionListener(this.ivjEventHandler);
      this.getPass2Button().addActionListener(this.ivjEventHandler);
      this.getPass3Button().addActionListener(this.ivjEventHandler);
      this.getFlushButton().addActionListener(this.ivjEventHandler);
   }

   private void initialize() {
      try {
         this.setName("VerifyDialog");
         this.setDefaultCloseOperation(2);
         this.setSize(430, 280);
         this.setVisible(true);
         this.setModal(true);
         this.setResizable(false);
         this.setContentPane(this.getJDialogContentPane());
         this.initConnections();
      } catch (Throwable var2) {
         this.handleException(var2);
      }

      this.setTitle("'" + this.className + "' verification - JustIce / BCEL");
   }

   public void pass1Button_ActionPerformed(ActionEvent var1) {
      Verifier var2 = VerifierFactory.getVerifier(this.className);
      VerificationResult var3 = var2.doPass1();
      if (var3.getStatus() == 1) {
         this.getPass1Panel().setBackground(Color.green);
         this.getPass1Panel().repaint();
      }

      if (var3.getStatus() == 2) {
         this.getPass1Panel().setBackground(Color.red);
         this.getPass1Panel().repaint();
      }
   }

   public void pass2Button_ActionPerformed(ActionEvent var1) {
      this.pass1Button_ActionPerformed(var1);
      Verifier var2 = VerifierFactory.getVerifier(this.className);
      VerificationResult var3 = var2.doPass2();
      if (var3.getStatus() == 1) {
         this.getPass2Panel().setBackground(Color.green);
         this.getPass2Panel().repaint();
      }

      if (var3.getStatus() == 0) {
         this.getPass2Panel().setBackground(Color.yellow);
         this.getPass2Panel().repaint();
      }

      if (var3.getStatus() == 2) {
         this.getPass2Panel().setBackground(Color.red);
         this.getPass2Panel().repaint();
      }
   }

   public void pass4Button_ActionPerformed(ActionEvent var1) {
      this.pass2Button_ActionPerformed(var1);
      Color var2 = Color.green;
      Verifier var3 = VerifierFactory.getVerifier(this.className);
      VerificationResult var4 = var3.doPass2();
      if (var4.getStatus() == 1) {
         JavaClass var5 = null;

         try {
            var5 = Repository.lookupClass(this.className);
            int var6 = var5.getMethods().length;

            for (int var7 = 0; var7 < var6; var7++) {
               var4 = var3.doPass3b(var7);
               if (var4.getStatus() != 1) {
                  var2 = Color.red;
                  break;
               }
            }
         } catch (ClassNotFoundException var8) {
            var8.printStackTrace();
         }
      } else {
         var2 = Color.yellow;
      }

      this.getPass3Panel().setBackground(var2);
      this.getPass3Panel().repaint();
   }

   class IvjEventHandler implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent var1) {
         if (var1.getSource() == VerifyDialog.this.getPass1Button()) {
            VerifyDialog.this.connEtoC1(var1);
         }

         if (var1.getSource() == VerifyDialog.this.getPass2Button()) {
            VerifyDialog.this.connEtoC2(var1);
         }

         if (var1.getSource() == VerifyDialog.this.getPass3Button()) {
            VerifyDialog.this.connEtoC3(var1);
         }

         if (var1.getSource() == VerifyDialog.this.getFlushButton()) {
            VerifyDialog.this.connEtoC4(var1);
         }
      }
   }
}
