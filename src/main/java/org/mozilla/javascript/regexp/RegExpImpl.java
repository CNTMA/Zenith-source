package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.RegExpProxy;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

public class RegExpImpl implements RegExpProxy {
   protected String input;
   protected boolean multiline;
   protected SubString[] parens;
   protected SubString lastMatch;
   protected SubString lastParen;
   protected SubString leftContext;
   protected SubString rightContext;

   @Override
   public boolean isRegExp(Scriptable var1) {
      return var1 instanceof NativeRegExp;
   }

   @Override
   public Object compileRegExp(Context var1, String var2, String var3) {
      return NativeRegExp.compileRE(var1, var2, var3, false);
   }

   @Override
   public Scriptable wrapRegExp(Context var1, Scriptable var2, Object var3) {
      return NativeRegExpInstantiator.withLanguageVersionScopeCompiled(var1.getLanguageVersion(), var2, (RECompiled)var3);
   }

   @Override
   public Object action(Context var1, Scriptable var2, Scriptable var3, Object[] var4, int var5) {
      GlobData var6 = new GlobData();
      var6.mode = var5;
      var6.str = ScriptRuntime.toString(var3);
      switch (var5) {
         case 1:
            int var20 = Integer.MAX_VALUE;
            if (var1.getLanguageVersion() < 160) {
               var20 = 1;
            }

            NativeRegExp var22 = createRegExp(var1, var2, var4, var20, false);
            Object var23 = matchOrReplace(var1, var2, var3, var4, this, var6, var22);
            return var6.arrayobj == null ? var23 : var6.arrayobj;
         case 2:
         case 3:
            boolean var19 = var4.length > 0 && var4[0] instanceof NativeRegExp;
            if (var1.getLanguageVersion() < 160) {
               var19 |= var4.length > 2;
            }

            NativeRegExp var21 = null;
            String var9 = null;
            if (var19) {
               var21 = createRegExp(var1, var2, var4, 2, true);
               if (3 == var5 && (var21.getFlags() & 1) == 0) {
                  throw ScriptRuntime.typeError("replaceAll must be called with a global RegExp");
               }
            } else {
               Object var10 = var4.length < 1 ? Undefined.instance : var4[0];
               var9 = ScriptRuntime.toString(var10);
            }

            Object var24 = var4.length < 2 ? Undefined.instance : var4[1];
            String var11 = null;
            Function var12 = null;
            if (!(var24 instanceof Function) || var1.getLanguageVersion() >= 200 && var24 instanceof NativeRegExp) {
               var11 = ScriptRuntime.toString(var24);
            } else {
               var12 = (Function)var24;
            }

            var6.lambda = var12;
            var6.repstr = var11;
            var6.dollar = var11 == null ? -1 : var11.indexOf(36);
            var6.charBuf = null;
            var6.leftIndex = 0;
            if (var19) {
               Object var14 = matchOrReplace(var1, var2, var3, var4, this, var6, var21);
               if (var6.charBuf == null) {
                  if (var6.global || var14 == null || !Boolean.TRUE.equals(var14)) {
                     return var6.str;
                  }

                  SubString var15 = this.leftContext;
                  replace_glob(var6, var1, var2, this, var15.index, var15.length);
               }
            } else {
               String var25 = var6.str;
               int var27 = var25.length();
               int var16 = var9.length();
               int var17 = -1;
               int var18 = 0;

               do {
                  if (var9.isEmpty()) {
                     if (var17 == -1) {
                        var17 = 0;
                     } else {
                        var17 = var18 < var27 ? var18 + 1 : -1;
                     }
                  } else {
                     var17 = var25.indexOf(var9, var18);
                  }

                  if (var17 == -1) {
                     if (var6.charBuf == null) {
                        return var25;
                     }
                     break;
                  }

                  this.parens = null;
                  this.lastParen = null;
                  this.leftContext = new SubString(var25, 0, var17);
                  this.lastMatch = new SubString(var25, var17, var16);
                  this.rightContext = new SubString(var25, var17 + var16, var27 - var17 - var16);
                  replace_glob(var6, var1, var2, this, var18, var17 - var18);
                  var18 = var17 + var16;
               } while (var5 == 3);
            }

            SubString var26 = this.rightContext;
            var6.charBuf.append(var26.str, var26.index, var26.index + var26.length);
            return var6.charBuf.toString();
         case 4:
            int var7 = Integer.MAX_VALUE;
            if (var1.getLanguageVersion() < 160) {
               var7 = 1;
            }

            NativeRegExp var8 = createRegExp(var1, var2, var4, var7, false);
            return matchOrReplace(var1, var2, var3, var4, this, var6, var8);
         default:
            throw Kit.codeBug();
      }
   }

