package org.mozilla.javascript;

public class ContinuationPending extends RuntimeException {
   private static final long serialVersionUID = 4956008116771118856L;
   private NativeContinuation continuationState;
   private Object applicationState;

   protected ContinuationPending(NativeContinuation var1) {
      this.continuationState = var1;
   }

   public Object getContinuation() {
      return this.continuationState;
   }

   public void setContinuation(NativeContinuation var1) {
      this.continuationState = var1;
   }

   NativeContinuation getContinuationState() {
      return this.continuationState;
   }

   public void setApplicationState(Object var1) {
      this.applicationState = var1;
   }

   public Object getApplicationState() {
      return this.applicationState;
   }
}
