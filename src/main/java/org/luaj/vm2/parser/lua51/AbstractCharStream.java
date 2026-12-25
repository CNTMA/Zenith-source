package org.luaj.vm2.parser.lua51;

import java.io.IOException;

public abstract class AbstractCharStream implements CharStream {
   public static final int DEFAULT_BUF_SIZE = 4096;
   private int m_nTabSize = 1;
   protected char[] buffer;
   protected int bufsize;
   protected int bufpos;
   protected int available;
   protected int tokenBegin;
   protected int inBuf;
   protected int maxNextCharInd;
   private int[] m_aBufLine;
   private int[] m_aBufColumn;
   private int m_nLineNo;
   private int m_nColumnNo;
   private boolean m_bPrevCharIsCR;
   private boolean m_bPrevCharIsLF;
   private boolean m_bTrackLineColumn = true;

   static final int hexval(char var0) throws IOException {
      switch (var0) {
         case '0':
            return 0;
         case '1':
            return 1;
         case '2':
            return 2;
         case '3':
            return 3;
         case '4':
            return 4;
         case '5':
            return 5;
         case '6':
            return 6;
         case '7':
            return 7;
         case '8':
            return 8;
         case '9':
            return 9;
         case ':':
         case ';':
         case '<':
         case '=':
         case '>':
         case '?':
         case '@':
         case 'G':
         case 'H':
         case 'I':
         case 'J':
         case 'K':
         case 'L':
         case 'M':
         case 'N':
         case 'O':
         case 'P':
         case 'Q':
         case 'R':
         case 'S':
         case 'T':
         case 'U':
         case 'V':
         case 'W':
         case 'X':
         case 'Y':
         case 'Z':
         case '[':
         case '\\':
         case ']':
         case '^':
         case '_':
         case '`':
         default:
            throw new IOException("Invalid hex char '" + var0 + "' (=" + var0 + ") provided!");
         case 'A':
         case 'a':
            return 10;
         case 'B':
         case 'b':
            return 11;
         case 'C':
         case 'c':
            return 12;
         case 'D':
         case 'd':
            return 13;
         case 'E':
         case 'e':
            return 14;
         case 'F':
         case 'f':
            return 15;
      }
   }

   public AbstractCharStream(int var1, int var2, int var3) {
      this.reInit(var1, var2, var3);
   }

   public final void reInit(int var1, int var2, int var3) {
      this.m_nLineNo = var1;
      this.m_nColumnNo = var2 - 1;
      this.m_bPrevCharIsCR = false;
      this.m_bPrevCharIsLF = false;
      if (this.buffer == null || var3 != this.buffer.length) {
         this.bufsize = var3;
         this.available = var3;
         this.buffer = new char[var3];
         this.m_aBufLine = new int[var3];
         this.m_aBufColumn = new int[var3];
      }

      this.maxNextCharInd = 0;
      this.inBuf = 0;
      this.tokenBegin = 0;
      this.bufpos = -1;
   }

   protected abstract int streamRead(char[] var1, int var2, int var3) throws IOException;

   protected abstract void streamClose() throws IOException;

   protected int getBufSizeAfterExpansion() {
      return this.bufsize * 2;
   }

