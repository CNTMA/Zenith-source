package org.luaj.vm2.parser.lua51;

import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;

public class LuaParser implements LuaParserConstants {
   public static final int VAR = 0;
   public static final int CALL = 1;
   public LuaParserTokenManager token_source;
   SimpleCharStream jj_input_stream;
   public Token token;
   public Token jj_nt;
   private int jj_ntk;
   private Token jj_scanpos;
   private Token jj_lastpos;
   private int jj_la;
   private final LuaParser.LookaheadSuccess jj_ls = new LuaParser.LookaheadSuccess();

   public static void main(String[] var0) throws ParseException {
      LuaParser var1 = new LuaParser(System.in);
      var1.Chunk();
   }

   public final void Chunk() throws ParseException {
      this.Block();
      this.jj_consume_token(0);
   }

   public final void Block() throws ParseException {
      while (true) {
         switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
            case 31:
            case 36:
            case 37:
            case 38:
            case 40:
            case 45:
            case 49:
            case 50:
            case 69:
               this.Stat();
               switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                  case 64:
                     this.jj_consume_token(64);
                  default:
                     continue;
               }
            default:
               switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                  case 30:
                  case 44:
                     this.LastStat();
                     switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                        case 64:
                           this.jj_consume_token(64);
                     }
                  default:
                     return;
               }
         }
      }
   }

   public final void Stat() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 31:
            this.jj_consume_token(31);
            this.Block();
            this.jj_consume_token(34);
            break;
         case 38:
            this.jj_consume_token(38);
            this.Exp();
            this.jj_consume_token(46);
            this.Block();

            while (true) {
               switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                  case 33:
                     this.jj_consume_token(33);
                     this.Exp();
                     this.jj_consume_token(46);
                     this.Block();
                     break;
                  default:
                     switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                        case 32:
                           this.jj_consume_token(32);
                           this.Block();
                        default:
                           this.jj_consume_token(34);
                           return;
                     }
               }
            }
         case 45:
            this.jj_consume_token(45);
            this.Block();
            this.jj_consume_token(48);
            this.Exp();
            break;
         case 49:
            this.jj_consume_token(49);
            this.Exp();
            this.jj_consume_token(31);
            this.Block();
            this.jj_consume_token(34);
            break;
         default:
            if (this.jj_2_1(3)) {
               this.jj_consume_token(36);
               this.jj_consume_token(50);
               this.jj_consume_token(65);
               this.Exp();
               this.jj_consume_token(66);
               this.Exp();
               switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                  case 66:
                     this.jj_consume_token(66);
                     this.Exp();
                  default:
                     this.jj_consume_token(31);
                     this.Block();
                     this.jj_consume_token(34);
               }
            } else {
               switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                  case 36:
                     this.jj_consume_token(36);
                     this.NameList();
                     this.jj_consume_token(39);
                     this.ExpList();
                     this.jj_consume_token(31);
                     this.Block();
                     this.jj_consume_token(34);
                     break;
                  case 37:
                     this.jj_consume_token(37);
                     this.FuncName();
                     this.FuncBody();
                     break;
                  default:
                     if (this.jj_2_2(2)) {
                        this.jj_consume_token(40);
                        this.jj_consume_token(37);
                        this.jj_consume_token(50);
                        this.FuncBody();
                     } else {
                        switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                           case 40:
                              this.jj_consume_token(40);
                              this.NameList();
                              switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                                 case 65:
                                    this.jj_consume_token(65);
                                    this.ExpList();
                                    return;
                                 default:
                                    return;
                              }
                           case 50:
                           case 69:
                              this.ExprStat();
                              break;
                           default:
                              this.jj_consume_token(-1);
                              throw new ParseException();
                        }
                     }
               }
            }
      }
   }

   public final void LastStat() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 30:
            this.jj_consume_token(30);
            return;
         case 44:
            this.jj_consume_token(44);
            switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
               case 23:
               case 24:
               case 25:
               case 26:
               case 27:
               case 35:
               case 37:
               case 41:
               case 42:
               case 47:
               case 50:
               case 51:
               case 57:
               case 58:
               case 69:
               case 73:
               case 74:
               case 77:
               case 89:
                  this.ExpList();
                  return;
               case 28:
               case 29:
               case 30:
               case 31:
               case 32:
               case 33:
               case 34:
               case 36:
               case 38:
               case 39:
               case 40:
               case 43:
               case 44:
               case 45:
               case 46:
               case 48:
               case 49:
               case 52:
               case 53:
               case 54:
               case 55:
               case 56:
               case 59:
               case 60:
               case 61:
               case 62:
               case 63:
               case 64:
               case 65:
               case 66:
               case 67:
               case 68:
               case 70:
               case 71:
               case 72:
               case 75:
               case 76:
               case 78:
               case 79:
               case 80:
               case 81:
               case 82:
               case 83:
               case 84:
               case 85:
               case 86:
               case 87:
               case 88:
               default:
                  return;
            }
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void ExprStat() throws ParseException {
      byte var2 = 1;
      int var1 = this.PrimaryExp();
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 65:
         case 66:
            this.Assign();
            var2 = 0;
         default:
            if (var1 != var2) {
               throw new ParseException("expected function call or assignment");
            }
      }
   }

   public final void Assign() throws ParseException {
      while (true) {
         switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
            case 66:
               this.jj_consume_token(66);
               this.VarExp();
               break;
            default:
               this.jj_consume_token(65);
               this.ExpList();
               return;
         }
      }
   }

   public final void VarExp() throws ParseException {
      int var1 = this.PrimaryExp();
      if (var1 != 0) {
         throw new ParseException("expected variable expression");
      }
   }

   public final void FuncName() throws ParseException {
      this.jj_consume_token(50);

      while (true) {
         switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
            case 67:
               this.jj_consume_token(67);
               this.jj_consume_token(50);
               break;
            default:
               switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                  case 68:
                     this.jj_consume_token(68);
                     this.jj_consume_token(50);
                  default:
                     return;
               }
         }
      }
   }

   public final void PrefixExp() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 50:
            this.jj_consume_token(50);
            break;
         case 69:
            this.ParenExp();
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void ParenExp() throws ParseException {
      this.jj_consume_token(69);
      this.Exp();
      this.jj_consume_token(70);
   }

   public final int PrimaryExp() throws ParseException {
      int var1 = 0;
      this.PrefixExp();

      while (this.jj_2_3(2)) {
         var1 = this.PostfixOp();
      }

      if ("" != null) {
         return var1;
      } else {
         throw new IllegalStateException("Missing return statement in function");
      }
   }

   public final int PostfixOp() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 57:
         case 58:
         case 68:
         case 69:
         case 74:
            this.FuncOp();
            if ("" != null) {
               return 1;
            }
            break;
         case 67:
         case 71:
            this.FieldOp();
            if ("" != null) {
               return 0;
            }
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }

      throw new IllegalStateException("Missing return statement in function");
   }

   public final void FieldOp() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 67:
            this.jj_consume_token(67);
            this.jj_consume_token(50);
            break;
         case 71:
            this.jj_consume_token(71);
            this.Exp();
            this.jj_consume_token(72);
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void FuncOp() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 57:
         case 58:
         case 69:
         case 74:
            this.FuncArgs();
            break;
         case 68:
            this.jj_consume_token(68);
            this.jj_consume_token(50);
            this.FuncArgs();
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void FuncArgs() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 57:
         case 58:
            this.Str();
            break;
         case 69:
            this.jj_consume_token(69);
            switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
               case 23:
               case 24:
               case 25:
               case 26:
               case 27:
               case 35:
               case 37:
               case 41:
               case 42:
               case 47:
               case 50:
               case 51:
               case 57:
               case 58:
               case 69:
               case 73:
               case 74:
               case 77:
               case 89:
                  this.ExpList();
               case 28:
               case 29:
               case 30:
               case 31:
               case 32:
               case 33:
               case 34:
               case 36:
               case 38:
               case 39:
               case 40:
               case 43:
               case 44:
               case 45:
               case 46:
               case 48:
               case 49:
               case 52:
               case 53:
               case 54:
               case 55:
               case 56:
               case 59:
               case 60:
               case 61:
               case 62:
               case 63:
               case 64:
               case 65:
               case 66:
               case 67:
               case 68:
               case 70:
               case 71:
               case 72:
               case 75:
               case 76:
               case 78:
               case 79:
               case 80:
               case 81:
               case 82:
               case 83:
               case 84:
               case 85:
               case 86:
               case 87:
               case 88:
               default:
                  this.jj_consume_token(70);
                  return;
            }
         case 74:
            this.TableConstructor();
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void NameList() throws ParseException {
      this.jj_consume_token(50);

      while (this.jj_2_4(2)) {
         this.jj_consume_token(66);
         this.jj_consume_token(50);
      }
   }

   public final void ExpList() throws ParseException {
      this.Exp();

      while (true) {
         switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
            case 66:
               this.jj_consume_token(66);
               this.Exp();
               break;
            default:
               return;
         }
      }
   }

   public final void SimpleExp() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 57:
         case 58:
            this.Str();
            break;
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 38:
         case 39:
         case 40:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 48:
         case 49:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 70:
         case 71:
         case 72:
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
         case 35:
            this.jj_consume_token(35);
            break;
         case 37:
            this.Function();
            break;
         case 41:
            this.jj_consume_token(41);
            break;
         case 47:
            this.jj_consume_token(47);
            break;
         case 50:
         case 69:
            this.PrimaryExp();
            break;
         case 51:
            this.jj_consume_token(51);
            break;
         case 73:
            this.jj_consume_token(73);
            break;
         case 74:
            this.TableConstructor();
      }
   }

   public final void Str() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 23:
            this.jj_consume_token(23);
            break;
         case 24:
            this.jj_consume_token(24);
            break;
         case 25:
            this.jj_consume_token(25);
            break;
         case 26:
            this.jj_consume_token(26);
            break;
         case 27:
            this.jj_consume_token(27);
            break;
         case 57:
            this.jj_consume_token(57);
            break;
         case 58:
            this.jj_consume_token(58);
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void Exp() throws ParseException {
      this.SubExp();
   }

   public final void SubExp() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 35:
         case 37:
         case 41:
         case 47:
         case 50:
         case 51:
         case 57:
         case 58:
         case 69:
         case 73:
         case 74:
            this.SimpleExp();
            break;
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 38:
         case 39:
         case 40:
         case 43:
         case 44:
         case 45:
         case 46:
         case 48:
         case 49:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 70:
         case 71:
         case 72:
         case 75:
         case 76:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
         case 42:
         case 77:
         case 89:
            this.Unop();
            this.SubExp();
      }

      while (this.jj_2_5(2)) {
         this.Binop();
         this.SubExp();
      }
   }

   public final void Function() throws ParseException {
      this.jj_consume_token(37);
      this.FuncBody();
   }

   public final void FuncBody() throws ParseException {
      this.jj_consume_token(69);
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 50:
         case 73:
            this.ParList();
         default:
            this.jj_consume_token(70);
            this.Block();
            this.jj_consume_token(34);
      }
   }

   public final void ParList() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 50:
            this.NameList();
            switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
               case 66:
                  this.jj_consume_token(66);
                  this.jj_consume_token(73);
                  return;
               default:
                  return;
            }
         case 73:
            this.jj_consume_token(73);
            return;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void TableConstructor() throws ParseException {
      this.jj_consume_token(74);
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 35:
         case 37:
         case 41:
         case 42:
         case 47:
         case 50:
         case 51:
         case 57:
         case 58:
         case 69:
         case 71:
         case 73:
         case 74:
         case 77:
         case 89:
            this.FieldList();
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 38:
         case 39:
         case 40:
         case 43:
         case 44:
         case 45:
         case 46:
         case 48:
         case 49:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 70:
         case 72:
         case 75:
         case 76:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         default:
            this.jj_consume_token(75);
      }
   }

   public final void FieldList() throws ParseException {
      this.Field();

      while (this.jj_2_6(2)) {
         this.FieldSep();
         this.Field();
      }

      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 64:
         case 66:
            this.FieldSep();
      }
   }

   public final void Field() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 71:
            this.jj_consume_token(71);
            this.Exp();
            this.jj_consume_token(72);
            this.jj_consume_token(65);
            this.Exp();
            break;
         default:
            if (this.jj_2_7(2)) {
               this.jj_consume_token(50);
               this.jj_consume_token(65);
               this.Exp();
            } else {
               switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
                  case 23:
                  case 24:
                  case 25:
                  case 26:
                  case 27:
                  case 35:
                  case 37:
                  case 41:
                  case 42:
                  case 47:
                  case 50:
                  case 51:
                  case 57:
                  case 58:
                  case 69:
                  case 73:
                  case 74:
                  case 77:
                  case 89:
                     this.Exp();
                     break;
                  case 28:
                  case 29:
                  case 30:
                  case 31:
                  case 32:
                  case 33:
                  case 34:
                  case 36:
                  case 38:
                  case 39:
                  case 40:
                  case 43:
                  case 44:
                  case 45:
                  case 46:
                  case 48:
                  case 49:
                  case 52:
                  case 53:
                  case 54:
                  case 55:
                  case 56:
                  case 59:
                  case 60:
                  case 61:
                  case 62:
                  case 63:
                  case 64:
                  case 65:
                  case 66:
                  case 67:
                  case 68:
                  case 70:
                  case 71:
                  case 72:
                  case 75:
                  case 76:
                  case 78:
                  case 79:
                  case 80:
                  case 81:
                  case 82:
                  case 83:
                  case 84:
                  case 85:
                  case 86:
                  case 87:
                  case 88:
                  default:
                     this.jj_consume_token(-1);
                     throw new ParseException();
               }
            }
      }
   }

   public final void FieldSep() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 64:
            this.jj_consume_token(64);
            break;
         case 66:
            this.jj_consume_token(66);
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   public final void Binop() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 29:
            this.jj_consume_token(29);
            break;
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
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
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
         case 43:
            this.jj_consume_token(43);
            break;
         case 76:
            this.jj_consume_token(76);
            break;
         case 77:
            this.jj_consume_token(77);
            break;
         case 78:
            this.jj_consume_token(78);
            break;
         case 79:
            this.jj_consume_token(79);
            break;
         case 80:
            this.jj_consume_token(80);
            break;
         case 81:
            this.jj_consume_token(81);
            break;
         case 82:
            this.jj_consume_token(82);
            break;
         case 83:
            this.jj_consume_token(83);
            break;
         case 84:
            this.jj_consume_token(84);
            break;
         case 85:
            this.jj_consume_token(85);
            break;
         case 86:
            this.jj_consume_token(86);
            break;
         case 87:
            this.jj_consume_token(87);
            break;
         case 88:
            this.jj_consume_token(88);
      }
   }

   public final void Unop() throws ParseException {
      switch (this.jj_ntk == -1 ? this.jj_ntk_f() : this.jj_ntk) {
         case 42:
            this.jj_consume_token(42);
            break;
         case 77:
            this.jj_consume_token(77);
            break;
         case 89:
            this.jj_consume_token(89);
            break;
         default:
            this.jj_consume_token(-1);
            throw new ParseException();
      }
   }

   private boolean jj_2_1(int var1) {
      this.jj_la = var1;
      this.jj_scanpos = this.token;
      this.jj_lastpos = this.token;

      try {
         return !this.jj_3_1();
      } catch (LuaParser.LookaheadSuccess var3) {
         return true;
      }
   }

   private boolean jj_2_2(int var1) {
      this.jj_la = var1;
      this.jj_scanpos = this.token;
      this.jj_lastpos = this.token;

      try {
         return !this.jj_3_2();
      } catch (LuaParser.LookaheadSuccess var3) {
         return true;
      }
   }

   private boolean jj_2_3(int var1) {
      this.jj_la = var1;
      this.jj_scanpos = this.token;
      this.jj_lastpos = this.token;

      try {
         return !this.jj_3_3();
      } catch (LuaParser.LookaheadSuccess var3) {
         return true;
      }
   }

   private boolean jj_2_4(int var1) {
      this.jj_la = var1;
      this.jj_scanpos = this.token;
      this.jj_lastpos = this.token;

      try {
         return !this.jj_3_4();
      } catch (LuaParser.LookaheadSuccess var3) {
         return true;
      }
   }

   private boolean jj_2_5(int var1) {
      this.jj_la = var1;
      this.jj_scanpos = this.token;
      this.jj_lastpos = this.token;

      try {
         return !this.jj_3_5();
      } catch (LuaParser.LookaheadSuccess var3) {
         return true;
      }
   }

   private boolean jj_2_6(int var1) {
      this.jj_la = var1;
      this.jj_scanpos = this.token;
      this.jj_lastpos = this.token;

      try {
         return !this.jj_3_6();
      } catch (LuaParser.LookaheadSuccess var3) {
         return true;
      }
   }

   private boolean jj_2_7(int var1) {
      this.jj_la = var1;
      this.jj_scanpos = this.token;
      this.jj_lastpos = this.token;

      try {
         return !this.jj_3_7();
      } catch (LuaParser.LookaheadSuccess var3) {
         return true;
      }
   }

   private boolean jj_3R_45() {
      return this.jj_3R_25();
   }

   private boolean jj_3_4() {
      return this.jj_scan_token(66) ? true : this.jj_scan_token(50);
   }

   private boolean jj_3R_23() {
      Token var1 = this.jj_scanpos;
      if (this.jj_scan_token(41)) {
         this.jj_scanpos = var1;
         if (this.jj_scan_token(47)) {
            this.jj_scanpos = var1;
            if (this.jj_scan_token(35)) {
               this.jj_scanpos = var1;
               if (this.jj_scan_token(51)) {
                  this.jj_scanpos = var1;
                  if (this.jj_3R_30()) {
                     this.jj_scanpos = var1;
                     if (this.jj_scan_token(73)) {
                        this.jj_scanpos = var1;
                        if (this.jj_3R_31()) {
                           this.jj_scanpos = var1;
                           if (this.jj_3R_32()) {
                              this.jj_scanpos = var1;
                              if (this.jj_3R_33()) {
                                 return true;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean jj_3R_30() {
      return this.jj_3R_35();
   }

   private boolean jj_3R_31() {
      return this.jj_3R_36();
   }

   private boolean jj_3R_32() {
      return this.jj_3R_37();
   }

   private boolean jj_3R_33() {
      return this.jj_3R_38();
   }

   private boolean jj_3R_35() {
      Token var1 = this.jj_scanpos;
      if (this.jj_scan_token(57)) {
         this.jj_scanpos = var1;
         if (this.jj_scan_token(58)) {
            this.jj_scanpos = var1;
            if (this.jj_scan_token(23)) {
               this.jj_scanpos = var1;
               if (this.jj_scan_token(24)) {
                  this.jj_scanpos = var1;
                  if (this.jj_scan_token(25)) {
                     this.jj_scanpos = var1;
                     if (this.jj_scan_token(26)) {
                        this.jj_scanpos = var1;
                        if (this.jj_scan_token(27)) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean jj_3_1() {
      if (this.jj_scan_token(36)) {
         return true;
      } else {
         return this.jj_scan_token(50) ? true : this.jj_scan_token(65);
      }
   }

   private boolean jj_3R_25() {
      return this.jj_3R_12();
   }

   private boolean jj_3_2() {
      return this.jj_scan_token(40) ? true : this.jj_scan_token(37);
   }

   private boolean jj_3R_12() {
      Token var1 = this.jj_scanpos;
      if (this.jj_3R_17()) {
         this.jj_scanpos = var1;
         if (this.jj_3R_18()) {
            return true;
         }
      }

      return false;
   }

   private boolean jj_3R_17() {
      return this.jj_3R_23();
   }

   private boolean jj_3R_37() {
      return this.jj_scan_token(37);
   }

   private boolean jj_3R_18() {
      return this.jj_3R_24();
   }

   private boolean jj_3R_36() {
      if (this.jj_scan_token(74)) {
         return true;
      }

      Token var1 = this.jj_scanpos;
      if (this.jj_3R_46()) {
         this.jj_scanpos = var1;
      }

      return this.jj_scan_token(75);
   }

   private boolean jj_3R_46() {
      return this.jj_3R_48();
   }

   private boolean jj_3R_48() {
      return this.jj_3R_14();
   }

   private boolean jj_3_5() {
      return this.jj_3R_11() ? true : this.jj_3R_12();
   }

   private boolean jj_3R_14() {
      Token var1 = this.jj_scanpos;
      if (this.jj_3R_19()) {
         this.jj_scanpos = var1;
         if (this.jj_3_7()) {
            this.jj_scanpos = var1;
            if (this.jj_3R_20()) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean jj_3R_19() {
      return this.jj_scan_token(71);
   }

   private boolean jj_3R_42() {
      Token var1 = this.jj_scanpos;
      if (this.jj_scan_token(50)) {
         this.jj_scanpos = var1;
         if (this.jj_3R_44()) {
            return true;
         }
      }

      return false;
   }

   private boolean jj_3_7() {
      return this.jj_scan_token(50) ? true : this.jj_scan_token(65);
   }

   private boolean jj_3R_44() {
      return this.jj_3R_47();
   }

   private boolean jj_3_6() {
      return this.jj_3R_13() ? true : this.jj_3R_14();
   }

   private boolean jj_3R_20() {
      return this.jj_3R_25();
   }

   private boolean jj_3R_47() {
      return this.jj_scan_token(69);
   }

   private boolean jj_3R_13() {
      Token var1 = this.jj_scanpos;
      if (this.jj_scan_token(66)) {
         this.jj_scanpos = var1;
         if (this.jj_scan_token(64)) {
            return true;
         }
      }

      return false;
   }

   private boolean jj_3R_38() {
      return this.jj_3R_42();
   }

   private boolean jj_3R_11() {
      Token var1 = this.jj_scanpos;
      if (this.jj_scan_token(76)) {
         this.jj_scanpos = var1;
         if (this.jj_scan_token(77)) {
            this.jj_scanpos = var1;
            if (this.jj_scan_token(78)) {
               this.jj_scanpos = var1;
               if (this.jj_scan_token(79)) {
                  this.jj_scanpos = var1;
                  if (this.jj_scan_token(80)) {
                     this.jj_scanpos = var1;
                     if (this.jj_scan_token(81)) {
                        this.jj_scanpos = var1;
                        if (this.jj_scan_token(82)) {
                           this.jj_scanpos = var1;
                           if (this.jj_scan_token(83)) {
                              this.jj_scanpos = var1;
                              if (this.jj_scan_token(84)) {
                                 this.jj_scanpos = var1;
                                 if (this.jj_scan_token(85)) {
                                    this.jj_scanpos = var1;
                                    if (this.jj_scan_token(86)) {
                                       this.jj_scanpos = var1;
                                       if (this.jj_scan_token(87)) {
                                          this.jj_scanpos = var1;
                                          if (this.jj_scan_token(88)) {
                                             this.jj_scanpos = var1;
                                             if (this.jj_scan_token(29)) {
                                                this.jj_scanpos = var1;
                                                if (this.jj_scan_token(43)) {
                                                   return true;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean jj_3R_10() {
      Token var1 = this.jj_scanpos;
      if (this.jj_3R_15()) {
         this.jj_scanpos = var1;
         if (this.jj_3R_16()) {
            return true;
         }
      }

      return false;
   }

   private boolean jj_3R_15() {
      return this.jj_3R_21();
   }

   private boolean jj_3R_24() {
      Token var1 = this.jj_scanpos;
      if (this.jj_scan_token(77)) {
         this.jj_scanpos = var1;
         if (this.jj_scan_token(42)) {
            this.jj_scanpos = var1;
            if (this.jj_scan_token(89)) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean jj_3R_16() {
      return this.jj_3R_22();
   }

   private boolean jj_3R_21() {
      Token var1 = this.jj_scanpos;
      if (this.jj_3R_26()) {
         this.jj_scanpos = var1;
         if (this.jj_3R_27()) {
            return true;
         }
      }

      return false;
   }

   private boolean jj_3R_26() {
      return this.jj_scan_token(67) ? true : this.jj_scan_token(50);
   }

   private boolean jj_3_3() {
      return this.jj_3R_10();
   }

   private boolean jj_3R_27() {
      return this.jj_scan_token(71) ? true : this.jj_3R_25();
   }

   private boolean jj_3R_22() {
      Token var1 = this.jj_scanpos;
      if (this.jj_3R_28()) {
         this.jj_scanpos = var1;
         if (this.jj_3R_29()) {
            return true;
         }
      }

      return false;
   }

   private boolean jj_3R_28() {
      return this.jj_scan_token(68) ? true : this.jj_scan_token(50);
   }

   private boolean jj_3R_29() {
      return this.jj_3R_34();
   }

   private boolean jj_3R_34() {
      Token var1 = this.jj_scanpos;
      if (this.jj_3R_39()) {
         this.jj_scanpos = var1;
         if (this.jj_3R_40()) {
            this.jj_scanpos = var1;
            if (this.jj_3R_41()) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean jj_3R_39() {
      if (this.jj_scan_token(69)) {
         return true;
      }

      Token var1 = this.jj_scanpos;
      if (this.jj_3R_43()) {
         this.jj_scanpos = var1;
      }

      return this.jj_scan_token(70);
   }

   private boolean jj_3R_40() {
      return this.jj_3R_36();
   }

   private boolean jj_3R_41() {
      return this.jj_3R_35();
   }

   private boolean jj_3R_43() {
      return this.jj_3R_45();
   }

   public LuaParser(InputStream var1) {
      this(var1, null);
   }

   public LuaParser(InputStream var1, Charset var2) {
      this.jj_input_stream = new SimpleCharStream(var1, var2, 1, 1);
      this.token_source = new LuaParserTokenManager(this.jj_input_stream);
      this.token = new Token();
      this.jj_ntk = -1;
   }

   public void ReInit(InputStream var1) {
      this.ReInit(var1, null);
   }

   public void ReInit(InputStream var1, Charset var2) {
      this.jj_input_stream.reInit(var1, var2, 1, 1);
      this.token_source.ReInit(this.jj_input_stream);
      this.token = new Token();
      this.jj_ntk = -1;
   }

   public LuaParser(Reader var1) {
      this.jj_input_stream = new SimpleCharStream(var1, 1, 1);
      this.token_source = new LuaParserTokenManager(this.jj_input_stream);
      this.token = new Token();
      this.jj_ntk = -1;
   }

   public void ReInit(Reader var1) {
      if (this.jj_input_stream == null) {
         this.jj_input_stream = new SimpleCharStream(var1, 1, 1);
      } else {
         this.jj_input_stream.reInit(var1, 1, 1);
      }

      if (this.token_source == null) {
         this.token_source = new LuaParserTokenManager(this.jj_input_stream);
      }

      this.token_source.ReInit(this.jj_input_stream);
      this.token = new Token();
      this.jj_ntk = -1;
   }

   public LuaParser(LuaParserTokenManager var1) {
      this.token_source = var1;
      this.token = new Token();
      this.jj_ntk = -1;
   }

   public void ReInit(LuaParserTokenManager var1) {
      this.token_source = var1;
      this.token = new Token();
      this.jj_ntk = -1;
   }

   private Token jj_consume_token(int var1) throws ParseException {
      Token var2 = this.token;
      if (this.token.next != null) {
         this.token = this.token.next;
      } else {
         this.token.next = this.token_source.getNextToken();
         this.token = this.token.next;
      }

      this.jj_ntk = -1;
      if (this.token.kind == var1) {
         return this.token;
      }

      this.token = var2;
      throw this.generateParseException();
   }

   private boolean jj_scan_token(int var1) {
      if (this.jj_scanpos == this.jj_lastpos) {
         this.jj_la--;
         if (this.jj_scanpos.next == null) {
            this.jj_lastpos = this.jj_scanpos = this.jj_scanpos.next = this.token_source.getNextToken();
         } else {
            this.jj_lastpos = this.jj_scanpos = this.jj_scanpos.next;
         }
      } else {
         this.jj_scanpos = this.jj_scanpos.next;
      }

      if (this.jj_scanpos.kind != var1) {
         return true;
      } else if (this.jj_la == 0 && this.jj_scanpos == this.jj_lastpos) {
         throw this.jj_ls;
      } else {
         return false;
      }
   }

   public final Token getNextToken() {
      if (this.token.next != null) {
         this.token = this.token.next;
      } else {
         this.token = this.token.next = this.token_source.getNextToken();
      }

      this.jj_ntk = -1;
      return this.token;
   }

   public final Token getToken(int var1) {
      Token var2 = this.token;

      for (int var3 = 0; var3 < var1; var3++) {
         if (var2.next == null) {
            var2.next = this.token_source.getNextToken();
         }

         var2 = var2.next;
      }

      return var2;
   }

   private int jj_ntk_f() {
      this.jj_nt = this.token.next;
      if (this.jj_nt == null) {
         this.token.next = this.token_source.getNextToken();
         this.jj_ntk = this.token.next.kind;
         return this.jj_ntk;
      } else {
         this.jj_ntk = this.jj_nt.kind;
         return this.jj_ntk;
      }
   }

   public ParseException generateParseException() {
      Token var1 = this.token.next;
      int var2 = var1.beginLine;
      int var3 = var1.beginColumn;
      String var4 = var1.kind == 0 ? tokenImage[0] : var1.image;
      return new ParseException("Parse error at line " + var2 + ", column " + var3 + ".  Encountered: " + var4);
   }

   public final boolean trace_enabled() {
      return false;
   }

   public final void enable_tracing() {
   }

   public final void disable_tracing() {
   }

   public static final class LookaheadSuccess extends IllegalStateException {
      private LookaheadSuccess() {
      }
   }
}
