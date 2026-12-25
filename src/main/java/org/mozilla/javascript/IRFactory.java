package org.mozilla.javascript;

import java.util.ArrayList;
import java.util.List;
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
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.ContinueStatement;
import org.mozilla.javascript.ast.DestructuringForm;
import org.mozilla.javascript.ast.DoLoop;
import org.mozilla.javascript.ast.ElementGet;
import org.mozilla.javascript.ast.EmptyExpression;
import org.mozilla.javascript.ast.ExpressionStatement;
import org.mozilla.javascript.ast.ForInLoop;
import org.mozilla.javascript.ast.ForLoop;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.GeneratorExpression;
import org.mozilla.javascript.ast.GeneratorExpressionLoop;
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
import org.mozilla.javascript.ast.XmlFragment;
import org.mozilla.javascript.ast.XmlLiteral;
import org.mozilla.javascript.ast.XmlMemberGet;
import org.mozilla.javascript.ast.XmlPropRef;
import org.mozilla.javascript.ast.XmlRef;
import org.mozilla.javascript.ast.XmlString;
import org.mozilla.javascript.ast.Yield;

public final class IRFactory {
   private static final int LOOP_DO_WHILE = 0;
   private static final int LOOP_WHILE = 1;
   private static final int LOOP_FOR = 2;
   private static final int ALWAYS_TRUE_BOOLEAN = 1;
   private static final int ALWAYS_FALSE_BOOLEAN = -1;
   private Parser parser;
   private Decompiler decompiler = new Decompiler();

   public IRFactory(CompilerEnvirons var1) {
      this(var1, var1.getErrorReporter());
   }

   public IRFactory(CompilerEnvirons var1, ErrorReporter var2) {
      this.parser = new Parser(var1, var2);
   }

   public ScriptNode transformTree(AstRoot var1) {
      this.parser.currentScriptOrFn = var1;
      this.parser.inUseStrictDirective = var1.isInStrictMode();
      int var2 = this.decompiler.getCurrentOffset();
      ScriptNode var3 = (ScriptNode)this.transform(var1);
      int var4 = this.decompiler.getCurrentOffset();
      var3.setEncodedSourceBounds(var2, var4);
      if (this.parser.compilerEnv.isGeneratingSource()) {
         var3.setEncodedSource(this.decompiler.getEncodedSource());
      }

      this.decompiler = null;
      return var3;
   }

   public Node transform(AstNode var1) {
      switch (var1.getType()) {
         case 4:
            return this.transformReturn((ReturnStatement)var1);
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 31:
         case 32:
         case 34:
         case 35:
         case 37:
         case 46:
         case 47:
         case 49:
         case 51:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 107:
         case 108:
         case 109:
         case 110:
         case 111:
         case 112:
         case 114:
         case 115:
         case 117:
         case 119:
         case 120:
         case 126:
         case 128:
         case 129:
         case 130:
         case 131:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         case 162:
         case 163:
         case 167:
         case 168:
         case 171:
         case 172:
         default:
            if (var1 instanceof ExpressionStatement) {
               return this.transformExprStmt((ExpressionStatement)var1);
            } else if (var1 instanceof Assignment) {
               return this.transformAssignment((Assignment)var1);
            } else if (var1 instanceof UnaryExpression) {
               return this.transformUnary((UnaryExpression)var1);
            } else if (var1 instanceof UpdateExpression) {
               return this.transformUpdate((UpdateExpression)var1);
            } else if (var1 instanceof XmlMemberGet) {
               return this.transformXmlMemberGet((XmlMemberGet)var1);
            } else if (var1 instanceof InfixExpression) {
               return this.transformInfix((InfixExpression)var1);
            } else if (var1 instanceof VariableDeclaration) {
               return this.transformVariables((VariableDeclaration)var1);
            } else if (var1 instanceof ParenthesizedExpression) {
               return this.transformParenExpr((ParenthesizedExpression)var1);
            } else if (var1 instanceof LabeledStatement) {
               return this.transformLabeledStatement((LabeledStatement)var1);
            } else if (var1 instanceof LetNode) {
               return this.transformLetNode((LetNode)var1);
            } else if (var1 instanceof XmlRef) {
               return this.transformXmlRef((XmlRef)var1);
            } else {
               if (var1 instanceof XmlLiteral) {
                  return this.transformXmlLiteral((XmlLiteral)var1);
               }

               throw new IllegalArgumentException("Can't transform: " + var1);
            }
         case 30:
            return this.transformNewExpr((NewExpression)var1);
         case 33:
            return this.transformPropertyGet((PropertyGet)var1);
         case 36:
            return this.transformElementGet((ElementGet)var1);
         case 38:
            return this.transformFunctionCall((FunctionCall)var1);
         case 39:
            return this.transformName((Name)var1);
         case 40:
            return this.transformNumber((NumberLiteral)var1);
         case 41:
            return this.transformString((StringLiteral)var1);
         case 42:
         case 43:
         case 44:
         case 45:
         case 164:
            return this.transformLiteral(var1);
         case 48:
            return this.transformRegExp((RegExpLiteral)var1);
         case 50:
            return this.transformThrow((ThrowStatement)var1);
         case 66:
            return this.transformArrayLiteral((ArrayLiteral)var1);
         case 67:
            return this.transformObjectLiteral((ObjectLiteral)var1);
         case 73:
         case 169:
            return this.transformYield((Yield)var1);
         case 83:
            return this.transformBigInt((BigIntLiteral)var1);
         case 84:
            return this.transformTry((TryStatement)var1);
         case 106:
            return this.transformCondExpr((ConditionalExpression)var1);
         case 113:
            return this.transformFunction((FunctionNode)var1);
         case 116:
            return this.transformIf((IfStatement)var1);
         case 118:
            return this.transformSwitch((SwitchStatement)var1);
         case 121:
            return this.transformWhileLoop((WhileLoop)var1);
         case 122:
            return this.transformDoLoop((DoLoop)var1);
         case 123:
            if (var1 instanceof ForInLoop) {
               return this.transformForInLoop((ForInLoop)var1);
            }

            return this.transformForLoop((ForLoop)var1);
         case 124:
            return this.transformBreak((BreakStatement)var1);
         case 125:
            return this.transformContinue((ContinueStatement)var1);
         case 127:
            return this.transformWith((WithStatement)var1);
         case 132:
         case 165:
            return var1;
         case 133:
            return this.transformBlock(var1);
         case 140:
            return this.transformScript((ScriptNode)var1);
         case 161:
            return this.transformArrayComp((ArrayComprehension)var1);
         case 166:
            return this.transformGenExpr((GeneratorExpression)var1);
         case 170:
            return this.transformTemplateLiteral((TemplateLiteral)var1);
         case 173:
            return this.transformTemplateLiteralCall((TaggedTemplateLiteral)var1);
      }
   }

   private Node transformArrayComp(ArrayComprehension var1) {
      int var2 = var1.getLineno();
      Scope var3 = this.parser.createScopeNode(161, var2);
      String var4 = this.parser.currentScriptOrFn.getNextTempName();
      this.parser.pushScope(var3);

      try {
         this.parser.defineSymbol(157, var4, false);
         Node var5 = new Node(133, var2);
         Node var6 = this.createCallOrNew(30, this.parser.createName("Array"));
         Node var7 = new Node(137, this.createAssignment(93, this.parser.createName(var4), var6), var2);
         var5.addChildToBack(var7);
         var5.addChildToBack(this.arrayCompTransformHelper(var1, var4));
         var3.addChildToBack(var5);
         var3.addChildToBack(this.parser.createName(var4));
         return var3;
      } finally {
         this.parser.popScope();
      }
   }

