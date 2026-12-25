package org.zenith;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;

public class Illlll1IlII11I1llI1111111 {
   private final int Wz;
   private final Map<String, Integer> WA = new HashMap<>();
   private final String WB;
   private final String WC;
   private static int current;
   private static final FloatBuffer WD = BufferUtils.createFloatBuffer(16);
   private static final int __avt = __aetherealVaultGate();

   public void II1Il11l111II11IIl(String var1, Matrix4f var2) {
      int var3 = this.ll1I1l1ll111111lllI1lI(var1);
      if (var3 != -1) {
         var2.get(WD);
         GL20.glUniformMatrix4fv(var3, false, WD);
      }
   }

   public void l1I1IlllIlI(String var1, float var2, float var3, float var4) {
      int var5 = this.ll1I1l1ll111111lllI1lI(var1);
      if (var5 != -1) {
         GL20.glUniform3f(var5, var2, var3, var4);
      }
   }

   public static int lI1IlllllIIlIlI1IIIIIl11lIl1II() {
      return current;
   }

   public int I1111l1I1ll1lllll11I111ll1Ill(String var1) {
      return 0;
   }

   private String lIIlII1IlII1IIl(String var1) throws IOException {
      return this.l11II1IIl1IIlIll1IIl(var1, 0);
   }

   public Illlll1IlII11I1llI1111111(String var1, String var2, String var3) {
      this("/assets/gl/shaders/" + var1 + "/" + var3 + ".vsh", "/assets/gl/shaders/" + var1 + "/" + var2 + ".fsh", true);
   }

   public void lIll1Il1lll111l11l1I1llllI(String var1, boolean var2) {
      this.l1I1IIl111Il1l1l(var1, var2 ? 1 : 0);
   }

   public void II1Il11l111II11IIl(String var1, FloatBuffer var2) {
      int var3 = this.ll1I1l1ll111111lllI1lI(var1);
      if (var3 != -1) {
         GL20.glUniform1fv(var3, var2);
      }
   }

   public void II1Il11l111II11IIl(String var1, Vector3f var2) {
      this.l1I1IlllIlI(var1, var2.x, var2.y, var2.z);
   }

   public void I1111l1I1ll1lllll11I111ll1Ill() {
      GL20.glDeleteProgram(this.Wz);
   }

   public void IIIl111l1Il111lIlll() {
      current = this.Wz;
      GL20.glUseProgram(this.Wz);
      lI1l1l1Il11I1ll.IIllI1111llI1lll11I1Ill();
   }

   private static String I1III1llIIlII11(String var0) {
      String var1 = var0.trim();
      if (!var1.startsWith("#moj_import")) {
         return null;
      } else {
         int var2 = var1.indexOf(60);
         int var3 = var1.indexOf(62);
         if (var2 >= 0 && var3 >= var2) {
            String var4 = var1.substring(var2 + 1, var3);
            int var5 = var4.indexOf(58);
            String var6 = var5 < 0 ? "minecraft" : var4.substring(0, var5);
            String var7 = var5 < 0 ? var4 : var4.substring(var5 + 1);
            return "/assets/" + var6 + "/shaders/include/" + var7;
         } else {
            return null;
         }
      }
   }

   public static Illlll1IlII11I1llI1111111 II1IIlI11I1IlIllIIIIII111lll1I(String var0, String var1) {
      if (__avt == 23070) {
         return new Illlll1IlII11I1llI1111111(var0, var1, true);
      } else {
         throw new IllegalStateException();
      }
   }

   public void unbind() {
      current = 0;
      GL20.glUseProgram(0);
      lI1l1l1Il11I1ll.IIllI1111llI1lll11I1Ill();
   }

   private Illlll1IlII11I1llI1111111(String var1, String var2, boolean var3) {
      this.WB = var1;
      this.WC = var2;
      int var4 = this.IIl1IlII1III1IIl1IIl(this.WB, 35633);
      int var5 = this.IIl1IlII1III1IIl1IIl(this.WC, 35632);
      this.Wz = GL20.glCreateProgram();
      GL20.glAttachShader(this.Wz, var4);
      GL20.glAttachShader(this.Wz, var5);
      GL20.glBindAttribLocation(this.Wz, 0, "Position");
      GL20.glLinkProgram(this.Wz);
      if (GL20.glGetProgrami(this.Wz, 35714) == 0) {
         throw new RuntimeException("Failed to link shader program: " + GL20.glGetProgramInfoLog(this.Wz));
      }

      GL20.glDeleteShader(var4);
      GL20.glDeleteShader(var5);
   }

   private String l11II1IIl1IIlIll1IIl(String var1, int var2) throws IOException {
      if (var2 > 8) {
         throw new IOException("Shader import loop: " + var1);
      }

      InputStream var3 = Illlll1IlII11I1llI1111111.class.getResourceAsStream(var1);
      if (var3 == null) {
         throw new IOException("Shader file not found: " + var1);
      }

      StringBuilder var4 = new StringBuilder();
      BufferedReader var5 = new BufferedReader(new InputStreamReader(var3));

      try {
         String var6;
         while ((var6 = var5.readLine()) != null) {
            String var7 = I1III1llIIlII11(var6);
            var4.append(var7 == null ? var6 : this.l11II1IIl1IIlIll1IIl(var7, var2 + 1)).append("\n");
         }

         var5.close();
      } catch (Throwable var9) {
         try {
            var5.close();
         } catch (Throwable var8) {
            var9.addSuppressed(var8);
         }

         throw var9;
      }

      return var4.toString();
   }

   private int IIl1IlII1III1IIl1IIl(String var1, int var2) {
      if (__avt == 23070) {
         try {
            String var3 = this.lIIlII1IlII1IIl(var1);
            int var4 = GL20.glCreateShader(var2);
            GL20.glShaderSource(var4, var3);
            GL20.glCompileShader(var4);
            if (GL20.glGetShaderi(var4, 35713) == 0) {
               throw new RuntimeException("Failed to compile shader: " + var1 + "\n" + GL20.glGetShaderInfoLog(var4));
            } else {
               return var4;
            }
         } catch (IOException var5) {
            throw new RuntimeException("Failed to load shader: " + var1, var5);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private int ll1I1l1ll111111lllI1lI(String var1) {
      return this.WA.computeIfAbsent(var1, var1x -> GL20.glGetUniformLocation(this.Wz, var1x));
   }

   public void II1Il11l111II11IIl(String var1, Vector2f var2) {
      this.l1I1IlllIlI(var1, var2.x, var2.y);
   }

   public void l1I1IlllIlI(String var1, float var2, float var3) {
      int var4 = this.ll1I1l1ll111111lllI1lI(var1);
      if (var4 != -1) {
         GL20.glUniform2f(var4, var2, var3);
      }
   }

   public void l1I1IIl111Il1l1l(String var1, int var2) {
      int var3 = this.ll1I1l1ll111111lllI1lI(var1);
      if (var3 != -1) {
         GL20.glUniform1i(var3, var2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void lIIl11l111lIIl1ll(String var1, float var2) {
      int var3 = this.ll1I1l1ll111111lllI1lI(var1);
      if (var3 != -1) {
         GL20.glUniform1f(var3, var2);
      }
   }

   public void II1Il11l111II11IIl(String var1, float var2, float var3, float var4, float var5) {
      int var6 = this.ll1I1l1ll111111lllI1lI(var1);
      if (var6 != -1) {
         GL20.glUniform4f(var6, var2, var3, var4, var5);
      }
   }

   public Illlll1IlII11I1llI1111111(String var1, String var2) {
      this(var1, var2, var2);
   }
}
