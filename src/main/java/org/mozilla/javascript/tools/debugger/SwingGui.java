package org.mozilla.javascript.tools.debugger;

import java.awt.AWTEvent;
import java.awt.ActiveEvent;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.MenuComponent;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileFilter;
import javax.swing.text.BadLocationException;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.SecurityUtilities;

public class SwingGui extends JFrame implements GuiCallback {
   private static final long serialVersionUID = -8217029773456711621L;
   Dim dim;
   private Runnable exitAction;
   private JDesktopPane desk;
   private ContextWindow context;
   private Menubar menubar;
   private JToolBar toolBar;
   private JSInternalConsole console;
   private JSplitPane split1;
   private JLabel statusBar;
   private final Map<String, JFrame> toplevels = Collections.synchronizedMap(new HashMap<>());
   private final Map<String, FileWindow> fileWindows = Collections.synchronizedMap(new TreeMap<>());
   private FileWindow currentWindow;
   JFileChooser dlg;
   private EventQueue awtEventQueue;

   public SwingGui(Dim var1, String var2) {
      super(var2);
      this.dim = var1;
      this.init();
      var1.setGuiCallback(this);
   }

   public Menubar getMenubar() {
      return this.menubar;
   }

   public void setExitAction(Runnable var1) {
      this.exitAction = var1;
   }

   public JSInternalConsole getConsole() {
      return this.console;
   }

   @Override
   public void setVisible(boolean var1) {
      super.setVisible(var1);
      if (var1) {
         this.console.consoleTextArea.requestFocus();
         this.context.split.setDividerLocation(0.5);

         try {
            this.console.setMaximum(true);
            this.console.setSelected(true);
            this.console.show();
            this.console.consoleTextArea.requestFocus();
         } catch (Exception var3) {
         }
      }
   }

   void addTopLevel(String var1, JFrame var2) {
      if (var2 != this) {
         this.toplevels.put(var1, var2);
      }
   }

