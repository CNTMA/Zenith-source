package org.mozilla.javascript.tools.debugger;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

class Menubar extends JMenuBar implements ActionListener {
   private static final long serialVersionUID = 3217170497245911461L;
   private List<JMenuItem> interruptOnlyItems = Collections.synchronizedList(new ArrayList<>());
   private List<JMenuItem> runOnlyItems = Collections.synchronizedList(new ArrayList<>());
   private SwingGui debugGui;
   private JMenu windowMenu;
   private JCheckBoxMenuItem breakOnExceptions;
   private JCheckBoxMenuItem breakOnEnter;
   private JCheckBoxMenuItem breakOnReturn;

   Menubar(SwingGui var1) {
      this.debugGui = var1;
      String[] var2 = new String[]{"Open...", "Run...", "", "Exit"};
      String[] var3 = new String[]{"Open", "Load", "", "Exit"};
      char[] var4 = new char[]{'0', 'N', '\u0000', 'X'};
      int[] var5 = new int[]{79, 78, 0, 81};
      String[] var6 = new String[]{"Cut", "Copy", "Paste", "Go to function...", "Go to line..."};
      char[] var7 = new char[]{'T', 'C', 'P', 'F', 'L'};
      int[] var8 = new int[]{0, 0, 0, 0, 76};
      String[] var9 = new String[]{"Break", "Go", "Step Into", "Step Over", "Step Out"};
      char[] var10 = new char[]{'B', 'G', 'I', 'O', 'T'};
      String[] var11 = new String[]{"Metal", "Windows", "Motif"};
      char[] var12 = new char[]{'M', 'W', 'F'};
      int[] var13 = new int[]{19, 116, 122, 118, 119, 0, 0};
      JMenu var14 = new JMenu("File");
      var14.setMnemonic('F');
      JMenu var15 = new JMenu("Edit");
      var15.setMnemonic('E');
      JMenu var16 = new JMenu("Platform");
      var16.setMnemonic('P');
      JMenu var17 = new JMenu("Debug");
      var17.setMnemonic('D');
      this.windowMenu = new JMenu("Window");
      this.windowMenu.setMnemonic('W');

      for (int var18 = 0; var18 < var2.length; var18++) {
         if (var2[var18].length() == 0) {
            var14.addSeparator();
         } else {
            JMenuItem var19 = new JMenuItem(var2[var18], var4[var18]);
            var19.setActionCommand(var3[var18]);
            var19.addActionListener(this);
            var14.add(var19);
            if (var5[var18] != 0) {
               KeyStroke var20 = KeyStroke.getKeyStroke(var5[var18], 128);
               var19.setAccelerator(var20);
            }
         }
      }

      for (int var21 = 0; var21 < var6.length; var21++) {
         JMenuItem var27 = new JMenuItem(var6[var21], var7[var21]);
         var27.addActionListener(this);
         var15.add(var27);
         if (var8[var21] != 0) {
            KeyStroke var30 = KeyStroke.getKeyStroke(var8[var21], 128);
            var27.setAccelerator(var30);
         }
      }

      for (int var22 = 0; var22 < var11.length; var22++) {
         JMenuItem var28 = new JMenuItem(var11[var22], var12[var22]);
         var28.addActionListener(this);
         var16.add(var28);
      }

      for (int var23 = 0; var23 < var9.length; var23++) {
         JMenuItem var29 = new JMenuItem(var9[var23], var10[var23]);
         var29.addActionListener(this);
         if (var13[var23] != 0) {
            KeyStroke var31 = KeyStroke.getKeyStroke(var13[var23], 0);
            var29.setAccelerator(var31);
         }

         if (var23 != 0) {
            this.interruptOnlyItems.add(var29);
         } else {
            this.runOnlyItems.add(var29);
         }

         var17.add(var29);
      }

      this.breakOnExceptions = new JCheckBoxMenuItem("Break on Exceptions");
      this.breakOnExceptions.setMnemonic('X');
      this.breakOnExceptions.addActionListener(this);
      this.breakOnExceptions.setSelected(false);
      var17.add(this.breakOnExceptions);
      this.breakOnEnter = new JCheckBoxMenuItem("Break on Function Enter");
      this.breakOnEnter.setMnemonic('E');
      this.breakOnEnter.addActionListener(this);
      this.breakOnEnter.setSelected(false);
      var17.add(this.breakOnEnter);
      this.breakOnReturn = new JCheckBoxMenuItem("Break on Function Return");
      this.breakOnReturn.setMnemonic('R');
      this.breakOnReturn.addActionListener(this);
      this.breakOnReturn.setSelected(false);
      var17.add(this.breakOnReturn);
      this.add(var14);
      this.add(var15);
      this.add(var17);
      JMenuItem var24;
      this.windowMenu.add(var24 = new JMenuItem("Cascade", 65));
      var24.addActionListener(this);
      this.windowMenu.add(var24 = new JMenuItem("Tile", 84));
      var24.addActionListener(this);
      this.windowMenu.addSeparator();
      this.windowMenu.add(var24 = new JMenuItem("Console", 67));
      var24.addActionListener(this);
      this.add(this.windowMenu);
      this.updateEnabled(false);
   }

