package org.mozilla.javascript.tools.debugger;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JPanel;
import javax.swing.text.BadLocationException;

class FileHeader extends JPanel implements MouseListener {
   private static final long serialVersionUID = -2858905404778259127L;
   private int pressLine = -1;
   private FileWindow fileWindow;

   public FileHeader(FileWindow var1) {
      this.fileWindow = var1;
      this.addMouseListener(this);
      this.update();
   }

   public void update() {
      FileTextArea var1 = this.fileWindow.textArea;
      Font var2 = var1.getFont();
      this.setFont(var2);
      FontMetrics var3 = this.getFontMetrics(var2);
      int var4 = var3.getHeight();
      int var5 = var1.getLineCount() + 1;
      String var6 = Integer.toString(var5);
      if (var6.length() < 2) {
         var6 = "99";
      }

      Dimension var7 = new Dimension();
      var7.width = var3.stringWidth(var6) + 16;
      var7.height = var5 * var4 + 100;
      this.setPreferredSize(var7);
      this.setSize(var7);
   }

   @Override
   public void paint(Graphics var1) {
      super.paint(var1);
      FileTextArea var2 = this.fileWindow.textArea;
      Font var3 = var2.getFont();
      var1.setFont(var3);
      FontMetrics var4 = this.getFontMetrics(var3);
      Rectangle var5 = var1.getClipBounds();
      var1.setColor(this.getBackground());
      var1.fillRect(var5.x, var5.y, var5.width, var5.height);
      int var6 = var4.getMaxAscent();
      int var7 = var4.getHeight();
      int var8 = var2.getLineCount() + 1;
      String var9 = Integer.toString(var8);
      if (var9.length() < 2) {
         var9 = "99";
      }

      int var10 = var5.y / var7;
      int var11 = (var5.y + var5.height) / var7 + 1;
      int var12 = this.getWidth();
      if (var11 > var8) {
         var11 = var8;
      }

      for (int var13 = var10; var13 < var11; var13++) {
         int var15 = -2;

         try {
            var15 = var2.getLineStartOffset(var13);
         } catch (BadLocationException var22) {
         }

         boolean var16 = this.fileWindow.isBreakPoint(var13 + 1);
         String var14 = Integer.toString(var13 + 1) + " ";
         int var17 = var13 * var7;
         var1.setColor(Color.blue);
         var1.drawString(var14, 0, var17 + var6);
         int var18 = var12 - var6;
         if (var16) {
            var1.setColor(new Color(128, 0, 0));
            int var19 = var17 + var6 - 9;
            var1.fillOval(var18, var19, 9, 9);
            var1.drawOval(var18, var19, 8, 8);
            var1.drawOval(var18, var19, 9, 9);
         }

         if (var15 == this.fileWindow.currentPos) {
            Polygon var27 = new Polygon();
            int var20 = var18;
            var17 += var6 - 10;
            int var21 = var17;
            var27.addPoint(var20, var21 + 3);
            var27.addPoint(var20 + 5, var21 + 3);

            for (int var25 = var20 + 5; var25 <= var20 + 10; var17++) {
               var27.addPoint(var25, var17);
               var25++;
            }

            for (int var26 = var20 + 9; var26 >= var20 + 5; var17++) {
               var27.addPoint(var26, var17);
               var26--;
            }

            var27.addPoint(var20 + 5, var21 + 7);
            var27.addPoint(var20, var21 + 7);
            var1.setColor(Color.yellow);
            var1.fillPolygon(var27);
            var1.setColor(Color.black);
            var1.drawPolygon(var27);
         }
      }
   }

   @Override
   public void mouseEntered(MouseEvent var1) {
   }

   @Override
   public void mousePressed(MouseEvent var1) {
      Font var2 = this.fileWindow.textArea.getFont();
      FontMetrics var3 = this.getFontMetrics(var2);
      int var4 = var3.getHeight();
      this.pressLine = var1.getY() / var4;
   }

   @Override
   public void mouseClicked(MouseEvent var1) {
   }

   @Override
   public void mouseExited(MouseEvent var1) {
   }

   @Override
   public void mouseReleased(MouseEvent var1) {
      if (var1.getComponent() == this && var1.getButton() == 1) {
         int var2 = var1.getY();
         Font var3 = this.fileWindow.textArea.getFont();
         FontMetrics var4 = this.getFontMetrics(var3);
         int var5 = var4.getHeight();
         int var6 = var2 / var5;
         if (var6 == this.pressLine) {
            this.fileWindow.toggleBreakPoint(var6 + 1);
         } else {
            this.pressLine = -1;
         }
      }
   }
}