   private Node arrayCompTransformHelper(ArrayComprehension var1, String var2) {
      this.decompiler.addToken(86);
      int var3 = var1.getLineno();
      Node var4 = this.transform(var1.getResult());
      List var5 = var1.getLoops();
      int var6 = var5.size();
      Node[] var7 = new Node[var6];
      Node[] var8 = new Node[var6];

      for (int var9 = 0; var9 < var6; var9++) {
         ArrayComprehensionLoop var10 = (ArrayComprehensionLoop)var5.get(var9);
         this.decompiler.addName(" ");
         this.decompiler.addToken(123);
         if (var10.isForEach()) {
            this.decompiler.addName("each ");
         }

         this.decompiler.addToken(90);
         AstNode var11 = var10.getIterator();
         String var12 = null;
         if (var11.getType() == 39) {
            var12 = var11.getString();
            this.decompiler.addName(var12);
         } else {
            this.decompile(var11);
            var12 = this.parser.currentScriptOrFn.getNextTempName();
            this.parser.defineSymbol(90, var12, false);
            var4 = createBinary(92, this.createAssignment(93, var11, this.parser.createName(var12)), var4);
         }

         Node var13 = this.parser.createName(var12);
         this.parser.defineSymbol(157, var12, false);
         var7[var9] = var13;
         if (var10.isForOf()) {
            this.decompiler.addName("of ");
         } else {
            this.decompiler.addToken(52);
         }

         var8[var9] = this.transform(var10.getIteratedObject());
         this.decompiler.addToken(91);
      }

      Node var19 = this.createCallOrNew(38, this.createPropertyGet(this.parser.createName(var2), null, "push", 0));
      Node var20 = new Node(137, var19, var3);
      if (var1.getFilter() != null) {
         this.decompiler.addName(" ");
         this.decompiler.addToken(116);
         this.decompiler.addToken(90);
         var20 = createIf(this.transform(var1.getFilter()), var20, null, var3);
         this.decompiler.addToken(91);
      }

      int var21 = 0;

      try {
         for (int var23 = var6 - 1; var23 >= 0; var23--) {
            ArrayComprehensionLoop var24 = (ArrayComprehensionLoop)var5.get(var23);
            Scope var14 = this.createLoopNode(null, var24.getLineno());
            this.parser.pushScope(var14);
            var21++;
            var20 = this.createForIn(157, var14, var7[var23], var8[var23], var20, var24.isForEach(), var24.isForOf());
         }
      } finally {
         for (int var16 = 0; var16 < var21; var16++) {
            this.parser.popScope();
         }
      }

      this.decompiler.addToken(87);
      var19.addChildToBack(var4);
      return var20;
   }

   private Node transformArrayLiteral(ArrayLiteral var1) {
      if (var1.isDestructuring()) {
         return var1;
      }

      this.decompiler.addToken(86);
      List var2 = var1.getElements();
      Node var3 = new Node(66);
      ArrayList var4 = null;

      for (int var5 = 0; var5 < var2.size(); var5++) {
         AstNode var6 = (AstNode)var2.get(var5);
         if (var6.getType() != 132) {
            var3.addChildToBack(this.transform(var6));
         } else {
            if (var4 == null) {
               var4 = new ArrayList();
            }

            var4.add(var5);
         }

         if (var5 < var2.size() - 1) {
            this.decompiler.addToken(92);
         }
      }

      this.decompiler.addToken(87);
      var3.putIntProp(21, var1.getDestructuringLength());
      if (var4 != null) {
         int[] var7 = new int[var4.size()];

         for (int var8 = 0; var8 < var4.size(); var8++) {
            var7[var8] = (Integer)var4.get(var8);
         }

         var3.putProp(11, var7);
      }

      return var3;
   }

   private Node transformAssignment(Assignment var1) {
      AstNode var2 = var1.getRight();
      AstNode var3 = this.parser.removeParens(var1.getLeft());
      var3 = this.transformAssignmentLeft(var1, var3, var2);
      Node var4 = null;
      if (this.isDestructuring(var3)) {
         this.decompile(var3);
         var4 = var3;
      } else {
         var4 = this.transform(var3);
      }

      this.decompiler.addToken(var1.getType());
      return this.createAssignment(var1.getType(), var4, this.transform(var2));
   }

   private AstNode transformAssignmentLeft(Assignment var1, AstNode var2, AstNode var3) {
      if (var3.getType() == 42 && var1.getType() == 93 && var2 instanceof Name && var3 instanceof KeywordLiteral) {
         String var4 = ((Name)var2).getIdentifier();

         for (AstNode var5 = var1.getParent(); var5 != null; var5 = var5.getParent()) {
            if (var5 instanceof FunctionNode) {
               Name var6 = ((FunctionNode)var5).getFunctionName();
               if (var6 != null && var6.getIdentifier().equals(var4)) {
                  PropertyGet var7 = new PropertyGet();
                  KeywordLiteral var8 = new KeywordLiteral();
                  var8.setType(43);
                  var7.setLeft(var8);
                  var7.setRight(var2);
                  var1.setLeft(var7);
                  return var7;
               }
            }
         }
      }

      return var2;
   }

   private Node transformBigInt(BigIntLiteral var1) {
      this.decompiler.addBigInt(var1.getBigInt());
      return var1;
   }

   private Node transformBlock(AstNode var1) {
      if (var1 instanceof Scope) {
         this.parser.pushScope((Scope)var1);
      }

      try {
         ArrayList var2 = new ArrayList();

         for (Node var4 : var1) {
            var2.add(this.transform((AstNode)var4));
         }

         var1.removeChildren();

         for (Node var9 : var2) {
            var1.addChildToBack(var9);
         }

         return var1;
      } finally {
         if (var1 instanceof Scope) {
            this.parser.popScope();
         }
      }
   }

   private Node transformBreak(BreakStatement var1) {
      this.decompiler.addToken(124);
      if (var1.getBreakLabel() != null) {
         this.decompiler.addName(var1.getBreakLabel().getIdentifier());
      }

      this.decompiler.addEOL(85);
      return var1;
   }

   private Node transformCondExpr(ConditionalExpression var1) {
      Node var2 = this.transform(var1.getTestExpression());
      this.decompiler.addToken(106);
      Node var3 = this.transform(var1.getTrueExpression());
      this.decompiler.addToken(107);
      Node var4 = this.transform(var1.getFalseExpression());
      return createCondExpr(var2, var3, var4);
   }

   private Node transformContinue(ContinueStatement var1) {
      this.decompiler.addToken(125);
      if (var1.getLabel() != null) {
         this.decompiler.addName(var1.getLabel().getIdentifier());
      }

      this.decompiler.addEOL(85);
      return var1;
   }

   private Node transformDoLoop(DoLoop var1) {
      var1.setType(136);
      this.parser.pushScope(var1);

      try {
         this.decompiler.addToken(122);
         this.decompiler.addEOL(88);
         Node var2 = this.transform(var1.getBody());
         this.decompiler.addToken(89);
         this.decompiler.addToken(121);
         this.decompiler.addToken(90);
         Node var3 = this.transform(var1.getCondition());
         this.decompiler.addToken(91);
         this.decompiler.addEOL(85);
         return createLoop(var1, 0, var2, var3, null, null);
      } finally {
         this.parser.popScope();
      }
   }

   private Node transformElementGet(ElementGet var1) {
      Node var2 = this.transform(var1.getTarget());
      this.decompiler.addToken(86);
      Node var3 = this.transform(var1.getElement());
      this.decompiler.addToken(87);
      return new Node(36, var2, var3);
   }

   private Node transformExprStmt(ExpressionStatement var1) {
      Node var2 = this.transform(var1.getExpression());
      this.decompiler.addEOL(85);
      return new Node(var1.getType(), var2, var1.getLineno());
   }

   private Node transformForInLoop(ForInLoop var1) {
      this.decompiler.addToken(123);
      if (var1.isForEach()) {
         this.decompiler.addName("each ");
      }

      this.decompiler.addToken(90);
      var1.setType(136);
      this.parser.pushScope(var1);

      try {
         int var2 = -1;
         AstNode var3 = var1.getIterator();
         if (var3 instanceof VariableDeclaration) {
            var2 = var3.getType();
         }

         Node var4 = this.transform(var3);
         if (var1.isForOf()) {
            this.decompiler.addName("of ");
         } else {
            this.decompiler.addToken(52);
         }

         Node var5 = this.transform(var1.getIteratedObject());
         this.decompiler.addToken(91);
         this.decompiler.addEOL(88);
         Node var6 = this.transform(var1.getBody());
         this.decompiler.addEOL(89);
         return this.createForIn(var2, var1, var4, var5, var6, var1.isForEach(), var1.isForOf());
      } finally {
         this.parser.popScope();
      }
   }

   private Node transformForLoop(ForLoop var1) {
      this.decompiler.addToken(123);
      this.decompiler.addToken(90);
      var1.setType(136);
      Scope var2 = this.parser.currentScope;
      this.parser.currentScope = var1;

      try {
         Node var3 = this.transform(var1.getInitializer());
         this.decompiler.addToken(85);
         Node var4 = this.transform(var1.getCondition());
         this.decompiler.addToken(85);
         Node var5 = this.transform(var1.getIncrement());
         this.decompiler.addToken(91);
         this.decompiler.addEOL(88);
         Node var6 = this.transform(var1.getBody());
         this.decompiler.addEOL(89);
         return createFor(var1, var3, var4, var5, var6);
      } finally {
         this.parser.currentScope = var2;
      }
   }

