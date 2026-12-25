package org.mozilla.javascript.ast;

public class ParseProblem {
   private ParseProblem.Type type;
   private String message;
   private String sourceName;
   private int offset;
   private int length;

   public ParseProblem(ParseProblem.Type var1, String var2, String var3, int var4, int var5) {
      this.setType(var1);
      this.setMessage(var2);
      this.setSourceName(var3);
      this.setFileOffset(var4);
      this.setLength(var5);
   }

   public ParseProblem.Type getType() {
      return this.type;
   }

   public void setType(ParseProblem.Type var1) {
      this.type = var1;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public String getSourceName() {
      return this.sourceName;
   }

   public void setSourceName(String var1) {
      this.sourceName = var1;
   }

   public int getFileOffset() {
      return this.offset;
   }

   public void setFileOffset(int var1) {
      this.offset = var1;
   }

   public int getLength() {
      return this.length;
   }

   public void setLength(int var1) {
      this.length = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(200);
      var1.append(this.sourceName).append(":");
      var1.append("offset=").append(this.offset).append(",");
      var1.append("length=").append(this.length).append(",");
      var1.append(this.type == ParseProblem.Type.Error ? "error: " : "warning: ");
      var1.append(this.message);
      return var1.toString();
   }

   public enum Type {
      Error,
      Warning;
   }
}
