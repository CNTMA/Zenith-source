package org.mozilla.javascript.tools.jsc;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.optimizer.ClassCompiler;
import org.mozilla.javascript.tools.SourceReader;
import org.mozilla.javascript.tools.ToolErrorReporter;

public class Main {
   private boolean printHelp;
   private ToolErrorReporter reporter = new ToolErrorReporter(true);
   private CompilerEnvirons compilerEnv = new CompilerEnvirons();
   private ClassCompiler compiler;
   private String targetName;
   private String targetPackage;
   private String destinationDir;
   private String characterEncoding;

   public static void main(String[] var0) {
      Main var1 = new Main();
      var0 = var1.processOptions(var0);
      if (var0 == null) {
         if (var1.printHelp) {
            System.out.println(ToolErrorReporter.getMessage("msg.jsc.usage", Main.class.getName()));
            System.exit(0);
         }

         System.exit(1);
      }

      if (!var1.reporter.hasReportedError()) {
         var1.processSource(var0);
      }
   }

   public Main() {
      this.compilerEnv.setErrorReporter(this.reporter);
      this.compiler = new ClassCompiler(this.compilerEnv);
   }

   public String[] processOptions(String[] var1) {
      this.targetPackage = "";
      this.compilerEnv.setGenerateDebugInfo(false);
      int var2 = 0;

      while (var2 < var1.length) {
         String var3 = var1[var2];
         if (!var3.startsWith("-")) {
            int var17 = var1.length - var2;
            if (this.targetName != null && var17 > 1) {
               this.addError("msg.multiple.js.to.file", this.targetName);
               return null;
            }

            String[] var21 = new String[var17];

            for (int var25 = 0; var25 != var17; var25++) {
               var21[var25] = var1[var2 + var25];
            }

            return var21;
         }

         if (!var3.equals("-help") && !var3.equals("-h") && !var3.equals("--help")) {
            label206: {
               label218: {
                  try {
                     if (var3.equals("-version")) {
                        if (++var2 < var1.length) {
                           int var16 = Integer.parseInt(var1[var2]);
                           this.compilerEnv.setLanguageVersion(var16);
                           break label218;
                        }
                     }

                     if (var3.equals("-opt") || var3.equals("-O")) {
                        if (++var2 < var1.length) {
                           int var15 = Integer.parseInt(var1[var2]);
                           this.compilerEnv.setOptimizationLevel(var15);
                           break label218;
                        }
                     }
                  } catch (NumberFormatException var11) {
                     badUsage(var1[var2]);
                     return null;
                  }

                  if (var3.equals("-nosource")) {
                     this.compilerEnv.setGeneratingSource(false);
                  } else {
                     label196:
                     if (!var3.equals("-debug") && !var3.equals("-g")) {
                        if (var3.equals("-main-method-class")) {
                           if (++var2 < var1.length) {
                              this.compiler.setMainMethodClass(var1[var2]);
                              break label196;
                           }
                        }

                        if (var3.equals("-encoding")) {
                           if (++var2 < var1.length) {
                              this.characterEncoding = var1[var2];
                              break label196;
                           }
                        }

                        if (var3.equals("-o")) {
                           if (++var2 < var1.length) {
                              String var14 = var1[var2];
                              int var20 = var14.length();
                              if (var20 != 0 && Character.isJavaIdentifierStart(var14.charAt(0))) {
                                 for (int var24 = 1; var24 < var20; var24++) {
                                    char var28 = var14.charAt(var24);
                                    if (!Character.isJavaIdentifierPart(var28)) {
                                       if (var28 == '.' && var24 == var20 - 6 && var14.endsWith(".class")) {
                                          var14 = var14.substring(0, var24);
                                          break;
                                       }

                                       this.addError("msg.invalid.classfile.name", var14);
                                       break;
                                    }
                                 }

                                 this.targetName = var14;
                              } else {
                                 this.addError("msg.invalid.classfile.name", var14);
                              }
                              break label196;
                           }
                        }

                        if (var3.equals("-observe-instruction-count")) {
                           this.compilerEnv.setGenerateObserverCount(true);
                        }

                        if (var3.equals("-package")) {
                           if (++var2 < var1.length) {
                              String var13 = var1[var2];
                              int var19 = var13.length();
                              int var22 = 0;

                              while (true) {
                                 if (var22 != var19) {
                                    char var27 = var13.charAt(var22);
                                    if (!Character.isJavaIdentifierStart(var27)) {
                                       break label206;
                                    }

                                    var22++;

                                    while (var22 != var19) {
                                       var27 = var13.charAt(var22);
                                       if (!Character.isJavaIdentifierPart(var27)) {
                                          break;
                                       }

                                       var22++;
                                    }

                                    if (var22 != var19) {
                                       if (var27 != '.' || var22 == var19 - 1) {
                                          break label206;
                                       }

                                       var22++;
                                       continue;
                                    }
                                 }

                                 this.targetPackage = var13;
                                 break label196;
                              }
                           }
                        }

                        if (var3.equals("-extends")) {
                           if (++var2 < var1.length) {
                              String var12 = var1[var2];

                              Class var18;
                              try {
                                 var18 = Class.forName(var12);
                              } catch (ClassNotFoundException var10) {
                                 throw new Error(var10.toString());
                              }

                              this.compiler.setTargetExtends(var18);
                              break label196;
                           }
                        }

                        if (var3.equals("-implements")) {
                           if (++var2 < var1.length) {
                              String var4 = var1[var2];
                              StringTokenizer var5 = new StringTokenizer(var4, ",");
                              ArrayList var6 = new ArrayList();

                              while (var5.hasMoreTokens()) {
                                 String var7 = var5.nextToken();

                                 try {
                                    var6.add(Class.forName(var7));
                                 } catch (ClassNotFoundException var9) {
                                    throw new Error(var9.toString());
                                 }
                              }

                              Class[] var26 = var6.toArray(new Class[var6.size()]);
                              this.compiler.setTargetImplements(var26);
                              break label196;
                           }
                        }

                        if (!var3.equals("-d") || ++var2 >= var1.length) {
                           badUsage(var3);
                           return null;
                        }

                        this.destinationDir = var1[var2];
                     } else {
                        this.compilerEnv.setGenerateDebugInfo(true);
                     }
                  }
               }

               var2++;
               continue;
            }

            this.addError("msg.package.name", this.targetPackage);
            return null;
         }

         this.printHelp = true;
         return null;
      }

      p(ToolErrorReporter.getMessage("msg.no.file"));
      return null;
   }

