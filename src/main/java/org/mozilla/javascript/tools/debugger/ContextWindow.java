package org.mozilla.javascript.tools.debugger;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.ContainerEvent;
import java.awt.event.ContainerListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JToolBar;

class ContextWindow extends JPanel implements ActionListener {
   private static final long serialVersionUID = 2306040975490228051L;
   private SwingGui debugGui;
   JComboBox<String> context;
   List<String> toolTips;
   private JTabbedPane tabs;
   private JTabbedPane tabs2;
   private MyTreeTable thisTable;
   private MyTreeTable localsTable;
   private MyTableModel tableModel;
   private Evaluator evaluator;
   private EvalTextArea cmdLine;
   JSplitPane split;
   private boolean enabled;

   public ContextWindow(final SwingGui var1) {
      this.debugGui = var1;
      this.enabled = false;
      JPanel var2 = new JPanel();
      JToolBar var3 = new JToolBar();
      var3.setName("Variables");
      var3.setLayout(new GridLayout());
      var3.add(var2);
      JPanel var4 = new JPanel();
      var4.setLayout(new GridLayout());
      JPanel var5 = new JPanel();
      var5.setLayout(new GridLayout());
      var4.add(var3);
      JLabel var6 = new JLabel("Context:");
      this.context = new JComboBox<>();
      this.context.setLightWeightPopupEnabled(false);
      this.toolTips = Collections.synchronizedList(new ArrayList<>());
      var6.setBorder(this.context.getBorder());
      this.context.addActionListener(this);
      this.context.setActionCommand("ContextSwitch");
      GridBagLayout var7 = new GridBagLayout();
      var2.setLayout(var7);
      GridBagConstraints var8 = new GridBagConstraints();
      var8.insets.left = 5;
      var8.anchor = 17;
      var8.ipadx = 5;
      var7.setConstraints(var6, var8);
      var2.add(var6);
      GridBagConstraints var9 = new GridBagConstraints();
      var9.gridwidth = 0;
      var9.fill = 2;
      var9.anchor = 17;
      var7.setConstraints(this.context, var9);
      var2.add(this.context);
      this.tabs = new JTabbedPane(3);
      this.tabs.setPreferredSize(new Dimension(500, 300));
      this.thisTable = new MyTreeTable(new VariableModel());
      JScrollPane var10 = new JScrollPane(this.thisTable);
      var10.getViewport().setViewSize(new Dimension(5, 2));
      this.tabs.add("this", var10);
      this.localsTable = new MyTreeTable(new VariableModel());
      this.localsTable.setAutoResizeMode(4);
      this.localsTable.setPreferredSize(null);
      var10 = new JScrollPane(this.localsTable);
      this.tabs.add("Locals", var10);
      var9.weightx = var9.weighty = 1.0;
      var9.gridheight = 0;
      var9.fill = 1;
      var9.anchor = 17;
      var7.setConstraints(this.tabs, var9);
      var2.add(this.tabs);
      this.evaluator = new Evaluator(var1);
      this.cmdLine = new EvalTextArea(var1);
      this.tableModel = this.evaluator.tableModel;
      var10 = new JScrollPane(this.evaluator);
      JToolBar var11 = new JToolBar();
      var11.setName("Evaluate");
      this.tabs2 = new JTabbedPane(3);
      this.tabs2.add("Watch", var10);
      this.tabs2.add("Evaluate", new JScrollPane(this.cmdLine));
      this.tabs2.setPreferredSize(new Dimension(500, 300));
      var11.setLayout(new GridLayout());
      var11.add(this.tabs2);
      var5.add(var11);
      this.evaluator.setAutoResizeMode(4);
      this.split = new JSplitPane(1, var4, var5);
      this.split.setOneTouchExpandable(true);
      SwingGui.setResizeWeight(this.split, 0.5);
      this.setLayout(new BorderLayout());
      this.add(this.split, "Center");
      final JToolBar var12 = var3;
      final JToolBar var13 = var11;
      final JPanel var14 = var4;
      final JPanel var15 = var5;
      final JSplitPane var16 = this.split;
      final ContextWindow var17 = this;
      ComponentListener var18 = new ComponentListener() {
         boolean t2Docked = true;

         void check(Component var1x) {
            Container var2x = var17.getParent();
            if (var2x != null) {
               Container var3x = var12.getParent();
               boolean var4x = true;
               boolean var5x = true;
               boolean var6x = false;
               if (var3x != null) {
                  if (var3x == var14) {
                     var4x = true;
                  } else {
                     while (!(var3x instanceof JFrame)) {
                        var3x = var3x.getParent();
                     }

                     JFrame var7x = (JFrame)var3x;
                     var1.addTopLevel("Variables", var7x);
                     if (!var7x.isResizable()) {
                        var7x.setResizable(true);
                        var7x.setDefaultCloseOperation(0);
                        final WindowListener[] var8x = var7x.getListeners(WindowListener.class);
                        var7x.removeWindowListener(var8x[0]);
                        var7x.addWindowListener(new WindowAdapter() {
                           @Override
                           public void windowClosing(WindowEvent var1x) {
                              ContextWindow.this.context.hidePopup();
                              var8[0].windowClosing(var1x);
                           }
                        });
                     }

                     var4x = false;
                  }
               }

               var3x = var13.getParent();
               if (var3x != null) {
                  if (var3x == var15) {
                     var5x = true;
                  } else {
                     while (!(var3x instanceof JFrame)) {
                        var3x = var3x.getParent();
                     }

                     JFrame var10x = (JFrame)var3x;
                     var1.addTopLevel("Evaluate", var10x);
                     var10x.setResizable(true);
                     var5x = false;
                  }
               }

               if (!var4x || !this.t2Docked || !var5x || !this.t2Docked) {
                  this.t2Docked = var5x;
                  JSplitPane var11x = (JSplitPane)var2x;
                  if (var4x) {
                     if (var5x) {
                        var16.setDividerLocation(0.5);
                     } else {
                        var16.setDividerLocation(1.0);
                     }

                     if (var6x) {
                        var11x.setDividerLocation(0.66);
                     }
                  } else if (var5x) {
                     var16.setDividerLocation(0.0);
                     var11x.setDividerLocation(0.66);
                  } else {
                     var11x.setDividerLocation(1.0);
                  }
               }
            }
         }

         @Override
         public void componentHidden(ComponentEvent var1x) {
            this.check(var1x.getComponent());
         }

         @Override
         public void componentMoved(ComponentEvent var1x) {
            this.check(var1x.getComponent());
         }

         @Override
         public void componentResized(ComponentEvent var1x) {
            this.check(var1x.getComponent());
         }

         @Override
         public void componentShown(ComponentEvent var1x) {
            this.check(var1x.getComponent());
         }
      };
      var4.addContainerListener(new ContainerListener() {
         @Override
         public void componentAdded(ContainerEvent var1) {
            Container var2x = var17.getParent();
            JSplitPane var3x = (JSplitPane)var2x;
            if (var1.getChild() == var12) {
               if (var13.getParent() == var15) {
                  var16.setDividerLocation(0.5);
               } else {
                  var16.setDividerLocation(1.0);
               }

               var3x.setDividerLocation(0.66);
            }
         }

         @Override
         public void componentRemoved(ContainerEvent var1) {
            Container var2x = var17.getParent();
            JSplitPane var3x = (JSplitPane)var2x;
            if (var1.getChild() == var12) {
               if (var13.getParent() == var15) {
                  var16.setDividerLocation(0.0);
                  var3x.setDividerLocation(0.66);
               } else {
                  var3x.setDividerLocation(1.0);
               }
            }
         }
      });
      var3.addComponentListener(var18);
      var11.addComponentListener(var18);
      this.setEnabled(false);
   }