   private static NativeRegExp createRegExp(Context var0, Scriptable var1, Object[] var2, int var3, boolean var4) {
      Scriptable var6 = ScriptableObject.getTopLevelScope(var1);
      NativeRegExp var5;
      if (var2.length == 0 || var2[0] == Undefined.instance) {
         RECompiled var10 = NativeRegExp.compileRE(var0, "", "", false);
         var5 = NativeRegExpInstantiator.withLanguageVersionScopeCompiled(var0.getLanguageVersion(), var6, var10);
      } else if (var2[0] instanceof NativeRegExp) {
         var5 = (NativeRegExp)var2[0];
      } else {
         String var7 = ScriptRuntime.toString(var2[0]);
         String var8;
         if (var3 < var2.length) {
            var2[0] = var7;
            var8 = ScriptRuntime.toString(var2[var3]);
         } else {
            var8 = null;
         }

         RECompiled var9 = NativeRegExp.compileRE(var0, var7, var8, var4);
         var5 = NativeRegExpInstantiator.withLanguageVersionScopeCompiled(var0.getLanguageVersion(), var6, var9);
      }

      return var5;
   }

   private static Object matchOrReplace(Context var0, Scriptable var1, Scriptable var2, Object[] var3, RegExpImpl var4, GlobData var5, NativeRegExp var6) {
      String var7 = var5.str;
      var5.global = (var6.getFlags() & 1) != 0;
      int[] var8 = new int[]{0};
      Object var9 = null;
      if (var5.mode == 4) {
         var9 = var6.executeRegExp(var0, var1, var4, var7, var8, 0);
         if (var9 != null && var9.equals(Boolean.TRUE)) {
            var9 = var4.leftContext.length;
         } else {
            var9 = -1;
         }
      } else if (var5.global) {
         var6.lastIndex = ScriptRuntime.zeroObj;

         for (int var10 = 0; var8[0] <= var7.length(); var10++) {
            var9 = var6.executeRegExp(var0, var1, var4, var7, var8, 0);
            if (var9 == null || !var9.equals(Boolean.TRUE)) {
               break;
            }

            if (var5.mode == 1) {
               match_glob(var5, var0, var1, var10, var4);
            } else {
               if (var5.mode != 2 && var5.mode != 3) {
                  Kit.codeBug();
               }

               SubString var11 = var4.lastMatch;
               int var12 = var5.leftIndex;
               int var13 = var11.index - var12;
               var5.leftIndex = var11.index + var11.length;
               replace_glob(var5, var0, var1, var4, var12, var13);
            }

            if (var4.lastMatch.length == 0) {
               if (var8[0] == var7.length()) {
                  break;
               }

               var8[0]++;
            }
         }
      } else {
         var9 = var6.executeRegExp(var0, var1, var4, var7, var8, var5.mode == 2 ? 0 : 1);
      }

      return var9;
   }

   @Override
   public int find_split(Context var1, Scriptable var2, String var3, String var4, Scriptable var5, int[] var6, int[] var7, boolean[] var8, String[][] var9) {
      int var18 = var6[0];
      int var11 = var3.length();
      int var13 = var1.getLanguageVersion();
      NativeRegExp var14 = (NativeRegExp)var5;

      int var12;
      while (true) {
         int var15 = var6[0];
         var6[0] = var18;
         Object var16 = var14.executeRegExp(var1, var2, this, var3, var6, 0);
         if (!Boolean.TRUE.equals(var16)) {
            var6[0] = var15;
            var7[0] = 1;
            var8[0] = false;
            return var11;
         }

         var18 = var6[0];
         var6[0] = var15;
         var8[0] = true;
         SubString var17 = this.lastMatch;
         var7[0] = var17.length;
         if (var7[0] != 0 || var18 != var6[0]) {
            var12 = var18 - var7[0];
            break;
         }

         if (var18 == var11) {
            if (var13 == 120) {
               var7[0] = 1;
               var12 = var18;
            } else {
               var12 = -1;
            }
            break;
         }

         var18++;
      }

      int var19 = this.parens == null ? 0 : this.parens.length;
      var9[0] = new String[var19];

      for (int var20 = 0; var20 < var19; var20++) {
         SubString var21 = this.getParenSubString(var20);
         var9[0][var20] = var21.toString();
      }

      return var12;
   }

   SubString getParenSubString(int var1) {
      if (this.parens != null && var1 < this.parens.length) {
         SubString var2 = this.parens[var1];
         if (var2 != null) {
            return var2;
         }
      }

      return new SubString();
   }

   private static void match_glob(GlobData var0, Context var1, Scriptable var2, int var3, RegExpImpl var4) {
      if (var0.arrayobj == null) {
         var0.arrayobj = var1.newArray(var2, 0);
      }

      SubString var5 = var4.lastMatch;
      String var6 = var5.toString();
      var0.arrayobj.put(var3, var0.arrayobj, var6);
   }

