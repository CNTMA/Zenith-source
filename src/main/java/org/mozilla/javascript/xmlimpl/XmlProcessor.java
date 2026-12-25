package org.mozilla.javascript.xmlimpl;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.w3c.dom.Attr;
import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

class XmlProcessor implements Serializable {
   private static final long serialVersionUID = 6903514433204808713L;
   private boolean ignoreComments;
   private boolean ignoreProcessingInstructions;
   private boolean ignoreWhitespace;
   private boolean prettyPrint;
   private int prettyIndent;
   private transient DocumentBuilderFactory dom;
   private transient TransformerFactory xform;
   private transient LinkedBlockingDeque<DocumentBuilder> documentBuilderPool;
   private XmlProcessor.RhinoSAXErrorHandler errorHandler = new XmlProcessor.RhinoSAXErrorHandler();

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.dom = DocumentBuilderFactory.newInstance();
      this.dom.setNamespaceAware(true);
      this.dom.setIgnoringComments(false);
      this.xform = TransformerFactory.newInstance();
      Context var2 = Context.getCurrentContext();
      if (var2 == null || var2.hasFeature(20)) {
         this.configureSecureDBF(this.dom);
         this.configureSecureTF(this.xform);
      }

      int var3 = Runtime.getRuntime().availableProcessors() * 2;
      this.documentBuilderPool = new LinkedBlockingDeque<>(var3);
   }

   private void configureSecureDBF(DocumentBuilderFactory var1) {
      try {
         var1.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
         var1.setXIncludeAware(false);
      } catch (ParserConfigurationException var5) {
         throw new RuntimeException("XML parser (DocumentBuilderFactory) cannot be securely configured.", var5);
      }

      try {
         var1.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
      } catch (ParserConfigurationException var4) {
      }

      try {
         var1.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
      } catch (ParserConfigurationException var3) {
      }
   }

   private void configureSecureTF(TransformerFactory var1) {
      try {
         var1.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
      } catch (TransformerConfigurationException var5) {
         throw new RuntimeException("XML parser (TransformerFactory) cannot be securely configured.", var5);
      }

      try {
         var1.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
      } catch (IllegalArgumentException var4) {
      }

      try {
         var1.setAttribute("http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
      } catch (IllegalArgumentException var3) {
      }
   }

   XmlProcessor() {
      this.setDefault();
      this.dom = DocumentBuilderFactory.newInstance();
      this.dom.setNamespaceAware(true);
      this.dom.setIgnoringComments(false);
      this.xform = TransformerFactory.newInstance();
      Context var1 = Context.getCurrentContext();
      if (var1 == null || var1.hasFeature(20)) {
         this.configureSecureDBF(this.dom);
         this.configureSecureTF(this.xform);
      }

      int var2 = Runtime.getRuntime().availableProcessors() * 2;
      this.documentBuilderPool = new LinkedBlockingDeque<>(var2);
   }

   final void setDefault() {
      this.setIgnoreComments(true);
      this.setIgnoreProcessingInstructions(true);
      this.setIgnoreWhitespace(true);
      this.setPrettyPrinting(true);
      this.setPrettyIndent(2);
   }

   final void setIgnoreComments(boolean var1) {
      this.ignoreComments = var1;
   }

   final void setIgnoreWhitespace(boolean var1) {
      this.ignoreWhitespace = var1;
   }

   final void setIgnoreProcessingInstructions(boolean var1) {
      this.ignoreProcessingInstructions = var1;
   }

   final void setPrettyPrinting(boolean var1) {
      this.prettyPrint = var1;
   }

   final void setPrettyIndent(int var1) {
      this.prettyIndent = var1;
   }

   final boolean isIgnoreComments() {
      return this.ignoreComments;
   }

   final boolean isIgnoreProcessingInstructions() {
      return this.ignoreProcessingInstructions;
   }

   final boolean isIgnoreWhitespace() {
      return this.ignoreWhitespace;
   }

   final boolean isPrettyPrinting() {
      return this.prettyPrint;
   }

   final int getPrettyIndent() {
      return this.prettyIndent;
   }

   private String toXmlNewlines(String var1) {
      StringBuilder var2 = new StringBuilder(var1.length());

      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         if (var4 == '\r') {
            if (var1.charAt(var3 + 1) != '\n') {
               var2.append('\n');
            }
         } else {
            var2.append(var4);
         }
      }

      return var2.toString();
   }

   private DocumentBuilderFactory getDomFactory() {
      return this.dom;
   }

   private DocumentBuilder getDocumentBuilderFromPool() throws ParserConfigurationException {
      DocumentBuilder var1 = this.documentBuilderPool.pollFirst();
      if (var1 == null) {
         var1 = this.getDomFactory().newDocumentBuilder();
      }

      var1.setErrorHandler(this.errorHandler);
      return var1;
   }

   private void returnDocumentBuilderToPool(DocumentBuilder var1) {
      try {
         var1.reset();
         if (!var1.isNamespaceAware()) {
            return;
         }

         this.documentBuilderPool.offerFirst(var1);
      } catch (UnsupportedOperationException var3) {
      }
   }

   private void addProcessingInstructionsTo(List<Node> var1, Node var2) {
      if (var2 instanceof ProcessingInstruction) {
         var1.add(var2);
      }

      if (var2.getChildNodes() != null) {
         for (int var3 = 0; var3 < var2.getChildNodes().getLength(); var3++) {
            this.addProcessingInstructionsTo(var1, var2.getChildNodes().item(var3));
         }
      }
   }

   private void addCommentsTo(List<Node> var1, Node var2) {
      if (var2 instanceof Comment) {
         var1.add(var2);
      }

      if (var2.getChildNodes() != null) {
         for (int var3 = 0; var3 < var2.getChildNodes().getLength(); var3++) {
            this.addProcessingInstructionsTo(var1, var2.getChildNodes().item(var3));
         }
      }
   }

   private void addTextNodesToRemoveAndTrim(List<Node> var1, Node var2) {
      if (var2 instanceof Text) {
         Text var3 = (Text)var2;
         boolean var4 = false;
         if (!var4) {
            var3.setData(var3.getData().trim());
         } else if (var3.getData().trim().length() == 0) {
            var3.setData("");
         }

         if (var3.getData().length() == 0) {
            var1.add(var2);
         }
      }

      if (var2.getChildNodes() != null) {
         for (int var5 = 0; var5 < var2.getChildNodes().getLength(); var5++) {
            this.addTextNodesToRemoveAndTrim(var1, var2.getChildNodes().item(var5));
         }
      }
   }

   final Node toXml(String var1, String var2) throws SAXException {
      DocumentBuilder var3 = null;

      try {
         String var4 = "<parent xmlns=\"" + var1 + "\">" + var2 + "</parent>";
         var3 = this.getDocumentBuilderFromPool();
         Document var5 = var3.parse(new InputSource(new StringReader(var4)));
         if (this.ignoreProcessingInstructions) {
            ArrayList var6 = new ArrayList();
            this.addProcessingInstructionsTo(var6, var5);

            for (Node var8 : var6) {
               var8.getParentNode().removeChild(var8);
            }
         }

         if (this.ignoreComments) {
            ArrayList var16 = new ArrayList();
            this.addCommentsTo(var16, var5);

            for (Node var22 : var16) {
               var22.getParentNode().removeChild(var22);
            }
         }

         if (this.ignoreWhitespace) {
            ArrayList var17 = new ArrayList();
            this.addTextNodesToRemoveAndTrim(var17, var5);

            for (Node var23 : var17) {
               var23.getParentNode().removeChild(var23);
            }
         }

         NodeList var18 = var5.getDocumentElement().getChildNodes();
         if (var18.getLength() > 1) {
            throw ScriptRuntime.constructError("SyntaxError", "XML objects may contain at most one node.");
         }

         if (var18.getLength() == 0) {
            return var5.createTextNode("");
         }

         Node var21 = var18.item(0);
         var5.getDocumentElement().removeChild(var21);
         return var21;
      } catch (IOException var13) {
         throw new RuntimeException("Unreachable.");
      } catch (ParserConfigurationException var14) {
         throw new RuntimeException(var14);
      } finally {
         if (var3 != null) {
            this.returnDocumentBuilderToPool(var3);
         }
      }
   }

   Document newDocument() {
      DocumentBuilder var1 = null;

      try {
         var1 = this.getDocumentBuilderFromPool();
         return var1.newDocument();
      } catch (ParserConfigurationException var6) {
         throw new RuntimeException(var6);
      } finally {
         if (var1 != null) {
            this.returnDocumentBuilderToPool(var1);
         }
      }
   }

   private String toString(Node var1) {
      DOMSource var2 = new DOMSource(var1);
      StringWriter var3 = new StringWriter();
      StreamResult var4 = new StreamResult(var3);

      try {
         Transformer var5 = this.xform.newTransformer();
         var5.setOutputProperty("omit-xml-declaration", "yes");
         var5.setOutputProperty("indent", "no");
         var5.setOutputProperty("method", "xml");
         var5.transform(var2, var4);
      } catch (TransformerConfigurationException var6) {
         throw new RuntimeException(var6);
      } catch (TransformerException var7) {
         throw new RuntimeException(var7);
      }

      return this.toXmlNewlines(var3.toString());
   }

   String escapeAttributeValue(Object var1) {
      String var2 = ScriptRuntime.toString(var1);
      if (var2.length() == 0) {
         return "";
      }

      Document var3 = this.newDocument();
      Element var4 = var3.createElement("a");
      var4.setAttribute("b", var2);
      String var5 = this.toString(var4);
      int var6 = var5.indexOf(34);
      int var7 = var5.lastIndexOf(34);
      return var5.substring(var6 + 1, var7);
   }

   String escapeTextValue(Object var1) {
      if (var1 instanceof XMLObjectImpl) {
         return ((XMLObjectImpl)var1).toXMLString();
      }

      String var2 = ScriptRuntime.toString(var1);
      if (var2.length() == 0) {
         return var2;
      }

      Document var3 = this.newDocument();
      Element var4 = var3.createElement("a");
      var4.setTextContent(var2);
      String var5 = this.toString(var4);
      int var6 = var5.indexOf(62) + 1;
      int var7 = var5.lastIndexOf(60);
      return var6 < var7 ? var5.substring(var6, var7) : "";
   }

   private String escapeElementValue(String var1) {
      return this.escapeTextValue(var1);
   }

   private String elementToXmlString(Element var1) {
      Element var2 = (Element)var1.cloneNode(true);
      if (this.prettyPrint) {
         this.beautifyElement(var2, 0);
      }

      return this.toString(var2);
   }

   final String ecmaToXmlString(Node var1) {
      StringBuilder var2 = new StringBuilder();
      byte var3 = 0;
      if (this.prettyPrint) {
         for (int var4 = 0; var4 < var3; var4++) {
            var2.append(' ');
         }
      }

      if (var1 instanceof Text) {
         String var8 = ((Text)var1).getData();
         String var5 = this.prettyPrint ? var8.trim() : var8;
         var2.append(this.escapeElementValue(var5));
         return var2.toString();
      } else if (var1 instanceof Attr) {
         String var7 = ((Attr)var1).getValue();
         var2.append(this.escapeAttributeValue(var7));
         return var2.toString();
      } else if (var1 instanceof Comment) {
         var2.append("<!--" + ((Comment)var1).getNodeValue() + "-->");
         return var2.toString();
      } else if (var1 instanceof ProcessingInstruction) {
         ProcessingInstruction var6 = (ProcessingInstruction)var1;
         var2.append("<?" + var6.getTarget() + " " + var6.getData() + "?>");
         return var2.toString();
      } else {
         var2.append(this.elementToXmlString((Element)var1));
         return var2.toString();
      }
   }

   private void beautifyElement(Element var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append('\n');

      for (int var4 = 0; var4 < var2; var4++) {
         var3.append(' ');
      }

      String var12 = var3.toString();

      for (int var5 = 0; var5 < this.prettyIndent; var5++) {
         var3.append(' ');
      }

      String var13 = var3.toString();
      ArrayList var6 = new ArrayList();
      boolean var7 = false;

      for (int var8 = 0; var8 < var1.getChildNodes().getLength(); var8++) {
         if (var8 == 1) {
            var7 = true;
         }

         if (var1.getChildNodes().item(var8) instanceof Text) {
            var6.add(var1.getChildNodes().item(var8));
         } else {
            var7 = true;
            var6.add(var1.getChildNodes().item(var8));
         }
      }

      if (var7) {
         for (int var14 = 0; var14 < var6.size(); var14++) {
            var1.insertBefore(var1.getOwnerDocument().createTextNode(var13), (Node)var6.get(var14));
         }
      }

      NodeList var15 = var1.getChildNodes();
      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < var15.getLength(); var10++) {
         if (var15.item(var10) instanceof Element) {
            var9.add((Element)var15.item(var10));
         }
      }

      for (Element var11 : var9) {
         this.beautifyElement(var11, var2 + this.prettyIndent);
      }

      if (var7) {
         var1.appendChild(var1.getOwnerDocument().createTextNode(var12));
      }
   }

   private static class RhinoSAXErrorHandler implements Serializable, ErrorHandler {
      private static final long serialVersionUID = 6918417235413084055L;

      private RhinoSAXErrorHandler() {
      }

      private void throwError(SAXParseException var1) {
         throw ScriptRuntime.constructError("TypeError", var1.getMessage(), var1.getLineNumber() - 1);
      }

      @Override
      public void error(SAXParseException var1) {
         this.throwError(var1);
      }

      @Override
      public void fatalError(SAXParseException var1) {
         this.throwError(var1);
      }

      @Override
      public void warning(SAXParseException var1) {
         Context.reportWarning(var1.getMessage());
      }
   }
}