   public JCheckBoxMenuItem getBreakOnExceptions() {
      return this.breakOnExceptions;
   }

   public JCheckBoxMenuItem getBreakOnEnter() {
      return this.breakOnEnter;
   }

   public JCheckBoxMenuItem getBreakOnReturn() {
      return this.breakOnReturn;
   }

   public JMenu getDebugMenu() {
      return this.getMenu(2);
   }

   @Override
   public void actionPerformed(ActionEvent var1) {
      String var2 = var1.getActionCommand();
      String var3 = null;
      if (var2.equals("Metal")) {
         var3 = "javax.swing.plaf.metal.MetalLookAndFeel";
      } else if (var2.equals("Windows")) {
         var3 = "com.sun.java.swing.plaf.windows.WindowsLookAndFeel";
      } else {
         if (!var2.equals("Motif")) {
            Object var4 = var1.getSource();
            if (var4 == this.breakOnExceptions) {
               this.debugGui.dim.setBreakOnExceptions(this.breakOnExceptions.isSelected());
            } else if (var4 == this.breakOnEnter) {
               this.debugGui.dim.setBreakOnEnter(this.breakOnEnter.isSelected());
            } else if (var4 == this.breakOnReturn) {
               this.debugGui.dim.setBreakOnReturn(this.breakOnReturn.isSelected());
            } else {
               this.debugGui.actionPerformed(var1);
            }

            return;
         }

         var3 = "com.sun.java.swing.plaf.motif.MotifLookAndFeel";
      }

      try {
         UIManager.setLookAndFeel(var3);
         SwingUtilities.updateComponentTreeUI(this.debugGui);
         SwingUtilities.updateComponentTreeUI(this.debugGui.dlg);
      } catch (Exception var5) {
      }
   }

   public void addFile(String var1) {
      int var2 = this.windowMenu.getItemCount();
      if (var2 == 4) {
         this.windowMenu.addSeparator();
         var2++;
      }

      JMenuItem var4 = this.windowMenu.getItem(var2 - 1);
      boolean var5 = false;
      int var6 = 5;
      if (var4 != null && var4.getText().equals("More Windows...")) {
         var5 = true;
         var6++;
      }

      if (!var5 && var2 - 4 == 5) {
         JMenuItem var8;
         this.windowMenu.add(var8 = new JMenuItem("More Windows...", 77));
         var8.setActionCommand("More Windows...");
         var8.addActionListener(this);
      } else if (var2 - 4 <= var6) {
         if (var5) {
            var2--;
            this.windowMenu.remove(var4);
         }

         String var7 = SwingGui.getShortName(var1);
         JMenuItem var3;
         this.windowMenu.add(var3 = new JMenuItem((char)(48 + (var2 - 4)) + " " + var7, 48 + (var2 - 4)));
         if (var5) {
            this.windowMenu.add(var4);
         }

         var3.setActionCommand(var1);
         var3.addActionListener(this);
      }
   }

   public void updateEnabled(boolean var1) {
      for (int var2 = 0; var2 != this.interruptOnlyItems.size(); var2++) {
         JMenuItem var3 = this.interruptOnlyItems.get(var2);
         var3.setEnabled(var1);
      }

      for (int var4 = 0; var4 != this.runOnlyItems.size(); var4++) {
         JMenuItem var5 = this.runOnlyItems.get(var4);
         var5.setEnabled(!var1);
      }
   }
}