   private static void replace_glob(GlobData var0, Context var1, Scriptable var2, RegExpImpl var3, int var4, int var5) {
      int var6;
      String var7;
      if (var0.lambda != null) {
         SubString[] var8 = var3.parens;
         int var9 = var8 == null ? 0 : var8.length;
         Object[] var10 = new Object[var9 + 3];
         var10[0] = var3.lastMatch.toString();

         for (int var11 = 0; var11 < var9; var11++) {
            SubString var12 = var8[var11];
            if (var12 != null) {
               var10[var11 + 1] = var12.toString();
            } else {
               var10[var11 + 1] = Undefined.instance;
            }
         }

         var10[var9 + 1] = var3.leftContext.length;
         var10[var9 + 2] = var0.str;
         if (var3 != ScriptRuntime.getRegExpProxy(var1)) {
            Kit.codeBug();
         }

         RegExpImpl var23 = new RegExpImpl();
         var23.multiline = var3.multiline;
         var23.input = var3.input;
         ScriptRuntime.setRegExpProxy(var1, var23);

         try {
            Scriptable var24 = ScriptableObject.getTopLevelScope(var2);
            Object var13 = var0.lambda.call(var1, var24, var24, var10);
            var7 = ScriptRuntime.toString(var13);
         } finally {
            ScriptRuntime.setRegExpProxy(var1, var3);
         }

         var6 = var7.length();
      } else {
         var7 = null;
         var6 = var0.repstr.length();
         if (var0.dollar >= 0) {
            int[] var17 = new int[1];
            int var19 = var0.dollar;

            do {
               SubString var22 = interpretDollar(var1, var3, var0.repstr, var19, var17);
               if (var22 != null) {
                  var6 += var22.length - var17[0];
                  var19 += var17[0];
               } else {
                  var19++;
               }

               var19 = var0.repstr.indexOf(36, var19);
            } while (var19 >= 0);
         }
      }

      int var18 = var5 + var6 + var3.rightContext.length;
      StringBuilder var21 = var0.charBuf;
      if (var21 == null) {
         var21 = new StringBuilder(var18);
         var0.charBuf = var21;
      } else {
         var21.ensureCapacity(var0.charBuf.length() + var18);
      }

      var21.append(var3.leftContext.str, var4, var4 + var5);
      if (var0.lambda != null) {
         var21.append(var7);
      } else {
         do_replace(var0, var1, var3);
      }
   }

   private static SubString interpretDollar(Context var0, RegExpImpl var1, String var2, int var3, int[] var4) {
      if (var2.charAt(var3) != '$') {
         Kit.codeBug();
      }

      int var8 = var0.getLanguageVersion();
      if (var8 != 0 && var8 <= 140 && var3 > 0 && var2.charAt(var3 - 1) == '\\') {
         return null;
      }

      int var9 = var2.length();
      if (var3 + 1 >= var9) {
         return null;
      }

      char var5 = var2.charAt(var3 + 1);
      if (!NativeRegExp.isDigit(var5)) {
         var4[0] = 2;
         switch (var5) {
            case '$':
               return new SubString("$");
            case '&':
               return var1.lastMatch;
            case '\'':
               return var1.rightContext;
            case '+':
               return var1.lastParen;
            case '`':
               if (var8 == 120) {
                  var1.leftContext.index = 0;
                  var1.leftContext.length = var1.lastMatch.index;
               }

               return var1.leftContext;
            default:
               return null;
         }
      } else {
         int var6;
         int var10;
         if (var8 != 0 && var8 <= 140) {
            if (var5 == '0') {
               return null;
            }

            var6 = 0;
            var10 = var3;

            while (true) {
               var10++;
               if (var10 >= var9 || !NativeRegExp.isDigit(var5 = var2.charAt(var10))) {
                  break;
               }

               int var15 = 10 * var6 + (var5 - '0');
               if (var15 < var6) {
                  break;
               }

               var6 = var15;
            }
         } else {
            int var11 = var1.parens == null ? 0 : var1.parens.length;
            var6 = var5 - '0';
            if (var6 > var11) {
               return null;
            }

            var10 = var3 + 2;
            if (var3 + 2 < var9) {
               var5 = var2.charAt(var3 + 2);
               if (NativeRegExp.isDigit(var5)) {
                  int var7 = 10 * var6 + (var5 - '0');
                  if (var7 <= var11) {
                     var10++;
                     var6 = var7;
                  }
               }
            }

            if (var6 == 0) {
               return null;
            }
         }

         var6--;
         var4[0] = var10 - var3;
         return var1.getParenSubString(var6);
      }
   }

