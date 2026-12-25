package org.luaj.vm2.lib.jse;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.luaj.vm2.LuaValue;

class JavaClass extends JavaInstance implements CoerceJavaToLua.Coercion {
   static final Map classes = Collections.synchronizedMap(new HashMap());
   static final LuaValue NEW = valueOf("new");
   Map fields;
   Map methods;
   Map innerclasses;

   static JavaClass forClass(Class var0) {
      JavaClass var1 = (JavaClass)classes.get(var0);
      if (var1 == null) {
         classes.put(var0, var1 = new JavaClass(var0));
      }

      return var1;
   }

   JavaClass(Class var1) {
      super(var1);
      this.jclass = this;
   }

   @Override
   public LuaValue coerce(Object var1) {
      return this;
   }

   Field getField(LuaValue var1) {
      if (this.fields == null) {
         HashMap var2 = new HashMap();
         Field[] var3 = ((Class)this.m_instance).getFields();

         for (Field var7 : var3) {
            if (Modifier.isPublic(var7.getModifiers())) {
               var2.put(LuaValue.valueOf(var7.getName()), var7);

               try {
                  if (!var7.isAccessible()) {
                     var7.setAccessible(true);
                  }
               } catch (SecurityException var9) {
               }
            }
         }

         this.fields = var2;
      }

      return (Field)this.fields.get(var1);
   }

   LuaValue getMethod(LuaValue var1) {
      if (this.methods == null) {
         HashMap var2 = new HashMap();
         Method[] var3 = ((Class)this.m_instance).getMethods();

         for (Method var7 : var3) {
            if (Modifier.isPublic(var7.getModifiers())) {
               String var8 = var7.getName();
               List var9 = (List)var2.get(var8);
               if (var9 == null) {
                  var2.put(var8, var9 = new ArrayList());
               }

               var9.add(JavaMethod.forMethod(var7));
            }
         }

         HashMap var11 = new HashMap();
         Constructor[] var12 = ((Class)this.m_instance).getConstructors();
         ArrayList var13 = new ArrayList();

         for (Constructor var10 : var12) {
            if (Modifier.isPublic(var10.getModifiers())) {
               var13.add(JavaConstructor.forConstructor(var10));
            }
         }

         switch (var13.size()) {
            case 0:
               break;
            case 1:
               var11.put(NEW, var13.get(0));
               break;
            default:
               var11.put(NEW, JavaConstructor.forConstructors(var13.toArray(new JavaConstructor[var13.size()])));
         }

         for (Entry var17 : var2.entrySet()) {
            String var19 = (String)var17.getKey();
            List var20 = (List)var17.getValue();
            var11.put(LuaValue.valueOf(var19), var20.size() == 1 ? var20.get(0) : JavaMethod.forMethods(var20.toArray(new JavaMethod[var20.size()])));
         }

         this.methods = var11;
      }

      return (LuaValue)this.methods.get(var1);
   }

   Class getInnerClass(LuaValue var1) {
      if (this.innerclasses == null) {
         HashMap var2 = new HashMap();
         Class[] var3 = ((Class)this.m_instance).getClasses();

         for (Class var7 : var3) {
            String var8 = var7.getName();
            String var9 = var8.substring(Math.max(var8.lastIndexOf(36), var8.lastIndexOf(46)) + 1);
            var2.put(LuaValue.valueOf(var9), var7);
         }

         this.innerclasses = var2;
      }

      return (Class)this.innerclasses.get(var1);
   }

   public LuaValue getConstructor() {
      return this.getMethod(NEW);
   }
}
