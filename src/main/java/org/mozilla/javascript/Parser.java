package org.mozilla.javascript;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.mozilla.javascript.ast.ArrayComprehension;
import org.mozilla.javascript.ast.ArrayComprehensionLoop;
import org.mozilla.javascript.ast.ArrayLiteral;
import org.mozilla.javascript.ast.Assignment;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.BigIntLiteral;
import org.mozilla.javascript.ast.Block;
import org.mozilla.javascript.ast.BreakStatement;
import org.mozilla.javascript.ast.CatchClause;
import org.mozilla.javascript.ast.Comment;
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.ContinueStatement;
import org.mozilla.javascript.ast.DestructuringForm;
import org.mozilla.javascript.ast.DoLoop;
import org.mozilla.javascript.ast.ElementGet;
import org.mozilla.javascript.ast.EmptyExpression;
import org.mozilla.javascript.ast.EmptyStatement;
import org.mozilla.javascript.ast.ErrorNode;
import org.mozilla.javascript.ast.ExpressionStatement;
import org.mozilla.javascript.ast.ForInLoop;
import org.mozilla.javascript.ast.ForLoop;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.GeneratorExpression;
import org.mozilla.javascript.ast.GeneratorExpressionLoop;
import org.mozilla.javascript.ast.IdeErrorReporter;
import org.mozilla.javascript.ast.IfStatement;
import org.mozilla.javascript.ast.InfixExpression;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.KeywordLiteral;
import org.mozilla.javascript.ast.Label;
import org.mozilla.javascript.ast.LabeledStatement;
import org.mozilla.javascript.ast.LetNode;
import org.mozilla.javascript.ast.Loop;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.NewExpression;
import org.mozilla.javascript.ast.NumberLiteral;
import org.mozilla.javascript.ast.ObjectLiteral;
import org.mozilla.javascript.ast.ObjectProperty;
import org.mozilla.javascript.ast.ParenthesizedExpression;
import org.mozilla.javascript.ast.PropertyGet;
import org.mozilla.javascript.ast.RegExpLiteral;
import org.mozilla.javascript.ast.ReturnStatement;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.StringLiteral;
import org.mozilla.javascript.ast.SwitchCase;
import org.mozilla.javascript.ast.SwitchStatement;
import org.mozilla.javascript.ast.TaggedTemplateLiteral;
import org.mozilla.javascript.ast.TemplateCharacters;
import org.mozilla.javascript.ast.TemplateLiteral;
import org.mozilla.javascript.ast.ThrowStatement;
import org.mozilla.javascript.ast.TryStatement;
import org.mozilla.javascript.ast.UnaryExpression;
import org.mozilla.javascript.ast.UpdateExpression;
import org.mozilla.javascript.ast.VariableDeclaration;
import org.mozilla.javascript.ast.VariableInitializer;
import org.mozilla.javascript.ast.WhileLoop;
import org.mozilla.javascript.ast.WithStatement;
import org.mozilla.javascript.ast.XmlDotQuery;
import org.mozilla.javascript.ast.XmlElemRef;
import org.mozilla.javascript.ast.XmlExpression;
import org.mozilla.javascript.ast.XmlLiteral;
import org.mozilla.javascript.ast.XmlMemberGet;
import org.mozilla.javascript.ast.XmlPropRef;
import org.mozilla.javascript.ast.XmlRef;
import org.mozilla.javascript.ast.XmlString;
import org.mozilla.javascript.ast.Yield;

public class Parser {
   public static final int ARGC_LIMIT = 65536;
   static final int CLEAR_TI_MASK = 65535;
   static final int TI_AFTER_EOL = 65536;
   static final int TI_CHECK_LABEL = 131072;
   CompilerEnvirons compilerEnv;
   private ErrorReporter errorReporter;
   private IdeErrorReporter errorCollector;
   private String sourceURI;
   private char[] sourceChars;
   boolean calledByCompileFunction;
   private boolean parseFinished;
   private TokenStream ts;
   private int currentFlaggedToken = 0;
   private int currentToken;
   private int syntaxErrorCount;
   private List<Comment> scannedComments;
   private Comment currentJsDocComment;
   protected int nestingOfFunction;
   private LabeledStatement currentLabel;
   private boolean inDestructuringAssignment;
   protected boolean inUseStrictDirective;
   ScriptNode currentScriptOrFn;
   Scope currentScope;
   private int endFlags;
   private boolean inForInit;
   private Map<String, LabeledStatement> labelSet;
   private List<Loop> loopSet;
   private List<Jump> loopAndSwitchSet;
   private int prevNameTokenStart;
   private String prevNameTokenString = "";
   private int prevNameTokenLineno;
   private boolean defaultUseStrictDirective;
   private static final int PROP_ENTRY = 1;
   private static final int GET_ENTRY = 2;
   private static final int SET_ENTRY = 4;
   private static final int METHOD_ENTRY = 8;

   public Parser() {
      this(new CompilerEnvirons());
   }

   public Parser(CompilerEnvirons var1) {
      this(var1, var1.getErrorReporter());
   }

   public Parser(CompilerEnvirons var1, ErrorReporter var2) {
      this.compilerEnv = var1;
      this.errorReporter = var2;
      if (var2 instanceof IdeErrorReporter) {
         this.errorCollector = (IdeErrorReporter)var2;
      }
   }

   void addStrictWarning(String var1, String var2) {
      int var3 = -1;
      int var4 = -1;
      if (this.ts != null) {
         var3 = this.ts.tokenBeg;
         var4 = this.ts.tokenEnd - this.ts.tokenBeg;
      }

      this.addStrictWarning(var1, var2, var3, var4);
   }

   void addStrictWarning(String var1, String var2, int var3, int var4) {
      if (this.compilerEnv.isStrictMode()) {
         this.addWarning(var1, var2, var3, var4);
      }
   }

   void addWarning(String var1, String var2) {
      int var3 = -1;
      int var4 = -1;
      if (this.ts != null) {
         var3 = this.ts.tokenBeg;
         var4 = this.ts.tokenEnd - this.ts.tokenBeg;
      }

      this.addWarning(var1, var2, var3, var4);
   }

   void addWarning(String var1, int var2, int var3) {
      this.addWarning(var1, null, var2, var3);
   }

   void addWarning(String var1, String var2, int var3, int var4) {
      String var5 = this.lookupMessage(var1, var2);
      if (this.compilerEnv.reportWarningAsError()) {
         this.addError(var1, var2, var3, var4);
      } else if (this.errorCollector != null) {
         this.errorCollector.warning(var5, this.sourceURI, var3, var4);
      } else if (this.ts != null) {
         this.errorReporter.warning(var5, this.sourceURI, this.ts.getLineno(), this.ts.getLine(), this.ts.getOffset());
      } else {
         this.errorReporter.warning(var5, this.sourceURI, 1, "", 1);
      }
   }

