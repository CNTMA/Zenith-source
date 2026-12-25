package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

class XMLCtor extends IdFunctionObject {
   static final long serialVersionUID = -8708195078359817341L;
   private static final Object XMLCTOR_TAG = "XMLCtor";
   private XmlProcessor options;
   private static final int Id_ignoreComments = 1;
   private static final int Id_ignoreProcessingInstructions = 2;
   private static final int Id_ignoreWhitespace = 3;
   private static final int Id_prettyIndent = 4;
   private static final int Id_prettyPrinting = 5;
   private static final int MAX_INSTANCE_ID = 5;
   private static final int Id_defaultSettings = 1;
   private static final int Id_settings = 2;
   private static final int Id_setSettings = 3;
   private static final int MAX_FUNCTION_ID = 3;

   XMLCtor(XML var1, Object var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.options = var1.getProcessor();
      this.activatePrototypeMap(3);
   }

   private void writeSetting(Scriptable var1) {
      for (int var2 = 1; var2 <= 5; var2++) {
         int var3 = super.getMaxInstanceId() + var2;
         String var4 = this.getInstanceIdName(var3);
         Object var5 = this.getInstanceIdValue(var3);
         ScriptableObject.putProperty(var1, var4, var5);
      }
   }

   private void readSettings(Scriptable var1) {
      for (int var2 = 1; var2 <= 5; var2++) {
         int var3 = super.getMaxInstanceId() + var2;
         String var4 = this.getInstanceIdName(var3);
         Object var5 = ScriptableObject.getProperty(var1, var4);
         if (var5 != Scriptable.NOT_FOUND) {
            switch (var2) {
               case 1:
               case 2:
               case 3:
               case 5:
                  if (!(var5 instanceof Boolean)) {
                     continue;
                  }
                  break;
               case 4:
                  if (!(var5 instanceof Number)) {
                     continue;
                  }
                  break;
               default:
                  throw new IllegalStateException();
            }

            this.setInstanceIdValue(var3, var5);
         }
      }
   }

   @Override
   protected int getMaxInstanceId() {
      return super.getMaxInstanceId() + 5;
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      byte var2 = 0;
      String var3 = null;
      switch (var1.length()) {
         case 12:
            var3 = "prettyIndent";
            var2 = 4;
            break;
         case 14:
            char var4 = var1.charAt(0);
            if (var4 == 'i') {
               var3 = "ignoreComments";
               var2 = 1;
            } else if (var4 == 'p') {
               var3 = "prettyPrinting";
               var2 = 5;
            }
            break;
         case 16:
            var3 = "ignoreWhitespace";
            var2 = 3;
            break;
         case 28:
            var3 = "ignoreProcessingInstructions";
            var2 = 2;
      }

      if (var3 != null && var3 != var1 && !var3.equals(var1)) {
         var2 = 0;
      }

      if (var2 == 0) {
         return super.findInstanceIdInfo(var1);
      }

      switch (var2) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
            byte var5 = 6;
            return instanceIdInfo(var5, super.getMaxInstanceId() + var2);
         default:
            throw new IllegalStateException();
      }
   }

   @Override
   protected String getInstanceIdName(int var1) {
      switch (var1 - super.getMaxInstanceId()) {
         case 1:
            return "ignoreComments";
         case 2:
            return "ignoreProcessingInstructions";
         case 3:
            return "ignoreWhitespace";
         case 4:
            return "prettyIndent";
         case 5:
            return "prettyPrinting";
         default:
            return super.getInstanceIdName(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      switch (var1 - super.getMaxInstanceId()) {
         case 1:
            return ScriptRuntime.wrapBoolean(this.options.isIgnoreComments());
         case 2:
            return ScriptRuntime.wrapBoolean(this.options.isIgnoreProcessingInstructions());
         case 3:
            return ScriptRuntime.wrapBoolean(this.options.isIgnoreWhitespace());
         case 4:
            return ScriptRuntime.wrapInt(this.options.getPrettyIndent());
         case 5:
            return ScriptRuntime.wrapBoolean(this.options.isPrettyPrinting());
         default:
            return super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected void setInstanceIdValue(int var1, Object var2) {
      switch (var1 - super.getMaxInstanceId()) {
         case 1:
            this.options.setIgnoreComments(ScriptRuntime.toBoolean(var2));
            return;
         case 2:
            this.options.setIgnoreProcessingInstructions(ScriptRuntime.toBoolean(var2));
            return;
         case 3:
            this.options.setIgnoreWhitespace(ScriptRuntime.toBoolean(var2));
            return;
         case 4:
            this.options.setPrettyIndent(ScriptRuntime.toInt32(var2));
            return;
         case 5:
            this.options.setPrettyPrinting(ScriptRuntime.toBoolean(var2));
            return;
         default:
            super.setInstanceIdValue(var1, var2);
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2 = 0;
      String var3 = null;
      int var4 = var1.length();
      if (var4 == 8) {
         var3 = "settings";
         var2 = 2;
      } else if (var4 == 11) {
         var3 = "setSettings";
         var2 = 3;
      } else if (var4 == 15) {
         var3 = "defaultSettings";
         var2 = 1;
      }

      if (var3 != null && var3 != var1 && !var3.equals(var1)) {
         var2 = 0;
      }

      return var2;
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 0;
            var2 = "defaultSettings";
            break;
         case 2:
            var3 = 0;
            var2 = "settings";
            break;
         case 3:
            var3 = 1;
            var2 = "setSettings";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(XMLCTOR_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(XMLCTOR_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            this.options.setDefault();
            Scriptable var8 = var2.newObject(var3);
            this.writeSetting(var8);
            return var8;
         case 2:
            Scriptable var7 = var2.newObject(var3);
            this.writeSetting(var7);
            return var7;
         case 3:
            if (var5.length == 0 || var5[0] == null || var5[0] == Undefined.instance) {
               this.options.setDefault();
            } else if (var5[0] instanceof Scriptable) {
               this.readSettings((Scriptable)var5[0]);
            }

            return Undefined.instance;
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      return var1 instanceof XML || var1 instanceof XMLList;
   }
}