   private Node transformFunction(FunctionNode var1) {
      int var2 = var1.getFunctionType();
      int var3 = this.decompiler.markFunctionStart(var2, var1.isES6Generator());
      Node var4 = this.decompileFunctionHeader(var1);
      int var5 = this.parser.currentScriptOrFn.addFunction(var1);
      Parser.PerFunctionVariables var6 = this.parser.createPerFunctionVariables(var1);

      try {
         Node var7 = (Node)var1.getProp(23);
         var1.removeProp(23);
         int var8 = var1.getBody().getLineno();
         this.parser.nestingOfFunction++;
         Node var9 = this.transform(var1.getBody());
         if (!var1.isExpressionClosure()) {
            this.decompiler.addToken(89);
         }

         var1.setEncodedSourceBounds(var3, this.decompiler.markFunctionEnd(var3));
         if (var2 != 2 && !var1.isExpressionClosure()) {
            this.decompiler.addToken(1);
         }

         if (var7 != null) {
            var9.addChildToFront(new Node(137, var7, var8));
         }

         int var10 = var1.getFunctionType();
         Node var11 = initFunction(var1, var5, var9, var10);
         if (var4 != null) {
            var11 = this.createAssignment(93, var4, var11);
            if (var10 != 2) {
               var11 = createExprStatementNoReturn(var11, var1.getLineno());
            }
         }

         return var11;
      } finally {
         this.parser.nestingOfFunction--;
         var6.restore();
      }
   }

   private Node transformFunctionCall(FunctionCall var1) {
      Node var2 = this.createCallOrNew(38, this.transform(var1.getTarget()));
      var2.setLineno(var1.getLineno());
      this.decompiler.addToken(90);
      List var3 = var1.getArguments();

      for (int var4 = 0; var4 < var3.size(); var4++) {
         AstNode var5 = (AstNode)var3.get(var4);
         var2.addChildToBack(this.transform(var5));
         if (var4 < var3.size() - 1) {
            this.decompiler.addToken(92);
         }
      }

      this.decompiler.addToken(91);
      return var2;
   }

   private Node transformGenExpr(GeneratorExpression var1) {
      FunctionNode var3 = new FunctionNode();
      var3.setSourceName(this.parser.currentScriptOrFn.getNextTempName());
      var3.setIsGenerator();
      var3.setFunctionType(2);
      var3.setRequiresActivation();
      int var4 = var3.getFunctionType();
      int var5 = this.decompiler.markFunctionStart(var4, false);
      Node var6 = this.decompileFunctionHeader(var3);
      int var7 = this.parser.currentScriptOrFn.addFunction(var3);
      Parser.PerFunctionVariables var8 = this.parser.createPerFunctionVariables(var3);

      Node var2;
      try {
         Node var9 = (Node)var3.getProp(23);
         var3.removeProp(23);
         int var10 = var1.lineno;
         this.parser.nestingOfFunction++;
         Node var11 = this.genExprTransformHelper(var1);
         if (!var3.isExpressionClosure()) {
            this.decompiler.addToken(89);
         }

         var3.setEncodedSourceBounds(var5, this.decompiler.markFunctionEnd(var5));
         if (var4 != 2 && !var3.isExpressionClosure()) {
            this.decompiler.addToken(1);
         }

         if (var9 != null) {
            var11.addChildToFront(new Node(137, var9, var10));
         }

         int var12 = var3.getFunctionType();
         var2 = initFunction(var3, var7, var11, var12);
         if (var6 != null) {
            var2 = this.createAssignment(93, var6, var2);
            if (var12 != 2) {
               var2 = createExprStatementNoReturn(var2, var3.getLineno());
            }
         }
      } finally {
         this.parser.nestingOfFunction--;
         var8.restore();
      }

      Node var16 = this.createCallOrNew(38, var2);
      var16.setLineno(var1.getLineno());
      this.decompiler.addToken(90);
      this.decompiler.addToken(91);
      return var16;
   }

   private Node genExprTransformHelper(GeneratorExpression var1) {
      this.decompiler.addToken(90);
      int var2 = var1.getLineno();
      Node var3 = this.transform(var1.getResult());
      List var4 = var1.getLoops();
      int var5 = var4.size();
      Node[] var6 = new Node[var5];
      Node[] var7 = new Node[var5];

      for (int var8 = 0; var8 < var5; var8++) {
         GeneratorExpressionLoop var9 = (GeneratorExpressionLoop)var4.get(var8);
         this.decompiler.addName(" ");
         this.decompiler.addToken(123);
         this.decompiler.addToken(90);
         AstNode var10 = var9.getIterator();
         String var11 = null;
         if (var10.getType() == 39) {
            var11 = var10.getString();
            this.decompiler.addName(var11);
         } else {
            this.decompile(var10);
            var11 = this.parser.currentScriptOrFn.getNextTempName();
            this.parser.defineSymbol(90, var11, false);
            var3 = createBinary(92, this.createAssignment(93, var10, this.parser.createName(var11)), var3);
         }

         Node var12 = this.parser.createName(var11);
         this.parser.defineSymbol(157, var11, false);
         var6[var8] = var12;
         if (var9.isForOf()) {
            this.decompiler.addName("of ");
         } else {
            this.decompiler.addToken(52);
         }

         var7[var8] = this.transform(var9.getIteratedObject());
         this.decompiler.addToken(91);
      }

      Node var18 = new Node(73, var3, var1.getLineno());
      Node var19 = new Node(137, var18, var2);
      if (var1.getFilter() != null) {
         this.decompiler.addName(" ");
         this.decompiler.addToken(116);
         this.decompiler.addToken(90);
         var19 = createIf(this.transform(var1.getFilter()), var19, null, var2);
         this.decompiler.addToken(91);
      }

      int var20 = 0;

      try {
         for (int var22 = var5 - 1; var22 >= 0; var22--) {
            GeneratorExpressionLoop var23 = (GeneratorExpressionLoop)var4.get(var22);
            Scope var13 = this.createLoopNode(null, var23.getLineno());
            this.parser.pushScope(var13);
            var20++;
            var19 = this.createForIn(157, var13, var6[var22], var7[var22], var19, var23.isForEach(), var23.isForOf());
         }
      } finally {
         for (int var15 = 0; var15 < var20; var15++) {
            this.parser.popScope();
         }
      }

      this.decompiler.addToken(91);
      return var19;
   }

   private Node transformIf(IfStatement var1) {
      this.decompiler.addToken(116);
      this.decompiler.addToken(90);
      Node var2 = this.transform(var1.getCondition());
      this.decompiler.addToken(91);
      this.decompiler.addEOL(88);
      Node var3 = this.transform(var1.getThenPart());
      Node var4 = null;
      if (var1.getElsePart() != null) {
         this.decompiler.addToken(89);
         this.decompiler.addToken(117);
         this.decompiler.addEOL(88);
         var4 = this.transform(var1.getElsePart());
      }

      this.decompiler.addEOL(89);
      return createIf(var2, var3, var4, var1.getLineno());
   }

   private Node transformInfix(InfixExpression var1) {
      Node var2 = this.transform(var1.getLeft());
      this.decompiler.addToken(var1.getType());
      Node var3 = this.transform(var1.getRight());
      if (var1 instanceof XmlDotQuery) {
         this.decompiler.addToken(91);
      }

      return createBinary(var1.getType(), var2, var3);
   }

   private Node transformLabeledStatement(LabeledStatement var1) {
      Label var2 = var1.getFirstLabel();
      List var3 = var1.getLabels();
      this.decompiler.addName(var2.getName());
      if (var3.size() > 1) {
         for (Label var5 : var3.subList(1, var3.size())) {
            this.decompiler.addEOL(107);
            this.decompiler.addName(var5.getName());
         }
      }

      if (var1.getStatement().getType() == 133) {
         this.decompiler.addToken(67);
         this.decompiler.addEOL(88);
      } else {
         this.decompiler.addEOL(107);
      }

      Node var7 = this.transform(var1.getStatement());
      if (var1.getStatement().getType() == 133) {
         this.decompiler.addEOL(89);
      }

      Node var8 = Node.newTarget();
      Node var6 = new Node(133, var2, var7, var8);
      var2.target = var8;
      return var6;
   }

