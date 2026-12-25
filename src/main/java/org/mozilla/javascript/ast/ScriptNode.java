package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mozilla.javascript.Node;

public class ScriptNode extends Scope {
   private int encodedSourceStart = -1;
   private int encodedSourceEnd = -1;
   private String sourceName;
   private String encodedSource;
   private int endLineno = -1;
   private List<FunctionNode> functions;
   private List<RegExpLiteral> regexps;
   private List<TemplateLiteral> templateLiterals;
   private List<FunctionNode> EMPTY_LIST = Collections.emptyList();
   private List<Symbol> symbols = new ArrayList<>(4);
   private int paramCount = 0;
   private String[] variableNames;
   private boolean[] isConsts;
   private Object compilerData;
   private int tempNumber = 0;
   private boolean inStrictMode;

   public ScriptNode() {
      this.top = this;
      this.type = 140;
   }

   public ScriptNode(int var1) {
      super(var1);
      this.top = this;
      this.type = 140;
   }

   public String getSourceName() {
      return this.sourceName;
   }

   public void setSourceName(String var1) {
      this.sourceName = var1;
   }

   public int getEncodedSourceStart() {
      return this.encodedSourceStart;
   }

   public void setEncodedSourceStart(int var1) {
      this.encodedSourceStart = var1;
   }

   public int getEncodedSourceEnd() {
      return this.encodedSourceEnd;
   }

   public void setEncodedSourceEnd(int var1) {
      this.encodedSourceEnd = var1;
   }

   public void setEncodedSourceBounds(int var1, int var2) {
      this.encodedSourceStart = var1;
      this.encodedSourceEnd = var2;
   }

   public void setEncodedSource(String var1) {
      this.encodedSource = var1;
   }

   public String getEncodedSource() {
      return this.encodedSource;
   }

   public int getBaseLineno() {
      return this.lineno;
   }

   public void setBaseLineno(int var1) {
      if (var1 < 0 || this.lineno >= 0) {
         codeBug();
      }

      this.lineno = var1;
   }

   public int getEndLineno() {
      return this.endLineno;
   }

   public void setEndLineno(int var1) {
      if (var1 < 0 || this.endLineno >= 0) {
         codeBug();
      }

      this.endLineno = var1;
   }

   public int getFunctionCount() {
      return this.functions == null ? 0 : this.functions.size();
   }

   public FunctionNode getFunctionNode(int var1) {
      return this.functions.get(var1);
   }

   public List<FunctionNode> getFunctions() {
      return this.functions == null ? this.EMPTY_LIST : this.functions;
   }

   public int addFunction(FunctionNode var1) {
      if (var1 == null) {
         codeBug();
      }

      if (this.functions == null) {
         this.functions = new ArrayList<>();
      }

      this.functions.add(var1);
      return this.functions.size() - 1;
   }

   public int getRegexpCount() {
      return this.regexps == null ? 0 : this.regexps.size();
   }

   public String getRegexpString(int var1) {
      return this.regexps.get(var1).getValue();
   }

   public String getRegexpFlags(int var1) {
      return this.regexps.get(var1).getFlags();
   }

   public void addRegExp(RegExpLiteral var1) {
      if (var1 == null) {
         codeBug();
      }

      if (this.regexps == null) {
         this.regexps = new ArrayList<>();
      }

      this.regexps.add(var1);
      var1.putIntProp(4, this.regexps.size() - 1);
   }

   public int getTemplateLiteralCount() {
      return this.templateLiterals == null ? 0 : this.templateLiterals.size();
   }

   public List<TemplateCharacters> getTemplateLiteralStrings(int var1) {
      return this.templateLiterals.get(var1).getTemplateStrings();
   }

   public void addTemplateLiteral(TemplateLiteral var1) {
      if (var1 == null) {
         codeBug();
      }

      if (this.templateLiterals == null) {
         this.templateLiterals = new ArrayList<>();
      }

      this.templateLiterals.add(var1);
      var1.putIntProp(28, this.templateLiterals.size() - 1);
   }

   public int getIndexForNameNode(Node var1) {
      if (this.variableNames == null) {
         codeBug();
      }

      Scope var2 = var1.getScope();
      Symbol var3 = null;
      if (var2 != null && var1 instanceof Name) {
         var3 = var2.getSymbol(((Name)var1).getIdentifier());
      }

      return var3 == null ? -1 : var3.getIndex();
   }

   public String getParamOrVarName(int var1) {
      if (this.variableNames == null) {
         codeBug();
      }

      return this.variableNames[var1];
   }

   public int getParamCount() {
      return this.paramCount;
   }

   public int getParamAndVarCount() {
      if (this.variableNames == null) {
         codeBug();
      }

      return this.symbols.size();
   }

   public String[] getParamAndVarNames() {
      if (this.variableNames == null) {
         codeBug();
      }

      return this.variableNames;
   }

   public boolean[] getParamAndVarConst() {
      if (this.variableNames == null) {
         codeBug();
      }

      return this.isConsts;
   }

   public boolean hasRestParameter() {
      return false;
   }

   void addSymbol(Symbol var1) {
      if (this.variableNames != null) {
         codeBug();
      }

      if (var1.getDeclType() == 90) {
         this.paramCount++;
      }

      this.symbols.add(var1);
   }

   public List<Symbol> getSymbols() {
      return this.symbols;
   }

   public void setSymbols(List<Symbol> var1) {
      this.symbols = var1;
   }

   public void flattenSymbolTable(boolean var1) {
      if (!var1) {
         ArrayList var2 = new ArrayList();
         if (this.symbolTable != null) {
            for (Symbol var4 : this.symbols) {
               if (var4.getContainingTable() == this) {
                  var2.add(var4);
               }
            }
         }

         this.symbols = var2;
      }

      this.variableNames = new String[this.symbols.size()];
      this.isConsts = new boolean[this.symbols.size()];

      for (int var5 = 0; var5 < this.symbols.size(); var5++) {
         Symbol var6 = this.symbols.get(var5);
         this.variableNames[var5] = var6.getName();
         this.isConsts[var5] = var6.getDeclType() == 158;
         var6.setIndex(var5);
      }
   }

   public Object getCompilerData() {
      return this.compilerData;
   }

   public void setCompilerData(Object var1) {
      this.assertNotNull(var1);
      if (this.compilerData != null) {
         throw new IllegalStateException();
      }

      this.compilerData = var1;
   }

   public String getNextTempName() {
      return "$" + this.tempNumber++;
   }

   public void setInStrictMode(boolean var1) {
      this.inStrictMode = var1;
   }

   public boolean isInStrictMode() {
      return this.inStrictMode;
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         for (Node var3 : this) {
            ((AstNode)var3).visit(var1);
         }
      }
   }
}