   protected void expandBuff(boolean var1) {
      int var2 = this.getBufSizeAfterExpansion();
      char[] var3 = new char[var2];
      int[] var4 = new int[var2];
      int[] var5 = new int[var2];
      int var6 = this.bufsize - this.tokenBegin;
      if (var1) {
         System.arraycopy(this.buffer, this.tokenBegin, var3, 0, var6);
         System.arraycopy(this.buffer, 0, var3, var6, this.bufpos);
         this.buffer = var3;
         System.arraycopy(this.m_aBufLine, this.tokenBegin, var4, 0, var6);
         System.arraycopy(this.m_aBufLine, 0, var4, var6, this.bufpos);
         this.m_aBufLine = var4;
         System.arraycopy(this.m_aBufColumn, this.tokenBegin, var5, 0, var6);
         System.arraycopy(this.m_aBufColumn, 0, var5, var6, this.bufpos);
         this.m_aBufColumn = var5;
         this.bufpos += var6;
         this.maxNextCharInd = this.bufpos;
      } else {
         System.arraycopy(this.buffer, this.tokenBegin, var3, 0, var6);
         this.buffer = var3;
         System.arraycopy(this.m_aBufLine, this.tokenBegin, var4, 0, var6);
         this.m_aBufLine = var4;
         System.arraycopy(this.m_aBufColumn, this.tokenBegin, var5, 0, var6);
         this.m_aBufColumn = var5;
         this.bufpos = this.bufpos - this.tokenBegin;
         this.maxNextCharInd = this.bufpos;
      }

      this.bufsize = var2;
      this.available = var2;
      this.tokenBegin = 0;
   }

   protected final void internalAdjustBuffSize() {
      int var1 = this.bufsize / 2;
      if (this.available == this.bufsize) {
         if (this.tokenBegin < 0) {
            this.bufpos = 0;
            this.maxNextCharInd = 0;
         } else if (this.tokenBegin > var1) {
            this.bufpos = 0;
            this.maxNextCharInd = 0;
            this.available = this.tokenBegin;
         } else {
            this.expandBuff(false);
         }
      } else if (this.available > this.tokenBegin) {
         this.available = this.bufsize;
      } else if (this.tokenBegin - this.available < var1) {
         this.expandBuff(true);
      } else {
         this.available = this.tokenBegin;
      }
   }

   protected void fillBuff() throws IOException {
      if (this.maxNextCharInd == this.available) {
         this.internalAdjustBuffSize();
      }

      try {
         int var1 = this.streamRead(this.buffer, this.maxNextCharInd, this.available - this.maxNextCharInd);
         if (var1 == -1) {
            this.streamClose();
            throw new IOException("PGCC end of stream");
         }

         this.maxNextCharInd += var1;
      } catch (IOException var2) {
         this.bufpos--;
         this.backup(0);
         if (this.tokenBegin == -1) {
            this.tokenBegin = this.bufpos;
         }

         throw var2;
      }
   }

   protected final void internalSetBufLineColumn(int var1, int var2) {
      this.m_aBufLine[this.bufpos] = var1;
      this.m_aBufColumn[this.bufpos] = var2;
   }

   protected final void internalUpdateLineColumn(char var1) {
      this.m_nColumnNo++;
      if (this.m_bPrevCharIsLF) {
         this.m_bPrevCharIsLF = false;
         this.m_nColumnNo = 1;
         this.m_nLineNo++;
      } else if (this.m_bPrevCharIsCR) {
         this.m_bPrevCharIsCR = false;
         if (var1 == '\n') {
            this.m_bPrevCharIsLF = true;
         } else {
            this.m_nColumnNo = 1;
            this.m_nLineNo++;
         }
      }

      switch (var1) {
         case '\t':
            this.m_nColumnNo--;
            this.m_nColumnNo = this.m_nColumnNo + (this.m_nTabSize - this.m_nColumnNo % this.m_nTabSize);
            break;
         case '\n':
            this.m_bPrevCharIsLF = true;
         case '\u000b':
         case '\f':
         default:
            break;
         case '\r':
            this.m_bPrevCharIsCR = true;
      }

      this.internalSetBufLineColumn(this.m_nLineNo, this.m_nColumnNo);
   }

   @Override
   public char readChar() throws IOException {
      if (this.inBuf > 0) {
         this.inBuf--;
         this.bufpos++;
         if (this.bufpos == this.bufsize) {
            this.bufpos = 0;
         }

         return this.buffer[this.bufpos];
      } else {
         this.bufpos++;
         if (this.bufpos >= this.maxNextCharInd) {
            this.fillBuff();
         }

         char var1 = this.buffer[this.bufpos];
         if (this.m_bTrackLineColumn) {
            this.internalUpdateLineColumn(var1);
         }

         return var1;
      }
   }