   private Node transformLetNode(LetNode var1) {
      this.parser.pushScope(var1);

      try {
         this.decompiler.addToken(157);
         this.decompiler.addToken(90);
         Node var2 = this.transformVariableInitializers(var1.getVariables());
         this.decompiler.addToken(91);
         var1.addChildToBack(var2);
         boolean var3 = var1.getType() == 162;
         if (var1.getBody() != null) {
            if (var3) {
               this.decompiler.addName(" ");
            } else {
               this.decompiler.addEOL(88);
            }

            var1.addChildToBack(this.transform(var1.getBody()));
            if (!var3) {
               this.decompiler.addEOL(89);
            }
         }

         return var1;
      } finally {
         this.parser.popScope();
      }
   }

   private Node transformLiteral(AstNode var1) {
      this.decompiler.addToken(var1.getType());
      return var1;
   }

   private Node transformName(Name var1) {
      this.decompiler.addName(var1.getIdentifier());
      return var1;
   }

   private Node transformNewExpr(NewExpression var1) {
      this.decompiler.addToken(30);
      Node var2 = this.createCallOrNew(30, this.transform(var1.getTarget()));
      var2.setLineno(var1.getLineno());
      List var3 = var1.getArguments();
      this.decompiler.addToken(90);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         AstNode var5 = (AstNode)var3.get(var4);
         var2.addChildToBack(this.transform(var5));
         if (var4 < var3.size() - 1) {
            this.decompiler.addToken(92);
         }
      }

      this.decompiler.addToken(91);
      if (var1.getInitializer() != null) {
         var2.addChildToBack(this.transformObjectLiteral(var1.getInitializer()));
      }

