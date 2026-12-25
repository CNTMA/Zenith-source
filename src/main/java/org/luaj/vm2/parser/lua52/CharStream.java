package org.luaj.vm2.parser.lua52;

import java.io.IOException;

public interface CharStream {
   char readChar() throws IOException;

   int getBeginColumn();

   int getBeginLine();

   int getEndColumn();

   int getEndLine();

   void backup(int var1);

   char beginToken() throws IOException;

   String getImage();

   char[] getSuffix(int var1);

   void done();

   int getTabSize();

   void setTabSize(int var1);

   boolean isTrackLineColumn();

   void setTrackLineColumn(boolean var1);
}
