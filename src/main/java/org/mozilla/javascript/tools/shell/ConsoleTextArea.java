package org.mozilla.javascript.tools.shell;

import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTextArea;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.Segment;

public class ConsoleTextArea extends JTextArea implements KeyListener, DocumentListener {
   static final long serialVersionUID = 8557083244830872961L;
   private ConsoleWriter console1;
   private ConsoleWriter console2;
   private PrintStream out;
   private PrintStream err;
   private PrintWriter inPipe;
   private PipedInputStream in;
   private List<String> history;
   private int historyIndex = -1;
   private int outputMark = 0;

   @Override
   public void select(int var1, int var2) {
      this.requestFocus();
      super.select(var1, var2);
   }

   public ConsoleTextArea(String[] var1) {
      this.history = new ArrayList<>();
      this.console1 = new ConsoleWriter(this);
      this.console2 = new ConsoleWriter(this);
      this.out = new PrintStream(this.console1, true);
      this.err = new PrintStream(this.console2, true);
      PipedOutputStream var2 = new PipedOutputStream();
      this.inPipe = new PrintWriter(var2);
      this.in = new PipedInputStream();

      try {
         var2.connect(this.in);
      } catch (IOException var4) {
         var4.printStackTrace();
      }

      this.getDocument().addDocumentListener(this);
      this.addKeyListener(this);
      this.setLineWrap(true);
      this.setFont(new Font("Monospaced", 0, 12));
   }

   synchronized void returnPressed() {
      Document var1 = this.getDocument();
      int var2 = var1.getLength();
      Segment var3 = new Segment();

      try {
         var1.getText(this.outputMark, var2 - this.outputMark, var3);
      } catch (BadLocationException var5) {
         var5.printStackTrace();
      }

      if (var3.count > 0) {
         this.history.add(var3.toString());
      }

      this.historyIndex = this.history.size();
      this.inPipe.write(var3.array, var3.offset, var3.count);
      this.append("\n");
      this.outputMark = var1.getLength();
      this.inPipe.write("\n");
      this.inPipe.flush();
      this.console1.flush();
   }

   public void eval(String var1) {
      this.inPipe.write(var1);
      this.inPipe.write("\n");
      this.inPipe.flush();
      this.console1.flush();
   }

   @Override
   public void keyPressed(KeyEvent var1) {
      int var2 = var1.getKeyCode();
      if (var2 == 8 || var2 == 37) {
         if (this.outputMark == this.getCaretPosition()) {
            var1.consume();
         }
      } else if (var2 == 36) {
         int var3 = this.getCaretPosition();
         if (var3 == this.outputMark) {
            var1.consume();
         } else if (var3 > this.outputMark && !var1.isControlDown()) {
            if (var1.isShiftDown()) {
               this.moveCaretPosition(this.outputMark);
            } else {
               this.setCaretPosition(this.outputMark);
            }

            var1.consume();
         }
      } else if (var2 == 10) {
         this.returnPressed();
         var1.consume();
      } else if (var2 == 38) {
         this.historyIndex--;
         if (this.historyIndex >= 0) {
            if (this.historyIndex >= this.history.size()) {
               this.historyIndex = this.history.size() - 1;
            }

            if (this.historyIndex >= 0) {
               String var6 = this.history.get(this.historyIndex);
               int var4 = this.getDocument().getLength();
               this.replaceRange(var6, this.outputMark, var4);
               int var5 = this.outputMark + var6.length();
               this.select(var5, var5);
            } else {
               this.historyIndex++;
            }
         } else {
            this.historyIndex++;
         }

         var1.consume();
      } else if (var2 == 40) {
         int var7 = this.outputMark;
         if (this.history.size() > 0) {
            this.historyIndex++;
            if (this.historyIndex < 0) {
               this.historyIndex = 0;
            }

            int var8 = this.getDocument().getLength();
            if (this.historyIndex < this.history.size()) {
               String var9 = this.history.get(this.historyIndex);
               this.replaceRange(var9, this.outputMark, var8);
               var7 = this.outputMark + var9.length();
            } else {
               this.historyIndex = this.history.size();
               this.replaceRange("", this.outputMark, var8);
            }
         }

         this.select(var7, var7);
         var1.consume();
      }
   }

   @Override
   public void keyTyped(KeyEvent var1) {
      char var2 = var1.getKeyChar();
      if (var2 == '\b') {
         if (this.outputMark == this.getCaretPosition()) {
            var1.consume();
         }
      } else if (this.getCaretPosition() < this.outputMark) {
         this.setCaretPosition(this.outputMark);
      }
   }

   @Override
   public synchronized void keyReleased(KeyEvent var1) {
   }

   public synchronized void write(String var1) {
      this.insert(var1, this.outputMark);
      int var2 = var1.length();
      this.outputMark += var2;
      this.select(this.outputMark, this.outputMark);
   }

   @Override
   public synchronized void insertUpdate(DocumentEvent var1) {
      int var2 = var1.getLength();
      int var3 = var1.getOffset();
      if (this.outputMark > var3) {
         this.outputMark += var2;
      }
   }

   @Override
   public synchronized void removeUpdate(DocumentEvent var1) {
      int var2 = var1.getLength();
      int var3 = var1.getOffset();
      if (this.outputMark > var3) {
         if (this.outputMark >= var3 + var2) {
            this.outputMark -= var2;
         } else {
            this.outputMark = var3;
         }
      }
   }

   public synchronized void postUpdateUI() {
      this.requestFocus();
      this.setCaret(this.getCaret());
      this.select(this.outputMark, this.outputMark);
   }

   @Override
   public synchronized void changedUpdate(DocumentEvent var1) {
   }

   public InputStream getIn() {
      return this.in;
   }

   public PrintStream getOut() {
      return this.out;
   }

   public PrintStream getErr() {
      return this.err;
   }
}