      return var2;
   }

   private Node transformNumber(NumberLiteral var1) {
      this.decompiler.addNumber(var1.getNumber());
      return var1;
   }

   private Node transformObjectLiteral(ObjectLiteral var1) {
      if (var1.isDestructuring()) {
         return var1;
      }

      this.decompiler.addToken(88);
      List var2 = var1.getElements();
      Node var3 = new Node(67);
      Object[] var4;
      if (var2.isEmpty()) {
         var4 = ScriptRuntime.emptyArgs;
      } else {
         int var5 = var2.size();
         int var6 = 0;
         var4 = new Object[var5];

         for (ObjectProperty var8 : var2) {
            if (var8.isGetterMethod()) {
               this.decompiler.addToken(155);
            } else if (var8.isSetterMethod()) {
               this.decompiler.addToken(156);
            } else if (var8.isNormalMethod()) {
               this.decompiler.addToken(167);
            }

            var4[var6++] = this.getPropKey(var8.getLeft());
            if (!var8.isMethod()) {
               this.decompiler.addToken(67);
            }

            Node var9 = this.transform(var8.getRight());
            if (var8.isGetterMethod()) {
               var9 = createUnary(155, var9);
            } else if (var8.isSetterMethod()) {
               var9 = createUnary(156, var9);
            } else if (var8.isNormalMethod()) {
               var9 = createUnary(167, var9);
            }

            var3.addChildToBack(var9);
            if (var6 < var5) {
               this.decompiler.addToken(92);
            }
         }
      }

      this.decompiler.addToken(89);
      var3.putProp(12, var4);
      return var3;
   }

   private Object getPropKey(Node var1) {
      Object var2;
      if (var1 instanceof Name) {
         String var3 = ((Name)var1).getIdentifier();
         this.decompiler.addName(var3);
         var2 = ScriptRuntime.getIndexObject(var3);
      } else if (var1 instanceof StringLiteral) {
         String var5 = ((StringLiteral)var1).getValue();
         this.decompiler.addString(var5);
         var2 = ScriptRuntime.getIndexObject(var5);
      } else {
         if (!(var1 instanceof NumberLiteral)) {
            throw Kit.codeBug();
         }

         double var6 = ((NumberLiteral)var1).getNumber();
         this.decompiler.addNumber(var6);
         var2 = ScriptRuntime.getIndexObject(var6);
      }

      return var2;
   }

   private Node transformParenExpr(ParenthesizedExpression var1) {
      AstNode var2 = var1.getExpression();
      this.decompiler.addToken(90);
      int var3 = 1;

      while (var2 instanceof ParenthesizedExpression) {
         this.decompiler.addToken(90);
         var3++;
         var2 = ((ParenthesizedExpression)var2).getExpression();
      }

      Node var4 = this.transform(var2);

      for (int var5 = 0; var5 < var3; var5++) {
         this.decompiler.addToken(91);
      }

      var4.putProp(19, Boolean.TRUE);
      return var4;
   }

   private Node transformPropertyGet(PropertyGet var1) {
      Node var2 = this.transform(var1.getTarget());
      String var3 = var1.getProperty().getIdentifier();
      this.decompiler.addToken(112);
      this.decompiler.addName(var3);
      return this.createPropertyGet(var2, null, var3, 0);
   }

   private Node transformTemplateLiteral(TemplateLiteral var1) {
      this.decompiler.addToken(170);
      List var2 = var1.getElements();
      Node var3 = Node.newString("");

      for (AstNode var5 : var2) {
         if (var5.getType() != 171) {
            this.decompiler.addToken(172);
            var3 = createBinary(21, var3, this.transform(var5));
            this.decompiler.addToken(89);
         } else {
            TemplateCharacters var6 = (TemplateCharacters)var5;
            this.decompiler.addTemplateLiteral(var6.getRawValue());
            String var7 = var6.getValue();
            if (var7.length() > 0) {
               var3 = createBinary(21, var3, Node.newString(var7));
            }
         }
      }

      this.decompiler.addToken(170);
      return var3;
   }

   private Node transformTemplateLiteralCall(TaggedTemplateLiteral var1) {
      Node var2 = this.createCallOrNew(38, this.transform(var1.getTarget()));
      var2.setLineno(var1.getLineno());
      this.decompiler.addToken(170);
      TemplateLiteral var3 = (TemplateLiteral)var1.getTemplateLiteral();
      List var4 = var3.getElements();
      var2.addChildToBack(var3);

      for (AstNode var6 : var4) {
         if (var6.getType() != 171) {
            this.decompiler.addToken(172);
            var2.addChildToBack(this.transform(var6));
            this.decompiler.addToken(89);
         } else {
            TemplateCharacters var7 = (TemplateCharacters)var6;
            this.decompiler.addTemplateLiteral(var7.getRawValue());
         }
      }

      this.parser.currentScriptOrFn.addTemplateLiteral(var3);
      this.decompiler.addToken(170);
      return var2;
   }

   private Node transformRegExp(RegExpLiteral var1) {
      this.decompiler.addRegexp(var1.getValue(), var1.getFlags());
      this.parser.currentScriptOrFn.addRegExp(var1);
      return var1;
   }

   private Node transformReturn(ReturnStatement var1) {
      boolean var2 = Boolean.TRUE.equals(var1.getProp(25));
      boolean var3 = Boolean.TRUE.equals(var1.getProp(27));
      if (var2) {
         if (!var3) {
            this.decompiler.addName(" ");
         }
      } else {
         this.decompiler.addToken(4);
      }

      AstNode var4 = var1.getReturnValue();
      Node var5 = var4 == null ? null : this.transform(var4);
      if (!var2) {
         this.decompiler.addEOL(85);
      }

      return var4 == null ? new Node(4, var1.getLineno()) : new Node(4, var5, var1.getLineno());
   }

   private Node transformScript(ScriptNode var1) {
      this.decompiler.addToken(140);
      if (this.parser.currentScope != null) {
         Kit.codeBug();
      }

      this.parser.currentScope = var1;
      Node var2 = new Node(133);

      for (Node var4 : var1) {
         var2.addChildToBack(this.transform((AstNode)var4));
      }

      var1.removeChildren();
      Node var5 = var2.getFirstChild();
      if (var5 != null) {
         var1.addChildrenToBack(var5);
      }

      return var1;
   }

   private Node transformString(StringLiteral var1) {
      this.decompiler.addString(var1.getValue());
      return Node.newString(var1.getValue());
   }

   private Node transformSwitch(SwitchStatement var1) {
      this.decompiler.addToken(118);
      this.decompiler.addToken(90);
      Node var2 = this.transform(var1.getExpression());
      this.decompiler.addToken(91);
      var1.addChildToBack(var2);
      Node var3 = new Node(133, var1, var1.getLineno());
      this.decompiler.addEOL(88);

      for (SwitchCase var5 : var1.getCases()) {
         AstNode var6 = var5.getExpression();
         Node var7 = null;
         if (var6 != null) {
            this.decompiler.addToken(119);
            var7 = this.transform(var6);
         } else {
            this.decompiler.addToken(120);
         }

         this.decompiler.addEOL(107);
         List var8 = var5.getStatements();
         Block var9 = new Block();
         if (var8 != null) {
            for (AstNode var11 : var8) {
               var9.addChildToBack(this.transform(var11));
            }
         }

         addSwitchCase(var3, var7, var9);
      }

      this.decompiler.addEOL(89);
      closeSwitch(var3);
      return var3;
   }

   private Node transformThrow(ThrowStatement var1) {
      this.decompiler.addToken(50);
      Node var2 = this.transform(var1.getExpression());
      this.decompiler.addEOL(85);
      return new Node(50, var2, var1.getLineno());
   }

   private Node transformTry(TryStatement var1) {
      this.decompiler.addToken(84);
      this.decompiler.addEOL(88);
      Node var2 = this.transform(var1.getTryBlock());
      this.decompiler.addEOL(89);
      Block var3 = new Block();

      for (CatchClause var5 : var1.getCatchClauses()) {
         this.decompiler.addToken(128);
         Name var6 = var5.getVarName();
         Node var7 = null;
         Node var8 = null;
         if (var6 != null) {
            this.decompiler.addToken(90);
            this.decompiler.addName(var6.getIdentifier());
            var8 = this.parser.createName(var6.getIdentifier());
            AstNode var9 = var5.getCatchCondition();
            if (var9 != null) {
               this.decompiler.addName(" ");
               this.decompiler.addToken(116);
               var7 = this.transform(var9);
            } else {
               var7 = new EmptyExpression();
            }

            this.decompiler.addToken(91);
         }

         this.decompiler.addEOL(88);
         Node var11 = this.transform(var5.getBody());
         this.decompiler.addEOL(89);
         var3.addChildToBack(this.createCatch(var8, var7, var11, var5.getLineno()));
      }

      Node var10 = null;
      if (var1.getFinallyBlock() != null) {
         this.decompiler.addToken(129);
         this.decompiler.addEOL(88);
         var10 = this.transform(var1.getFinallyBlock());
         this.decompiler.addEOL(89);
      }

      return this.createTryCatchFinally(var2, var3, var10, var1.getLineno());
   }

   private Node transformUnary(UnaryExpression var1) {
      int var2 = var1.getType();
      if (var2 == 76) {
         return this.transformDefaultXmlNamepace(var1);
      }

      this.decompiler.addToken(var2);
      Node var3 = this.transform(var1.getOperand());
      return createUnary(var2, var3);
   }

   private Node transformUpdate(UpdateExpression var1) {
      int var2 = var1.getType();
      if (var1.isPrefix()) {
         this.decompiler.addToken(var2);
      }

      Node var3 = this.transform(var1.getOperand());
      if (var1.isPostfix()) {
         this.decompiler.addToken(var2);
      }

      return createIncDec(var2, var1.isPostfix(), var3);
   }

   private Node transformVariables(VariableDeclaration var1) {
      this.decompiler.addToken(var1.getType());
      this.transformVariableInitializers(var1);
      AstNode var2 = var1.getParent();
      if (!(var2 instanceof Loop) && !(var2 instanceof LetNode)) {
         this.decompiler.addEOL(85);
      }

      return var1;
   }

   private Node transformVariableInitializers(VariableDeclaration var1) {
      List var2 = var1.getVariables();
      int var3 = var2.size();
      int var4 = 0;

      for (VariableInitializer var6 : var2) {
         AstNode var7 = var6.getTarget();
         AstNode var8 = var6.getInitializer();
         Node var9 = null;
         if (var6.isDestructuring()) {
            this.decompile(var7);
            var9 = var7;
         } else {
            var9 = this.transform(var7);
         }

         Node var10 = null;
         if (var8 != null) {
            this.decompiler.addToken(93);
            var10 = this.transform(var8);
         }

         if (var6.isDestructuring()) {
            if (var10 == null) {
               var1.addChildToBack(var9);
            } else {
               Node var11 = this.parser.createDestructuringAssignment(var1.getType(), var9, var10);
               var1.addChildToBack(var11);
            }
         } else {
            if (var10 != null) {
               var9.addChildToBack(var10);
            }

            var1.addChildToBack(var9);
         }

         if (var4++ < var3 - 1) {
            this.decompiler.addToken(92);
         }
      }

      return var1;
   }

   private Node transformWhileLoop(WhileLoop var1) {
      this.decompiler.addToken(121);
      var1.setType(136);
      this.parser.pushScope(var1);

      try {
         this.decompiler.addToken(90);
         Node var2 = this.transform(var1.getCondition());
         this.decompiler.addToken(91);
         this.decompiler.addEOL(88);
         Node var3 = this.transform(var1.getBody());
         this.decompiler.addEOL(89);
         return createLoop(var1, 1, var3, var2, null, null);
      } finally {
         this.parser.popScope();
      }
   }

   private Node transformWith(WithStatement var1) {
      this.decompiler.addToken(127);
      this.decompiler.addToken(90);
      Node var2 = this.transform(var1.getExpression());
      this.decompiler.addToken(91);
      this.decompiler.addEOL(88);
      Node var3 = this.transform(var1.getStatement());
      this.decompiler.addEOL(89);
      return this.createWith(var2, var3, var1.getLineno());
   }

   private Node transformYield(Yield var1) {
      this.decompiler.addToken(var1.getType());
      Node var2 = var1.getValue() == null ? null : this.transform(var1.getValue());
      return var2 != null ? new Node(var1.getType(), var2, var1.getLineno()) : new Node(var1.getType(), var1.getLineno());
   }

   private Node transformXmlLiteral(XmlLiteral var1) {
      Node var2 = new Node(30, var1.getLineno());
      List var3 = var1.getFragments();
      XmlString var4 = (XmlString)var3.get(0);
      boolean var5 = var4.getXml().trim().startsWith("<>");
      var2.addChildToBack(this.parser.createName(var5 ? "XMLList" : "XML"));
      Node var6 = null;

      for (XmlFragment var8 : var3) {
         if (var8 instanceof XmlString) {
            String var9 = ((XmlString)var8).getXml();
            this.decompiler.addName(var9);
            if (var6 == null) {
               var6 = createString(var9);
            } else {
               var6 = createBinary(21, var6, createString(var9));
            }
         } else {
            XmlExpression var13 = (XmlExpression)var8;
            boolean var10 = var13.isXmlAttribute();
            this.decompiler.addToken(88);
            Node var11;
            if (var13.getExpression() instanceof EmptyExpression) {
               var11 = createString("");
            } else {
               var11 = this.transform(var13.getExpression());
            }

            this.decompiler.addToken(89);
            if (var10) {
               var11 = createUnary(77, var11);
               Node var12 = createBinary(21, createString("\""), var11);
               var11 = createBinary(21, var12, createString("\""));
            } else {
               var11 = createUnary(78, var11);
            }

            var6 = createBinary(21, var6, var11);
         }
      }

      var2.addChildToBack(var6);
      return var2;
   }

   private Node transformXmlMemberGet(XmlMemberGet var1) {
      XmlRef var2 = var1.getMemberRef();
      Node var3 = this.transform(var1.getLeft());
      int var4 = var2.isAttributeAccess() ? 2 : 0;
      if (var1.getType() == 147) {
         var4 |= 4;
         this.decompiler.addToken(147);
      } else {
         this.decompiler.addToken(112);
      }

      return this.transformXmlRef(var3, var2, var4);
   }

   private Node transformXmlRef(XmlRef var1) {
      int var2 = var1.isAttributeAccess() ? 2 : 0;
      return this.transformXmlRef(null, var1, var2);
   }

   private Node transformXmlRef(Node var1, XmlRef var2, int var3) {
      if ((var3 & 2) != 0) {
         this.decompiler.addToken(151);
      }

      Name var4 = var2.getNamespace();
      String var5 = var4 != null ? var4.getIdentifier() : null;
      if (var5 != null) {
         this.decompiler.addName(var5);
         this.decompiler.addToken(148);
      }

      if (var2 instanceof XmlPropRef) {
         String var7 = ((XmlPropRef)var2).getPropName().getIdentifier();
         this.decompiler.addName(var7);
         return this.createPropertyGet(var1, var5, var7, var3);
      } else {
         this.decompiler.addToken(86);
         Node var6 = this.transform(((XmlElemRef)var2).getExpression());
         this.decompiler.addToken(87);
         return this.createElementGet(var1, var5, var6, var3);
      }
   }

   private Node transformDefaultXmlNamepace(UnaryExpression var1) {
      this.decompiler.addToken(120);
      this.decompiler.addName(" xml");
      this.decompiler.addName(" namespace");
      this.decompiler.addToken(93);
      Node var2 = this.transform(var1.getOperand());
      return createUnary(76, var2);
   }

   private static void addSwitchCase(Node var0, Node var1, Node var2) {
      if (var0.getType() != 133) {
         throw Kit.codeBug();
      }

      Jump var3 = (Jump)var0.getFirstChild();
      if (var3.getType() != 118) {
         throw Kit.codeBug();
      }

      Node var4 = Node.newTarget();
      if (var1 != null) {
         Jump var5 = new Jump(119, var1);
         var5.target = var4;
         var3.addChildToBack(var5);
      } else {
         var3.setDefault(var4);
      }

      var0.addChildToBack(var4);
      var0.addChildToBack(var2);
   }

   private static void closeSwitch(Node var0) {
      if (var0.getType() != 133) {
         throw Kit.codeBug();
      }

      Jump var1 = (Jump)var0.getFirstChild();
      if (var1.getType() != 118) {
         throw Kit.codeBug();
      }

      Node var2 = Node.newTarget();
      var1.target = var2;
      Node var3 = var1.getDefault();
      if (var3 == null) {
         var3 = var2;
      }

      var0.addChildAfter(makeJump(5, var3), var1);
      var0.addChildToBack(var2);
   }

   private static Node createExprStatementNoReturn(Node var0, int var1) {
      return new Node(137, var0, var1);
   }

   private static Node createString(String var0) {
      return Node.newString(var0);
   }

   private Node createCatch(Node var1, Node var2, Node var3, int var4) {
      if (var1 == null) {
         var1 = new Node(132);
      }

      if (var2 == null) {
         var2 = new Node(132);
      }

      return new Node(128, var1, var2, var3, var4);
   }

   private static Node initFunction(FunctionNode var0, int var1, Node var2, int var3) {
      var0.setFunctionType(var3);
      var0.addChildToBack(var2);
      int var4 = var0.getFunctionCount();
      if (var4 != 0) {
         var0.setRequiresActivation();
      }

      if (var3 == 2) {
         Name var5 = var0.getFunctionName();
         if (var5 != null && var5.length() != 0 && var0.getSymbol(var5.getIdentifier()) == null) {
            var0.putSymbol(new org.mozilla.javascript.ast.Symbol(113, var5.getIdentifier()));
            Node var6 = new Node(137, new Node(8, Node.newString(49, var5.getIdentifier()), new Node(64)));
            var2.addChildrenToFront(var6);
         }
      }

      Node var7 = var2.getLastChild();
      if (var7 == null || var7.getType() != 4) {
         var2.addChildToBack(new Node(4));
      }

      Node var8 = Node.newString(113, var0.getName());
      var8.putIntProp(1, var1);
      return var8;
   }

   private Scope createLoopNode(Node var1, int var2) {
      Scope var3 = this.parser.createScopeNode(136, var2);
      if (var1 != null) {
         ((Jump)var1).setLoop(var3);
      }

      return var3;
   }

   private static Node createFor(Scope var0, Node var1, Node var2, Node var3, Node var4) {
      if (var1.getType() == 157) {
         Scope var5 = Scope.splitScope(var0);
         var5.setType(157);
         var5.addChildrenToBack(var1);
         var5.addChildToBack(createLoop(var0, 2, var4, var2, new Node(132), var3));
         return var5;
      } else {
         return createLoop(var0, 2, var4, var2, var1, var3);
      }
   }

   private static Node createLoop(Jump var0, int var1, Node var2, Node var3, Node var4, Node var5) {
      Node var6 = Node.newTarget();
      Node var7 = Node.newTarget();
      if (var1 == 2 && var3.getType() == 132) {
         var3 = new Node(45);
      }

      Jump var8 = new Jump(6, var3);
      var8.target = var6;
      Node var9 = Node.newTarget();
      var0.addChildToBack(var6);
      var0.addChildrenToBack(var2);
      if (var1 == 1 || var1 == 2) {
         var0.addChildrenToBack(new Node(132, var0.getLineno()));
      }

      var0.addChildToBack(var7);
      var0.addChildToBack(var8);
      var0.addChildToBack(var9);
      var0.target = var9;
      Node var10 = var7;
      if (var1 == 1 || var1 == 2) {
         var0.addChildToFront(makeJump(5, var7));
         if (var1 == 2) {
            int var11 = var4.getType();
            if (var11 != 132) {
               if (var11 != 126 && var11 != 157) {
                  var4 = new Node(137, var4);
               }

               var0.addChildToFront(var4);
            }

            Node var12 = Node.newTarget();
            var0.addChildAfter(var12, var2);
            if (var5.getType() != 132) {
               var5 = new Node(137, var5);
               var0.addChildAfter(var5, var12);
            }

            var10 = var12;
         }
      }

      var0.setContinue(var10);
      return var0;
   }

   private Node createForIn(int var1, Node var2, Node var3, Node var4, Node var5, boolean var6, boolean var7) {
      int var8 = -1;
      int var9 = 0;
      int var11 = var3.getType();
      Node var10;
      if (var11 == 126 || var11 == 157) {
         Node var12 = var3.getLastChild();
         int var13 = var12.getType();
         if (var13 != 66 && var13 != 67) {
            if (var13 != 39) {
               this.parser.reportError("msg.bad.for.in.lhs");
               return null;
            }

            var10 = Node.newString(39, var12.getString());
         } else {
            var8 = var13;
            var11 = var13;
            var10 = var12;
            var9 = 0;
            if (var12 instanceof ArrayLiteral) {
               var9 = ((ArrayLiteral)var12).getDestructuringLength();
            }
         }
      } else if (var11 != 66 && var11 != 67) {
         var10 = makeReference(var3);
         if (var10 == null) {
            this.parser.reportError("msg.bad.for.in.lhs");
            return null;
         }
      } else {
         var8 = var11;
         var10 = var3;
         var9 = 0;
         if (var3 instanceof ArrayLiteral) {
            var9 = ((ArrayLiteral)var3).getDestructuringLength();
         }
      }

      Node var20 = new Node(145);
      int var21 = var6 ? 59 : (var7 ? 61 : (var8 != -1 ? 60 : 58));
      Node var14 = new Node(var21, var4);
      var14.putProp(3, var20);
      Node var15 = new Node(62);
      var15.putProp(3, var20);
      Node var16 = new Node(63);
      var16.putProp(3, var20);
      Node var17 = new Node(133);
      Node var18;
      if (var8 != -1) {
         var18 = this.parser.createDestructuringAssignment(var1, var10, var16);
         if (!var6 && !var7 && (var8 == 67 || var9 != 2)) {
            this.parser.reportError("msg.bad.for.in.destruct");
         }
      } else {
         var18 = this.parser.simpleAssignment(var10, var16);
      }

      var17.addChildToBack(new Node(137, var18));
      var17.addChildToBack(var5);
      var2 = createLoop((Jump)var2, 1, var17, var15, null, null);
      var2.addChildToFront(var14);
      if (var11 == 126 || var11 == 157) {
         var2.addChildToFront(var3);
      }

      var20.addChildToBack(var2);
      return var20;
   }

   private Node createTryCatchFinally(Node var1, Node var2, Node var3, int var4) {
      boolean var5 = var3 != null && (var3.getType() != 133 || var3.hasChildren());
      if (var1.getType() == 133 && !var1.hasChildren() && !var5) {
         return var1;
      }

      boolean var6 = var2.hasChildren();
      if (!var5 && !var6) {
         return var1;
      }

      Node var7 = new Node(145);
      Jump var8 = new Jump(84, var1, var4);
      var8.putProp(3, var7);
      if (var6) {
         Node var9 = Node.newTarget();
         var8.addChildToBack(makeJump(5, var9));
         Node var10 = Node.newTarget();
         var8.target = var10;
         var8.addChildToBack(var10);
         Node var11 = new Node(145);
         Node var12 = var2.getFirstChild();
         boolean var13 = false;

         for (int var14 = 0; var12 != null; var14++) {
            int var15 = var12.getLineno();
            Node var16 = var12.getFirstChild();
            Node var17 = var16.getNext();
            Node var18 = var17.getNext();
            var12.removeChild(var16);
            var12.removeChild(var17);
            var12.removeChild(var18);
            var18.addChildToBack(new Node(3));
            var18.addChildToBack(makeJump(5, var9));
            Node var19;
            if (var17.getType() == 132) {
               var19 = var18;
               var13 = true;
            } else {
               var19 = createIf(var17, var18, null, var15);
            }

            Node var20 = new Node(57, var16, createUseLocal(var7));
            var20.putProp(3, var11);
            var20.putIntProp(14, var14);
            var11.addChildToBack(var20);
            var11.addChildToBack(this.createWith(createUseLocal(var11), var19, var15));
            var12 = var12.getNext();
         }

         var8.addChildToBack(var11);
         if (!var13) {
            Node var24 = new Node(51);
            var24.putProp(3, var7);
            var8.addChildToBack(var24);
         }

         var8.addChildToBack(var9);
      }

      if (var5) {
         Node var21 = Node.newTarget();
         var8.setFinally(var21);
         var8.addChildToBack(makeJump(139, var21));
         Node var22 = Node.newTarget();
         var8.addChildToBack(makeJump(5, var22));
         var8.addChildToBack(var21);
         Node var23 = new Node(129, var3);
         var23.putProp(3, var7);
         var8.addChildToBack(var23);
         var8.addChildToBack(var22);
      }

      var7.addChildToBack(var8);
      return var7;
   }

   private Node createWith(Node var1, Node var2, int var3) {
      this.parser.setRequiresActivation();
      Node var4 = new Node(133, var3);
      var4.addChildToBack(new Node(2, var1));
      Node var5 = new Node(127, var2, var3);
      var4.addChildrenToBack(var5);
      var4.addChildToBack(new Node(3));
      return var4;
   }

   private static Node createIf(Node var0, Node var1, Node var2, int var3) {
      int var4 = isAlwaysDefinedBoolean(var0);
      if (var4 == 1) {
         return var1;
      }

      if (var4 == -1) {
         return var2 != null ? var2 : new Node(133, var3);
      }

      Node var5 = new Node(133, var3);
      Node var6 = Node.newTarget();
      Jump var7 = new Jump(7, var0);
      var7.target = var6;
      var5.addChildToBack(var7);
      var5.addChildrenToBack(var1);
      if (var2 != null) {
         Node var8 = Node.newTarget();
         var5.addChildToBack(makeJump(5, var8));
         var5.addChildToBack(var6);
         var5.addChildrenToBack(var2);
         var5.addChildToBack(var8);
      } else {
         var5.addChildToBack(var6);
      }

      return var5;
   }

   private static Node createCondExpr(Node var0, Node var1, Node var2) {
      int var3 = isAlwaysDefinedBoolean(var0);
      if (var3 == 1) {
         return var1;
      } else {
         return var3 == -1 ? var2 : new Node(106, var0, var1, var2);
      }
   }

   private static Node createUnary(int var0, Node var1) {
      int var2 = var1.getType();
      switch (var0) {
         case 26:
            int var7 = isAlwaysDefinedBoolean(var1);
            if (var7 != 0) {
               byte var10;
               if (var7 == 1) {
                  var10 = 44;
               } else {
                  var10 = 45;
               }

               if (var2 != 45 && var2 != 44) {
                  return new Node(var10);
               }

               var1.setType(var10);
               return var1;
            }
            break;
         case 27:
            if (var2 == 40) {
               int var6 = ScriptRuntime.toInt32(var1.getDouble());
               var1.setDouble(~var6);
               return var1;
            }
         case 28:
         case 30:
         default:
            break;
         case 29:
            if (var2 == 40) {
               var1.setDouble(-var1.getDouble());
               return var1;
            }
            break;
         case 31:
            Node var3;
            if (var2 == 39) {
               var1.setType(49);
               Node var4 = Node.newString(var1.getString());
               var3 = new Node(var0, var1, var4);
            } else if (var2 == 33 || var2 == 36) {
               Node var9 = var1.getFirstChild();
               Node var5 = var1.getLastChild();
               var1.removeChild(var9);
               var1.removeChild(var5);
               var3 = new Node(var0, var9, var5);
            } else if (var2 == 68) {
               Node var8 = var1.getFirstChild();
               var1.removeChild(var8);
               var3 = new Node(70, var8);
            } else {
               var3 = new Node(var0, new Node(45), var1);
            }

            return var3;
         case 32:
            if (var2 == 39) {
               var1.setType(141);
               return var1;
            }
      }

      return new Node(var0, var1);
   }

   private Node createCallOrNew(int var1, Node var2) {
      byte var3 = 0;
      if (var2.getType() == 39) {
         String var4 = var2.getString();
         if (var4.equals("eval")) {
            var3 = 1;
         } else if (var4.equals("With")) {
            var3 = 2;
         }
      } else if (var2.getType() == 33) {
         String var5 = var2.getLastChild().getString();
         if (var5.equals("eval")) {
            var3 = 1;
         }
      }

      Node var6 = new Node(var1, var2);
      if (var3 != 0) {
         this.parser.setRequiresActivation();
         var6.putIntProp(10, var3);
      }

      return var6;
   }

   private static Node createIncDec(int var0, boolean var1, Node var2) {
      var2 = makeReference(var2);
      int var3 = var2.getType();
      switch (var3) {
         case 33:
         case 36:
         case 39:
         case 68:
            Node var4 = new Node(var0, var2);
            byte var5 = 0;
            if (var0 == 111) {
               var5 |= 1;
            }

            if (var1) {
               var5 |= 2;
            }

            var4.putIntProp(13, var5);
            return var4;
         default:
            throw Kit.codeBug();
      }
   }

   private Node createPropertyGet(Node var1, String var2, String var3, int var4) {
      if (var2 != null || var4 != 0) {
         Node var7 = Node.newString(var3);
         var4 |= 1;
         return this.createMemberRefGet(var1, var2, var7, var4);
      } else if (var1 == null) {
         return this.parser.createName(var3);
      } else {
         this.parser.checkActivationName(var3, 33);
         if (ScriptRuntime.isSpecialProperty(var3)) {
            Node var5 = new Node(72, var1);
            var5.putProp(17, var3);
            return new Node(68, var5);
         } else {
            return new Node(33, var1, Node.newString(var3));
         }
      }
   }

   private Node createElementGet(Node var1, String var2, Node var3, int var4) {
      if (var2 != null || var4 != 0) {
         return this.createMemberRefGet(var1, var2, var3, var4);
      } else if (var1 == null) {
         throw Kit.codeBug();
      } else {
         return new Node(36, var1, var3);
      }
   }

   private Node createMemberRefGet(Node var1, String var2, Node var3, int var4) {
      Node var5 = null;
      if (var2 != null) {
         if (var2.equals("*")) {
            var5 = new Node(42);
         } else {
            var5 = this.parser.createName(var2);
         }
      }

      Node var6;
      if (var1 == null) {
         if (var2 == null) {
            var6 = new Node(81, var3);
         } else {
            var6 = new Node(82, var5, var3);
         }
      } else if (var2 == null) {
         var6 = new Node(79, var1, var3);
      } else {
         var6 = new Node(80, var1, var5, var3);
      }

      if (var4 != 0) {
         var6.putIntProp(16, var4);
      }

      return new Node(68, var6);
   }

   private static Node createBinary(int var0, Node var1, Node var2) {
      String var9;
      label82: {
         switch (var0) {
            case 21:
               if (var1.type == 41) {
                  if (var2.type == 41) {
                     var9 = var2.getString();
                     break label82;
                  }

                  if (var2.type == 40) {
                     var9 = ScriptRuntime.numberToString(var2.getDouble(), 10);
                     break label82;
                  }
               } else if (var1.type == 40) {
                  if (var2.type == 40) {
                     var1.setDouble(var1.getDouble() + var2.getDouble());
                     return var1;
                  }

                  if (var2.type == 41) {
                     var9 = ScriptRuntime.numberToString(var1.getDouble(), 10);
                     String var11 = var2.getString();
                     var2.setString(var9.concat(var11));
                     return var2;
                  }
               }
               break;
            case 22:
               if (var1.type == 40) {
                  double var8 = var1.getDouble();
                  if (var2.type == 40) {
                     var1.setDouble(var8 - var2.getDouble());
                     return var1;
                  }

                  if (var8 == 0.0) {
                     return new Node(29, var2);
                  }
               } else if (var2.type == 40 && var2.getDouble() == 0.0) {
                  return new Node(28, var1);
               }
               break;
            case 23:
               if (var1.type == 40) {
                  double var7 = var1.getDouble();
                  if (var2.type == 40) {
                     var1.setDouble(var7 * var2.getDouble());
                     return var1;
                  }

                  if (var7 == 1.0) {
                     return new Node(28, var2);
                  }
               } else if (var2.type == 40 && var2.getDouble() == 1.0) {
                  return new Node(28, var1);
               }
               break;
            case 24:
               if (var2.type == 40) {
                  double var6 = var2.getDouble();
                  if (var1.type == 40) {
                     var1.setDouble(var1.getDouble() / var6);
                     return var1;
                  }

                  if (var6 == 1.0) {
                     return new Node(28, var1);
                  }
               }
               break;
            case 108:
               int var5 = isAlwaysDefinedBoolean(var1);
               if (var5 == 1) {
                  return var1;
               }

               if (var5 == -1) {
                  return var2;
               }
               break;
            case 109:
               int var3 = isAlwaysDefinedBoolean(var1);
               if (var3 == -1) {
                  return var1;
               }

               if (var3 == 1) {
                  return var2;
               }
         }

         return new Node(var0, var1, var2);
      }

      String var4 = var1.getString();
      var1.setString(var4.concat(var9));
      return var1;
   }

   private Node createAssignment(int var1, Node var2, Node var3) {
      Node var4 = makeReference(var2);
      if (var4 == null) {
         if (var2.getType() != 66 && var2.getType() != 67) {
            this.parser.reportError("msg.bad.assign.left");
            return var3;
         } else if (var1 != 93) {
            this.parser.reportError("msg.bad.destruct.op");
            return var3;
         } else {
            return this.parser.createDestructuringAssignment(-1, var2, var3);
         }
      } else {
         var2 = var4;
         byte var5;
         switch (var1) {
            case 93:
               return this.parser.simpleAssignment(var2, var3);
            case 94:
               var5 = 9;
               break;
            case 95:
               var5 = 10;
               break;
            case 96:
               var5 = 11;
               break;
            case 97:
               var5 = 18;
               break;
            case 98:
               var5 = 19;
               break;
            case 99:
               var5 = 20;
               break;
            case 100:
               var5 = 21;
               break;
            case 101:
               var5 = 22;
               break;
            case 102:
               var5 = 23;
               break;
            case 103:
               var5 = 24;
               break;
            case 104:
               var5 = 25;
               break;
            case 105:
               var5 = 75;
               break;
            default:
               throw Kit.codeBug();
         }

         int var6 = var2.getType();
         switch (var6) {
            case 33:
            case 36:
               Node var15 = var2.getFirstChild();
               Node var17 = var2.getLastChild();
               int var9 = var6 == 33 ? 143 : 144;
               Node var10 = new Node(142);
               Node var11 = new Node(var5, var10, var3);
               return new Node(var9, var15, var17, var11);
            case 39:
               Node var14 = new Node(var5, var2, var3);
               Node var16 = Node.newString(49, var2.getString());
               return new Node(8, var16, var14);
            case 68:
               var4 = var2.getFirstChild();
               this.parser.checkMutableReference(var4);
               Node var7 = new Node(142);
               Node var8 = new Node(var5, var7, var3);
               return new Node(146, var4, var8);
            default:
               throw Kit.codeBug();
         }
      }
   }

   private static Node createUseLocal(Node var0) {
      if (145 != var0.getType()) {
         throw Kit.codeBug();
      }

      Node var1 = new Node(54);
      var1.putProp(3, var0);
      return var1;
   }

   private static Jump makeJump(int var0, Node var1) {
      Jump var2 = new Jump(var0);
      var2.target = var1;
      return var2;
   }

   private static Node makeReference(Node var0) {
      int var1 = var0.getType();
      switch (var1) {
         case 33:
         case 36:
         case 39:
         case 68:
            return var0;
         case 38:
            var0.setType(71);
            return new Node(68, var0);
         default:
            return null;
      }
   }

   private static int isAlwaysDefinedBoolean(Node var0) {
      switch (var0.getType()) {
         case 40:
            double var1 = var0.getDouble();
            if (!Double.isNaN(var1) && var1 != 0.0) {
               return 1;
            }

            return -1;
         case 41:
         case 43:
         default:
            return 0;
         case 42:
         case 44:
            return -1;
         case 45:
            return 1;
      }
   }

   boolean isDestructuring(Node var1) {
      return var1 instanceof DestructuringForm && ((DestructuringForm)var1).isDestructuring();
   }

   Node decompileFunctionHeader(FunctionNode var1) {
      Node var2 = null;
      if (var1.getFunctionName() != null) {
         this.decompiler.addName(var1.getName());
      } else if (var1.getMemberExprNode() != null) {
         var2 = this.transform(var1.getMemberExprNode());
      }

      boolean var3 = var1.getFunctionType() == 4;
      boolean var4 = var3 && var1.getLp() == -1;
      if (!var4) {
         this.decompiler.addToken(90);
      }

      List var5 = var1.getParams();
      int var6 = var5.size() - 1;

      for (int var7 = 0; var7 <= var6; var7++) {
         if (var7 > 0) {
            this.decompiler.addToken(92);
         }

         if (var1.hasRestParameter() && var7 == var6) {
            this.decompiler.addToken(174);
         }

         this.decompile((AstNode)var5.get(var7));
      }

      if (!var4) {
         this.decompiler.addToken(91);
      }

      if (var3) {
         this.decompiler.addToken(168);
      }

      if (!var1.isExpressionClosure()) {
         this.decompiler.addEOL(88);
      }

      return var2;
   }

   void decompile(AstNode var1) {
      switch (var1.getType()) {
         case 33:
            this.decompilePropertyGet((PropertyGet)var1);
            break;
         case 36:
            this.decompileElementGet((ElementGet)var1);
            break;
         case 39:
            this.decompiler.addName(((Name)var1).getIdentifier());
            break;
         case 40:
            this.decompiler.addNumber(((NumberLiteral)var1).getNumber());
            break;
         case 41:
            this.decompiler.addString(((StringLiteral)var1).getValue());
            break;
         case 43:
            this.decompiler.addToken(var1.getType());
            break;
         case 66:
            this.decompileArrayLiteral((ArrayLiteral)var1);
            break;
         case 67:
            this.decompileObjectLiteral((ObjectLiteral)var1);
            break;
         case 83:
            this.decompiler.addBigInt(var1.getBigInt());
         case 132:
            break;
         default:
            Kit.codeBug("unexpected token: " + Token.typeToName(var1.getType()));
      }
   }

   void decompileArrayLiteral(ArrayLiteral var1) {
      this.decompiler.addToken(86);
      List var2 = var1.getElements();
      int var3 = var2.size();

      for (int var4 = 0; var4 < var3; var4++) {
         AstNode var5 = (AstNode)var2.get(var4);
         this.decompile(var5);
         if (var4 < var3 - 1) {
            this.decompiler.addToken(92);
         }
      }

      this.decompiler.addToken(87);
   }

   void decompileObjectLiteral(ObjectLiteral var1) {
      this.decompiler.addToken(88);
      List var2 = var1.getElements();
      int var3 = var2.size();

      for (int var4 = 0; var4 < var3; var4++) {
         ObjectProperty var5 = (ObjectProperty)var2.get(var4);
         boolean var6 = Boolean.TRUE.equals(var5.getProp(26));
         this.decompile(var5.getLeft());
         if (!var6) {
            this.decompiler.addToken(107);
            this.decompile(var5.getRight());
         }

         if (var4 < var3 - 1) {
            this.decompiler.addToken(92);
         }
      }

      this.decompiler.addToken(89);
   }

   void decompilePropertyGet(PropertyGet var1) {
      this.decompile(var1.getTarget());
      this.decompiler.addToken(112);
      this.decompile(var1.getProperty());
   }

   void decompileElementGet(ElementGet var1) {
      this.decompile(var1.getTarget());
      this.decompiler.addToken(86);
      this.decompile(var1.getElement());
      this.decompiler.addToken(87);
   }
}