   private static void badUsage(String var0) {
      System.err.println(ToolErrorReporter.getMessage("msg.jsc.bad.usage", Main.class.getName(), var0));
   }

   public void processSource(String[] var1) {
      for (int var2 = 0; var2 != var1.length; var2++) {
         String var3 = var1[var2];
         if (!var3.endsWith(".js")) {
            this.addError("msg.extension.not.js", var3);
            return;
         }

         File var4 = new File(var3);
         String var5 = this.readSource(var4);
         if (var5 == null) {
            return;
         }

         String var6 = this.targetName;
         if (var6 == null) {
            String var7 = var4.getName();
            String var8 = var7.substring(0, var7.length() - 3);
            var6 = this.getClassName(var8);
         }

         if (this.targetPackage.length() != 0) {
            var6 = this.targetPackage + "." + var6;
         }

         Object[] var27 = this.compiler.compileToClassFiles(var5, var3, 1, var6);
         if (var27 == null || var27.length == 0) {
            return;
         }

         File var28 = null;
         if (this.destinationDir != null) {
            var28 = new File(this.destinationDir);
         } else {
            String var9 = var4.getParent();
            if (var9 != null) {
               var28 = new File(var9);
            }
         }

         for (byte var29 = 0; var29 != var27.length; var29 += 2) {
            String var10 = (String)var27[var29];
            byte[] var11 = (byte[])var27[var29 + 1];

            try {
               File var12 = this.getOutputFile(var28, var10);

               try (FileOutputStream var13 = new FileOutputStream(var12)) {
                  var13.write(var11);
               }
            } catch (IOException var26) {
               this.addFormatedError(var26.toString());
            }
         }
      }
   }

   private String readSource(File var1) {
      String var2 = var1.getAbsolutePath();
      if (!var1.isFile()) {
         this.addError("msg.jsfile.not.found", var2);
         return null;
      }

      try {
         return (String)SourceReader.readFileOrUrl(var2, true, this.characterEncoding);
      } catch (FileNotFoundException var4) {
         this.addError("msg.couldnt.open", var2);
      } catch (IOException var5) {
         this.addFormatedError(var5.toString());
      }

      return null;
   }

   private File getOutputFile(File var1, String var2) throws IOException {
      String var3 = var2.replace('.', File.separatorChar);
      var3 = var3.concat(".class");
      File var4 = new File(var1, var3);
      String var5 = var4.getParent();
      if (var5 != null) {
         File var6 = new File(var5);
         if (!var6.exists() && !var6.mkdirs()) {
            throw new IOException("Error making output directory " + var5);
         }
      }

      return var4;
   }

   String getClassName(String var1) {
      char[] var2 = new char[var1.length() + 1];
      int var4 = 0;
      if (!Character.isJavaIdentifierStart(var1.charAt(0))) {
         var2[var4++] = '_';
      }

      for (int var5 = 0; var5 < var1.length(); var4++) {
         char var3 = var1.charAt(var5);
         if (Character.isJavaIdentifierPart(var3)) {
            var2[var4] = var3;
         } else {
            var2[var4] = '_';
         }

         var5++;
      }

      return new String(var2).trim();
   }

   private static void p(String var0) {
      System.out.println(var0);
   }

   private void addError(String var1, String var2) {
      String var3;
      if (var2 == null) {
         var3 = ToolErrorReporter.getMessage(var1);
      } else {
         var3 = ToolErrorReporter.getMessage(var1, var2);
      }

      this.addFormatedError(var3);
   }

   private void addFormatedError(String var1) {
      this.reporter.error(var1, null, -1, null, -1);
   }
}
