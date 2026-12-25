package org.mozilla.javascript;

import java.util.Set;
import org.mozilla.javascript.ast.ErrorCollector;

public class CompilerEnvirons {
   private ErrorReporter errorReporter = DefaultErrorReporter.instance;
   private int languageVersion = 0;
   private boolean generateDebugInfo = true;
   private boolean reservedKeywordAsIdentifier = true;
   private boolean allowMemberExprAsFunctionName = false;
   private boolean xmlAvailable = true;
   private int optimizationLevel = 0;
   private boolean generatingSource = true;
   private boolean strictMode = false;
   private boolean warningAsError = false;
   private boolean generateObserverCount = false;
   private boolean recordingComments;
   private boolean recordingLocalJsDocComments;
   private boolean recoverFromErrors;
   private boolean warnTrailingComma;
   private boolean ideMode;
   private boolean allowSharpComments = false;
   Set<String> activationNames;

   public void initFromContext(Context var1) {
      this.setErrorReporter(var1.getErrorReporter());
      this.languageVersion = var1.getLanguageVersion();
      this.generateDebugInfo = !var1.isGeneratingDebugChanged() || var1.isGeneratingDebug();
      this.reservedKeywordAsIdentifier = var1.hasFeature(3);
      this.allowMemberExprAsFunctionName = var1.hasFeature(2);
      this.strictMode = var1.hasFeature(11);
      this.warningAsError = var1.hasFeature(12);
      this.xmlAvailable = var1.hasFeature(6);
      this.optimizationLevel = var1.getOptimizationLevel();
      this.generatingSource = var1.isGeneratingSource();
      this.activationNames = var1.activationNames;
      this.generateObserverCount = var1.generateObserverCount;
   }

   public final ErrorReporter getErrorReporter() {
      return this.errorReporter;
   }

   public void setErrorReporter(ErrorReporter var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      this.errorReporter = var1;
   }

   public final int getLanguageVersion() {
      return this.languageVersion;
   }

   public void setLanguageVersion(int var1) {
      Context.checkLanguageVersion(var1);
      this.languageVersion = var1;
   }

   public final boolean isGenerateDebugInfo() {
      return this.generateDebugInfo;
   }

   public void setGenerateDebugInfo(boolean var1) {
      this.generateDebugInfo = var1;
   }

   public final boolean isReservedKeywordAsIdentifier() {
      return this.reservedKeywordAsIdentifier;
   }

   public void setReservedKeywordAsIdentifier(boolean var1) {
      this.reservedKeywordAsIdentifier = var1;
   }

   public final boolean isAllowMemberExprAsFunctionName() {
      return this.allowMemberExprAsFunctionName;
   }

   public void setAllowMemberExprAsFunctionName(boolean var1) {
      this.allowMemberExprAsFunctionName = var1;
   }

   public final boolean isXmlAvailable() {
      return this.xmlAvailable;
   }

   public void setXmlAvailable(boolean var1) {
      this.xmlAvailable = var1;
   }

   public final int getOptimizationLevel() {
      return this.optimizationLevel;
   }

   public void setOptimizationLevel(int var1) {
      Context.checkOptimizationLevel(var1);
      this.optimizationLevel = var1;
   }

   public final boolean isGeneratingSource() {
      return this.generatingSource;
   }

   public boolean getWarnTrailingComma() {
      return this.warnTrailingComma;
   }

   public void setWarnTrailingComma(boolean var1) {
      this.warnTrailingComma = var1;
   }

   public final boolean isStrictMode() {
      return this.strictMode;
   }

   public void setStrictMode(boolean var1) {
      this.strictMode = var1;
   }

   public final boolean reportWarningAsError() {
      return this.warningAsError;
   }

   public void setGeneratingSource(boolean var1) {
      this.generatingSource = var1;
   }

   public boolean isGenerateObserverCount() {
      return this.generateObserverCount;
   }

   public void setGenerateObserverCount(boolean var1) {
      this.generateObserverCount = var1;
   }

   public boolean isRecordingComments() {
      return this.recordingComments;
   }

   public void setRecordingComments(boolean var1) {
      this.recordingComments = var1;
   }

   public boolean isRecordingLocalJsDocComments() {
      return this.recordingLocalJsDocComments;
   }

   public void setRecordingLocalJsDocComments(boolean var1) {
      this.recordingLocalJsDocComments = var1;
   }

   public void setRecoverFromErrors(boolean var1) {
      this.recoverFromErrors = var1;
   }

   public boolean recoverFromErrors() {
      return this.recoverFromErrors;
   }

   public void setIdeMode(boolean var1) {
      this.ideMode = var1;
   }

   public boolean isIdeMode() {
      return this.ideMode;
   }

   public Set<String> getActivationNames() {
      return this.activationNames;
   }

   public void setActivationNames(Set<String> var1) {
      this.activationNames = var1;
   }

   public void setAllowSharpComments(boolean var1) {
      this.allowSharpComments = var1;
   }

   public boolean getAllowSharpComments() {
      return this.allowSharpComments;
   }

   public static CompilerEnvirons ideEnvirons() {
      CompilerEnvirons var0 = new CompilerEnvirons();
      var0.setRecoverFromErrors(true);
      var0.setRecordingComments(true);
      var0.setStrictMode(true);
      var0.setWarnTrailingComma(true);
      var0.setLanguageVersion(170);
      var0.setReservedKeywordAsIdentifier(true);
      var0.setIdeMode(true);
      var0.setErrorReporter(new ErrorCollector());
      return var0;
   }
}