   @Override
   public char beginToken() throws IOException {
      this.tokenBegin = -1;
      char var1 = this.readChar();
      this.tokenBegin = this.bufpos;
      return var1;
   }

   @Override
   public int getBeginColumn() {
      return this.m_aBufColumn[this.tokenBegin];
   }

   @Override
   public int getBeginLine() {
      return this.m_aBufLine[this.tokenBegin];
   }

   @Override
   public int getEndColumn() {
      return this.m_aBufColumn[this.bufpos];
   }

   @Override
   public int getEndLine() {
      return this.m_aBufLine[this.bufpos];
   }

   @Override
   public void backup(int var1) {
      if (var1 > this.bufsize) {
         throw new IllegalStateException("Cannot back " + var1 + " chars which is larger than the internal buffer size (" + this.bufsize + ")");
      }

      this.inBuf += var1;
      this.bufpos -= var1;
      if (this.bufpos < 0) {
         this.bufpos = this.bufpos + this.bufsize;
      }
   }

   @Override
   public String getImage() {
      return this.bufpos >= this.tokenBegin
         ? new String(this.buffer, this.tokenBegin, this.bufpos - this.tokenBegin + 1)
         : new String(this.buffer, this.tokenBegin, this.bufsize - this.tokenBegin) + new String(this.buffer, 0, this.bufpos + 1);
   }

   @Override
   public char[] getSuffix(int var1) {
      char[] var2 = new char[var1];
      if (this.bufpos + 1 >= var1) {
         System.arraycopy(this.buffer, this.bufpos - var1 + 1, var2, 0, var1);
      } else {
         int var3 = var1 - this.bufpos - 1;
         System.arraycopy(this.buffer, this.bufsize - var3, var2, 0, var3);
         System.arraycopy(this.buffer, 0, var2, var3, this.bufpos + 1);
      }

      return var2;
   }

   @Override
   public void done() {
      this.buffer = null;
      this.m_aBufLine = null;
      this.m_aBufColumn = null;
   }

   @Override
   public final int getTabSize() {
      return this.m_nTabSize;
   }

   @Override
   public final void setTabSize(int var1) {
      this.m_nTabSize = var1;
   }

   public final void adjustBeginLineColumn(int var1, int var2) {
      int var3 = this.tokenBegin;
      int var4 = var1;
      int var5;
      if (this.bufpos >= this.tokenBegin) {
         var5 = this.bufpos - this.tokenBegin + this.inBuf + 1;
      } else {
         var5 = this.bufsize - this.tokenBegin + this.bufpos + 1 + this.inBuf;
      }

      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;

      while (var6 < var5) {
         if (this.m_aBufLine[var7 = var3 % this.bufsize] != this.m_aBufLine[var8 = ++var3 % this.bufsize]) {
            break;
         }

         this.m_aBufLine[var7] = var4;
         var9 = var10 + this.m_aBufColumn[var8] - this.m_aBufColumn[var7];
         this.m_aBufColumn[var7] = var2 + var10;
         var10 = var9;
         var6++;
      }

      if (var6 < var5) {
         this.m_aBufLine[var7] = var4++;
         this.m_aBufColumn[var7] = var2 + var10;

         while (var6++ < var5) {
            if (this.m_aBufLine[var7 = var3 % this.bufsize] != this.m_aBufLine[++var3 % this.bufsize]) {
               this.m_aBufLine[var7] = var4++;
            } else {
               this.m_aBufLine[var7] = var4;
            }
         }
      }

      this.m_nLineNo = this.m_aBufLine[var7];
      this.m_nColumnNo = this.m_aBufColumn[var7];
   }

   protected final int getLine() {
      return this.m_nLineNo;
   }

   protected final int getColumn() {
      return this.m_nColumnNo;
   }

   @Override
   public final boolean isTrackLineColumn() {
      return this.m_bTrackLineColumn;
   }

   @Override
   public final void setTrackLineColumn(boolean var1) {
      this.m_bTrackLineColumn = var1;
   }
}
