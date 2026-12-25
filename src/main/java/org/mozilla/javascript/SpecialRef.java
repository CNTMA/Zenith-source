package org.mozilla.javascript;

class SpecialRef extends Ref {
   private static final long serialVersionUID = -7521596632456797847L;
   private static final int SPECIAL_NONE = 0;
   private static final int SPECIAL_PROTO = 1;
   private static final int SPECIAL_PARENT = 2;
   private Scriptable target;
   private int type;
   private String name;

   private SpecialRef(Scriptable var1, int var2, String var3) {
      this.target = var1;
      this.type = var2;
      this.name = var3;
   }

   static Ref createSpecial(Context var0, Scriptable var1, Object var2, String var3) {
      Scriptable var4 = ScriptRuntime.toObjectOrNull(var0, var2, var1);
      if (var4 == null) {
         throw ScriptRuntime.undefReadError(var2, var3);
      }

      byte var5;
      if (var3.equals("__proto__")) {
         var5 = 1;
      } else {
         if (!var3.equals("__parent__")) {
            throw new IllegalArgumentException(var3);
         }

         var5 = 2;
      }

      if (!var0.hasFeature(5)) {
         var5 = 0;
      }

      return new SpecialRef(var4, var5, var3);
   }

   @Override
   public Object get(Context var1) {
      switch (this.type) {
         case 0:
            return ScriptRuntime.getObjectProp(this.target, this.name, var1);
         case 1:
            return this.target.getPrototype();
         case 2:
            return this.target.getParentScope();
         default:
            throw Kit.codeBug();
      }
   }

   @Deprecated
   @Override
   public Object set(Context var1, Object var2) {
      throw new IllegalStateException();
   }

   @Override
   public Object set(Context var1, Scriptable var2, Object var3) {
      switch (this.type) {
         case 0:
            return ScriptRuntime.setObjectProp(this.target, this.name, var3, var1);
         case 1:
         case 2:
            Scriptable var4 = ScriptRuntime.toObjectOrNull(var1, var3, var2);
            if (var4 != null) {
               Scriptable var5 = var4;

               do {
                  if (var5 == this.target) {
                     throw Context.reportRuntimeErrorById("msg.cyclic.value", this.name);
                  }

                  if (this.type == 1) {
                     var5 = var5.getPrototype();
                  } else {
                     var5 = var5.getParentScope();
                  }
               } while (var5 != null);
            }

            if (this.type == 1) {
               if (this.target instanceof ScriptableObject && !((ScriptableObject)this.target).isExtensible() && var1.getLanguageVersion() >= 180) {
                  throw ScriptRuntime.typeErrorById("msg.not.extensible");
               }

               if (var1.getLanguageVersion() >= 200) {
                  String var7 = ScriptRuntime.typeof(this.target);
                  if ("function".equals(var7)) {
                     if (var3 == null) {
                        this.target.setPrototype(Undefined.SCRIPTABLE_UNDEFINED);
                        return var3;
                     }

                     String var8 = ScriptRuntime.typeof(var3);
                     if ("object".equals(var8) || "function".equals(var8)) {
                        this.target.setPrototype(var4);
                     }

                     return var3;
                  }

                  String var6 = ScriptRuntime.typeof(var3);
                  if ("symbol".equals(var7)) {
                     return var3;
                  }

                  if (var3 != null && !"object".equals(var6) || !"object".equals(var7)) {
                     return Undefined.instance;
                  }

                  this.target.setPrototype(var4);
               } else {
                  this.target.setPrototype(var4);
               }
            } else {
               this.target.setParentScope(var4);
            }

            return var4;
         default:
            throw Kit.codeBug();
      }
   }

   @Override
   public boolean has(Context var1) {
      return this.type == 0 ? ScriptRuntime.hasObjectElem(this.target, this.name, var1) : true;
   }

   @Override
   public boolean delete(Context var1) {
      return this.type == 0 ? ScriptRuntime.deleteObjectElem(this.target, this.name, var1) : false;
   }
}