   @Override
   public void setEnabled(boolean var1) {
      this.context.setEnabled(var1);
      this.thisTable.setEnabled(var1);
      this.localsTable.setEnabled(var1);
      this.evaluator.setEnabled(var1);
      this.cmdLine.setEnabled(var1);
   }

   public void disableUpdate() {
      this.enabled = false;
   }

   public void enableUpdate() {
      this.enabled = true;
   }

   @Override
   public void actionPerformed(ActionEvent var1) {
      if (this.enabled) {
         if (var1.getActionCommand().equals("ContextSwitch")) {
            Dim.ContextData var2 = this.debugGui.dim.currentContextData();
            if (var2 == null) {
               return;
            }

            int var3 = this.context.getSelectedIndex();
            this.context.setToolTipText(this.toolTips.get(var3));
            int var4 = var2.frameCount();
            if (var3 >= var4) {
               return;
            }

            Dim.StackFrame var5 = var2.getFrame(var3);
            Object var6 = var5.scope();
            Object var7 = var5.thisObj();
            this.thisTable.resetTree(new VariableModel(this.debugGui.dim, var7));
            VariableModel var8;
            if (var6 != var7) {
               var8 = new VariableModel(this.debugGui.dim, var6);
            } else {
               var8 = new VariableModel();
            }

            this.localsTable.resetTree(var8);
            this.debugGui.dim.contextSwitch(var3);
            this.debugGui.showStopLine(var5);
            this.tableModel.updateModel();
         }
      }
   }
}
