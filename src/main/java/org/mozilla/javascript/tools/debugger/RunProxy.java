package org.mozilla.javascript.tools.debugger;

class RunProxy implements Runnable {
   static final int OPEN_FILE = 1;
   static final int LOAD_FILE = 2;
   static final int UPDATE_SOURCE_TEXT = 3;
   static final int ENTER_INTERRUPT = 4;
   private SwingGui debugGui;
   private int type;
   String fileName;
   String text;
   Dim.SourceInfo sourceInfo;
   Dim.StackFrame lastFrame;
   String threadTitle;
   String alertMessage;

   public RunProxy(SwingGui var1, int var2) {
      this.debugGui = var1;
      this.type = var2;
   }

   @Override
   public void run() {
      switch (this.type) {
         case 1:
            try {
               this.debugGui.dim.compileScript(this.fileName, this.text);
            } catch (RuntimeException var3) {
               MessageDialogWrapper.showMessageDialog(this.debugGui, var3.getMessage(), "Error Compiling " + this.fileName, 0);
            }
            break;
         case 2:
            try {
               this.debugGui.dim.evalScript(this.fileName, this.text);
            } catch (RuntimeException var2) {
               MessageDialogWrapper.showMessageDialog(this.debugGui, var2.getMessage(), "Run error for " + this.fileName, 0);
            }
            break;
         case 3:
            String var1 = this.sourceInfo.url();
            if (!this.debugGui.updateFileWindow(this.sourceInfo) && !var1.equals("<stdin>")) {
               this.debugGui.createFileWindow(this.sourceInfo, -1);
            }
            break;
         case 4:
            this.debugGui.enterInterruptImpl(this.lastFrame, this.threadTitle, this.alertMessage);
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(this.type));
      }
   }
}
