package org.apache.bcel.verifier;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.UIManager;
import org.apache.bcel.generic.Type;

public class GraphicalVerifier {
   private static final boolean packFrame = false;

   public static void main(String[] var0) {
      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      new GraphicalVerifier();
   }

   public GraphicalVerifier() {
      VerifierAppFrame var1 = new VerifierAppFrame();
      var1.validate();
      Dimension var2 = Toolkit.getDefaultToolkit().getScreenSize();
      Dimension var3 = var1.getSize();
      if (var3.height > var2.height) {
         var3.height = var2.height;
      }

      if (var3.width > var2.width) {
         var3.width = var2.width;
      }

      var1.setLocation((var2.width - var3.width) / 2, (var2.height - var3.height) / 2);
      var1.setVisible(true);
      var1.getClassNamesJList().setModel(new VerifierFactoryListModel());
      VerifierFactory.getVerifier(Type.OBJECT.getClassName());
      var1.getClassNamesJList().setSelectedIndex(0);
   }
}
