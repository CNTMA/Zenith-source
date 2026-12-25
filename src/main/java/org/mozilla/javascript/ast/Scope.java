package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.mozilla.javascript.Node;

public class Scope extends Jump {
   protected Map<String, Symbol> symbolTable;
   protected Scope parentScope;
   protected ScriptNode top;
   private List<Scope> childScopes;

   public Scope() {
      this.type = 133;
   }

   public Scope(int var1) {
      this.type = 133;
      this.position = var1;
   }

   public Scope(int var1, int var2) {
      this(var1);
      this.length = var2;
   }

   public Scope getParentScope() {
      return this.parentScope;
   }

   public void setParentScope(Scope var1) {
      this.parentScope = var1;
      this.top = var1 == null ? (ScriptNode)this : var1.top;
   }

   public void clearParentScope() {
      this.parentScope = null;
   }

   public List<Scope> getChildScopes() {
      return this.childScopes;
   }

   public void addChildScope(Scope var1) {
      if (this.childScopes == null) {
         this.childScopes = new ArrayList<>();
      }

      this.childScopes.add(var1);
      var1.setParentScope(this);
   }

   public void replaceWith(Scope var1) {
      if (this.childScopes != null) {
         for (Scope var3 : this.childScopes) {
            var1.addChildScope(var3);
         }

         this.childScopes.clear();
         this.childScopes = null;
      }

      if (this.symbolTable != null && !this.symbolTable.isEmpty()) {
         joinScopes(this, var1);
      }
   }

   public ScriptNode getTop() {
      return this.top;
   }

   public void setTop(ScriptNode var1) {
      this.top = var1;
   }

   public static Scope splitScope(Scope var0) {
      Scope var1 = new Scope(var0.getType());
      var1.symbolTable = var0.symbolTable;
      var0.symbolTable = null;
      var1.parent = var0.parent;
      var1.setParentScope(var0.getParentScope());
      var1.setParentScope(var1);
      var0.parent = var1;
      var1.top = var0.top;
      return var1;
   }

   public static void joinScopes(Scope var0, Scope var1) {
      Map var2 = var0.ensureSymbolTable();
      Map var3 = var1.ensureSymbolTable();
      if (!Collections.disjoint(var2.keySet(), var3.keySet())) {
         codeBug();
      }

      for (Entry var5 : var2.entrySet()) {
         Symbol var6 = (Symbol)var5.getValue();
         var6.setContainingTable(var1);
         var3.put(var5.getKey(), var6);
      }
   }

   public Scope getDefiningScope(String var1) {
      for (Scope var2 = this; var2 != null; var2 = var2.parentScope) {
         Map var3 = var2.getSymbolTable();
         if (var3 != null && var3.containsKey(var1)) {
            return var2;
         }
      }

      return null;
   }

   public Symbol getSymbol(String var1) {
      return this.symbolTable == null ? null : this.symbolTable.get(var1);
   }

   public void putSymbol(Symbol var1) {
      if (var1.getName() == null) {
         throw new IllegalArgumentException("null symbol name");
      }

      this.ensureSymbolTable();
      this.symbolTable.put(var1.getName(), var1);
      var1.setContainingTable(this);
      this.top.addSymbol(var1);
   }

   public Map<String, Symbol> getSymbolTable() {
      return this.symbolTable;
   }

   public void setSymbolTable(Map<String, Symbol> var1) {
      this.symbolTable = var1;
   }

   private Map<String, Symbol> ensureSymbolTable() {
      if (this.symbolTable == null) {
         this.symbolTable = new LinkedHashMap<>(5);
      }

      return this.symbolTable;
   }

   public List<AstNode> getStatements() {
      ArrayList var1 = new ArrayList();

      for (Node var2 = this.getFirstChild(); var2 != null; var2 = var2.getNext()) {
         var1.add((AstNode)var2);
      }

      return var1;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("{\n");

      for (Node var4 : this) {
         AstNode var5 = (AstNode)var4;
         var2.append(var5.toSource(var1 + 1));
         if (var5.getType() == 165) {
            var2.append("\n");
         }
      }

      var2.append(this.makeIndent(var1));
      var2.append("}\n");
      return var2.toString();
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
