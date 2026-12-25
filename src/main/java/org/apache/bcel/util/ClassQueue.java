package org.apache.bcel.util;

import java.util.LinkedList;
import org.apache.bcel.classfile.JavaClass;

public class ClassQueue {
   @Deprecated
   protected LinkedList<JavaClass> vec = new LinkedList<>();

   public JavaClass dequeue() {
      return this.vec.removeFirst();
   }

   public boolean empty() {
      return this.vec.isEmpty();
   }

   public void enqueue(JavaClass var1) {
      this.vec.addLast(var1);
   }

   @Override
   public String toString() {
      return this.vec.toString();
   }
}
