package org.apache.bcel.verifier.statics;

import org.apache.bcel.Repository;
import org.apache.bcel.classfile.ClassFormatException;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.verifier.PassVerifier;
import org.apache.bcel.verifier.VerificationResult;
import org.apache.bcel.verifier.Verifier;
import org.apache.bcel.verifier.exc.LoadingException;
import org.apache.commons.lang3.ArrayUtils;

public final class Pass1Verifier extends PassVerifier {
   private JavaClass jc;
   private final Verifier myOwner;

   public Pass1Verifier(Verifier var1) {
      this.myOwner = var1;
   }

   @Override
   public VerificationResult do_verify() {
      JavaClass var1;
      try {
         var1 = this.getJavaClass();
         if (var1 != null && !this.myOwner.getClassName().equals(var1.getClassName()) && !var1.getClassName().endsWith(this.myOwner.getClassName())) {
            throw new LoadingException(
               "Wrong name: the internal name of the .class file '"
                  + var1.getClassName()
                  + "' does not match the file's name '"
                  + this.myOwner.getClassName()
                  + "'."
            );
         }
      } catch (LoadingException | ClassFormatException var3) {
         return new VerificationResult(2, var3.getMessage());
      } catch (RuntimeException var4) {
         return new VerificationResult(2, "Parsing via BCEL did not succeed.  exception occurred:\n" + var4.toString());
      }

      return var1 != null ? VerificationResult.VR_OK : new VerificationResult(2, "Repository.lookup() failed. FILE NOT FOUND?");
   }

   private JavaClass getJavaClass() {
      if (this.jc == null) {
         try {
            this.jc = Repository.lookupClass(this.myOwner.getClassName());
         } catch (ClassNotFoundException var2) {
         }
      }

      return this.jc;
   }

   @Override
   public String[] getMessages() {
      return ArrayUtils.EMPTY_STRING_ARRAY;
   }
}
