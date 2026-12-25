package org.mozilla.javascript;

public class AccessorSlot extends Slot {
   private static final long serialVersionUID = 1677840254177335827L;
   transient AccessorSlot.Getter getter;
   transient AccessorSlot.Setter setter;

   AccessorSlot(Slot var1) {
      super(var1);
   }

   @Override
   boolean isValueSlot() {
      return false;
   }

   @Override
   boolean isSetterSlot() {
      return true;
   }

   @Override
   ScriptableObject getPropertyDescriptor(Context var1, Scriptable var2) {
      ScriptableObject var3 = (ScriptableObject)var1.newObject(var2);
      int var4 = this.getAttributes();
      boolean var5 = var1.getLanguageVersion() >= 200;
      if (var5) {
         if (this.getter == null && this.setter == null) {
            var3.defineProperty("writable", (var4 & 1) == 0, 0);
         }
      } else {
         var3.setCommonDescriptorProperties(var4, this.getter == null && this.setter == null);
      }

      String var6 = this.name == null ? "f" : this.name.toString();
      if (this.getter != null) {
         Function var7 = this.getter.asGetterFunction(var6, var2);
         var3.defineProperty("get", var7 == null ? Undefined.instance : var7, 0);
      }

      if (this.setter != null) {
         Function var8 = this.setter.asSetterFunction(var6, var2);
         var3.defineProperty("set", var8 == null ? Undefined.instance : var8, 0);
      } else if (var5) {
         var3.defineProperty("set", Undefined.instance, 0);
      }

      if (var5) {
         var3.defineProperty("enumerable", (var4 & 2) == 0, 0);
         var3.defineProperty("configurable", (var4 & 4) == 0, 0);
      }

      return var3;
   }

   @Override
   public boolean setValue(Object var1, Scriptable var2, Scriptable var3, boolean var4) {
      if (this.setter == null) {
         if (this.getter != null) {
            this.throwNoSetterException(var3, var1);
            return true;
         } else {
            return super.setValue(var1, var2, var3, var4);
         }
      } else {
         return this.setter.setValue(var1, var2, var3);
      }
   }

   @Override
   public Object getValue(Scriptable var1) {
      return this.getter != null ? this.getter.getValue(var1) : super.getValue(var1);
   }

   @Override
   Function getSetterFunction(String var1, Scriptable var2) {
      return this.setter == null ? null : this.setter.asSetterFunction(var1, var2);
   }

   @Override
   Function getGetterFunction(String var1, Scriptable var2) {
      return this.getter == null ? null : this.getter.asGetterFunction(var1, var2);
   }

   static final class FunctionGetter implements AccessorSlot.Getter {
      final Object target;

      FunctionGetter(Object var1) {
         this.target = var1;
      }

      @Override
      public Object getValue(Scriptable var1) {
         if (this.target instanceof Function) {
            Function var2 = (Function)this.target;
            Context var3 = Context.getContext();
            return var2.call(var3, var2.getParentScope(), var1, ScriptRuntime.emptyArgs);
         } else {
            return Undefined.instance;
         }
      }

      @Override
      public Function asGetterFunction(String var1, Scriptable var2) {
         return this.target instanceof Function ? (Function)this.target : null;
      }
   }

   static final class FunctionSetter implements AccessorSlot.Setter {
      final Object target;

      FunctionSetter(Object var1) {
         this.target = var1;
      }

      @Override
      public boolean setValue(Object var1, Scriptable var2, Scriptable var3) {
         if (this.target instanceof Function) {
            Function var4 = (Function)this.target;
            Context var5 = Context.getContext();
            var4.call(var5, var4.getParentScope(), var3, new Object[]{var1});
         }

         return true;
      }

      @Override
      public Function asSetterFunction(String var1, Scriptable var2) {
         return this.target instanceof Function ? (Function)this.target : null;
      }
   }

   interface Getter {
      Object getValue(Scriptable var1);

      Function asGetterFunction(String var1, Scriptable var2);
   }

   static final class MemberBoxGetter implements AccessorSlot.Getter {
      final MemberBox member;

      MemberBoxGetter(MemberBox var1) {
         this.member = var1;
      }

      @Override
      public Object getValue(Scriptable var1) {
         return this.member.delegateTo == null
            ? this.member.invoke(var1, ScriptRuntime.emptyArgs)
            : this.member.invoke(this.member.delegateTo, new Object[]{var1});
      }

      @Override
      public Function asGetterFunction(String var1, Scriptable var2) {
         return this.member.asGetterFunction(var1, var2);
      }
   }

   static final class MemberBoxSetter implements AccessorSlot.Setter {
      final MemberBox member;

      MemberBoxSetter(MemberBox var1) {
         this.member = var1;
      }

      @Override
      public boolean setValue(Object var1, Scriptable var2, Scriptable var3) {
         Context var4 = Context.getContext();
         Class[] var5 = this.member.argTypes;
         Class var6 = var5[var5.length - 1];
         int var7 = FunctionObject.getTypeTag(var6);
         Object var8 = FunctionObject.convertArg(var4, var3, var1, var7);
         if (this.member.delegateTo == null) {
            this.member.invoke(var3, new Object[]{var8});
         } else {
            this.member.invoke(this.member.delegateTo, new Object[]{var3, var8});
         }

         return true;
      }

      @Override
      public Function asSetterFunction(String var1, Scriptable var2) {
         return this.member.asSetterFunction(var1, var2);
      }
   }

   interface Setter {
      boolean setValue(Object var1, Scriptable var2, Scriptable var3);

      Function asSetterFunction(String var1, Scriptable var2);
   }
}