   private static void do_replace(GlobData var0, Context var1, RegExpImpl var2) {
      StringBuilder var3 = var0.charBuf;
      int var4 = 0;
      String var5 = var0.repstr;
      int var6 = var0.dollar;
      if (var6 != -1) {
         int[] var7 = new int[1];

         do {
            int var8 = var6 - var4;
            var3.append(var5, var4, var6);
            var4 = var6;
            SubString var9 = interpretDollar(var1, var2, var5, var6, var7);
            if (var9 != null) {
               var8 = var9.length;
               if (var8 > 0) {
                  var3.append(var9.str, var9.index, var9.index + var8);
               }

               var4 += var7[0];
               var6 += var7[0];
            } else {
               var6++;
            }

            var6 = var5.indexOf(36, var6);
         } while (var6 >= 0);
      }

      int var11 = var5.length();
      if (var11 > var4) {
         var3.append(var5, var4, var11);
      }
   }

   @Override
   public Object js_split(Context var1, Scriptable var2, String var3, Object[] var4) {
      Scriptable var5 = var1.newArray(var2, 0);
      boolean var6 = var4.length > 1 && var4[1] != Undefined.instance;
      long var7 = 0L;
      if (var6) {
         var7 = ScriptRuntime.toUint32(var4[1]);
         if (var7 == 0L) {
            return var5;
         }

         if (var7 > var3.length()) {
            var7 = 1 + var3.length();
         }
      }

      if (var4.length >= 1 && var4[0] != Undefined.instance) {
         String var9 = null;
         int[] var10 = new int[1];
         Scriptable var11 = null;
         RegExpProxy var12 = null;
         if (var4[0] instanceof Scriptable) {
            var12 = ScriptRuntime.getRegExpProxy(var1);
            if (var12 != null) {
               Scriptable var13 = (Scriptable)var4[0];
               if (var12.isRegExp(var13)) {
                  var11 = var13;
               }
            }
         }

         if (var11 == null) {
            var9 = ScriptRuntime.toString(var4[0]);
            var10[0] = var9.length();
         }

         int[] var22 = new int[]{0};
         int var15 = 0;
         boolean[] var16 = new boolean[]{false};
         String[][] var17 = new String[][]{null};
         int var18 = var1.getLanguageVersion();

         int var14;
         while (
            (var14 = find_split(var1, var2, var3, var9, var18, var12, var11, var22, var10, var16, var17)) >= 0
               && (!var6 || var15 < var7)
               && var14 <= var3.length()
         ) {
            String var19;
            if (var3.length() == 0) {
               var19 = var3;
            } else {
               var19 = var3.substring(var22[0], var14);
            }

            var5.put(var15, var5, var19);
            var15++;
            if (var11 != null && var16[0]) {
               int var20 = var17[0].length;

               for (int var21 = 0; var21 < var20 && (!var6 || var15 < var7); var21++) {
                  var5.put(var15, var5, var17[0][var21]);
                  var15++;
               }

               var16[0] = false;
            }

            var22[0] = var14 + var10[0];
            if (var18 < 130 && var18 != 0 && !var6 && var22[0] == var3.length()) {
               break;
            }
         }

         return var5;
      } else {
         var5.put(0, var5, var3);
         return var5;
      }
   }

   private static int find_split(
      Context var0,
      Scriptable var1,
      String var2,
      String var3,
      int var4,
      RegExpProxy var5,
      Scriptable var6,
      int[] var7,
      int[] var8,
      boolean[] var9,
      String[][] var10
   ) {
      int var11 = var7[0];
      int var12 = var2.length();
      if (var4 == 120 && var6 == null && var3.length() == 1 && var3.charAt(0) == ' ') {
         if (var11 == 0) {
            while (var11 < var12 && Character.isWhitespace(var2.charAt(var11))) {
               var11++;
            }

            var7[0] = var11;
         }

         if (var11 == var12) {
            return -1;
         }

         while (var11 < var12 && !Character.isWhitespace(var2.charAt(var11))) {
            var11++;
         }

         int var13 = var11;

         while (var13 < var12 && Character.isWhitespace(var2.charAt(var13))) {
            var13++;
         }

         var8[0] = var13 - var11;
         return var11;
      } else {
         if (var11 > var12) {
            return -1;
         }

         if (var6 != null) {
            return var5.find_split(var0, var1, var2, var3, var6, var7, var8, var9, var10);
         }

         if (var4 != 0 && var4 < 130 && var12 == 0) {
            return -1;
         }

         if (var3.length() == 0) {
            if (var4 == 120) {
               if (var11 == var12) {
                  var8[0] = 1;
                  return var11;
               } else {
                  return var11 + 1;
               }
            } else {
               return var11 == var12 ? -1 : var11 + 1;
            }
         } else {
            if (var7[0] >= var12) {
               return var12;
            }

            var11 = var2.indexOf(var3, var7[0]);
            return var11 != -1 ? var11 : var12;
         }
      }
   }
}
