package org.apache.bcel.verifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import javax.swing.ListModel;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;
import org.apache.commons.lang3.ArrayUtils;

public class VerifierFactoryListModel implements ListModel<String>, VerifierFactoryObserver {
   private final List<ListDataListener> listeners = new ArrayList<>();
   private final Set<String> cache = new TreeSet<>();

   public VerifierFactoryListModel() {
      VerifierFactory.attach(this);
      this.update(null);
   }

   @Override
   public synchronized void addListDataListener(ListDataListener var1) {
      this.listeners.add(var1);
   }

   public synchronized String getElementAt(int var1) {
      return this.cache.toArray(ArrayUtils.EMPTY_STRING_ARRAY)[var1];
   }

   @Override
   public synchronized int getSize() {
      return this.cache.size();
   }

   @Override
   public synchronized void removeListDataListener(ListDataListener var1) {
      this.listeners.remove(var1);
   }

   @Override
   public synchronized void update(String var1) {
      Verifier[] var2 = VerifierFactory.getVerifiers();
      int var3 = var2.length;
      this.cache.clear();

      for (Verifier var7 : var2) {
         this.cache.add(var7.getClassName());
      }

      for (ListDataListener var9 : this.listeners) {
         var9.contentsChanged(new ListDataEvent(this, 0, 0, var3 - 1));
      }
   }
}
