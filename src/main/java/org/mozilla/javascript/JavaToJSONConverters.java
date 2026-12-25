package org.mozilla.javascript;

import java.beans.BeanDescriptor;
import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.function.UnaryOperator;

public class JavaToJSONConverters {
   public static final UnaryOperator<Object> STRING = var0 -> var0.toString();
   public static final UnaryOperator<Object> UNDEFINED = var0 -> Undefined.instance;
   public static final UnaryOperator<Object> EMPTY_OBJECT = var0 -> Collections.EMPTY_MAP;
   public static final UnaryOperator<Object> THROW_TYPE_ERROR = var0 -> {
      throw ScriptRuntime.typeErrorById("msg.json.cant.serialize", var0.getClass().getName());
   };
   public static final UnaryOperator<Object> BEAN = var0 -> {
      BeanInfo var1;
      try {
         var1 = Introspector.getBeanInfo(var0.getClass(), Object.class);
      } catch (IntrospectionException var9) {
         return null;
      }

      LinkedHashMap var2 = new LinkedHashMap();

      for (PropertyDescriptor var6 : var1.getPropertyDescriptors()) {
         if (var6.getReadMethod() != null) {
            Object var7;
            try {
               var7 = var6.getReadMethod().invoke(var0);
            } catch (Exception var10) {
               continue;
            }

            var2.put(var6.getName(), var7);
         }
      }

      if (var2.size() == 0) {
         return null;
      }

      LinkedHashMap var11 = new LinkedHashMap();
      BeanDescriptor var12 = var1.getBeanDescriptor();
      var11.put("beanClass", var12.getBeanClass().getName());
      var11.put("properties", var2);
      return var11;
   };

   private JavaToJSONConverters() {
   }
}
