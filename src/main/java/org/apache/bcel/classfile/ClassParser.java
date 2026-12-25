package org.apache.bcel.classfile;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class ClassParser {
   private static final int BUFSIZE = 8192;
   private DataInputStream dataInputStream;
   private final boolean fileOwned;
   private final String fileName;
   private String zipFile;
   private int classNameIndex;
   private int superclassNameIndex;
   private int major;
   private int minor;
   private int accessFlags;
   private int[] interfaces;
   private ConstantPool constantPool;
   private Field[] fields;
   private Method[] methods;
   private Attribute[] attributes;
   private final boolean isZip;

   public ClassParser(InputStream var1, String var2) {
      this.fileName = var2;
      this.fileOwned = false;
      String var3 = var1.getClass().getName();
      this.isZip = var3.startsWith("java.util.zip.") || var3.startsWith("java.util.jar.");
      if (var1 instanceof DataInputStream) {
         this.dataInputStream = (DataInputStream)var1;
      } else {
         this.dataInputStream = new DataInputStream(new BufferedInputStream(var1, 8192));
      }
   }

   public ClassParser(String var1) {
      this.isZip = false;
      this.fileName = var1;
      this.fileOwned = true;
   }

   public ClassParser(String var1, String var2) {
      this.isZip = true;
      this.fileOwned = true;
      this.zipFile = var1;
      this.fileName = var2;
   }

   public JavaClass parse() throws IOException, ClassFormatException {
      ZipFile var1 = null;

      try {
         if (this.fileOwned) {
            if (this.isZip) {
               var1 = new ZipFile(this.zipFile);
               ZipEntry var2 = var1.getEntry(this.fileName);
               if (var2 == null) {
                  throw new IOException("File " + this.fileName + " not found");
               }

               this.dataInputStream = new DataInputStream(new BufferedInputStream(var1.getInputStream(var2), 8192));
            } else {
               this.dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(this.fileName), 8192));
            }
         }

         this.readID();
         this.readVersion();
         this.readConstantPool();
         this.readClassInfo();
         this.readInterfaces();
         this.readFields();
         this.readMethods();
         this.readAttributes();
      } finally {
         if (this.fileOwned) {
            try {
               if (this.dataInputStream != null) {
                  this.dataInputStream.close();
               }
            } catch (IOException var11) {
            }
         }

         try {
            if (var1 != null) {
               var1.close();
            }
         } catch (IOException var10) {
         }
      }

      return new JavaClass(
         this.classNameIndex,
         this.superclassNameIndex,
         this.fileName,
         this.major,
         this.minor,
         this.accessFlags,
         this.constantPool,
         this.interfaces,
         this.fields,
         this.methods,
         this.attributes,
         (byte)(this.isZip ? 3 : 2)
      );
   }

   private void readAttributes() throws IOException, ClassFormatException {
      int var1 = this.dataInputStream.readUnsignedShort();
      this.attributes = new Attribute[var1];

      for (int var2 = 0; var2 < var1; var2++) {
         this.attributes[var2] = Attribute.readAttribute(this.dataInputStream, this.constantPool);
      }
   }

   private void readClassInfo() throws IOException, ClassFormatException {
      this.accessFlags = this.dataInputStream.readUnsignedShort();
      if ((this.accessFlags & 512) != 0) {
         this.accessFlags |= 1024;
      }

      if ((this.accessFlags & 1024) != 0 && (this.accessFlags & 16) != 0) {
         throw new ClassFormatException("Class " + this.fileName + " can't be both final and abstract");
      }

      this.classNameIndex = this.dataInputStream.readUnsignedShort();
      this.superclassNameIndex = this.dataInputStream.readUnsignedShort();
   }

   private void readConstantPool() throws IOException, ClassFormatException {
      this.constantPool = new ConstantPool(this.dataInputStream);
   }

   private void readFields() throws IOException, ClassFormatException {
      int var1 = this.dataInputStream.readUnsignedShort();
      this.fields = new Field[var1];

      for (int var2 = 0; var2 < var1; var2++) {
         this.fields[var2] = new Field(this.dataInputStream, this.constantPool);
      }
   }

   private void readID() throws IOException, ClassFormatException {
      if (this.dataInputStream.readInt() != -889275714) {
         throw new ClassFormatException(this.fileName + " is not a Java .class file");
      }
   }

   private void readInterfaces() throws IOException, ClassFormatException {
      int var1 = this.dataInputStream.readUnsignedShort();
      this.interfaces = new int[var1];

      for (int var2 = 0; var2 < var1; var2++) {
         this.interfaces[var2] = this.dataInputStream.readUnsignedShort();
      }
   }

   private void readMethods() throws IOException {
      int var1 = this.dataInputStream.readUnsignedShort();
      this.methods = new Method[var1];

      for (int var2 = 0; var2 < var1; var2++) {
         this.methods[var2] = new Method(this.dataInputStream, this.constantPool);
      }
   }

   private void readVersion() throws IOException, ClassFormatException {
      this.minor = this.dataInputStream.readUnsignedShort();
      this.major = this.dataInputStream.readUnsignedShort();
   }
}
