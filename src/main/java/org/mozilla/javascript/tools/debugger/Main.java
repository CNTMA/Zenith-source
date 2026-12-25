package org.mozilla.javascript.tools.debugger;

import java.awt.Dimension;
import java.io.InputStream;
import java.io.PrintStream;
import javax.swing.JFrame;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.tools.shell.Global;

public class Main {
   private Dim dim = new Dim();
   private SwingGui debugGui;

   public Main(String var1) {
      this.debugGui = new SwingGui(this.dim, var1);
   }

   public JFrame getDebugFrame() {
      return this.debugGui;
   }

   public void doBreak() {
      this.dim.setBreak();
   }

   public void setBreakOnExceptions(boolean var1) {
      this.dim.setBreakOnExceptions(var1);
      this.debugGui.getMenubar().getBreakOnExceptions().setSelected(var1);
   }

   public void setBreakOnEnter(boolean var1) {
      this.dim.setBreakOnEnter(var1);
      this.debugGui.getMenubar().getBreakOnEnter().setSelected(var1);
   }

   public void setBreakOnReturn(boolean var1) {
      this.dim.setBreakOnReturn(var1);
      this.debugGui.getMenubar().getBreakOnReturn().setSelected(var1);
   }

   public void clearAllBreakpoints() {
      this.dim.clearAllBreakpoints();
   }

   public void go() {
      this.dim.go();
   }

   public void setScope(Scriptable var1) {
      this.setScopeProvider(Main.IProxy.newScopeProvider(var1));
   }

   public void setScopeProvider(ScopeProvider var1) {
      this.dim.setScopeProvider(var1);
   }

   public void setSourceProvider(SourceProvider var1) {
      this.dim.setSourceProvider(var1);
   }

   public void setExitAction(Runnable var1) {
      this.debugGui.setExitAction(var1);
   }

   public InputStream getIn() {
      return this.debugGui.getConsole().getIn();
   }

   public PrintStream getOut() {
      return this.debugGui.getConsole().getOut();
   }

   public PrintStream getErr() {
      return this.debugGui.getConsole().getErr();
   }

   public void pack() {
      this.debugGui.pack();
   }

   public void setSize(int var1, int var2) {
      this.debugGui.setSize(var1, var2);
   }

   public void setVisible(boolean var1) {
      this.debugGui.setVisible(var1);
   }

   public boolean isVisible() {
      return this.debugGui.isVisible();
   }

   public void dispose() {
      this.clearAllBreakpoints();
      this.dim.go();
      this.debugGui.dispose();
      this.dim = null;
   }

   public void attachTo(ContextFactory var1) {
      this.dim.attachTo(var1);
   }

   public void detach() {
      this.dim.detach();
   }

   public static void main(String[] var0) {
      Main var1 = new Main("Rhino JavaScript Debugger");
      var1.doBreak();
      var1.setExitAction(new Main.IProxy(1));
      System.setIn(var1.getIn());
      System.setOut(var1.getOut());
      System.setErr(var1.getErr());
      Global var2 = org.mozilla.javascript.tools.shell.Main.getGlobal();
      var2.setIn(var1.getIn());
      var2.setOut(var1.getOut());
      var2.setErr(var1.getErr());
      var1.attachTo(org.mozilla.javascript.tools.shell.Main.shellContextFactory);
      var1.setScope(var2);
      var1.pack();
      var1.setSize(600, 460);
      var1.setVisible(true);
      org.mozilla.javascript.tools.shell.Main.exec(var0);
   }

   public static Main mainEmbedded(String var0) {
      ContextFactory var1 = ContextFactory.getGlobal();
      Global var2 = new Global();
      var2.init(var1);
      return mainEmbedded(var1, var2, var0);
   }

   public static Main mainEmbedded(ContextFactory var0, Scriptable var1, String var2) {
      return mainEmbeddedImpl(var0, var1, var2);
   }

   public static Main mainEmbedded(ContextFactory var0, ScopeProvider var1, String var2) {
      return mainEmbeddedImpl(var0, var1, var2);
   }

   private static Main mainEmbeddedImpl(ContextFactory var0, Object var1, String var2) {
      if (var2 == null) {
         var2 = "Rhino JavaScript Debugger (embedded usage)";
      }

      Main var3 = new Main(var2);
      var3.doBreak();
      var3.setExitAction(new Main.IProxy(1));
      var3.attachTo(var0);
      if (var1 instanceof ScopeProvider) {
         var3.setScopeProvider((ScopeProvider)var1);
      } else {
         Scriptable var4 = (Scriptable)var1;
         if (var4 instanceof Global) {
            Global var5 = (Global)var4;
            var5.setIn(var3.getIn());
            var5.setOut(var3.getOut());
            var5.setErr(var3.getErr());
         }

         var3.setScope(var4);
      }

      var3.pack();
      var3.setSize(600, 460);
      var3.setVisible(true);
      return var3;
   }

   @Deprecated
   public void setSize(Dimension var1) {
      this.debugGui.setSize(var1.width, var1.height);
   }

   @Deprecated
   public void setOptimizationLevel(int var1) {
   }

   @Deprecated
   public void contextEntered(Context var1) {
      throw new IllegalStateException();
   }

   @Deprecated
   public void contextExited(Context var1) {
      throw new IllegalStateException();
   }

   @Deprecated
   public void contextCreated(Context var1) {
      throw new IllegalStateException();
   }

   @Deprecated
   public void contextReleased(Context var1) {
      throw new IllegalStateException();
   }

   private static class IProxy implements Runnable, ScopeProvider {
      public static final int EXIT_ACTION = 1;
      public static final int SCOPE_PROVIDER = 2;
      private final int type;
      private Scriptable scope;

      public IProxy(int var1) {
         this.type = var1;
      }

      public static ScopeProvider newScopeProvider(Scriptable var0) {
         Main.IProxy var1 = new Main.IProxy(2);
         var1.scope = var0;
         return var1;
      }

      @Override
      public void run() {
         if (this.type != 1) {
            Kit.codeBug();
         }

         System.exit(0);
      }

      @Override
      public Scriptable getScope() {
         if (this.type != 2) {
            Kit.codeBug();
         }

         if (this.scope == null) {
            Kit.codeBug();
         }

         return this.scope;
      }
   }
}