   private void init() {
      this.menubar = new Menubar(this);
      this.setJMenuBar(this.menubar);
      this.toolBar = new JToolBar();
      String[] var7 = new String[]{"Break (Pause)", "Go (F5)", "Step Into (F11)", "Step Over (F7)", "Step Out (F8)"};
      int var8 = 0;
      JButton var2;
      JButton var1 = var2 = new JButton("Break");
      var1.setToolTipText("Break");
      var1.setActionCommand("Break");
      var1.addActionListener(this.menubar);
      var1.setEnabled(true);
      var1.setToolTipText(var7[var8++]);
      JButton var3;
      var1 = var3 = new JButton("Go");
      var1.setToolTipText("Go");
      var1.setActionCommand("Go");
      var1.addActionListener(this.menubar);
      var1.setEnabled(false);
      var1.setToolTipText(var7[var8++]);
      JButton var4;
      var1 = var4 = new JButton("Step Into");
      var1.setToolTipText("Step Into");
      var1.setActionCommand("Step Into");
      var1.addActionListener(this.menubar);
      var1.setEnabled(false);
      var1.setToolTipText(var7[var8++]);
      JButton var5;
      var1 = var5 = new JButton("Step Over");
      var1.setToolTipText("Step Over");
      var1.setActionCommand("Step Over");
      var1.setEnabled(false);
      var1.addActionListener(this.menubar);
      var1.setToolTipText(var7[var8++]);
      JButton var6;
      var1 = var6 = new JButton("Step Out");
      var1.setToolTipText("Step Out");
      var1.setActionCommand("Step Out");
      var1.setEnabled(false);
      var1.addActionListener(this.menubar);
      var1.setToolTipText(var7[var8++]);
      Dimension var9 = var5.getPreferredSize();
      var2.setPreferredSize(var9);
      var2.setMinimumSize(var9);
      var2.setMaximumSize(var9);
      var2.setSize(var9);
      var3.setPreferredSize(var9);
      var3.setMinimumSize(var9);
      var3.setMaximumSize(var9);
      var4.setPreferredSize(var9);
      var4.setMinimumSize(var9);
      var4.setMaximumSize(var9);
      var5.setPreferredSize(var9);
      var5.setMinimumSize(var9);
      var5.setMaximumSize(var9);
      var6.setPreferredSize(var9);
      var6.setMinimumSize(var9);
      var6.setMaximumSize(var9);
      this.toolBar.add(var2);
      this.toolBar.add(var3);
      this.toolBar.add(var4);
      this.toolBar.add(var5);
      this.toolBar.add(var6);
      JPanel var10 = new JPanel();
      var10.setLayout(new BorderLayout());
      this.getContentPane().add(this.toolBar, "North");
      this.getContentPane().add(var10, "Center");
      this.desk = new JDesktopPane();
      this.desk.setPreferredSize(new Dimension(600, 300));
      this.desk.setMinimumSize(new Dimension(150, 50));
      this.desk.add(this.console = new JSInternalConsole("JavaScript Console"));
      this.context = new ContextWindow(this);
      this.context.setPreferredSize(new Dimension(600, 120));
      this.context.setMinimumSize(new Dimension(50, 50));
      this.split1 = new JSplitPane(0, this.desk, this.context);
      this.split1.setOneTouchExpandable(true);
      setResizeWeight(this.split1, 0.66);
      var10.add(this.split1, "Center");
      this.statusBar = new JLabel();
      this.statusBar.setText("Thread: ");
      var10.add(this.statusBar, "South");
      this.dlg = new JFileChooser();
      FileFilter var11 = new FileFilter() {
         @Override
         public boolean accept(File var1) {
            if (var1.isDirectory()) {
               return true;
            }

            String var2x = var1.getName();
            int var3x = var2x.lastIndexOf(46);
            if (var3x > 0 && var3x < var2x.length() - 1) {
               String var4x = var2x.substring(var3x + 1).toLowerCase();
               if (var4x.equals("js")) {
                  return true;
               }
            }

            return false;
         }

         @Override
         public String getDescription() {
            return "JavaScript Files (*.js)";
         }
      };
      this.dlg.addChoosableFileFilter(var11);
      this.addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent var1) {
            SwingGui.this.exit();
         }
      });
   }

   private void exit() {
      if (this.exitAction != null) {
         SwingUtilities.invokeLater(this.exitAction);
      }

      this.dim.setReturnValue(5);
   }

   FileWindow getFileWindow(String var1) {
      return var1 != null && !var1.equals("<stdin>") ? this.fileWindows.get(var1) : null;
   }

   static String getShortName(String var0) {
      int var1 = var0.lastIndexOf(47);
      if (var1 < 0) {
         var1 = var0.lastIndexOf(92);
      }

      String var2 = var0;
      if (var1 >= 0 && var1 + 1 < var0.length()) {
         var2 = var0.substring(var1 + 1);
      }

      return var2;
   }

   void removeWindow(FileWindow var1) {
      this.fileWindows.remove(var1.getUrl());
      JMenu var2 = this.getWindowMenu();
      int var3 = var2.getItemCount();
      JMenuItem var4 = var2.getItem(var3 - 1);
      String var5 = getShortName(var1.getUrl());

      for (int var6 = 5; var6 < var3; var6++) {
         JMenuItem var7 = var2.getItem(var6);
         if (var7 != null) {
            String var8 = var7.getText();
            int var9 = var8.indexOf(32);
            if (var8.substring(var9 + 1).equals(var5)) {
               var2.remove(var7);
               if (var3 == 6) {
                  var2.remove(4);
               } else {
                  int var10 = var6 - 4;

                  while (var6 < var3 - 1) {
                     JMenuItem var11 = var2.getItem(var6);
                     if (var11 != null) {
                        var8 = var11.getText();
                        if (var8.equals("More Windows...")) {
                           break;
                        }

                        var9 = var8.indexOf(32);
                        var11.setText((char)(48 + var10) + " " + var8.substring(var9 + 1));
                        var11.setMnemonic(48 + var10);
                        var10++;
                     }

                     var6++;
                  }

                  if (var3 - 6 == 0 && var4 != var7 && var4.getText().equals("More Windows...")) {
                     var2.remove(var4);
                  }
               }
               break;
            }
         }
      }

      var2.revalidate();
   }

   void showStopLine(Dim.StackFrame var1) {
      String var2 = var1.getUrl();
      if (var2 != null && !var2.equals("<stdin>")) {
         this.showFileWindow(var2, -1);
         int var3 = var1.getLineNumber();
         FileWindow var4 = this.getFileWindow(var2);
         if (var4 != null) {
            this.setFilePosition(var4, var3);
         }
      } else if (this.console.isVisible()) {
         this.console.show();
      }
   }

   protected void showFileWindow(String var1, int var2) {
      FileWindow var3;
      if (var1 != null) {
         var3 = this.getFileWindow(var1);
      } else {
         JInternalFrame var4 = this.getSelectedFrame();
         if (var4 != null && var4 instanceof FileWindow) {
            var3 = (FileWindow)var4;
         } else {
            var3 = this.currentWindow;
         }
      }

      if (var3 == null && var1 != null) {
         Dim.SourceInfo var7 = this.dim.sourceInfo(var1);
         this.createFileWindow(var7, -1);
         var3 = this.getFileWindow(var1);
      }

      if (var3 != null) {
         if (var2 > -1) {
            int var8 = var3.getPosition(var2 - 1);
            int var5 = var3.getPosition(var2) - 1;
            if (var8 <= 0) {
               return;
            }

            var3.textArea.select(var8);
            var3.textArea.setCaretPosition(var8);
            var3.textArea.moveCaretPosition(var5);
         }

         try {
            if (var3.isIcon()) {
               var3.setIcon(false);
            }

            var3.setVisible(true);
            var3.moveToFront();
            var3.setSelected(true);
            this.requestFocus();
            var3.requestFocus();
            var3.textArea.requestFocus();
         } catch (Exception var6) {
         }
      }
   }

   protected void createFileWindow(Dim.SourceInfo var1, int var2) {
      boolean var3 = true;
      String var4 = var1.url();
      FileWindow var5 = new FileWindow(this, var1);
      this.fileWindows.put(var4, var5);
      if (var2 != -1) {
         if (this.currentWindow != null) {
            this.currentWindow.setPosition(-1);
         }

         try {
            var5.setPosition(var5.textArea.getLineStartOffset(var2 - 1));
         } catch (BadLocationException var10) {
            try {
               var5.setPosition(var5.textArea.getLineStartOffset(0));
            } catch (BadLocationException var9) {
               var5.setPosition(-1);
            }
         }
      }

      this.desk.add(var5);
      if (var2 != -1) {
         this.currentWindow = var5;
      }

      this.menubar.addFile(var4);
      var5.setVisible(true);
      if (var3) {
         try {
            var5.setMaximum(true);
            var5.setSelected(true);
            var5.moveToFront();
         } catch (Exception var8) {
         }
      }
   }

   protected boolean updateFileWindow(Dim.SourceInfo var1) {
      String var2 = var1.url();
      FileWindow var3 = this.getFileWindow(var2);
      if (var3 != null) {
         var3.updateText(var1);
         var3.show();
         return true;
      } else {
         return false;
      }
   }

   private void setFilePosition(FileWindow var1, int var2) {
      boolean var3 = true;
      FileTextArea var4 = var1.textArea;

      try {
         if (var2 == -1) {
            var1.setPosition(-1);
            if (this.currentWindow == var1) {
               this.currentWindow = null;
            }
         } else {
            int var5 = var4.getLineStartOffset(var2 - 1);
            if (this.currentWindow != null && this.currentWindow != var1) {
               this.currentWindow.setPosition(-1);
            }

            var1.setPosition(var5);
            this.currentWindow = var1;
         }
      } catch (BadLocationException var7) {
      }

      if (var3) {
         if (var1.isIcon()) {
            this.desk.getDesktopManager().deiconifyFrame(var1);
         }

         this.desk.getDesktopManager().activateFrame(var1);

         try {
            var1.show();
            var1.toFront();
            var1.setSelected(true);
         } catch (Exception var6) {
         }
      }
   }

   void enterInterruptImpl(Dim.StackFrame var1, String var2, String var3) {
      this.statusBar.setText("Thread: " + var2);
      this.showStopLine(var1);
      if (var3 != null) {
         MessageDialogWrapper.showMessageDialog(this, var3, "Exception in Script", 0);
      }

      this.updateEnabled(true);
      Dim.ContextData var4 = var1.contextData();
      JComboBox var5 = this.context.context;
      List var6 = this.context.toolTips;
      this.context.disableUpdate();
      int var7 = var4.frameCount();
      var5.removeAllItems();
      var5.setSelectedItem(null);
      var6.clear();

      for (int var8 = 0; var8 < var7; var8++) {
         Dim.StackFrame var9 = var4.getFrame(var8);
         String var10 = var9.getUrl();
         int var11 = var9.getLineNumber();
         String var12 = var10;
         if (var10.length() > 20) {
            var12 = "..." + var10.substring(var10.length() - 17);
         }

         String var13 = "\"" + var12 + "\", line " + var11;
         var5.insertItemAt(var13, var8);
         var13 = "\"" + var10 + "\", line " + var11;
         var6.add(var13);
      }

      this.context.enableUpdate();
      var5.setSelectedIndex(0);
      var5.setMinimumSize(new Dimension(50, var5.getMinimumSize().height));
   }

   private JMenu getWindowMenu() {
      return this.menubar.getMenu(3);
   }

   private String chooseFile(String var1) {
      this.dlg.setDialogTitle(var1);
      File var2 = null;
      String var3 = SecurityUtilities.getSystemProperty("user.dir");
      if (var3 != null) {
         var2 = new File(var3);
      }

      if (var2 != null) {
         this.dlg.setCurrentDirectory(var2);
      }

      int var4 = this.dlg.showOpenDialog(this);
      if (var4 == 0) {
         try {
            String var5 = this.dlg.getSelectedFile().getCanonicalPath();
            var2 = this.dlg.getSelectedFile().getParentFile();
            Properties var6 = System.getProperties();
            var6.put("user.dir", var2.getPath());
            System.setProperties(var6);
            return var5;
         } catch (IOException var7) {
         } catch (SecurityException var8) {
         }
      }

      return null;
   }

   private JInternalFrame getSelectedFrame() {
      JInternalFrame[] var1 = this.desk.getAllFrames();

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2].isShowing()) {
            return var1[var2];
         }
      }

      return var1[var1.length - 1];
   }

   private void updateEnabled(boolean var1) {
      ((Menubar)this.getJMenuBar()).updateEnabled(var1);
      int var2 = 0;

      for (int var3 = this.toolBar.getComponentCount(); var2 < var3; var2++) {
         boolean var4;
         if (var2 == 0) {
            var4 = !var1;
         } else {
            var4 = var1;
         }

         this.toolBar.getComponent(var2).setEnabled(var4);
      }

      if (var1) {
         this.toolBar.setEnabled(true);
         var2 = this.getExtendedState();
         if (var2 == 1) {
            this.setExtendedState(0);
         }

         this.toFront();
         this.context.setEnabled(true);
      } else {
         if (this.currentWindow != null) {
            this.currentWindow.setPosition(-1);
         }

         this.context.setEnabled(false);
      }
   }

   static void setResizeWeight(JSplitPane var0, double var1) {
      try {
         Method var3 = JSplitPane.class.getMethod("setResizeWeight", double.class);
         var3.invoke(var0, var1);
      } catch (NoSuchMethodException var4) {
      } catch (IllegalAccessException var5) {
      } catch (InvocationTargetException var6) {
      }
   }

   private String readFile(String var1) {
      String var2;
      try (FileReader var3 = new FileReader(var1)) {
         var2 = Kit.readReader(var3);
      } catch (IOException var16) {
         MessageDialogWrapper.showMessageDialog(this, var16.getMessage(), "Error reading " + var1, 0);
         var2 = null;
      }

      return var2;
   }

   @Override
   public void updateSourceText(Dim.SourceInfo var1) {
      RunProxy var2 = new RunProxy(this, 3);
      var2.sourceInfo = var1;
      SwingUtilities.invokeLater(var2);
   }

   @Override
   public void enterInterrupt(Dim.StackFrame var1, String var2, String var3) {
      if (SwingUtilities.isEventDispatchThread()) {
         this.enterInterruptImpl(var1, var2, var3);
      } else {
         RunProxy var4 = new RunProxy(this, 4);
         var4.lastFrame = var1;
         var4.threadTitle = var2;
         var4.alertMessage = var3;
         SwingUtilities.invokeLater(var4);
      }
   }

   @Override
   public boolean isGuiEventThread() {
      return SwingUtilities.isEventDispatchThread();
   }

   @Override
   public void dispatchNextGuiEvent() throws InterruptedException {
      EventQueue var1 = this.awtEventQueue;
      if (var1 == null) {
         var1 = Toolkit.getDefaultToolkit().getSystemEventQueue();
         this.awtEventQueue = var1;
      }

      AWTEvent var2 = var1.getNextEvent();
      if (var2 instanceof ActiveEvent) {
         ((ActiveEvent)var2).dispatch();
      } else {
         Object var3 = var2.getSource();
         if (var3 instanceof Component) {
            Component var4 = (Component)var3;
            var4.dispatchEvent(var2);
         } else if (var3 instanceof MenuComponent) {
            ((MenuComponent)var3).dispatchEvent(var2);
         }
      }
   }

   public void actionPerformed(ActionEvent var1) {
      String var2 = var1.getActionCommand();
      byte var3 = -1;
      if (var2.equals("Cut") || var2.equals("Copy") || var2.equals("Paste")) {
         JInternalFrame var29 = this.getSelectedFrame();
         if (var29 != null && var29 instanceof ActionListener) {
            ((ActionListener)var29).actionPerformed(var1);
         }
      } else if (var2.equals("Step Over")) {
         var3 = 0;
      } else if (var2.equals("Step Into")) {
         var3 = 1;
      } else if (var2.equals("Step Out")) {
         var3 = 2;
      } else if (var2.equals("Go")) {
         var3 = 3;
      } else if (var2.equals("Break")) {
         this.dim.setBreak();
      } else if (var2.equals("Exit")) {
         this.exit();
      } else if (var2.equals("Open")) {
         String var4 = this.chooseFile("Select a file to compile");
         if (var4 != null) {
            String var5 = this.readFile(var4);
            if (var5 != null) {
               RunProxy var6 = new RunProxy(this, 1);
               var6.fileName = var4;
               var6.text = var5;
               new Thread(var6).start();
            }
         }
      } else if (var2.equals("Load")) {
         String var22 = this.chooseFile("Select a file to execute");
         if (var22 != null) {
            String var30 = this.readFile(var22);
            if (var30 != null) {
               RunProxy var35 = new RunProxy(this, 2);
               var35.fileName = var22;
               var35.text = var30;
               new Thread(var35).start();
            }
         }
      } else if (var2.equals("More Windows...")) {
         MoreWindows var23 = new MoreWindows(this, this.fileWindows, "Window", "Files");
         var23.showDialog(this);
      } else if (var2.equals("Console")) {
         if (this.console.isIcon()) {
            this.desk.getDesktopManager().deiconifyFrame(this.console);
         }

         this.console.show();
         this.desk.getDesktopManager().activateFrame(this.console);
         this.console.consoleTextArea.requestFocus();
      } else if (!var2.equals("Cut") && !var2.equals("Copy") && !var2.equals("Paste")) {
         if (var2.equals("Go to function...")) {
            FindFunction var24 = new FindFunction(this, "Go to function", "Function");
            var24.showDialog(this);
         } else if (var2.equals("Go to line...")) {
            String var25 = (String)JOptionPane.showInputDialog(this, "Line number", "Go to line...", 3, null, null, null);
            if (var25 == null || var25.trim().length() == 0) {
               return;
            }

            try {
               int var31 = Integer.parseInt(var25);
               this.showFileWindow(null, var31);
            } catch (NumberFormatException var21) {
            }
         } else if (var2.equals("Tile")) {
            JInternalFrame[] var26 = this.desk.getAllFrames();
            int var32 = var26.length;
            int var7;
            int var36 = var7 = (int)Math.sqrt(var32);
            if (var36 * var7 < var32) {
               if (var36 * ++var7 < var32) {
                  var36++;
               }
            }

            Dimension var8 = this.desk.getSize();
            int var9 = var8.width / var7;
            int var10 = var8.height / var36;
            int var11 = 0;
            int var12 = 0;

            for (int var13 = 0; var13 < var36; var13++) {
               for (int var14 = 0; var14 < var7; var14++) {
                  int var15 = var13 * var7 + var14;
                  if (var15 >= var26.length) {
                     break;
                  }

                  JInternalFrame var16 = var26[var15];

                  try {
                     var16.setIcon(false);
                     var16.setMaximum(false);
                  } catch (Exception var20) {
                  }

                  this.desk.getDesktopManager().setBoundsForFrame(var16, var11, var12, var9, var10);
                  var11 += var9;
               }

               var12 += var10;
               var11 = 0;
            }
         } else if (var2.equals("Cascade")) {
            JInternalFrame[] var27 = this.desk.getAllFrames();
            int var33 = var27.length;
            int var38 = 0;
            int var37 = 0;
            int var40 = this.desk.getHeight();
            int var42 = var40 / var33;
            if (var42 > 30) {
               var42 = 30;
            }

            for (int var43 = var33 - 1; var43 >= 0; var38 += var42) {
               JInternalFrame var44 = var27[var43];

               try {
                  var44.setIcon(false);
                  var44.setMaximum(false);
               } catch (Exception var19) {
               }

               Dimension var45 = var44.getPreferredSize();
               int var39 = var45.width;
               var40 = var45.height;
               this.desk.getDesktopManager().setBoundsForFrame(var44, var37, var38, var39, var40);
               var43--;
               var37 += var42;
            }
         } else {
            FileWindow var28 = this.getFileWindow(var2);
            if (var28 != null) {
               FileWindow var34 = var28;

               try {
                  if (var34.isIcon()) {
                     var34.setIcon(false);
                  }

                  var34.setVisible(true);
                  var34.moveToFront();
                  var34.setSelected(true);
               } catch (Exception var18) {
               }
            }
         }
      }

      if (var3 != -1) {
         this.updateEnabled(false);
         this.dim.setReturnValue(var3);
      }
   }
}
