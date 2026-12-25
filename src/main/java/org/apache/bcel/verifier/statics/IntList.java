package org.apache.bcel.verifier.statics;

import java.util.ArrayList;
import java.util.List;

public class IntList {
   private final List<Integer> list = new ArrayList<>();

   IntList() {
   }

   void add(int var1) {
      this.list.add(var1);
   }

   boolean contains(int var1) {
      return this.list.contains(var1);
   }
}