   void addError(String var1) {
      if (this.ts == null) {
         this.addError(var1, 0, 0);
      } else {
         this.addError(var1, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
      }
   }

   void addError(String var1, int var2, int var3) {
      this.addError(var1, null, var2, var3);
   }

   void addError(String var1, String var2) {
      if (this.ts == null) {
         this.addError(var1, var2, 0, 0);
      } else {
         this.addError(var1, var2, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
      }
   }

   void addError(String var1, int var2) {
      String var3 = Character.toString((char)var2);
      this.addError(var1, var3);
   }

   void addError(String var1, String var2, int var3, int var4) {
      this.syntaxErrorCount++;
      String var5 = this.lookupMessage(var1, var2);
      if (this.errorCollector != null) {
         this.errorCollector.error(var5, this.sourceURI, var3, var4);
      } else {
         int var6 = 1;
         int var7 = 1;
         String var8 = "";
         if (this.ts != null) {
            var6 = this.ts.getLineno();
            var8 = this.ts.getLine();
            var7 = this.ts.getOffset();
         }

         this.errorReporter.error(var5, this.sourceURI, var6, var8, var7);
      }
   }

   private void addStrictWarning(String var1, String var2, int var3, int var4, int var5, String var6, int var7) {
      if (this.compilerEnv.isStrictMode()) {
         this.addWarning(var1, var2, var3, var4, var5, var6, var7);
      }
   }

   private void addWarning(String var1, String var2, int var3, int var4, int var5, String var6, int var7) {
      String var8 = this.lookupMessage(var1, var2);
      if (this.compilerEnv.reportWarningAsError()) {
         this.addError(var1, var2, var3, var4, var5, var6, var7);
      } else if (this.errorCollector != null) {
         this.errorCollector.warning(var8, this.sourceURI, var3, var4);
      } else {
         this.errorReporter.warning(var8, this.sourceURI, var5, var6, var7);
      }
   }

   private void addError(String var1, String var2, int var3, int var4, int var5, String var6, int var7) {
      this.syntaxErrorCount++;
      String var8 = this.lookupMessage(var1, var2);
      if (this.errorCollector != null) {
         this.errorCollector.error(var8, this.sourceURI, var3, var4);
      } else {
         this.errorReporter.error(var8, this.sourceURI, var5, var6, var7);
      }
   }

   String lookupMessage(String var1) {
      return this.lookupMessage(var1, null);
   }

   String lookupMessage(String var1, String var2) {
      return var2 == null ? ScriptRuntime.getMessageById(var1) : ScriptRuntime.getMessageById(var1, var2);
   }

   void reportError(String var1) {
      this.reportError(var1, null);
   }

   void reportError(String var1, String var2) {
      if (this.ts == null) {
         this.reportError(var1, var2, 1, 1);
      } else {
         this.reportError(var1, var2, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
      }
   }

   void reportError(String var1, int var2, int var3) {
      this.reportError(var1, null, var2, var3);
   }

   void reportError(String var1, String var2, int var3, int var4) {
      this.addError(var1, var2, var3, var4);
      if (!this.compilerEnv.recoverFromErrors()) {
         throw new Parser.ParserException();
      }
   }

   private static int getNodeEnd(AstNode var0) {
      return var0.getPosition() + var0.getLength();
   }

   private void recordComment(int var1, String var2) {
      if (this.scannedComments == null) {
         this.scannedComments = new ArrayList<>();
      }

      Comment var3 = new Comment(this.ts.tokenBeg, this.ts.getTokenLength(), this.ts.commentType, var2);
      if (this.ts.commentType == Token.CommentType.JSDOC && this.compilerEnv.isRecordingLocalJsDocComments()) {
         this.currentJsDocComment = new Comment(this.ts.tokenBeg, this.ts.getTokenLength(), this.ts.commentType, var2);
         this.currentJsDocComment.setLineno(var1);
      }

      var3.setLineno(var1);
      this.scannedComments.add(var3);
   }

   private Comment getAndResetJsDoc() {
      Comment var1 = this.currentJsDocComment;
      this.currentJsDocComment = null;
      return var1;
   }

   private int peekToken() throws IOException {
      if (this.currentFlaggedToken != 0) {
         return this.currentToken;
      }

      int var1 = this.ts.getLineno();
      int var2 = this.ts.getToken();
      boolean var3 = false;

      while (var2 == 1 || var2 == 165) {
         if (var2 == 1) {
            var1++;
            var3 = true;
            var2 = this.ts.getToken();
         } else {
            if (this.compilerEnv.isRecordingComments()) {
               String var4 = this.ts.getAndResetCurrentComment();
               this.recordComment(var1, var4);
               break;
            }

            var2 = this.ts.getToken();
         }
      }

      this.currentToken = var2;
      this.currentFlaggedToken = var2 | (var3 ? 65536 : 0);
      return this.currentToken;
   }

   private int peekFlaggedToken() throws IOException {
      this.peekToken();
      return this.currentFlaggedToken;
   }

   private void consumeToken() {
      this.currentFlaggedToken = 0;
   }

   private int nextToken() throws IOException {
      int var1 = this.peekToken();
      this.consumeToken();
      return var1;
   }

   private boolean matchToken(int var1, boolean var2) throws IOException {
      int var3;
      for (var3 = this.peekToken(); var3 == 165 && var2; var3 = this.peekToken()) {
         this.consumeToken();
      }

      if (var3 != var1) {
         return false;
      }

      this.consumeToken();
      return true;
   }

   private int peekTokenOrEOL() throws IOException {
      int var1 = this.peekToken();
      if ((this.currentFlaggedToken & 65536) != 0) {
         var1 = 1;
      }

      return var1;
   }

   private boolean mustMatchToken(int var1, String var2, boolean var3) throws IOException {
      return this.mustMatchToken(var1, var2, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg, var3);
   }

   private boolean mustMatchToken(int var1, String var2, int var3, int var4, boolean var5) throws IOException {
      if (this.matchToken(var1, var5)) {
         return true;
      }

      this.reportError(var2, var3, var4);
      return false;
   }

   private void mustHaveXML() {
      if (!this.compilerEnv.isXmlAvailable()) {
         this.reportError("msg.XML.not.available");
      }
   }

   public boolean eof() {
      return this.ts.eof();
   }

   boolean insideFunction() {
      return this.nestingOfFunction != 0;
   }

   void pushScope(Scope var1) {
      Scope var2 = var1.getParentScope();
      if (var2 != null) {
         if (var2 != this.currentScope) {
            this.codeBug();
         }
      } else {
         this.currentScope.addChildScope(var1);
      }

      this.currentScope = var1;
   }

   void popScope() {
      this.currentScope = this.currentScope.getParentScope();
   }

   private void enterLoop(Loop var1) {
      if (this.loopSet == null) {
         this.loopSet = new ArrayList<>();
      }

      this.loopSet.add(var1);
      if (this.loopAndSwitchSet == null) {
         this.loopAndSwitchSet = new ArrayList<>();
      }

      this.loopAndSwitchSet.add(var1);
      this.pushScope(var1);
      if (this.currentLabel != null) {
         this.currentLabel.setStatement(var1);
         this.currentLabel.getFirstLabel().setLoop(var1);
         var1.setRelative(-this.currentLabel.getPosition());
      }
   }

   private void exitLoop() {
      this.loopSet.remove(this.loopSet.size() - 1);
      this.loopAndSwitchSet.remove(this.loopAndSwitchSet.size() - 1);
      this.popScope();
   }

   private void restoreRelativeLoopPosition(Loop var1) {
      if (var1.getParent() != null) {
         var1.setRelative(var1.getParent().getPosition());
      }
   }

   private void enterSwitch(SwitchStatement var1) {
      if (this.loopAndSwitchSet == null) {
         this.loopAndSwitchSet = new ArrayList<>();
      }

      this.loopAndSwitchSet.add(var1);
   }

   private void exitSwitch() {
      this.loopAndSwitchSet.remove(this.loopAndSwitchSet.size() - 1);
   }

   public AstRoot parse(String var1, String var2, int var3) {
      if (this.parseFinished) {
         throw new IllegalStateException("parser reused");
      }

      this.sourceURI = var2;
      if (this.compilerEnv.isIdeMode()) {
         this.sourceChars = var1.toCharArray();
      }

      this.ts = new TokenStream(this, null, var1, var3);

      try {
         return this.parse();
      } catch (IOException var8) {
         throw new IllegalStateException();
      } finally {
         this.parseFinished = true;
      }
   }

   @Deprecated
   public AstRoot parse(Reader var1, String var2, int var3) throws IOException {
      if (this.parseFinished) {
         throw new IllegalStateException("parser reused");
      }

      if (this.compilerEnv.isIdeMode()) {
         return this.parse(Kit.readReader(var1), var2, var3);
      }

      try {
         this.sourceURI = var2;
         this.ts = new TokenStream(this, var1, null, var3);
         return this.parse();
      } finally {
         this.parseFinished = true;
      }
   }

   private AstRoot parse() throws IOException {
      byte var1 = 0;
      AstRoot var2 = new AstRoot(var1);
      this.currentScope = this.currentScriptOrFn = var2;
      int var3 = this.ts.lineno;
      int var4 = var1;
      boolean var5 = true;
      boolean var6 = this.inUseStrictDirective;
      this.inUseStrictDirective = this.defaultUseStrictDirective;
      if (this.inUseStrictDirective) {
         var2.setInStrictMode(true);
      }

      try {
         while (true) {
            int var7 = this.peekToken();
            if (var7 <= 0) {
               break;
            }

            AstNode var20;
            if (var7 == 113) {
               this.consumeToken();

               try {
                  var20 = this.function(this.calledByCompileFunction ? 2 : 1);
               } catch (Parser.ParserException var14) {
                  break;
               }
            } else if (var7 == 165) {
               var20 = this.scannedComments.get(this.scannedComments.size() - 1);
               this.consumeToken();
            } else {
               var20 = this.statement();
               if (var5) {
                  String var9 = getDirective(var20);
                  if (var9 == null) {
                     var5 = false;
                  } else if (var9.equals("use strict")) {
                     this.inUseStrictDirective = true;
                     var2.setInStrictMode(true);
                  }
               }
            }

            var4 = getNodeEnd(var20);
            var2.addChildToBack(var20);
            var20.setParent(var2);
         }
      } catch (StackOverflowError var15) {
         String var8 = this.lookupMessage("msg.too.deep.parser.recursion");
         if (!this.compilerEnv.isIdeMode()) {
            throw Context.reportRuntimeError(var8, this.sourceURI, this.ts.lineno, null, 0);
         }
      } finally {
         this.inUseStrictDirective = var6;
      }

      if (this.syntaxErrorCount != 0) {
         String var17 = String.valueOf(this.syntaxErrorCount);
         var17 = this.lookupMessage("msg.got.syntax.errors", var17);
         if (!this.compilerEnv.isIdeMode()) {
            throw this.errorReporter.runtimeError(var17, this.sourceURI, var3, null, 0);
         }
      }

      if (this.scannedComments != null) {
         int var19 = this.scannedComments.size() - 1;
         var4 = Math.max(var4, getNodeEnd(this.scannedComments.get(var19)));

         for (Comment var22 : this.scannedComments) {
            var2.addComment(var22);
         }
      }

      var2.setLength(var4 - var1);
      var2.setSourceName(this.sourceURI);
      var2.setBaseLineno(var3);
      var2.setEndLineno(this.ts.lineno);
      return var2;
   }

   private AstNode parseFunctionBody(int var1, FunctionNode var2) throws IOException {
      boolean var3 = false;
      if (!this.matchToken(88, true)) {
         if (this.compilerEnv.getLanguageVersion() < 180 && var1 != 4) {
            this.reportError("msg.no.brace.body");
         } else {
            var3 = true;
         }
      }

      boolean var4 = var1 == 4;
      this.nestingOfFunction++;
      int var5 = this.ts.tokenBeg;
      Block var6 = new Block(var5);
      boolean var7 = true;
      boolean var8 = this.inUseStrictDirective;
      this.inUseStrictDirective = false;
      var6.setLineno(this.ts.lineno);

      try {
         if (var3) {
            AstNode var17 = this.assignExpr();
            ReturnStatement var19 = new ReturnStatement(var17.getPosition(), var17.getLength(), var17);
            var19.putProp(25, Boolean.TRUE);
            var6.putProp(25, Boolean.TRUE);
            if (var4) {
               var19.putProp(27, Boolean.TRUE);
            }

            var6.addStatement(var19);
         } else {
            label93:
            while (true) {
               int var10 = this.peekToken();
               AstNode var9;
               switch (var10) {
                  case -1:
                  case 0:
                  case 89:
                     break label93;
                  case 113:
                     this.consumeToken();
                     var9 = this.function(1);
                     break;
                  case 165:
                     this.consumeToken();
                     var9 = this.scannedComments.get(this.scannedComments.size() - 1);
                     break;
                  default:
                     var9 = this.statement();
                     if (var7) {
                        String var11 = getDirective(var9);
                        if (var11 == null) {
                           var7 = false;
                        } else if (var11.equals("use strict")) {
                           this.inUseStrictDirective = true;
                           var2.setInStrictMode(true);
                           if (!var8) {
                              this.setRequiresActivation();
                           }
                        }
                     }
               }

               var6.addStatement(var9);
            }
         }
      } catch (Parser.ParserException var15) {
      } finally {
         this.nestingOfFunction--;
         this.inUseStrictDirective = var8;
      }

      int var18 = this.ts.tokenEnd;
      this.getAndResetJsDoc();
      if (!var3 && this.mustMatchToken(89, "msg.no.brace.after.body", true)) {
         var18 = this.ts.tokenEnd;
      }

      var6.setLength(var18 - var5);
      return var6;
   }

   private static String getDirective(AstNode var0) {
      if (var0 instanceof ExpressionStatement) {
         AstNode var1 = ((ExpressionStatement)var0).getExpression();
         if (var1 instanceof StringLiteral) {
            return ((StringLiteral)var1).getValue();
         }
      }

      return null;
   }

   private void parseFunctionParams(FunctionNode var1) throws IOException {
      if (this.matchToken(91, true)) {
         var1.setRp(this.ts.tokenBeg - var1.getPosition());
      } else {
         HashMap var2 = null;
         HashSet var3 = new HashSet();

         do {
            int var4 = this.peekToken();
            if (var4 == 91) {
               if (var1.hasRestParameter()) {
                  this.reportError("msg.parm.after.rest", this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
               }

               var1.putIntProp(29, 1);
               break;
            }

            if (var4 != 86 && var4 != 88) {
               boolean var10 = false;
               if (var4 == 174) {
                  if (var1.hasRestParameter()) {
                     this.reportError("msg.parm.after.rest", this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
                  }

                  var1.setHasRestParameter(true);
                  var10 = true;
                  this.consumeToken();
               }

               if (this.mustMatchToken(39, "msg.no.parm", true)) {
                  if (!var10 && var1.hasRestParameter()) {
                     this.reportError("msg.parm.after.rest", this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
                  }

                  Name var12 = this.createNameNode();
                  Comment var7 = this.getAndResetJsDoc();
                  if (var7 != null) {
                     var12.setJsDocNode(var7);
                  }

                  var1.addParam(var12);
                  String var8 = this.ts.getString();
                  this.defineSymbol(90, var8);
                  if (this.inUseStrictDirective) {
                     if ("eval".equals(var8) || "arguments".equals(var8)) {
                        this.reportError("msg.bad.id.strict", var8);
                     }

                     if (var3.contains(var8)) {
                        this.addError("msg.dup.param.strict", var8);
                     }

                     var3.add(var8);
                  }
               } else {
                  var1.addParam(this.makeErrorNode());
               }
            } else {
               if (var1.hasRestParameter()) {
                  this.reportError("msg.parm.after.rest", this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
               }

               AstNode var5 = this.destructuringPrimaryExpr();
               this.markDestructuring(var5);
               var1.addParam(var5);
               if (var2 == null) {
                  var2 = new HashMap();
               }

               String var6 = this.currentScriptOrFn.getNextTempName();
               this.defineSymbol(90, var6, false);
               var2.put(var6, var5);
            }
         } while (this.matchToken(92, true));

         if (var2 != null) {
            Node var9 = new Node(92);

            for (Entry var13 : var2.entrySet()) {
               Node var14 = this.createDestructuringAssignment(126, (Node)var13.getValue(), this.createName((String)var13.getKey()));
               var9.addChildToBack(var14);
            }

            var1.putProp(23, var9);
         }

         if (this.mustMatchToken(91, "msg.no.paren.after.parms", true)) {
            var1.setRp(this.ts.tokenBeg - var1.getPosition());
         }
      }
   }

   private FunctionNode function(int var1) throws IOException {
      return this.function(var1, false);
   }

   private FunctionNode function(int var1, boolean var2) throws IOException {
      int var3 = var1;
      int var4 = this.ts.lineno;
      int var5 = this.ts.tokenBeg;
      Name var6 = null;
      AstNode var7 = null;
      if (this.matchToken(39, true)) {
         var6 = this.createNameNode(true, 39);
         if (this.inUseStrictDirective) {
            String var8 = var6.getIdentifier();
            if ("eval".equals(var8) || "arguments".equals(var8)) {
               this.reportError("msg.bad.id.strict", var8);
            }
         }

         if (!this.matchToken(90, true)) {
            if (this.compilerEnv.isAllowMemberExprAsFunctionName()) {
               Name var15 = var6;
               var6 = null;
               var7 = this.memberExprTail(false, var15);
            }

            this.mustMatchToken(90, "msg.no.paren.parms", true);
         }
      } else if (!this.matchToken(90, true)) {
         if (this.matchToken(23, true) && this.compilerEnv.getLanguageVersion() >= 200) {
            return this.function(var1, true);
         }

         if (this.compilerEnv.isAllowMemberExprAsFunctionName()) {
            var7 = this.memberExpr(false);
         }

         this.mustMatchToken(90, "msg.no.paren.parms", true);
      }

      int var16 = this.currentToken == 90 ? this.ts.tokenBeg : -1;
      if (var7 != null) {
         var3 = 2;
      }

      if (var3 != 2 && var6 != null && var6.length() > 0) {
         this.defineSymbol(113, var6.getIdentifier());
      }

      FunctionNode var9 = new FunctionNode(var5, var6);
      var9.setFunctionType(var1);
      if (var2) {
         var9.setIsES6Generator();
      }

      if (var16 != -1) {
         var9.setLp(var16 - var5);
      }

      var9.setJsDocNode(this.getAndResetJsDoc());
      Parser.PerFunctionVariables var10 = new Parser.PerFunctionVariables(var9);

      try {
         this.parseFunctionParams(var9);
         var9.setBody(this.parseFunctionBody(var1, var9));
         var9.setEncodedSourceBounds(var5, this.ts.tokenEnd);
         var9.setLength(this.ts.tokenEnd - var5);
         if (this.compilerEnv.isStrictMode() && !var9.getBody().hasConsistentReturnUsage()) {
            String var11 = var6 != null && var6.length() > 0 ? "msg.no.return.value" : "msg.anon.no.return.value";
            this.addStrictWarning(var11, var6 == null ? "" : var6.getIdentifier());
         }
      } finally {
         var10.restore();
      }

      if (var7 != null) {
         Kit.codeBug();
         var9.setMemberExprNode(var7);
      }

      var9.setSourceName(this.sourceURI);
      var9.setBaseLineno(var4);
      var9.setEndLineno(this.ts.lineno);
      if (this.compilerEnv.isIdeMode()) {
         var9.setParentScope(this.currentScope);
      }

      return var9;
   }

   private AstNode arrowFunction(AstNode var1) throws IOException {
      int var2 = this.ts.lineno;
      int var3 = var1 != null ? var1.getPosition() : -1;
      FunctionNode var4 = new FunctionNode(var3);
      var4.setFunctionType(4);
      var4.setJsDocNode(this.getAndResetJsDoc());
      HashMap var5 = new HashMap();
      HashSet var6 = new HashSet();
      Parser.PerFunctionVariables var7 = new Parser.PerFunctionVariables(var4);

      try {
         if (var1 instanceof ParenthesizedExpression) {
            var4.setParens(0, var1.getLength());
            if (var1.getIntProp(29, 0) == 1) {
               var4.putIntProp(29, 1);
            }

            AstNode var8 = ((ParenthesizedExpression)var1).getExpression();
            if (!(var8 instanceof EmptyExpression)) {
               this.arrowFunctionParams(var4, var8, var5, var6);
            }
         } else {
            this.arrowFunctionParams(var4, var1, var5, var6);
         }

         if (!var5.isEmpty()) {
            Node var15 = new Node(92);

            for (Entry var10 : var5.entrySet()) {
               Node var11 = this.createDestructuringAssignment(126, (Node)var10.getValue(), this.createName((String)var10.getKey()));
               var15.addChildToBack(var11);
            }

            var4.putProp(23, var15);
         }

         var4.setBody(this.parseFunctionBody(4, var4));
         var4.setEncodedSourceBounds(var3, this.ts.tokenEnd);
         var4.setLength(this.ts.tokenEnd - var3);
      } finally {
         var7.restore();
      }

      if (var4.isGenerator()) {
         this.reportError("msg.arrowfunction.generator");
         return this.makeErrorNode();
      } else {
         var4.setSourceName(this.sourceURI);
         var4.setBaseLineno(var2);
         var4.setEndLineno(this.ts.lineno);
         return var4;
      }
   }

   private void arrowFunctionParams(FunctionNode var1, AstNode var2, Map<String, Node> var3, Set<String> var4) {
      if (!(var2 instanceof ArrayLiteral) && !(var2 instanceof ObjectLiteral)) {
         if (var2 instanceof InfixExpression && var2.getType() == 92) {
            this.arrowFunctionParams(var1, ((InfixExpression)var2).getLeft(), var3, var4);
            this.arrowFunctionParams(var1, ((InfixExpression)var2).getRight(), var3, var4);
         } else if (var2 instanceof Name) {
            var1.addParam(var2);
            String var6 = ((Name)var2).getIdentifier();
            this.defineSymbol(90, var6);
            if (this.inUseStrictDirective) {
               if ("eval".equals(var6) || "arguments".equals(var6)) {
                  this.reportError("msg.bad.id.strict", var6);
               }

               if (var4.contains(var6)) {
                  this.addError("msg.dup.param.strict", var6);
               }

               var4.add(var6);
            }
         } else {
            this.reportError("msg.no.parm", var2.getPosition(), var2.getLength());
            var1.addParam(this.makeErrorNode());
         }
      } else {
         this.markDestructuring(var2);
         var1.addParam(var2);
         String var5 = this.currentScriptOrFn.getNextTempName();
         this.defineSymbol(90, var5, false);
         var3.put(var5, var2);
      }
   }

   private AstNode statements(AstNode var1) throws IOException {
      if (this.currentToken != 88 && !this.compilerEnv.isIdeMode()) {
         this.codeBug();
      }

      int var2 = this.ts.tokenBeg;
      AstNode var3 = var1 != null ? var1 : new Block(var2);
      var3.setLineno(this.ts.lineno);

      int var4;
      while ((var4 = this.peekToken()) > 0 && var4 != 89) {
         var3.addChild(this.statement());
      }

      var3.setLength(this.ts.tokenBeg - var2);
      return var3;
   }

   private AstNode statements() throws IOException {
      return this.statements(null);
   }

   private Parser.ConditionData condition() throws IOException {
      Parser.ConditionData var1 = new Parser.ConditionData();
      if (this.mustMatchToken(90, "msg.no.paren.cond", true)) {
         var1.lp = this.ts.tokenBeg;
      }

      var1.condition = this.expr(false);
      if (this.mustMatchToken(91, "msg.no.paren.after.cond", true)) {
         var1.rp = this.ts.tokenBeg;
      }

      if (var1.condition instanceof Assignment) {
         this.addStrictWarning("msg.equal.as.assign", "", var1.condition.getPosition(), var1.condition.getLength());
      }

      return var1;
   }

   private AstNode statement() throws IOException {
      int var1 = this.ts.tokenBeg;

      try {
         AstNode var2 = this.statementHelper();
         if (var2 != null) {
            if (this.compilerEnv.isStrictMode() && !var2.hasSideEffects()) {
               int var3 = var2.getPosition();
               var3 = Math.max(var3, this.lineBeginningFor(var3));
               this.addStrictWarning(var2 instanceof EmptyStatement ? "msg.extra.trailing.semi" : "msg.no.side.effects", "", var3, nodeEnd(var2) - var3);
            }

            int var7 = this.peekToken();
            if (var7 == 165 && var2.getLineno() == this.scannedComments.get(this.scannedComments.size() - 1).getLineno()) {
               var2.setInlineComment(this.scannedComments.get(this.scannedComments.size() - 1));
               this.consumeToken();
            }

            return var2;
         }
      } catch (Parser.ParserException var4) {
      }

      while (true) {
         int var5 = this.peekTokenOrEOL();
         this.consumeToken();
         switch (var5) {
            case -1:
            case 0:
            case 1:
            case 85:
               return new EmptyStatement(var1, this.ts.tokenBeg - var1);
         }
      }
   }

   private AstNode statementHelper() throws IOException {
      if (this.currentLabel != null && this.currentLabel.getStatement() != null) {
         this.currentLabel = null;
      }

      EmptyStatement var1 = null;
      int var2 = this.peekToken();
      int var3 = this.ts.tokenBeg;
      switch (var2) {
         case -1:
            this.consumeToken();
            return this.makeErrorNode();
         case 4:
         case 73:
            var1 = this.returnOrYield(var2, false);
            break;
         case 39:
            var1 = this.nameOrLabel();
            if (!(var1 instanceof ExpressionStatement)) {
               return var1;
            }
            break;
         case 50:
            var1 = this.throwStatement();
            break;
         case 84:
            return this.tryStatement();
         case 85:
            this.consumeToken();
            var3 = this.ts.tokenBeg;
            var1 = new EmptyStatement(var3, this.ts.tokenEnd - var3);
            var1.setLineno(this.ts.lineno);
            return var1;
         case 88:
            return this.block();
         case 113:
            this.consumeToken();
            return this.function(3);
         case 116:
            return this.ifStatement();
         case 118:
            return this.switchStatement();
         case 120:
            var1 = this.defaultXmlNamespace();
            break;
         case 121:
            return this.whileLoop();
         case 122:
            return this.doLoop();
         case 123:
            return this.forLoop();
         case 124:
            var1 = this.breakStatement();
            break;
         case 125:
            var1 = this.continueStatement();
            break;
         case 126:
         case 158:
            this.consumeToken();
            int var8 = this.ts.lineno;
            var1 = this.variables(this.currentToken, this.ts.tokenBeg, true);
            var1.setLineno(var8);
            break;
         case 127:
            if (this.inUseStrictDirective) {
               this.reportError("msg.no.with.strict");
            }

            return this.withStatement();
         case 157:
            var1 = this.letStatement();
            if (!(var1 instanceof VariableDeclaration) || this.peekToken() != 85) {
               return var1;
            }
            break;
         case 164:
            this.consumeToken();
            var1 = new KeywordLiteral(this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg, var2);
            var1.setLineno(this.ts.lineno);
            break;
         case 165:
            return this.scannedComments.get(this.scannedComments.size() - 1);
         default:
            int var4 = this.ts.lineno;
            var1 = new ExpressionStatement(this.expr(false), !this.insideFunction());
            var1.setLineno(var4);
      }

      this.autoInsertSemicolon(var1);
      return var1;
   }

   private void autoInsertSemicolon(AstNode var1) throws IOException {
      int var2 = this.peekFlaggedToken();
      int var3 = var1.getPosition();
      switch (var2 & 65535) {
         case -1:
         case 0:
         case 89:
            this.warnMissingSemi(var3, Math.max(var3 + 1, nodeEnd(var1)));
            break;
         case 85:
            this.consumeToken();
            var1.setLength(this.ts.tokenEnd - var3);
            break;
         default:
            if ((var2 & 65536) == 0) {
               this.reportError("msg.no.semi.stmt");
            } else {
               this.warnMissingSemi(var3, nodeEnd(var1));
            }
      }
   }

   private IfStatement ifStatement() throws IOException {
      if (this.currentToken != 116) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.tokenBeg;
      int var2 = this.ts.lineno;
      int var3 = -1;
      IfStatement var4 = new IfStatement(var1);
      Parser.ConditionData var5 = this.condition();
      AstNode var6 = this.getNextStatementAfterInlineComments(var4);
      AstNode var7 = null;
      if (this.matchToken(117, true)) {
         int var8 = this.peekToken();
         if (var8 == 165) {
            var4.setElseKeyWordInlineComment(this.scannedComments.get(this.scannedComments.size() - 1));
            this.consumeToken();
         }

         var3 = this.ts.tokenBeg - var1;
         var7 = this.statement();
      }

      int var9 = getNodeEnd(var7 != null ? var7 : var6);
      var4.setLength(var9 - var1);
      var4.setCondition(var5.condition);
      var4.setParens(var5.lp - var1, var5.rp - var1);
      var4.setThenPart(var6);
      var4.setElsePart(var7);
      var4.setElsePosition(var3);
      var4.setLineno(var2);
      return var4;
   }

   private SwitchStatement switchStatement() throws IOException {
      if (this.currentToken != 118) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.tokenBeg;
      SwitchStatement var2 = new SwitchStatement(var1);
      if (this.mustMatchToken(90, "msg.no.paren.switch", true)) {
         var2.setLp(this.ts.tokenBeg - var1);
      }

      var2.setLineno(this.ts.lineno);
      AstNode var3 = this.expr(false);
      var2.setExpression(var3);
      this.enterSwitch(var2);

      try {
         if (this.mustMatchToken(91, "msg.no.paren.after.switch", true)) {
            var2.setRp(this.ts.tokenBeg - var1);
         }

         this.mustMatchToken(88, "msg.no.brace.switch", true);
         boolean var4 = false;

         while (true) {
            int var5 = this.nextToken();
            int var6 = this.ts.tokenBeg;
            int var7 = this.ts.lineno;
            AstNode var8 = null;
            switch (var5) {
               case 89:
                  var2.setLength(this.ts.tokenEnd - var1);
                  return var2;
               case 119:
                  var8 = this.expr(false);
                  this.mustMatchToken(107, "msg.no.colon.case", true);
                  break;
               case 120:
                  if (var4) {
                     this.reportError("msg.double.switch.default");
                  }

                  var4 = true;
                  this.mustMatchToken(107, "msg.no.colon.case", true);
                  break;
               case 165:
                  AstNode var9 = this.scannedComments.get(this.scannedComments.size() - 1);
                  var2.addChild(var9);
                  continue;
               default:
                  this.reportError("msg.bad.switch");
                  return var2;
            }

            SwitchCase var15 = new SwitchCase(var6);
            var15.setExpression(var8);
            var15.setLength(this.ts.tokenEnd - var1);
            var15.setLineno(var7);

            while ((var5 = this.peekToken()) != 89 && var5 != 119 && var5 != 120 && var5 != false) {
               if (var5 != 165) {
                  AstNode var16 = this.statement();
                  var15.addStatement(var16);
               } else {
                  Comment var10 = this.scannedComments.get(this.scannedComments.size() - 1);
                  if (var15.getInlineComment() == null && var10.getLineno() == var15.getLineno()) {
                     var15.setInlineComment(var10);
                  } else {
                     var15.addStatement(var10);
                  }

                  this.consumeToken();
               }
            }

            var2.addCase(var15);
         }
      } finally {
         this.exitSwitch();
      }
   }

   private WhileLoop whileLoop() throws IOException {
      if (this.currentToken != 121) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.tokenBeg;
      WhileLoop var2 = new WhileLoop(var1);
      var2.setLineno(this.ts.lineno);
      this.enterLoop(var2);

      try {
         Parser.ConditionData var3 = this.condition();
         var2.setCondition(var3.condition);
         var2.setParens(var3.lp - var1, var3.rp - var1);
         AstNode var4 = this.getNextStatementAfterInlineComments(var2);
         var2.setLength(getNodeEnd(var4) - var1);
         this.restoreRelativeLoopPosition(var2);
         var2.setBody(var4);
      } finally {
         this.exitLoop();
      }

      return var2;
   }

   private DoLoop doLoop() throws IOException {
      if (this.currentToken != 122) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.tokenBeg;
      DoLoop var3 = new DoLoop(var1);
      var3.setLineno(this.ts.lineno);
      this.enterLoop(var3);

      int var2;
      try {
         AstNode var4 = this.getNextStatementAfterInlineComments(var3);
         this.mustMatchToken(121, "msg.no.while.do", true);
         var3.setWhilePosition(this.ts.tokenBeg - var1);
         Parser.ConditionData var5 = this.condition();
         var3.setCondition(var5.condition);
         var3.setParens(var5.lp - var1, var5.rp - var1);
         var2 = getNodeEnd(var4);
         this.restoreRelativeLoopPosition(var3);
         var3.setBody(var4);
      } finally {
         this.exitLoop();
      }

      if (this.matchToken(85, true)) {
         var2 = this.ts.tokenEnd;
      }

      var3.setLength(var2 - var1);
      return var3;
   }

   private int peekUntilNonComment(int var1) throws IOException {
      while (var1 == 165) {
         this.consumeToken();
         var1 = this.peekToken();
      }

      return var1;
   }

   private AstNode getNextStatementAfterInlineComments(AstNode var1) throws IOException {
      AstNode var2 = this.statement();
      if (165 == var2.getType()) {
         AstNode var3 = var2;
         var2 = this.statement();
         if (var1 != null) {
            var1.setInlineComment(var3);
         } else {
            var2.setInlineComment(var3);
         }
      }

      return var2;
   }

   private Loop forLoop() throws IOException {
      if (this.currentToken != 123) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.tokenBeg;
      int var2 = this.ts.lineno;
      boolean var3 = false;
      boolean var4 = false;
      boolean var5 = false;
      int var6 = -1;
      int var7 = -1;
      int var8 = -1;
      int var9 = -1;
      VariableDeclaration var10 = null;
      AstNode var11 = null;
      AstNode var12 = null;
      ForLoop var13 = null;
      Scope var14 = new Scope();
      this.pushScope(var14);

      try {
         if (this.matchToken(39, true)) {
            if ("each".equals(this.ts.getString())) {
               var3 = true;
               var6 = this.ts.tokenBeg - var1;
            } else {
               this.reportError("msg.no.paren.for");
            }
         }

         if (this.mustMatchToken(90, "msg.no.paren.for", true)) {
            var8 = this.ts.tokenBeg - var1;
         }

         int var15 = this.peekToken();
         var10 = this.forLoopInit(var15);
         if (this.matchToken(52, true)) {
            var4 = true;
            var7 = this.ts.tokenBeg - var1;
            this.markDestructuring(var10);
            var11 = this.expr(false);
         } else if (this.compilerEnv.getLanguageVersion() >= 200 && this.matchToken(39, true) && "of".equals(this.ts.getString())) {
            var5 = true;
            var7 = this.ts.tokenBeg - var1;
            this.markDestructuring(var10);
            var11 = this.expr(false);
         } else {
            this.mustMatchToken(85, "msg.no.semi.for", true);
            if (this.peekToken() == 85) {
               var11 = new EmptyExpression(this.ts.tokenBeg, 1);
               var11.setLineno(this.ts.lineno);
            } else {
               var11 = this.expr(false);
            }

            this.mustMatchToken(85, "msg.no.semi.for.cond", true);
            int var16 = this.ts.tokenEnd;
            if (this.peekToken() == 91) {
               var12 = new EmptyExpression(var16, 1);
               var12.setLineno(this.ts.lineno);
            } else {
               var12 = this.expr(false);
            }
         }

         if (this.mustMatchToken(91, "msg.no.paren.for.ctrl", true)) {
            var9 = this.ts.tokenBeg - var1;
         }

         if (!var4 && !var5) {
            ForLoop var29 = new ForLoop(var1);
            var29.setInitializer(var10);
            var29.setCondition(var11);
            var29.setIncrement(var12);
            var13 = var29;
         } else {
            ForInLoop var28 = new ForInLoop(var1);
            if (var10 instanceof VariableDeclaration && var10.getVariables().size() > 1) {
               this.reportError("msg.mult.index");
            }

            if (var5 && var3) {
               this.reportError("msg.invalid.for.each");
            }

            var28.setIterator(var10);
            var28.setIteratedObject(var11);
            var28.setInPosition(var7);
            var28.setIsForEach(var3);
            var28.setEachPosition(var6);
            var28.setIsForOf(var5);
            var13 = var28;
         }

         this.currentScope.replaceWith(var13);
         this.popScope();
         this.enterLoop(var13);

         try {
            AstNode var30 = this.getNextStatementAfterInlineComments(var13);
            var13.setLength(getNodeEnd(var30) - var1);
            this.restoreRelativeLoopPosition(var13);
            var13.setBody(var30);
         } finally {
            this.exitLoop();
         }
      } finally {
         if (this.currentScope == var14) {
            this.popScope();
         }
      }

      var13.setParens(var8, var9);
      var13.setLineno(var2);
      return var13;
   }

   private AstNode forLoopInit(int var1) throws IOException {
      try {
         this.inForInit = true;
         EmptyExpression var2 = null;
         if (var1 == 85) {
            var2 = new EmptyExpression(this.ts.tokenBeg, 1);
            var2.setLineno(this.ts.lineno);
         } else if (var1 != 126 && var1 != 157) {
            var2 = this.expr(false);
         } else {
            this.consumeToken();
            var2 = this.variables(var1, this.ts.tokenBeg, false);
         }

         return var2;
      } finally {
         this.inForInit = false;
      }
   }

   private TryStatement tryStatement() throws IOException {
      if (this.currentToken != 84) {
         this.codeBug();
      }

      this.consumeToken();
      Comment var1 = this.getAndResetJsDoc();
      int var2 = this.ts.tokenBeg;
      int var3 = this.ts.lineno;
      int var4 = -1;
      TryStatement var5 = new TryStatement(var2);

      int var6;
      for (var6 = this.peekToken(); var6 == 165; var6 = this.peekToken()) {
         Comment var7 = this.scannedComments.get(this.scannedComments.size() - 1);
         var5.setInlineComment(var7);
         this.consumeToken();
      }

      if (var6 != 88) {
         this.reportError("msg.no.brace.try");
      }

      AstNode var24 = this.getNextStatementAfterInlineComments(var5);
      int var8 = getNodeEnd(var24);
      ArrayList var9 = null;
      boolean var10 = false;

      int var11;
      for (var11 = this.peekToken(); var11 == 165; var11 = this.peekToken()) {
         Comment var12 = this.scannedComments.get(this.scannedComments.size() - 1);
         var5.setInlineComment(var12);
         this.consumeToken();
      }

      if (var11 == 128) {
         while (this.matchToken(128, true)) {
            int var25 = this.ts.lineno;
            if (var10) {
               this.reportError("msg.catch.unreachable");
            }

            int var13 = this.ts.tokenBeg;
            int var14 = -1;
            int var15 = -1;
            int var16 = -1;
            Name var17 = null;
            AstNode var18 = null;
            switch (this.peekToken()) {
               case 88:
                  if (this.compilerEnv.getLanguageVersion() >= 200) {
                     this.matchToken(88, true);
                  } else {
                     this.reportError("msg.no.paren.catch");
                  }
                  break;
               case 90:
                  this.matchToken(90, true);
                  var14 = this.ts.tokenBeg;
                  this.mustMatchToken(39, "msg.bad.catchcond", true);
                  var17 = this.createNameNode();
                  Comment var19 = this.getAndResetJsDoc();
                  if (var19 != null) {
                     var17.setJsDocNode(var19);
                  }

                  String var20 = var17.getIdentifier();
                  if (this.inUseStrictDirective && ("eval".equals(var20) || "arguments".equals(var20))) {
                     this.reportError("msg.bad.id.strict", var20);
                  }

                  if (this.matchToken(116, true)) {
                     var16 = this.ts.tokenBeg;
                     var18 = this.expr(false);
                  } else {
                     var10 = true;
                  }

                  if (this.mustMatchToken(91, "msg.bad.catchcond", true)) {
                     var15 = this.ts.tokenBeg;
                  }

                  this.mustMatchToken(88, "msg.no.brace.catchblock", true);
                  break;
               default:
                  this.reportError("msg.no.paren.catch");
            }

            Scope var27 = new Scope(var13);
            CatchClause var28 = new CatchClause(var13);
            var28.setLineno(this.ts.lineno);
            this.pushScope(var27);

            try {
               this.statements(var27);
            } finally {
               this.popScope();
            }

            var8 = getNodeEnd(var27);
            var28.setVarName(var17);
            var28.setCatchCondition(var18);
            var28.setBody(var27);
            if (var16 != -1) {
               var28.setIfPosition(var16 - var13);
            }

            var28.setParens(var14, var15);
            var28.setLineno(var25);
            if (this.mustMatchToken(89, "msg.no.brace.after.body", true)) {
               var8 = this.ts.tokenEnd;
            }

            var28.setLength(var8 - var13);
            if (var9 == null) {
               var9 = new ArrayList();
            }

            var9.add(var28);
         }
      } else if (var11 != 129) {
         this.mustMatchToken(129, "msg.try.no.catchfinally", true);
      }

      AstNode var26 = null;
      if (this.matchToken(129, true)) {
         var4 = this.ts.tokenBeg;
         var26 = this.statement();
         var8 = getNodeEnd(var26);
      }

      var5.setLength(var8 - var2);
      var5.setTryBlock(var24);
      var5.setCatchClauses(var9);
      var5.setFinallyBlock(var26);
      if (var4 != -1) {
         var5.setFinallyPosition(var4 - var2);
      }

      var5.setLineno(var3);
      if (var1 != null) {
         var5.setJsDocNode(var1);
      }

      return var5;
   }

   private ThrowStatement throwStatement() throws IOException {
      if (this.currentToken != 50) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.tokenBeg;
      int var2 = this.ts.lineno;
      if (this.peekTokenOrEOL() == 1) {
         this.reportError("msg.bad.throw.eol");
      }

      AstNode var3 = this.expr(false);
      ThrowStatement var4 = new ThrowStatement(var1, var3);
      var4.setLineno(var2);
      return var4;
   }

   private LabeledStatement matchJumpLabelName() throws IOException {
      LabeledStatement var1 = null;
      if (this.peekTokenOrEOL() == 39) {
         this.consumeToken();
         if (this.labelSet != null) {
            var1 = this.labelSet.get(this.ts.getString());
         }

         if (var1 == null) {
            this.reportError("msg.undef.label");
         }
      }

      return var1;
   }

   private BreakStatement breakStatement() throws IOException {
      if (this.currentToken != 124) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.lineno;
      int var2 = this.ts.tokenBeg;
      int var3 = this.ts.tokenEnd;
      Name var4 = null;
      if (this.peekTokenOrEOL() == 39) {
         var4 = this.createNameNode();
         var3 = getNodeEnd(var4);
      }

      LabeledStatement var5 = this.matchJumpLabelName();
      Jump var6 = var5 == null ? null : var5.getFirstLabel();
      if (var6 == null && var4 == null) {
         if (this.loopAndSwitchSet != null && this.loopAndSwitchSet.size() != 0) {
            var6 = this.loopAndSwitchSet.get(this.loopAndSwitchSet.size() - 1);
         } else {
            this.reportError("msg.bad.break", var2, var3 - var2);
         }
      }

      BreakStatement var7 = new BreakStatement(var2, var3 - var2);
      var7.setBreakLabel(var4);
      if (var6 != null) {
         var7.setBreakTarget(var6);
      }

      var7.setLineno(var1);
      return var7;
   }

   private ContinueStatement continueStatement() throws IOException {
      if (this.currentToken != 125) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.lineno;
      int var2 = this.ts.tokenBeg;
      int var3 = this.ts.tokenEnd;
      Name var4 = null;
      if (this.peekTokenOrEOL() == 39) {
         var4 = this.createNameNode();
         var3 = getNodeEnd(var4);
      }

      LabeledStatement var5 = this.matchJumpLabelName();
      Loop var6 = null;
      if (var5 == null && var4 == null) {
         if (this.loopSet != null && this.loopSet.size() != 0) {
            var6 = this.loopSet.get(this.loopSet.size() - 1);
         } else {
            this.reportError("msg.continue.outside");
         }
      } else {
         if (var5 == null || !(var5.getStatement() instanceof Loop)) {
            this.reportError("msg.continue.nonloop", var2, var3 - var2);
         }

         var6 = var5 == null ? null : (Loop)var5.getStatement();
      }

      ContinueStatement var7 = new ContinueStatement(var2, var3 - var2);
      if (var6 != null) {
         var7.setTarget(var6);
      }

      var7.setLabel(var4);
      var7.setLineno(var1);
      return var7;
   }

   private WithStatement withStatement() throws IOException {
      if (this.currentToken != 127) {
         this.codeBug();
      }

      this.consumeToken();
      Comment var1 = this.getAndResetJsDoc();
      int var2 = this.ts.lineno;
      int var3 = this.ts.tokenBeg;
      int var4 = -1;
      int var5 = -1;
      if (this.mustMatchToken(90, "msg.no.paren.with", true)) {
         var4 = this.ts.tokenBeg;
      }

      AstNode var6 = this.expr(false);
      if (this.mustMatchToken(91, "msg.no.paren.after.with", true)) {
         var5 = this.ts.tokenBeg;
      }

      WithStatement var7 = new WithStatement(var3);
      AstNode var8 = this.getNextStatementAfterInlineComments(var7);
      var7.setLength(getNodeEnd(var8) - var3);
      var7.setJsDocNode(var1);
      var7.setExpression(var6);
      var7.setStatement(var8);
      var7.setParens(var4, var5);
      var7.setLineno(var2);
      return var7;
   }

   private AstNode letStatement() throws IOException {
      if (this.currentToken != 157) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.lineno;
      int var2 = this.ts.tokenBeg;
      AstNode var3;
      if (this.peekToken() == 90) {
         var3 = this.let(true, var2);
      } else {
         var3 = this.variables(157, var2, true);
      }

      var3.setLineno(var1);
      return var3;
   }

   private static final boolean nowAllSet(int var0, int var1, int var2) {
      return (var0 & var2) != var2 && (var1 & var2) == var2;
   }

   private AstNode returnOrYield(int var1, boolean var2) throws IOException {
      if (!this.insideFunction()) {
         this.reportError(var1 == 4 ? "msg.bad.return" : "msg.bad.yield");
      }

      this.consumeToken();
      int var3 = this.ts.lineno;
      int var4 = this.ts.tokenBeg;
      int var5 = this.ts.tokenEnd;
      boolean var6 = false;
      if (var1 == 73 && this.compilerEnv.getLanguageVersion() >= 200 && this.peekToken() == 23) {
         var6 = true;
         this.consumeToken();
      }

      AstNode var7 = null;
      switch (this.peekTokenOrEOL()) {
         case -1:
         case 0:
         case 1:
         case 85:
         case 87:
         case 89:
         case 91:
            break;
         case 73:
            if (this.compilerEnv.getLanguageVersion() < 200) {
               break;
            }
         default:
            var7 = this.expr(false);
            var5 = getNodeEnd(var7);
      }

      int var8 = this.endFlags;
      AstNode var9;
      if (var1 == 4) {
         this.endFlags |= var7 == null ? 2 : 4;
         var9 = new ReturnStatement(var4, var5 - var4, var7);
         if (nowAllSet(var8, this.endFlags, 6)) {
            this.addStrictWarning("msg.return.inconsistent", "", var4, var5 - var4);
         }
      } else {
         if (!this.insideFunction()) {
            this.reportError("msg.bad.yield");
         }

         this.endFlags |= 8;
         var9 = new Yield(var4, var5 - var4, var7, var6);
         this.setRequiresActivation();
         this.setIsGenerator();
         if (!var2) {
            var9 = new ExpressionStatement(var9);
         }
      }

      if (this.insideFunction() && nowAllSet(var8, this.endFlags, 12)) {
         FunctionNode var10 = (FunctionNode)this.currentScriptOrFn;
         if (!var10.isES6Generator()) {
            Name var11 = ((FunctionNode)this.currentScriptOrFn).getFunctionName();
            if (var11 != null && var11.length() != 0) {
               this.addError("msg.generator.returns", var11.getIdentifier());
            } else {
               this.addError("msg.anon.generator.returns", "");
            }
         }
      }

      var9.setLineno(var3);
      return var9;
   }

   private AstNode block() throws IOException {
      if (this.currentToken != 88) {
         this.codeBug();
      }

      this.consumeToken();
      int var1 = this.ts.tokenBeg;
      Scope var2 = new Scope(var1);
      var2.setLineno(this.ts.lineno);
      this.pushScope(var2);

      try {
         this.statements(var2);
         this.mustMatchToken(89, "msg.no.brace.block", true);
         var2.setLength(this.ts.tokenEnd - var1);
         return var2;
      } finally {
         this.popScope();
      }
   }

   private AstNode defaultXmlNamespace() throws IOException {
      if (this.currentToken != 120) {
         this.codeBug();
      }

      this.consumeToken();
      this.mustHaveXML();
      this.setRequiresActivation();
      int var1 = this.ts.lineno;
      int var2 = this.ts.tokenBeg;
      if (!this.matchToken(39, true) || !"xml".equals(this.ts.getString())) {
         this.reportError("msg.bad.namespace");
      }

      if (!this.matchToken(39, true) || !"namespace".equals(this.ts.getString())) {
         this.reportError("msg.bad.namespace");
      }

      if (!this.matchToken(93, true)) {
         this.reportError("msg.bad.namespace");
      }

      AstNode var3 = this.expr(false);
      UnaryExpression var4 = new UnaryExpression(var2, getNodeEnd(var3) - var2);
      var4.setOperator(76);
      var4.setOperand(var3);
      var4.setLineno(var1);
      return new ExpressionStatement(var4, true);
   }

   private void recordLabel(Label var1, LabeledStatement var2) throws IOException {
      if (this.peekToken() != 107) {
         this.codeBug();
      }

      this.consumeToken();
      String var3 = var1.getName();
      if (this.labelSet == null) {
         this.labelSet = new HashMap<>();
      } else {
         LabeledStatement var4 = this.labelSet.get(var3);
         if (var4 != null) {
            if (this.compilerEnv.isIdeMode()) {
               Label var5 = var4.getLabelByName(var3);
               this.reportError("msg.dup.label", var5.getAbsolutePosition(), var5.getLength());
            }

            this.reportError("msg.dup.label", var1.getPosition(), var1.getLength());
         }
      }

      var2.addLabel(var1);
      this.labelSet.put(var3, var2);
   }

   private AstNode nameOrLabel() throws IOException {
      if (this.currentToken != 39) {
         throw this.codeBug();
      }

      int var1 = this.ts.tokenBeg;
      this.currentFlaggedToken |= 131072;
      AstNode var2 = this.expr(false);
      if (var2.getType() != 134) {
         ExpressionStatement var13 = new ExpressionStatement(var2, !this.insideFunction());
         var13.lineno = var2.lineno;
         return var13;
      }

      LabeledStatement var3 = new LabeledStatement(var1);
      this.recordLabel((Label)var2, var3);
      var3.setLineno(this.ts.lineno);
      AstNode var4 = null;

      while (this.peekToken() == 39) {
         this.currentFlaggedToken |= 131072;
         var2 = this.expr(false);
         if (var2.getType() != 134) {
            var4 = new ExpressionStatement(var2, !this.insideFunction());
            this.autoInsertSemicolon(var4);
            break;
         }

         this.recordLabel((Label)var2, var3);
      }

      try {
         this.currentLabel = var3;
         if (var4 == null) {
            var4 = this.statementHelper();
            int var5 = this.peekToken();
            if (var5 == 165 && var4.getLineno() == this.scannedComments.get(this.scannedComments.size() - 1).getLineno()) {
               var4.setInlineComment(this.scannedComments.get(this.scannedComments.size() - 1));
               this.consumeToken();
            }
         }
      } finally {
         this.currentLabel = null;

         for (Label var9 : var3.getLabels()) {
            this.labelSet.remove(var9.getName());
         }
      }

      var3.setLength(var4.getParent() == null ? getNodeEnd(var4) - var1 : getNodeEnd(var4));
      var3.setStatement(var4);
      return var3;
   }

   private VariableDeclaration variables(int var1, int var2, boolean var3) throws IOException {
      VariableDeclaration var5 = new VariableDeclaration(var2);
      var5.setType(var1);
      var5.setLineno(this.ts.lineno);
      Comment var6 = this.getAndResetJsDoc();
      if (var6 != null) {
         var5.setJsDocNode(var6);
      }

      int var4;
      do {
         AstNode var7 = null;
         Name var8 = null;
         int var9 = this.peekToken();
         int var10 = this.ts.tokenBeg;
         var4 = this.ts.tokenEnd;
         if (var9 != 86 && var9 != 88) {
            this.mustMatchToken(39, "msg.bad.var", true);
            var8 = this.createNameNode();
            var8.setLineno(this.ts.getLineno());
            if (this.inUseStrictDirective) {
               String var11 = this.ts.getString();
               if ("eval".equals(var11) || "arguments".equals(this.ts.getString())) {
                  this.reportError("msg.bad.id.strict", var11);
               }
            }

            this.defineSymbol(var1, this.ts.getString(), this.inForInit);
         } else {
            var7 = this.destructuringPrimaryExpr();
            var4 = getNodeEnd(var7);
            if (!(var7 instanceof DestructuringForm)) {
               this.reportError("msg.bad.assign.left", var10, var4 - var10);
            }

            this.markDestructuring(var7);
         }

         int var15 = this.ts.lineno;
         Comment var12 = this.getAndResetJsDoc();
         AstNode var13 = null;
         if (this.matchToken(93, true)) {
            var13 = this.assignExpr();
            var4 = getNodeEnd(var13);
         }

         VariableInitializer var14 = new VariableInitializer(var10, var4 - var10);
         if (var7 != null) {
            if (var13 == null && !this.inForInit) {
               this.reportError("msg.destruct.assign.no.init");
            }

            var14.setTarget(var7);
         } else {
            var14.setTarget(var8);
         }

         var14.setInitializer(var13);
         var14.setType(var1);
         var14.setJsDocNode(var12);
         var14.setLineno(var15);
         var5.addVariable(var14);
      } while (this.matchToken(92, true));

      var5.setLength(var4 - var2);
      var5.setIsStatement(var3);
      return var5;
   }

   private AstNode let(boolean var1, int var2) throws IOException {
      LetNode var3 = new LetNode(var2);
      var3.setLineno(this.ts.lineno);
      if (this.mustMatchToken(90, "msg.no.paren.after.let", true)) {
         var3.setLp(this.ts.tokenBeg - var2);
      }

      this.pushScope(var3);

      try {
         VariableDeclaration var4 = this.variables(157, this.ts.tokenBeg, var1);
         var3.setVariables(var4);
         if (this.mustMatchToken(91, "msg.no.paren.let", true)) {
            var3.setRp(this.ts.tokenBeg - var2);
         }

         if (var1 && this.peekToken() == 88) {
            this.consumeToken();
            int var11 = this.ts.tokenBeg;
            AstNode var12 = this.statements();
            this.mustMatchToken(89, "msg.no.curly.let", true);
            var12.setLength(this.ts.tokenEnd - var11);
            var3.setLength(this.ts.tokenEnd - var2);
            var3.setBody(var12);
            var3.setType(157);
         } else {
            AstNode var5 = this.expr(false);
            var3.setLength(getNodeEnd(var5) - var2);
            var3.setBody(var5);
            if (var1) {
               ExpressionStatement var6 = new ExpressionStatement(var3, !this.insideFunction());
               var6.setLineno(var3.getLineno());
               return var6;
            }
         }
      } finally {
         this.popScope();
      }

      return var3;
   }

   void defineSymbol(int var1, String var2) {
      this.defineSymbol(var1, var2, false);
   }

   void defineSymbol(int var1, String var2, boolean var3) {
      if (var2 == null) {
         if (this.compilerEnv.isIdeMode()) {
            return;
         }

         this.codeBug();
      }

      Scope var4 = this.currentScope.getDefiningScope(var2);
      org.mozilla.javascript.ast.Symbol var5 = var4 != null ? var4.getSymbol(var2) : null;
      int var6 = var5 != null ? var5.getDeclType() : -1;
      if (var5 == null || var6 != 158 && var1 != 158 && (var4 != this.currentScope || var6 != 157)) {
         switch (var1) {
            case 90:
               if (var5 != null) {
                  this.addWarning("msg.dup.parms", var2);
               }

               this.currentScriptOrFn.putSymbol(new org.mozilla.javascript.ast.Symbol(var1, var2));
               return;
            case 113:
            case 126:
            case 158:
               if (var5 != null) {
                  if (var6 == 126) {
                     this.addStrictWarning("msg.var.redecl", var2);
                  } else if (var6 == 90) {
                     this.addStrictWarning("msg.var.hides.arg", var2);
                  }
               } else {
                  this.currentScriptOrFn.putSymbol(new org.mozilla.javascript.ast.Symbol(var1, var2));
               }

               return;
            case 157:
               if (var3 || this.currentScope.getType() != 116 && !(this.currentScope instanceof Loop)) {
                  this.currentScope.putSymbol(new org.mozilla.javascript.ast.Symbol(var1, var2));
                  return;
               } else {
                  this.addError("msg.let.decl.not.in.block");
                  return;
               }
            default:
               throw this.codeBug();
         }
      } else {
         this.addError(
            var6 == 158
               ? "msg.const.redecl"
               : (var6 == 157 ? "msg.let.redecl" : (var6 == 126 ? "msg.var.redecl" : (var6 == 113 ? "msg.fn.redecl" : "msg.parm.redecl"))),
            var2
         );
      }
   }

   private AstNode expr(boolean var1) throws IOException {
      AstNode var2 = this.assignExpr();
      int var3 = var2.getPosition();

      while (this.matchToken(92, true)) {
         int var4 = this.ts.tokenBeg;
         if (this.compilerEnv.isStrictMode() && !var2.hasSideEffects()) {
            this.addStrictWarning("msg.no.side.effects", "", var3, nodeEnd(var2) - var3);
         }

         if (this.peekToken() == 73) {
            this.reportError("msg.yield.parenthesized");
         }

         if (var1 && this.peekToken() == 91) {
            var2.putIntProp(29, 1);
            return var2;
         }

         var2 = new InfixExpression(92, var2, this.assignExpr(), var4);
      }

      return var2;
   }

   private AstNode assignExpr() throws IOException {
      int var1 = this.peekToken();
      if (var1 == 73) {
         return this.returnOrYield(var1, true);
      }

      AstNode var2 = this.condExpr();
      boolean var3 = false;
      var1 = this.peekTokenOrEOL();
      if (var1 == 1) {
         var3 = true;
         var1 = this.peekToken();
      }

      if (93 <= var1 && var1 <= 105) {
         if (this.inDestructuringAssignment) {
            this.reportError("msg.destruct.default.vals");
         }

         this.consumeToken();
         Comment var4 = this.getAndResetJsDoc();
         this.markDestructuring(var2);
         int var5 = this.ts.tokenBeg;
         var2 = new Assignment(var1, var2, this.assignExpr(), var5);
         if (var4 != null) {
            var2.setJsDocNode(var4);
         }
      } else if (var1 == 85) {
         if (this.currentJsDocComment != null) {
            var2.setJsDocNode(this.getAndResetJsDoc());
         }
      } else if (!var3 && var1 == 168) {
         this.consumeToken();
         var2 = this.arrowFunction(var2);
      }

      return var2;
   }

   private AstNode condExpr() throws IOException {
      AstNode var1 = this.orExpr();
      if (this.matchToken(106, true)) {
         int var2 = this.ts.lineno;
         int var3 = this.ts.tokenBeg;
         int var4 = -1;
         boolean var5 = this.inForInit;
         this.inForInit = false;

         AstNode var6;
         try {
            var6 = this.assignExpr();
         } finally {
            this.inForInit = var5;
         }

         if (this.mustMatchToken(107, "msg.no.colon.cond", true)) {
            var4 = this.ts.tokenBeg;
         }

         AstNode var7 = this.assignExpr();
         int var8 = var1.getPosition();
         int var9 = getNodeEnd(var7) - var8;
         ConditionalExpression var10 = new ConditionalExpression(var8, var9);
         var10.setLineno(var2);
         var10.setTestExpression(var1);
         var10.setTrueExpression(var6);
         var10.setFalseExpression(var7);
         var10.setQuestionMarkPosition(var3 - var8);
         var10.setColonPosition(var4 - var8);
         var1 = var10;
      }

      return var1;
   }

   private AstNode orExpr() throws IOException {
      AstNode var1 = this.andExpr();
      if (this.matchToken(108, true)) {
         int var2 = this.ts.tokenBeg;
         var1 = new InfixExpression(108, var1, this.orExpr(), var2);
      }

      return var1;
   }

   private AstNode andExpr() throws IOException {
      AstNode var1 = this.bitOrExpr();
      if (this.matchToken(109, true)) {
         int var2 = this.ts.tokenBeg;
         var1 = new InfixExpression(109, var1, this.andExpr(), var2);
      }

      return var1;
   }

   private AstNode bitOrExpr() throws IOException {
      AstNode var1 = this.bitXorExpr();

      while (this.matchToken(9, true)) {
         int var2 = this.ts.tokenBeg;
         var1 = new InfixExpression(9, var1, this.bitXorExpr(), var2);
      }

      return var1;
   }

   private AstNode bitXorExpr() throws IOException {
      AstNode var1 = this.bitAndExpr();

      while (this.matchToken(10, true)) {
         int var2 = this.ts.tokenBeg;
         var1 = new InfixExpression(10, var1, this.bitAndExpr(), var2);
      }

      return var1;
   }

   private AstNode bitAndExpr() throws IOException {
      AstNode var1 = this.eqExpr();

      while (this.matchToken(11, true)) {
         int var2 = this.ts.tokenBeg;
         var1 = new InfixExpression(11, var1, this.eqExpr(), var2);
      }

      return var1;
   }

   private AstNode eqExpr() throws IOException {
      AstNode var1 = this.relExpr();

      while (true) {
         int var2 = this.peekToken();
         int var3 = this.ts.tokenBeg;
         switch (var2) {
            case 12:
            case 13:
            case 46:
            case 47:
               this.consumeToken();
               int var4 = var2;
               if (this.compilerEnv.getLanguageVersion() == 120) {
                  if (var2 == 12) {
                     var4 = 46;
                  } else if (var2 == 13) {
                     var4 = 47;
                  }
               }

               var1 = new InfixExpression(var4, var1, this.relExpr(), var3);
               break;
            default:
               return var1;
         }
      }
   }

   private AstNode relExpr() throws IOException {
      AstNode var1 = this.shiftExpr();

      while (true) {
         int var2 = this.peekToken();
         int var3 = this.ts.tokenBeg;
         switch (var2) {
            case 52:
               if (this.inForInit) {
                  return var1;
               }
            case 14:
            case 15:
            case 16:
            case 17:
            case 53:
               this.consumeToken();
               var1 = new InfixExpression(var2, var1, this.shiftExpr(), var3);
               break;
            default:
               return var1;
         }
      }
   }

   private AstNode shiftExpr() throws IOException {
      AstNode var1 = this.addExpr();

      while (true) {
         int var2 = this.peekToken();
         int var3 = this.ts.tokenBeg;
         switch (var2) {
            case 18:
            case 19:
            case 20:
               this.consumeToken();
               var1 = new InfixExpression(var2, var1, this.addExpr(), var3);
               break;
            default:
               return var1;
         }
      }
   }

   private AstNode addExpr() throws IOException {
      AstNode var1 = this.mulExpr();

      while (true) {
         int var2 = this.peekToken();
         int var3 = this.ts.tokenBeg;
         if (var2 != 21 && var2 != 22) {
            return var1;
         }

         this.consumeToken();
         var1 = new InfixExpression(var2, var1, this.mulExpr(), var3);
      }
   }

   private AstNode mulExpr() throws IOException {
      AstNode var1 = this.expExpr();

      while (true) {
         int var2 = this.peekToken();
         int var3 = this.ts.tokenBeg;
         switch (var2) {
            case 23:
            case 24:
            case 25:
               this.consumeToken();
               var1 = new InfixExpression(var2, var1, this.expExpr(), var3);
               break;
            default:
               return var1;
         }
      }
   }

   private AstNode expExpr() throws IOException {
      AstNode var1 = this.unaryExpr();

      while (true) {
         int var2 = this.peekToken();
         int var3 = this.ts.tokenBeg;
         switch (var2) {
            case 75:
               if (var1 instanceof UnaryExpression) {
                  this.reportError("msg.no.unary.expr.on.left.exp", AstNode.operatorToString(var1.getType()));
                  return this.makeErrorNode();
               }

               this.consumeToken();
               var1 = new InfixExpression(var2, var1, this.expExpr(), var3);
               break;
            default:
               return var1;
         }
      }
   }

   private AstNode unaryExpr() throws IOException {
      int var2 = this.peekToken();
      if (var2 == 165) {
         this.consumeToken();
         var2 = this.peekUntilNonComment(var2);
      }

      int var3 = this.ts.lineno;
      switch (var2) {
         case -1:
            this.consumeToken();
            return this.makeErrorNode();
         case 14:
            if (this.compilerEnv.isXmlAvailable()) {
               this.consumeToken();
               return this.memberExprTail(true, this.xmlInitializer());
            }
         default:
            AstNode var5 = this.memberExpr(true);
            var2 = this.peekTokenOrEOL();
            if (var2 != 110 && var2 != 111) {
               return var5;
            }

            this.consumeToken();
            UpdateExpression var6 = new UpdateExpression(var2, this.ts.tokenBeg, var5, true);
            var6.setLineno(var3);
            this.checkBadIncDec(var6);
            return var6;
         case 21:
            this.consumeToken();
            UnaryExpression var9 = new UnaryExpression(28, this.ts.tokenBeg, this.unaryExpr());
            var9.setLineno(var3);
            return var9;
         case 22:
            this.consumeToken();
            UnaryExpression var8 = new UnaryExpression(29, this.ts.tokenBeg, this.unaryExpr());
            var8.setLineno(var3);
            return var8;
         case 26:
         case 27:
         case 32:
         case 130:
            this.consumeToken();
            UnaryExpression var7 = new UnaryExpression(var2, this.ts.tokenBeg, this.unaryExpr());
            var7.setLineno(var3);
            return var7;
         case 31:
            this.consumeToken();
            UnaryExpression var1 = new UnaryExpression(var2, this.ts.tokenBeg, this.unaryExpr());
            var1.setLineno(var3);
            return var1;
         case 110:
         case 111:
            this.consumeToken();
            UpdateExpression var4 = new UpdateExpression(var2, this.ts.tokenBeg, this.memberExpr(true));
            var4.setLineno(var3);
            this.checkBadIncDec(var4);
            return var4;
      }
   }

   private AstNode xmlInitializer() throws IOException {
      if (this.currentToken != 14) {
         this.codeBug();
      }

      int var1 = this.ts.tokenBeg;
      int var2 = this.ts.getFirstXMLToken();
      if (var2 != 149 && var2 != 152) {
         this.reportError("msg.syntax");
         return this.makeErrorNode();
      }

      XmlLiteral var3 = new XmlLiteral(var1);
      var3.setLineno(this.ts.lineno);

      while (true) {
         switch (var2) {
            case 149:
               var3.addFragment(new XmlString(this.ts.tokenBeg, this.ts.getString()));
               this.mustMatchToken(88, "msg.syntax", true);
               int var4 = this.ts.tokenBeg;
               AstNode var5 = this.peekToken() == 89 ? new EmptyExpression(var4, this.ts.tokenEnd - var4) : this.expr(false);
               this.mustMatchToken(89, "msg.syntax", true);
               XmlExpression var6 = new XmlExpression(var4, var5);
               var6.setIsXmlAttribute(this.ts.isXMLAttribute());
               var6.setLength(this.ts.tokenEnd - var4);
               var3.addFragment(var6);
               var2 = this.ts.getNextXMLToken();
               break;
            case 152:
               var3.addFragment(new XmlString(this.ts.tokenBeg, this.ts.getString()));
               return var3;
            default:
               this.reportError("msg.syntax");
               return this.makeErrorNode();
         }
      }
   }

   private List<AstNode> argumentList() throws IOException {
      if (this.matchToken(91, true)) {
         return null;
      }

      ArrayList var1 = new ArrayList();
      boolean var2 = this.inForInit;
      this.inForInit = false;

      try {
         while (this.peekToken() != 91) {
            if (this.peekToken() == 73) {
               this.reportError("msg.yield.parenthesized");
            }

            AstNode var3 = this.assignExpr();
            if (this.peekToken() == 123) {
               try {
                  var1.add(this.generatorExpression(var3, 0, true));
               } catch (IOException var8) {
               }
            } else {
               var1.add(var3);
            }

            if (!this.matchToken(92, true)) {
               break;
            }
         }
      } finally {
         this.inForInit = var2;
      }

      this.mustMatchToken(91, "msg.no.paren.arg", true);
      return var1;
   }

   private AstNode memberExpr(boolean var1) throws IOException {
      int var2 = this.peekToken();
      int var3 = this.ts.lineno;
      AstNode var4;
      if (var2 != 30) {
         var4 = this.primaryExpr();
      } else {
         this.consumeToken();
         int var5 = this.ts.tokenBeg;
         NewExpression var6 = new NewExpression(var5);
         AstNode var7 = this.memberExpr(false);
         int var8 = getNodeEnd(var7);
         var6.setTarget(var7);
         int var9 = -1;
         if (this.matchToken(90, true)) {
            var9 = this.ts.tokenBeg;
            List var10 = this.argumentList();
            if (var10 != null && var10.size() > 65536) {
               this.reportError("msg.too.many.constructor.args");
            }

            int var11 = this.ts.tokenBeg;
            var8 = this.ts.tokenEnd;
            if (var10 != null) {
               var6.setArguments(var10);
            }

            var6.setParens(var9 - var5, var11 - var5);
         }

         if (this.matchToken(88, true)) {
            ObjectLiteral var13 = this.objectLiteral();
            var8 = getNodeEnd(var13);
            var6.setInitializer(var13);
         }

         var6.setLength(var8 - var5);
         var4 = var6;
      }

      var4.setLineno(var3);
      return this.memberExprTail(var1, var4);
   }

   private AstNode memberExprTail(boolean var1, AstNode var2) throws IOException {
      if (var2 == null) {
         this.codeBug();
      }

      int var3 = var2.getPosition();

      while (true) {
         int var5 = this.peekToken();
         switch (var5) {
            case 86:
               this.consumeToken();
               int var11 = this.ts.tokenBeg;
               int var12 = -1;
               int var20 = this.ts.lineno;
               AstNode var13 = this.expr(false);
               int var21 = getNodeEnd(var13);
               if (this.mustMatchToken(87, "msg.no.bracket.index", true)) {
                  var12 = this.ts.tokenBeg;
                  var21 = this.ts.tokenEnd;
               }

               ElementGet var14 = new ElementGet(var3, var21 - var3);
               var14.setTarget(var2);
               var14.setElement(var13);
               var14.setParens(var11, var12);
               var14.setLineno(var20);
               var2 = var14;
               break;
            case 90:
               if (!var1) {
                  return var2;
               }

               int var19 = this.ts.lineno;
               this.consumeToken();
               this.checkCallRequiresActivation(var2);
               FunctionCall var15 = new FunctionCall(var3);
               var15.setTarget(var2);
               var15.setLineno(var19);
               var15.setLp(this.ts.tokenBeg - var3);
               List var16 = this.argumentList();
               if (var16 != null && var16.size() > 65536) {
                  this.reportError("msg.too.many.function.args");
               }

               var15.setArguments(var16);
               var15.setRp(this.ts.tokenBeg - var3);
               var15.setLength(this.ts.tokenEnd - var3);
               var2 = var15;
               break;
            case 112:
            case 147:
               int var18 = this.ts.lineno;
               var2 = this.propertyAccess(var5, var2);
               var2.setLineno(var18);
               break;
            case 150:
               this.consumeToken();
               int var6 = this.ts.tokenBeg;
               int var7 = -1;
               int var4 = this.ts.lineno;
               this.mustHaveXML();
               this.setRequiresActivation();
               AstNode var8 = this.expr(false);
               int var9 = getNodeEnd(var8);
               if (this.mustMatchToken(91, "msg.no.paren", true)) {
                  var7 = this.ts.tokenBeg;
                  var9 = this.ts.tokenEnd;
               }

               XmlDotQuery var10 = new XmlDotQuery(var3, var9 - var3);
               var10.setLeft(var2);
               var10.setRight(var8);
               var10.setOperatorPosition(var6);
               var10.setRp(var7 - var3);
               var10.setLineno(var4);
               var2 = var10;
               break;
            case 165:
               int var17 = this.currentFlaggedToken;
               this.peekUntilNonComment(var5);
               this.currentFlaggedToken = (this.currentFlaggedToken & 65536) != 0 ? this.currentFlaggedToken : var17;
               break;
            case 170:
               this.consumeToken();
               var2 = this.taggedTemplateLiteral(var2);
               break;
            default:
               return var2;
         }
      }
   }

   private AstNode taggedTemplateLiteral(AstNode var1) throws IOException {
      AstNode var2 = this.templateLiteral(true);
      TaggedTemplateLiteral var3 = new TaggedTemplateLiteral();
      var3.setTarget(var1);
      var3.setTemplateLiteral(var2);
      return var3;
   }

   private AstNode propertyAccess(int var1, AstNode var2) throws IOException {
      if (var2 == null) {
         this.codeBug();
      }

      byte var3 = 0;
      int var4 = this.ts.lineno;
      int var5 = this.ts.tokenBeg;
      this.consumeToken();
      if (var1 == 147) {
         this.mustHaveXML();
         var3 = 4;
      }

      if (!this.compilerEnv.isXmlAvailable()) {
         int var12 = this.nextToken();
         if (var12 != 39
            && (
               !this.compilerEnv.isReservedKeywordAsIdentifier()
                  || !TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective)
            )) {
            this.reportError("msg.no.name.after.dot");
         }

         Name var13 = this.createNameNode(true, 33);
         PropertyGet var16 = new PropertyGet(var2, var13, var5);
         var16.setLineno(var4);
         return var16;
      } else {
         label58: {
            AstNode var6 = null;
            int var7 = this.nextToken();
            switch (var7) {
               case 23:
                  this.saveNameTokenData(this.ts.tokenBeg, "*", this.ts.lineno);
                  var6 = this.propertyName(-1, var3);
                  break;
               case 39:
                  var6 = this.propertyName(-1, var3);
                  break;
               case 50:
                  this.saveNameTokenData(this.ts.tokenBeg, "throw", this.ts.lineno);
                  var6 = this.propertyName(-1, var3);
                  break;
               case 131:
                  String var14 = this.ts.getString();
                  this.saveNameTokenData(this.ts.tokenBeg, var14, this.ts.lineno);
                  var6 = this.propertyName(-1, var3);
                  break;
               case 151:
                  var6 = this.attributeAccess();
                  break;
               default:
                  if (!this.compilerEnv.isReservedKeywordAsIdentifier()) {
                     break label58;
                  }

                  String var8 = Token.keywordToName(var7);
                  if (var8 == null) {
                     break label58;
                  }

                  this.saveNameTokenData(this.ts.tokenBeg, var8, this.ts.lineno);
                  var6 = this.propertyName(-1, var3);
            }

            boolean var15 = var6 instanceof XmlRef;
            InfixExpression var9 = var15 ? new XmlMemberGet() : new PropertyGet();
            if (var15 && var1 == 112) {
               var9.setType(112);
            }

            int var10 = var2.getPosition();
            var9.setPosition(var10);
            var9.setLength(getNodeEnd(var6) - var10);
            var9.setOperatorPosition(var5 - var10);
            var9.setLineno(var2.getLineno());
            var9.setLeft(var2);
            var9.setRight(var6);
            return var9;
         }

         this.reportError("msg.no.name.after.dot");
         return this.makeErrorNode();
      }
   }

   private AstNode attributeAccess() throws IOException {
      int var1 = this.nextToken();
      int var2 = this.ts.tokenBeg;
      switch (var1) {
         case 23:
            this.saveNameTokenData(this.ts.tokenBeg, "*", this.ts.lineno);
            return this.propertyName(var2, 0);
         case 39:
            return this.propertyName(var2, 0);
         case 86:
            return this.xmlElemRef(var2, null, -1);
         default:
            this.reportError("msg.no.name.after.xmlAttr");
            return this.makeErrorNode();
      }
   }

   private AstNode propertyName(int var1, int var2) throws IOException {
      int var3 = var1 != -1 ? var1 : this.ts.tokenBeg;
      int var4 = this.ts.lineno;
      int var5 = -1;
      Name var6 = this.createNameNode(true, this.currentToken);
      Name var7 = null;
      if (this.matchToken(148, true)) {
         var7 = var6;
         var5 = this.ts.tokenBeg;
         switch (this.nextToken()) {
            case 23:
               this.saveNameTokenData(this.ts.tokenBeg, "*", this.ts.lineno);
               var6 = this.createNameNode(false, -1);
               break;
            case 39:
               var6 = this.createNameNode();
               break;
            case 86:
               return this.xmlElemRef(var1, var7, var5);
            default:
               this.reportError("msg.no.name.after.coloncolon");
               return this.makeErrorNode();
         }
      }

      if (var7 == null && var2 == 0 && var1 == -1) {
         return var6;
      }

      XmlPropRef var8 = new XmlPropRef(var3, getNodeEnd(var6) - var3);
      var8.setAtPos(var1);
      var8.setNamespace(var7);
      var8.setColonPos(var5);
      var8.setPropName(var6);
      var8.setLineno(var4);
      return var8;
   }

   private XmlElemRef xmlElemRef(int var1, Name var2, int var3) throws IOException {
      int var4 = this.ts.tokenBeg;
      int var5 = -1;
      int var6 = var1 != -1 ? var1 : var4;
      AstNode var7 = this.expr(false);
      int var8 = getNodeEnd(var7);
      if (this.mustMatchToken(87, "msg.no.bracket.index", true)) {
         var5 = this.ts.tokenBeg;
         var8 = this.ts.tokenEnd;
      }

      XmlElemRef var9 = new XmlElemRef(var6, var8 - var6);
      var9.setNamespace(var2);
      var9.setColonPos(var3);
      var9.setAtPos(var1);
      var9.setExpression(var7);
      var9.setBrackets(var4, var5);
      return var9;
   }

   private AstNode destructuringPrimaryExpr() throws IOException, Parser.ParserException {
      try {
         this.inDestructuringAssignment = true;
         return this.primaryExpr();
      } finally {
         this.inDestructuringAssignment = false;
      }
   }

   private AstNode primaryExpr() throws IOException {
      int var1 = this.peekFlaggedToken();
      int var2 = var1 & 65535;
      switch (var2) {
         case -1:
            this.consumeToken();
            break;
         case 0:
            this.consumeToken();
            this.reportError("msg.unexpected.eof");
            break;
         case 24:
         case 103:
            this.consumeToken();
            this.ts.readRegExp(var2);
            int var6 = this.ts.tokenBeg;
            int var7 = this.ts.tokenEnd;
            RegExpLiteral var5 = new RegExpLiteral(var6, var7 - var6);
            var5.setValue(this.ts.getString());
            var5.setFlags(this.ts.readAndClearRegExpFlags());
            return var5;
         case 39:
            this.consumeToken();
            return this.name(var1, var2);
         case 40:
         case 83:
            this.consumeToken();
            return this.createNumericLiteral(var2, false);
         case 41:
            this.consumeToken();
            return this.createStringLiteral();
         case 42:
         case 43:
         case 44:
         case 45:
            this.consumeToken();
            int var3 = this.ts.tokenBeg;
            int var4 = this.ts.tokenEnd;
            return new KeywordLiteral(var3, var4 - var3, var2);
         case 86:
            this.consumeToken();
            return this.arrayLiteral();
         case 88:
            this.consumeToken();
            return this.objectLiteral();
         case 90:
            this.consumeToken();
            return this.parenExpr();
         case 113:
            this.consumeToken();
            return this.function(2);
         case 131:
            this.consumeToken();
            this.reportError("msg.reserved.id", this.ts.getString());
            break;
         case 151:
            this.consumeToken();
            this.mustHaveXML();
            return this.attributeAccess();
         case 157:
            this.consumeToken();
            return this.let(false, this.ts.tokenBeg);
         case 170:
            this.consumeToken();
            return this.templateLiteral(false);
         default:
            this.consumeToken();
            this.reportError("msg.syntax");
      }

      this.consumeToken();
      return this.makeErrorNode();
   }

   private AstNode parenExpr() throws IOException {
      boolean var1 = this.inForInit;
      this.inForInit = false;

      try {
         Comment var2 = this.getAndResetJsDoc();
         int var3 = this.ts.lineno;
         int var4 = this.ts.tokenBeg;
         AstNode var5 = this.peekToken() == 91 ? new EmptyExpression(var4) : this.expr(true);
         if (this.peekToken() == 123) {
            return this.generatorExpression(var5, var4);
         }

         this.mustMatchToken(91, "msg.no.paren", true);
         int var6 = this.ts.tokenEnd - var4;
         boolean var7 = var5.getIntProp(29, 0) == 1;
         if ((var7 || var5.getType() == 132) && this.peekToken() != 168) {
            this.reportError("msg.syntax");
            return this.makeErrorNode();
         }

         ParenthesizedExpression var8 = new ParenthesizedExpression(var4, var6, var5);
         var8.setLineno(var3);
         if (var2 == null) {
            var2 = this.getAndResetJsDoc();
         }

         if (var2 != null) {
            var8.setJsDocNode(var2);
         }

         if (var7) {
            var8.putIntProp(29, 1);
         }

         return var8;
      } finally {
         this.inForInit = var1;
      }
   }

   private AstNode name(int var1, int var2) throws IOException {
      String var3 = this.ts.getString();
      int var4 = this.ts.tokenBeg;
      int var5 = this.ts.lineno;
      if (0 != (var1 & 131072) && this.peekToken() == 107) {
         Label var6 = new Label(var4, this.ts.tokenEnd - var4);
         var6.setName(var3);
         var6.setLineno(this.ts.lineno);
         return var6;
      } else {
         this.saveNameTokenData(var4, var3, var5);
         return this.compilerEnv.isXmlAvailable() ? this.propertyName(-1, 0) : this.createNameNode(true, 39);
      }
   }

   private AstNode arrayLiteral() throws IOException {
      if (this.currentToken != 86) {
         this.codeBug();
      }

      int var1 = this.ts.tokenBeg;
      int var2 = this.ts.tokenEnd;
      ArrayList var3 = new ArrayList();
      ArrayLiteral var4 = new ArrayLiteral(var1);
      boolean var5 = true;
      int var6 = -1;
      int var7 = 0;

      while (true) {
         int var8 = this.peekToken();
         if (var8 == 92) {
            this.consumeToken();
            var6 = this.ts.tokenEnd;
            if (!var5) {
               var5 = true;
            } else {
               var3.add(new EmptyExpression(this.ts.tokenBeg, 1));
               var7++;
            }
         } else if (var8 != 165) {
            if (var8 == 87) {
               this.consumeToken();
               var2 = this.ts.tokenEnd;
               var4.setDestructuringLength(var3.size() + (var5 ? 1 : 0));
               var4.setSkipCount(var7);
               if (var6 != -1) {
                  this.warnTrailingComma(var1, var3, var6);
               }
               break;
            }

            if (var8 == 123 && !var5 && var3.size() == 1) {
               return this.arrayComprehension((AstNode)var3.get(0), var1);
            }

            if (var8 == 0) {
               this.reportError("msg.no.bracket.arg");
               break;
            }

            if (!var5) {
               this.reportError("msg.no.bracket.arg");
            }

            var3.add(this.assignExpr());
            var5 = false;
            var6 = -1;
         } else {
            this.consumeToken();
         }
      }

      for (AstNode var9 : var3) {
         var4.addElement(var9);
      }

      var4.setLength(var2 - var1);
      return var4;
   }

   private AstNode arrayComprehension(AstNode var1, int var2) throws IOException {
      ArrayList var3 = new ArrayList();

      while (this.peekToken() == 123) {
         var3.add(this.arrayComprehensionLoop());
      }

      int var4 = -1;
      Parser.ConditionData var5 = null;
      if (this.peekToken() == 116) {
         this.consumeToken();
         var4 = this.ts.tokenBeg - var2;
         var5 = this.condition();
      }

      this.mustMatchToken(87, "msg.no.bracket.arg", true);
      ArrayComprehension var6 = new ArrayComprehension(var2, this.ts.tokenEnd - var2);
      var6.setResult(var1);
      var6.setLoops(var3);
      if (var5 != null) {
         var6.setIfPosition(var4);
         var6.setFilter(var5.condition);
         var6.setFilterLp(var5.lp - var2);
         var6.setFilterRp(var5.rp - var2);
      }

      return var6;
   }

   private ArrayComprehensionLoop arrayComprehensionLoop() throws IOException {
      if (this.nextToken() != 123) {
         this.codeBug();
      }

      int var1 = this.ts.tokenBeg;
      int var2 = -1;
      int var3 = -1;
      int var4 = -1;
      int var5 = -1;
      boolean var6 = false;
      ArrayComprehensionLoop var7 = new ArrayComprehensionLoop(var1);
      this.pushScope(var7);

      try {
         if (this.matchToken(39, true)) {
            if (this.ts.getString().equals("each")) {
               var2 = this.ts.tokenBeg - var1;
            } else {
               this.reportError("msg.no.paren.for");
            }
         }

         if (this.mustMatchToken(90, "msg.no.paren.for", true)) {
            var3 = this.ts.tokenBeg - var1;
         }

         AstNode var8 = null;
         switch (this.peekToken()) {
            case 39:
               this.consumeToken();
               var8 = this.createNameNode();
               break;
            case 86:
            case 88:
               var8 = this.destructuringPrimaryExpr();
               this.markDestructuring(var8);
               break;
            default:
               this.reportError("msg.bad.var");
         }

         if (var8.getType() == 39) {
            this.defineSymbol(157, this.ts.getString(), true);
         }

         switch (this.nextToken()) {
            case 39:
               if ("of".equals(this.ts.getString())) {
                  if (var2 != -1) {
                     this.reportError("msg.invalid.for.each");
                  }

                  var5 = this.ts.tokenBeg - var1;
                  var6 = true;
                  break;
               }
            default:
               this.reportError("msg.in.after.for.name");
               break;
            case 52:
               var5 = this.ts.tokenBeg - var1;
         }

         AstNode var9 = this.expr(false);
         if (this.mustMatchToken(91, "msg.no.paren.for.ctrl", true)) {
            var4 = this.ts.tokenBeg - var1;
         }

         var7.setLength(this.ts.tokenEnd - var1);
         var7.setIterator(var8);
         var7.setIteratedObject(var9);
         var7.setInPosition(var5);
         var7.setEachPosition(var2);
         var7.setIsForEach(var2 != -1);
         var7.setParens(var3, var4);
         var7.setIsForOf(var6);
         return var7;
      } finally {
         this.popScope();
      }
   }

   private AstNode generatorExpression(AstNode var1, int var2) throws IOException {
      return this.generatorExpression(var1, var2, false);
   }

   private AstNode generatorExpression(AstNode var1, int var2, boolean var3) throws IOException {
      ArrayList var4 = new ArrayList();

      while (this.peekToken() == 123) {
         var4.add(this.generatorExpressionLoop());
      }

      int var5 = -1;
      Parser.ConditionData var6 = null;
      if (this.peekToken() == 116) {
         this.consumeToken();
         var5 = this.ts.tokenBeg - var2;
         var6 = this.condition();
      }

      if (!var3) {
         this.mustMatchToken(91, "msg.no.paren.let", true);
      }

      GeneratorExpression var7 = new GeneratorExpression(var2, this.ts.tokenEnd - var2);
      var7.setResult(var1);
      var7.setLoops(var4);
      if (var6 != null) {
         var7.setIfPosition(var5);
         var7.setFilter(var6.condition);
         var7.setFilterLp(var6.lp - var2);
         var7.setFilterRp(var6.rp - var2);
      }

      return var7;
   }

   private GeneratorExpressionLoop generatorExpressionLoop() throws IOException {
      if (this.nextToken() != 123) {
         this.codeBug();
      }

      int var1 = this.ts.tokenBeg;
      int var2 = -1;
      int var3 = -1;
      int var4 = -1;
      GeneratorExpressionLoop var5 = new GeneratorExpressionLoop(var1);
      this.pushScope(var5);

      try {
         if (this.mustMatchToken(90, "msg.no.paren.for", true)) {
            var2 = this.ts.tokenBeg - var1;
         }

         AstNode var6 = null;
         switch (this.peekToken()) {
            case 39:
               this.consumeToken();
               var6 = this.createNameNode();
               break;
            case 86:
            case 88:
               var6 = this.destructuringPrimaryExpr();
               this.markDestructuring(var6);
               break;
            default:
               this.reportError("msg.bad.var");
         }

         if (var6.getType() == 39) {
            this.defineSymbol(157, this.ts.getString(), true);
         }

         if (this.mustMatchToken(52, "msg.in.after.for.name", true)) {
            var4 = this.ts.tokenBeg - var1;
         }

         AstNode var7 = this.expr(false);
         if (this.mustMatchToken(91, "msg.no.paren.for.ctrl", true)) {
            var3 = this.ts.tokenBeg - var1;
         }

         var5.setLength(this.ts.tokenEnd - var1);
         var5.setIterator(var6);
         var5.setIteratedObject(var7);
         var5.setInPosition(var4);
         var5.setParens(var2, var3);
         return var5;
      } finally {
         this.popScope();
      }
   }

   private ObjectLiteral objectLiteral() throws IOException {
      int var1 = this.ts.tokenBeg;
      int var2 = this.ts.lineno;
      int var3 = -1;
      ArrayList var4 = new ArrayList();
      HashSet var5 = null;
      HashSet var6 = null;
      if (this.inUseStrictDirective) {
         var5 = new HashSet();
         var6 = new HashSet();
      }

      Comment var7 = this.getAndResetJsDoc();

      while (true) {
         String var8 = null;
         byte var9 = 1;
         int var10 = this.peekToken();
         Comment var11 = this.getAndResetJsDoc();
         if (var10 == 165) {
            this.consumeToken();
            var10 = this.peekUntilNonComment(var10);
         }

         if (var10 == 89) {
            if (var3 != -1) {
               this.warnTrailingComma(var1, var4, var3);
            }
            break;
         }

         AstNode var12 = this.objliteralProperty();
         if (var12 == null) {
            this.reportError("msg.bad.prop");
         } else {
            var8 = this.ts.getString();
            int var13 = this.ts.tokenBeg;
            this.consumeToken();
            int var14 = this.peekToken();
            if (var14 != 92 && var14 != 107 && var14 != 89) {
               if (var14 == 90) {
                  var9 = 8;
               } else if (var12.getType() == 39) {
                  if ("get".equals(var8)) {
                     var9 = 2;
                  } else if ("set".equals(var8)) {
                     var9 = 4;
                  }
               }

               if (var9 == 2 || var9 == 4) {
                  var12 = this.objliteralProperty();
                  if (var12 == null) {
                     this.reportError("msg.bad.prop");
                  }

                  this.consumeToken();
               }

               if (var12 == null) {
                  var8 = null;
               } else {
                  var8 = this.ts.getString();
                  ObjectProperty var15 = this.methodDefinition(var13, var12, var9);
                  var12.setJsDocNode(var11);
                  var4.add(var15);
               }
            } else {
               var12.setJsDocNode(var11);
               var4.add(this.plainProperty(var12, var10));
            }
         }

         if (this.inUseStrictDirective && var8 != null) {
            switch (var9) {
               case 1:
               case 8:
                  if (var5.contains(var8) || var6.contains(var8)) {
                     this.addError("msg.dup.obj.lit.prop.strict", var8);
                  }

                  var5.add(var8);
                  var6.add(var8);
                  break;
               case 2:
                  if (var5.contains(var8)) {
                     this.addError("msg.dup.obj.lit.prop.strict", var8);
                  }

                  var5.add(var8);
               case 3:
               case 5:
               case 6:
               case 7:
               default:
                  break;
               case 4:
                  if (var6.contains(var8)) {
                     this.addError("msg.dup.obj.lit.prop.strict", var8);
                  }

                  var6.add(var8);
            }
         }

         this.getAndResetJsDoc();
         if (!this.matchToken(92, true)) {
            break;
         }

         var3 = this.ts.tokenEnd;
      }

      this.mustMatchToken(89, "msg.no.brace.prop", true);
      ObjectLiteral var16 = new ObjectLiteral(var1, this.ts.tokenEnd - var1);
      if (var7 != null) {
         var16.setJsDocNode(var7);
      }

      var16.setElements(var4);
      var16.setLineno(var2);
      return var16;
   }

   private AstNode objliteralProperty() throws IOException {
      int var2 = this.peekToken();
      AstNode var1;
      switch (var2) {
         case 39:
            var1 = this.createNameNode();
            break;
         case 40:
         case 83:
            var1 = this.createNumericLiteral(var2, true);
            break;
         case 41:
            var1 = this.createStringLiteral();
            break;
         default:
            if (!this.compilerEnv.isReservedKeywordAsIdentifier()
               || !TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective)) {
               return null;
            }

            var1 = this.createNameNode();
      }

      return var1;
   }

   private ObjectProperty plainProperty(AstNode var1, int var2) throws IOException {
      int var3 = this.peekToken();
      if ((var3 == 92 || var3 == 89) && var2 == 39 && this.compilerEnv.getLanguageVersion() >= 180) {
         if (!this.inDestructuringAssignment && this.compilerEnv.getLanguageVersion() < 200) {
            this.reportError("msg.bad.object.init");
         }

         Name var6 = new Name(var1.getPosition(), var1.getString());
         ObjectProperty var5 = new ObjectProperty();
         var5.putProp(26, Boolean.TRUE);
         var5.setLeftAndRight(var1, var6);
         return var5;
      } else {
         this.mustMatchToken(107, "msg.no.colon.prop", true);
         ObjectProperty var4 = new ObjectProperty();
         var4.setOperatorPosition(this.ts.tokenBeg);
         var4.setLeftAndRight(var1, this.assignExpr());
         return var4;
      }
   }

   private ObjectProperty methodDefinition(int var1, AstNode var2, int var3) throws IOException {
      FunctionNode var4 = this.function(2);
      Name var5 = var4.getFunctionName();
      if (var5 != null && var5.length() != 0) {
         this.reportError("msg.bad.prop");
      }

      ObjectProperty var6 = new ObjectProperty(var1);
      switch (var3) {
         case 2:
            var6.setIsGetterMethod();
            var4.setFunctionIsGetterMethod();
            break;
         case 4:
            var6.setIsSetterMethod();
            var4.setFunctionIsSetterMethod();
            break;
         case 8:
            var6.setIsNormalMethod();
            var4.setFunctionIsNormalMethod();
      }

      int var7 = getNodeEnd(var4);
      var6.setLeft(var2);
      var6.setRight(var4);
      var6.setLength(var7 - var1);
      return var6;
   }

   private Name createNameNode() {
      return this.createNameNode(false, 39);
   }

   private Name createNameNode(boolean var1, int var2) {
      int var3 = this.ts.tokenBeg;
      String var4 = this.ts.getString();
      int var5 = this.ts.lineno;
      if (!"".equals(this.prevNameTokenString)) {
         var3 = this.prevNameTokenStart;
         var4 = this.prevNameTokenString;
         var5 = this.prevNameTokenLineno;
         this.prevNameTokenStart = 0;
         this.prevNameTokenString = "";
         this.prevNameTokenLineno = 0;
      }

      if (var4 == null) {
         if (this.compilerEnv.isIdeMode()) {
            var4 = "";
         } else {
            this.codeBug();
         }
      }

      Name var6 = new Name(var3, var4);
      var6.setLineno(var5);
      if (var1) {
         this.checkActivationName(var4, var2);
      }

      return var6;
   }

   private StringLiteral createStringLiteral() {
      int var1 = this.ts.tokenBeg;
      int var2 = this.ts.tokenEnd;
      StringLiteral var3 = new StringLiteral(var1, var2 - var1);
      var3.setLineno(this.ts.lineno);
      var3.setValue(this.ts.getString());
      var3.setQuoteCharacter(this.ts.getQuoteChar());
      return var3;
   }

   private AstNode templateLiteral(boolean var1) throws IOException {
      if (this.currentToken != 170) {
         this.codeBug();
      }

      int var2 = this.ts.tokenBeg;
      int var3 = this.ts.tokenEnd;
      ArrayList var4 = new ArrayList();
      TemplateLiteral var5 = new TemplateLiteral(var2);
      int var6 = this.ts.tokenBeg + 1;

      int var7;
      for (var7 = this.ts.readTemplateLiteral(var1); var7 == 172; var7 = this.ts.readTemplateLiteral(var1)) {
         var4.add(this.createTemplateLiteralCharacters(var6));
         var4.add(this.expr(false));
         this.mustMatchToken(89, "msg.syntax", true);
         var6 = this.ts.tokenBeg + 1;
      }

      if (var7 == -1) {
         return this.makeErrorNode();
      }

      assert var7 == 170;
      var4.add(this.createTemplateLiteralCharacters(var6));
      var3 = this.ts.tokenEnd;
      var5.setElements(var4);
      var5.setLength(var3 - var2);
      return var5;
   }

   private TemplateCharacters createTemplateLiteralCharacters(int var1) {
      TemplateCharacters var2 = new TemplateCharacters(var1, this.ts.tokenEnd - var1 - 1);
      var2.setValue(this.ts.getString());
      var2.setRawValue(this.ts.getRawString());
      return var2;
   }

   private AstNode createNumericLiteral(int var1, boolean var2) {
      String var3 = this.ts.getString();
      if (this.inUseStrictDirective && this.ts.isNumericOldOctal() && (this.compilerEnv.getLanguageVersion() >= 200 || !var2)) {
         if (var1 == 83) {
            this.reportError("msg.no.old.octal.bigint");
         } else {
            this.reportError("msg.no.old.octal.strict");
         }
      }

      if (this.compilerEnv.getLanguageVersion() >= 200 || !var2) {
         if (this.ts.isNumericBinary()) {
            var3 = "0b" + var3;
         } else if (this.ts.isNumericOldOctal()) {
            var3 = "0" + var3;
         } else if (this.ts.isNumericOctal()) {
            var3 = "0o" + var3;
         } else if (this.ts.isNumericHex()) {
            var3 = "0x" + var3;
         }
      }

      return var1 == 83 ? new BigIntLiteral(this.ts.tokenBeg, var3 + "n", this.ts.getBigInt()) : new NumberLiteral(this.ts.tokenBeg, var3, this.ts.getNumber());
   }

   protected void checkActivationName(String var1, int var2) {
      if (this.insideFunction()) {
         boolean var3 = false;
         if ("arguments".equals(var1) && ((FunctionNode)this.currentScriptOrFn).getFunctionType() != 4) {
            var3 = true;
         } else if (this.compilerEnv.getActivationNames() != null && this.compilerEnv.getActivationNames().contains(var1)) {
            var3 = true;
         } else if ("length".equals(var1) && var2 == 33 && this.compilerEnv.getLanguageVersion() == 120) {
            var3 = true;
         }

         if (var3) {
            this.setRequiresActivation();
         }
      }
   }

   protected void setRequiresActivation() {
      if (this.insideFunction()) {
         ((FunctionNode)this.currentScriptOrFn).setRequiresActivation();
      }
   }

   private void checkCallRequiresActivation(AstNode var1) {
      if (var1.getType() == 39 && "eval".equals(((Name)var1).getIdentifier())
         || var1.getType() == 33 && "eval".equals(((PropertyGet)var1).getProperty().getIdentifier())) {
         this.setRequiresActivation();
      }
   }

   protected void setIsGenerator() {
      if (this.insideFunction()) {
         ((FunctionNode)this.currentScriptOrFn).setIsGenerator();
      }
   }

   private void checkBadIncDec(UpdateExpression var1) {
      AstNode var2 = this.removeParens(var1.getOperand());
      int var3 = var2.getType();
      if (var3 != 39 && var3 != 33 && var3 != 36 && var3 != 68 && var3 != 38) {
         this.reportError(var1.getType() == 110 ? "msg.bad.incr" : "msg.bad.decr");
      }
   }

   private ErrorNode makeErrorNode() {
      ErrorNode var1 = new ErrorNode(this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
      var1.setLineno(this.ts.lineno);
      return var1;
   }

   private static int nodeEnd(AstNode var0) {
      return var0.getPosition() + var0.getLength();
   }

   private void saveNameTokenData(int var1, String var2, int var3) {
      this.prevNameTokenStart = var1;
      this.prevNameTokenString = var2;
      this.prevNameTokenLineno = var3;
   }

   private int lineBeginningFor(int var1) {
      if (this.sourceChars == null) {
         return -1;
      }

      if (var1 <= 0) {
         return 0;
      }

      char[] var2 = this.sourceChars;
      if (var1 >= var2.length) {
         var1 = var2.length - 1;
      }

      while (--var1 >= 0) {
         char var3 = var2[var1];
         if (ScriptRuntime.isJSLineTerminator(var3)) {
            return var1 + 1;
         }
      }

      return 0;
   }

   private void warnMissingSemi(int var1, int var2) {
      if (this.compilerEnv.isStrictMode()) {
         int[] var3 = new int[2];
         String var4 = this.ts.getLine(var2, var3);
         int var5 = this.compilerEnv.isIdeMode() ? Math.max(var1, var2 - var3[1]) : var1;
         if (var4 != null) {
            this.addStrictWarning("msg.missing.semi", "", var5, var2 - var5, var3[0], var4, var3[1]);
         } else {
            this.addStrictWarning("msg.missing.semi", "", var5, var2 - var5);
         }
      }
   }

   private void warnTrailingComma(int var1, List<?> var2, int var3) {
      if (this.compilerEnv.getWarnTrailingComma()) {
         if (!var2.isEmpty()) {
            var1 = ((AstNode)var2.get(0)).getPosition();
         }

         var1 = Math.max(var1, this.lineBeginningFor(var3));
         this.addWarning("msg.extra.trailing.comma", var1, var3 - var1);
      }
   }

   Parser.PerFunctionVariables createPerFunctionVariables(FunctionNode var1) {
      return new Parser.PerFunctionVariables(var1);
   }

   Node createDestructuringAssignment(int var1, Node var2, Node var3) {
      String var4 = this.currentScriptOrFn.getNextTempName();
      Node var5 = this.destructuringAssignmentHelper(var1, var2, var3, var4);
      Node var6 = var5.getLastChild();
      var6.addChildToBack(this.createName(var4));
      return var5;
   }

   Node destructuringAssignmentHelper(int var1, Node var2, Node var3, String var4) {
      Scope var5 = this.createScopeNode(162, var2.getLineno());
      var5.addChildToFront(new Node(157, this.createName(39, var4, var3)));

      try {
         this.pushScope(var5);
         this.defineSymbol(157, var4, true);
      } finally {
         this.popScope();
      }

      Node var6;
      ArrayList var7;
      boolean var8;
      var6 = new Node(92);
      var5.addChildToBack(var6);
      var7 = new ArrayList();
      var8 = true;
      label36:
      switch (var2.getType()) {
         case 33:
         case 36:
            switch (var1) {
               case 126:
               case 157:
               case 158:
                  this.reportError("msg.bad.assign.left");
               default:
                  var6.addChildToBack(this.simpleAssignment(var2, this.createName(var4)));
                  break label36;
            }
         case 66:
            var8 = this.destructuringArray((ArrayLiteral)var2, var1, var4, var6, var7);
            break;
         case 67:
            var8 = this.destructuringObject((ObjectLiteral)var2, var1, var4, var6, var7);
            break;
         default:
            this.reportError("msg.bad.assign.left");
      }

      if (var8) {
         var6.addChildToBack(this.createNumber(0.0));
      }

      var5.putProp(22, var7);
      return var5;
   }

   boolean destructuringArray(ArrayLiteral var1, int var2, String var3, Node var4, List<String> var5) {
      boolean var6 = true;
      int var7 = var2 == 158 ? 159 : 8;
      int var8 = 0;

      for (AstNode var10 : var1.getElements()) {
         if (var10.getType() == 132) {
            var8++;
         } else {
            Node var11 = new Node(36, this.createName(var3), this.createNumber(var8));
            if (var10.getType() == 39) {
               String var12 = var10.getString();
               var4.addChildToBack(new Node(var7, this.createName(49, var12, null), var11));
               if (var2 != -1) {
                  this.defineSymbol(var2, var12, true);
                  var5.add(var12);
               }
            } else {
               var4.addChildToBack(this.destructuringAssignmentHelper(var2, var10, var11, this.currentScriptOrFn.getNextTempName()));
            }

            var8++;
            var6 = false;
         }
      }

      return var6;
   }

   boolean destructuringObject(ObjectLiteral var1, int var2, String var3, Node var4, List<String> var5) {
      boolean var6 = true;
      int var7 = var2 == 158 ? 159 : 8;

      for (ObjectProperty var9 : var1.getElements()) {
         int var10 = 0;
         if (this.ts != null) {
            var10 = this.ts.lineno;
         }

         AstNode var11 = var9.getLeft();
         Node var12 = null;
         if (var11 instanceof Name) {
            Node var13 = Node.newString(((Name)var11).getIdentifier());
            var12 = new Node(33, this.createName(var3), var13);
         } else if (var11 instanceof StringLiteral) {
            Node var16 = Node.newString(((StringLiteral)var11).getValue());
            var12 = new Node(33, this.createName(var3), var16);
         } else {
            if (!(var11 instanceof NumberLiteral)) {
               throw this.codeBug();
            }

            Node var17 = this.createNumber((int)((NumberLiteral)var11).getNumber());
            var12 = new Node(36, this.createName(var3), var17);
         }

         var12.setLineno(var10);
         AstNode var18 = var9.getRight();
         if (var18.getType() == 39) {
            String var14 = ((Name)var18).getIdentifier();
            var4.addChildToBack(new Node(var7, this.createName(49, var14, null), var12));
            if (var2 != -1) {
               this.defineSymbol(var2, var14, true);
               var5.add(var14);
            }
         } else {
            var4.addChildToBack(this.destructuringAssignmentHelper(var2, var18, var12, this.currentScriptOrFn.getNextTempName()));
         }

         var6 = false;
      }

      return var6;
   }

   protected Node createName(String var1) {
      this.checkActivationName(var1, 39);
      return Node.newString(39, var1);
   }

   protected Node createName(int var1, String var2, Node var3) {
      Node var4 = this.createName(var2);
      var4.setType(var1);
      if (var3 != null) {
         var4.addChildToBack(var3);
      }

      return var4;
   }

   protected Node createNumber(double var1) {
      return Node.newNumber(var1);
   }

   protected Scope createScopeNode(int var1, int var2) {
      Scope var3 = new Scope();
      var3.setType(var1);
      var3.setLineno(var2);
      return var3;
   }

   protected Node simpleAssignment(Node var1, Node var2) {
      int var3 = var1.getType();
      switch (var3) {
         case 33:
         case 36:
            Node var6;
            Node var8;
            if (var1 instanceof PropertyGet) {
               var8 = ((PropertyGet)var1).getTarget();
               var6 = ((PropertyGet)var1).getProperty();
            } else if (var1 instanceof ElementGet) {
               var8 = ((ElementGet)var1).getTarget();
               var6 = ((ElementGet)var1).getElement();
            } else {
               var8 = var1.getFirstChild();
               var6 = var1.getLastChild();
            }

            byte var7;
            if (var3 == 33) {
               var7 = 35;
               var6.setType(41);
            } else {
               var7 = 37;
            }

            return new Node(var7, var8, var6, var2);
         case 39:
            String var4 = ((Name)var1).getIdentifier();
            if (this.inUseStrictDirective && ("eval".equals(var4) || "arguments".equals(var4))) {
               this.reportError("msg.bad.id.strict", var4);
            }

            var1.setType(49);
            return new Node(8, var1, var2);
         case 68:
            Node var5 = var1.getFirstChild();
            this.checkMutableReference(var5);
            return new Node(69, var5, var2);
         default:
            throw this.codeBug();
      }
   }

   protected void checkMutableReference(Node var1) {
      int var2 = var1.getIntProp(16, 0);
      if ((var2 & 4) != 0) {
         this.reportError("msg.bad.assign.left");
      }
   }

   protected AstNode removeParens(AstNode var1) {
      while (var1 instanceof ParenthesizedExpression) {
         var1 = ((ParenthesizedExpression)var1).getExpression();
      }

      return var1;
   }

   void markDestructuring(AstNode var1) {
      if (var1 instanceof DestructuringForm) {
         ((DestructuringForm)var1).setIsDestructuring(true);
      } else if (var1 instanceof ParenthesizedExpression) {
         this.markDestructuring(((ParenthesizedExpression)var1).getExpression());
      }
   }

   private RuntimeException codeBug() throws RuntimeException {
      throw Kit.codeBug("ts.cursor=" + this.ts.cursor + ", ts.tokenBeg=" + this.ts.tokenBeg + ", currentToken=" + this.currentToken);
   }

   public void setDefaultUseStrictDirective(boolean var1) {
      this.defaultUseStrictDirective = var1;
   }

   public boolean inUseStrictDirective() {
      return this.inUseStrictDirective;
   }

   private static class ConditionData {
      AstNode condition;
      int lp = -1;
      int rp = -1;

      private ConditionData() {
      }
   }

   private static class ParserException extends RuntimeException {
      private static final long serialVersionUID = 5882582646773765630L;

      private ParserException() {
      }
   }

   protected class PerFunctionVariables {
      private ScriptNode savedCurrentScriptOrFn = Parser.this.currentScriptOrFn;
      private Scope savedCurrentScope;
      private int savedEndFlags;
      private boolean savedInForInit;
      private Map<String, LabeledStatement> savedLabelSet;
      private List<Loop> savedLoopSet;
      private List<Jump> savedLoopAndSwitchSet;

      PerFunctionVariables(FunctionNode var2) {
         Parser.this.currentScriptOrFn = var2;
         this.savedCurrentScope = Parser.this.currentScope;
         Parser.this.currentScope = var2;
         this.savedLabelSet = Parser.this.labelSet;
         Parser.this.labelSet = null;
         this.savedLoopSet = Parser.this.loopSet;
         Parser.this.loopSet = null;
         this.savedLoopAndSwitchSet = Parser.this.loopAndSwitchSet;
         Parser.this.loopAndSwitchSet = null;
         this.savedEndFlags = Parser.this.endFlags;
         Parser.this.endFlags = 0;
         this.savedInForInit = Parser.this.inForInit;
         Parser.this.inForInit = false;
      }

      void restore() {
         Parser.this.currentScriptOrFn = this.savedCurrentScriptOrFn;
         Parser.this.currentScope = this.savedCurrentScope;
         Parser.this.labelSet = this.savedLabelSet;
         Parser.this.loopSet = this.savedLoopSet;
         Parser.this.loopAndSwitchSet = this.savedLoopAndSwitchSet;
         Parser.this.endFlags = this.savedEndFlags;
         Parser.this.inForInit = this.savedInForInit;
      }
   }
}
