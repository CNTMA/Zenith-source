package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Node;

public class FunctionNode extends ScriptNode {
   public static final int FUNCTION_STATEMENT = 1;
   public static final int FUNCTION_EXPRESSION = 2;
   public static final int FUNCTION_EXPRESSION_STATEMENT = 3;
   public static final int ARROW_FUNCTION = 4;
   private static final List<AstNode> NO_PARAMS = Collections.unmodifiableList(new ArrayList<>());
   private Name functionName;
   private List<AstNode> params;
   private AstNode body;
   private boolean isExpressionClosure;
   private FunctionNode.Form functionForm = FunctionNode.Form.FUNCTION;
   private int lp = -1;
   private int rp = -1;
   private boolean hasRestParameter;
   private int functionType;
   private boolean needsActivation;
   private boolean isGenerator;
   private boolean isES6Generator;
   private List<Node> generatorResumePoints;
   private Map<Node, int[]> liveLocals;
   private AstNode memberExprNode;

   public FunctionNode() {
      this.type = 113;
   }

   public FunctionNode(int var1) {
      super(var1);
      this.type = 113;
   }

   public FunctionNode(int var1, Name var2) {
      super(var1);
      this.type = 113;
      this.setFunctionName(var2);
   }

   public Name getFunctionName() {
      return this.functionName;
   }

   public void setFunctionName(Name var1) {
      this.functionName = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   public String getName() {
      return this.functionName != null ? this.functionName.getIdentifier() : "";
   }

   public List<AstNode> getParams() {
      return this.params != null ? this.params : NO_PARAMS;
   }

   public void setParams(List<AstNode> var1) {
      if (var1 == null) {
         this.params = null;
      } else {
         if (this.params != null) {
            this.params.clear();
         }

         for (AstNode var3 : var1) {
            this.addParam(var3);
         }
      }
   }

   public void addParam(AstNode var1) {
      this.assertNotNull(var1);
      if (this.params == null) {
         this.params = new ArrayList<>();
      }

      this.params.add(var1);
      var1.setParent(this);
   }

   public boolean isParam(AstNode var1) {
      return this.params == null ? false : this.params.contains(var1);
   }

   public AstNode getBody() {
      return this.body;
   }

   public void setBody(AstNode var1) {
      this.assertNotNull(var1);
      this.body = var1;
      if (Boolean.TRUE.equals(var1.getProp(25))) {
         this.setIsExpressionClosure(true);
      }

      int var2 = var1.getPosition() + var1.getLength();
      var1.setParent(this);
      this.setLength(var2 - this.position);
      this.setEncodedSourceBounds(this.position, var2);
   }

   public int getLp() {
      return this.lp;
   }

   public void setLp(int var1) {
      this.lp = var1;
   }

   public int getRp() {
      return this.rp;
   }

   public void setRp(int var1) {
      this.rp = var1;
   }

   public void setParens(int var1, int var2) {
      this.lp = var1;
      this.rp = var2;
   }

   public boolean isExpressionClosure() {
      return this.isExpressionClosure;
   }

   public void setIsExpressionClosure(boolean var1) {
      this.isExpressionClosure = var1;
   }

   public boolean requiresActivation() {
      return this.needsActivation;
   }

   public void setRequiresActivation() {
      this.needsActivation = true;
   }

   public boolean isGenerator() {
      return this.isGenerator;
   }

   public void setIsGenerator() {
      this.isGenerator = true;
   }

   public boolean isES6Generator() {
      return this.isES6Generator;
   }

   public void setIsES6Generator() {
      this.isES6Generator = true;
      this.isGenerator = true;
   }

   @Override
   public boolean hasRestParameter() {
      return this.hasRestParameter;
   }

   public void setHasRestParameter(boolean var1) {
      this.hasRestParameter = var1;
   }

   public void addResumptionPoint(Node var1) {
      if (this.generatorResumePoints == null) {
         this.generatorResumePoints = new ArrayList<>();
      }

      this.generatorResumePoints.add(var1);
   }

   public List<Node> getResumptionPoints() {
      return this.generatorResumePoints;
   }

   public Map<Node, int[]> getLiveLocals() {
      return this.liveLocals;
   }

   public void addLiveLocals(Node var1, int[] var2) {
      if (this.liveLocals == null) {
         this.liveLocals = new HashMap<>();
      }

      this.liveLocals.put(var1, var2);
   }

   @Override
   public int addFunction(FunctionNode var1) {
      int var2 = super.addFunction(var1);
      if (this.getFunctionCount() > 0) {
         this.needsActivation = true;
      }

      return var2;
   }

   public int getFunctionType() {
      return this.functionType;
   }

   public void setFunctionType(int var1) {
      this.functionType = var1;
   }

   public boolean isMethod() {
      return this.functionForm == FunctionNode.Form.GETTER || this.functionForm == FunctionNode.Form.SETTER || this.functionForm == FunctionNode.Form.METHOD;
   }

   public boolean isGetterMethod() {
      return this.functionForm == FunctionNode.Form.GETTER;
   }

   public boolean isSetterMethod() {
      return this.functionForm == FunctionNode.Form.SETTER;
   }

   public boolean isNormalMethod() {
      return this.functionForm == FunctionNode.Form.METHOD;
   }

   public void setFunctionIsGetterMethod() {
      this.functionForm = FunctionNode.Form.GETTER;
   }

   public void setFunctionIsSetterMethod() {
      this.functionForm = FunctionNode.Form.SETTER;
   }

   public void setFunctionIsNormalMethod() {
      this.functionForm = FunctionNode.Form.METHOD;
   }

   public void setMemberExprNode(AstNode var1) {
      this.memberExprNode = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   public AstNode getMemberExprNode() {
      return this.memberExprNode;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      boolean var3 = this.functionType == 4;
      if (!this.isMethod()) {
         var2.append(this.makeIndent(var1));
         if (!var3) {
            var2.append("function");
         }
      }

      if (this.functionName != null) {
         var2.append(" ");
         var2.append(this.functionName.toSource(0));
      }

      if (this.params == null) {
         var2.append("() ");
      } else if (var3 && this.lp == -1) {
         this.printList(this.params, var2);
         var2.append(" ");
      } else {
         var2.append("(");
         this.printList(this.params, var2);
         if (this.getIntProp(29, 0) == 1) {
            var2.append(", ");
         }

         var2.append(") ");
      }

      if (var3) {
         var2.append("=> ");
      }

      if (this.isExpressionClosure) {
         AstNode var4 = this.getBody();
         if (var4.getLastChild() instanceof ReturnStatement) {
            var4 = ((ReturnStatement)var4.getLastChild()).getReturnValue();
            var2.append(var4.toSource(0));
            if (this.functionType == 1) {
               var2.append(";");
            }
         } else {
            var2.append(" ");
            var2.append(var4.toSource(0));
         }
      } else {
         var2.append(this.getBody().toSource(var1).trim());
      }

      if (this.functionType == 1 || this.isMethod()) {
         var2.append("\n");
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         if (this.functionName != null) {
            this.functionName.visit(var1);
         }

         for (AstNode var3 : this.getParams()) {
            var3.visit(var1);
         }

         this.getBody().visit(var1);
         if (!this.isExpressionClosure && this.memberExprNode != null) {
            this.memberExprNode.visit(var1);
         }
      }
   }

   public enum Form {
      FUNCTION,
      GETTER,
      SETTER,
      METHOD;
   }
}
