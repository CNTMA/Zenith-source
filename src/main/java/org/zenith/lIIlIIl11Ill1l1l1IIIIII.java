/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 */
package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import org.zenith.IlIl1llI1II11lI111lIl1;
import org.zenith.l11l1111lll;

public final class lIIlIIl11Ill1l1l1IIIIII {
    private static final Set<String> IIllIII1I1I11I;
    private static final HttpClient II111llI1ll1Ill1Ill1ll1;
    private static final int __avt = 23070;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static String II1Il11l111II11IIl(l11l1111lll l11l1111lll2, String string, String string2, String string3, String string4, List<IllI1l1l1> list, Consumer<String> consumer, BooleanSupplier booleanSupplier) throws IOException, InterruptedException {
        if (__avt == 23070) {
            HttpRequest httpRequest = switch (l11l1111lll2.l1I1lI1111I1Il()) {
                default -> throw new MatchException(null, null);
                case l11l1111lll.II1Il11l111II11IIl.IIIlll1l1lIIl1lII1l1II1ll11IlI -> lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(string, string2, string3, string4, list);
                case l11l1111lll.II1Il11l111II11IIl.lI1Il1l1ll1lIll -> lIIlIIl11Ill1l1l1IIIIII.l1I1IlllIlI(string, string2, string3, string4, list);
                case l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI -> lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(l11l1111lll2, string, string2, string3, string4, list);
            };
            HttpResponse<InputStream> httpResponse = lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(II111llI1ll1Ill1Ill1ll1.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofInputStream()), booleanSupplier);
            StringBuilder stringBuilder = new StringBuilder();
            if (httpResponse == null) {
                return stringBuilder.toString();
            }
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            try (InputStream inputStream = httpResponse.body();
                 BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));){
                String string5;
                lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(inputStream, booleanSupplier, atomicBoolean);
                if (httpResponse.statusCode() / 100 != 2) {
                    String string6;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    while ((string6 = lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(bufferedReader, booleanSupplier)) != null && stringBuilder2.length() < 8000) {
                        stringBuilder2.append(string6).append('\n');
                    }
                    throw new II1Il11l111II11IIl(lIIlIIl11Ill1l1l1IIIIII.l1IIl11lI(httpResponse.statusCode(), stringBuilder2.toString()));
                }
                String string7 = "";
                while ((string5 = lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(bufferedReader, booleanSupplier)) != null && !booleanSupplier.getAsBoolean()) {
                    String string8;
                    JsonObject jsonObject;
                    String string9;
                    if (!string5.startsWith("data:") || (string9 = string5.substring(5).trim()).isEmpty() || string9.equals("[DONE]")) continue;
                    try {
                        jsonObject = JsonParser.parseString((String)string9).getAsJsonObject();
                    }
                    catch (RuntimeException runtimeException) {
                        continue;
                    }
                    if ((string8 = (switch (l11l1111lll2.l1I1lI1111I1Il()) {
                        default -> throw new MatchException(null, null);
                        case l11l1111lll.II1Il11l111II11IIl.IIIlll1l1lIIl1lII1l1II1ll11IlI -> {
                            JsonArray var20_27;
                            CharSequence var19_26 = lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI(jsonObject, "type");
                            if (((String)var19_26).equals("error")) {
                                throw new II1Il11l111II11IIl(lIIlIIl11Ill1l1l1IIIIII.llII1lI1I1l(jsonObject));
                            }
                            if (((String)var19_26).equals("message_delta") && jsonObject.has("delta")) {
                                string7 = lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI(jsonObject.getAsJsonObject("delta"), "stop_reason");
                            }
                            if (((String)var19_26).equals("content_block_delta") && jsonObject.has("delta")) {
                                var20_27 = jsonObject.getAsJsonObject("delta");
                                if (lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI((JsonObject)var20_27, "type").equals("text_delta")) {
                                    yield lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI((JsonObject)var20_27, "text");
                                }
                                yield "";
                            }
                            yield "";
                        }
                        case l11l1111lll.II1Il11l111II11IIl.lI1Il1l1ll1lIll -> {
                            if (jsonObject.has("error")) {
                                throw new II1Il11l111II11IIl(lIIlIIl11Ill1l1l1IIIIII.llII1lI1I1l(jsonObject));
                            }
                            CharSequence var19_26 = new StringBuilder();
                            JsonArray var20_27 = jsonObject.has("candidates") ? jsonObject.getAsJsonArray("candidates") : new JsonArray();
                            for (JsonElement var22_29 : var20_27) {
                                JsonObject var24_31;
                                JsonObject var23_30 = var22_29.getAsJsonObject();
                                if (!var23_30.has("content") || !(var24_31 = var23_30.getAsJsonObject("content")).has("parts")) continue;
                                for (JsonElement var26_33 : var24_31.getAsJsonArray("parts")) {
                                    JsonObject var27_34 = var26_33.getAsJsonObject();
                                    if (var27_34.has("thought") && var27_34.get("thought").getAsBoolean()) continue;
                                    ((StringBuilder)var19_26).append(lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI(var27_34, "text"));
                                }
                            }
                            yield ((StringBuilder)var19_26).toString();
                        }
                        case l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI -> {
                            CharSequence var19_26;
                            if (jsonObject.has("error")) {
                                throw new II1Il11l111II11IIl(lIIlIIl11Ill1l1l1IIIIII.llII1lI1I1l(jsonObject));
                            }
                            Object v2 = var19_26 = jsonObject.has("choices") ? jsonObject.getAsJsonArray("choices") : new JsonArray();
                            if (var19_26.isEmpty()) {
                                yield "";
                            }
                            JsonArray var20_27 = var19_26.get(0).getAsJsonObject();
                            if (!var20_27.has("delta") || !var20_27.get("delta").isJsonObject()) {
                                yield "";
                            }
                            yield lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI(var20_27.getAsJsonObject("delta"), "content");
                        }
                    })).isEmpty()) continue;
                    stringBuilder.append(string8);
                    consumer.accept(string8);
                }
                if (string7.equals("refusal")) {
                    throw new II1Il11l111II11IIl("\u043c\u043e\u0434\u0435\u043b\u044c \u043e\u0442\u043a\u0430\u0437\u0430\u043b\u0430\u0441\u044c \u043e\u0442\u0432\u0435\u0447\u0430\u0442\u044c \u043d\u0430 \u044d\u0442\u043e\u0442 \u0437\u0430\u043f\u0440\u043e\u0441");
                }
            }
            finally {
                atomicBoolean.set(true);
            }
            return stringBuilder.toString();
        }
        throw new IllegalStateException();
    }

    static {
        __avt = lIIlIIl11Ill1l1l1IIIIII.__aetherealVaultGate();
        IIllIII1I1I11I = Set.of("claude-opus-5-5", "claude-sonnet-5-5", "claude-fable-5-1", "claude-opus-5");
        II111llI1ll1Ill1Ill1ll1 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).followRedirects(HttpClient.Redirect.NORMAL).build();
    }

    private static void II1Il11l111II11IIl(InputStream inputStream, BooleanSupplier booleanSupplier, AtomicBoolean atomicBoolean) {
        Thread.ofVirtual().name("zenith-ai-cancel").start(() -> {
            try {
                while (!atomicBoolean.get()) {
                    if (booleanSupplier.getAsBoolean()) {
                        inputStream.close();
                        return;
                    }
                    Thread.sleep(100L);
                }
            }
            catch (IOException | InterruptedException exception) {
                // empty catch block
            }
        });
    }

    private static HttpRequest l1I1IlllIlI(String string, String string2, String string3, String string4, List<IllI1l1l1> list) {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("text", string4);
        jsonArray.add((JsonElement)jsonObject3);
        jsonObject2.add("parts", (JsonElement)jsonArray);
        jsonObject.add("systemInstruction", (JsonElement)jsonObject2);
        JsonArray jsonArray2 = new JsonArray();
        for (IllI1l1l1 object2 : list) {
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty("role", object2.I1lIIlI1I11I1ll1l11II1llI1lIl1() ? "user" : "model");
            JsonArray jsonArray3 = new JsonArray();
            for (l1I1IlllIlI l1I1IlllIlI2 : object2.Ill1I11IIIlII1_R1()) {
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.addProperty("mime_type", l1I1IlllIlI2.I1II1II1IIIIl1lI1llIll1());
                jsonObject5.addProperty("data", l1I1IlllIlI2.ll1llII11IIlIl1I1l1I1l1l());
                JsonObject jsonObject6 = new JsonObject();
                jsonObject6.add("inline_data", (JsonElement)jsonObject5);
                jsonArray3.add((JsonElement)jsonObject6);
            }
            JsonObject jsonObject7 = new JsonObject();
            jsonObject7.addProperty("text", object2.text().isBlank() ? "(\u043a\u0430\u0440\u0442\u0438\u043d\u043a\u0430)" : object2.text());
            jsonArray3.add((JsonElement)jsonObject7);
            jsonObject4.add("parts", (JsonElement)jsonArray3);
            jsonArray2.add((JsonElement)jsonObject4);
        }
        jsonObject.add("contents", (JsonElement)jsonArray2);
        Object object3 = string3.endsWith("/") ? string3 : string3 + "/";
        String string5 = (String)object3 + URLEncoder.encode(string2, StandardCharsets.UTF_8) + ":streamGenerateContent?alt=sse";
        return HttpRequest.newBuilder(URI.create(string5)).timeout(Duration.ofMinutes(10L)).header("Content-Type", "application/json").header("x-goog-api-key", string).POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString(), StandardCharsets.UTF_8)).build();
    }

    private static void l1lll11l1l(HttpResponse<InputStream> httpResponse) {
        try {
            httpResponse.body().close();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private static String l1IIl11lI(int n, String string) {
        Object object;
        Object object2 = "";
        String string2 = string.stripLeading().toLowerCase(Locale.ROOT);
        if (string2.startsWith("<!doctype") || string2.startsWith("<html")) {
            return (String)(n == 404 ? "\u0430\u0434\u0440\u0435\u0441 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d" : "\u043e\u0448\u0438\u0431\u043a\u0430 " + n) + ": \u0441\u0435\u0440\u0432\u0435\u0440 \u0432\u0435\u0440\u043d\u0443\u043b \u0432\u0435\u0431-\u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443 \u0432\u043c\u0435\u0441\u0442\u043e \u043e\u0442\u0432\u0435\u0442\u0430 API \u2014 \u043f\u0440\u043e\u0432\u0435\u0440\u044c \u0430\u0434\u0440\u0435\u0441 (\u0434\u043e\u043b\u0436\u0435\u043d \u0432\u0435\u0441\u0442\u0438 \u043d\u0430 /v1, \u0431\u0435\u0437 \u043b\u0438\u0448\u043d\u0438\u0445 \u0441\u0438\u043c\u0432\u043e\u043b\u043e\u0432 \u0432 \u043a\u043e\u043d\u0446\u0435)";
        }
        try {
            object = JsonParser.parseString((String)string.trim());
            if (object.isJsonArray() && !object.getAsJsonArray().isEmpty()) {
                object = object.getAsJsonArray().get(0);
            }
            if (object.isJsonObject()) {
                object2 = lIIlIIl11Ill1l1l1IIIIII.llII1lI1I1l(object.getAsJsonObject());
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        if (((String)object2).isEmpty()) {
            object2 = string.strip();
        }
        if (((String)object2).length() > 300) {
            object2 = ((String)object2).substring(0, 300) + "\u2026";
        }
        object = switch (n) {
            case 401, 403 -> "\u043a\u043b\u044e\u0447 \u043d\u0435 \u043f\u043e\u0434\u043e\u0448\u0451\u043b";
            case 404 -> "\u043c\u043e\u0434\u0435\u043b\u044c \u0438\u043b\u0438 \u0430\u0434\u0440\u0435\u0441 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u044b";
            case 429 -> "\u043b\u0438\u043c\u0438\u0442 \u0437\u0430\u043f\u0440\u043e\u0441\u043e\u0432 \u0438\u043b\u0438 \u043a\u043e\u043d\u0447\u0438\u043b\u0438\u0441\u044c \u0434\u0435\u043d\u044c\u0433\u0438 \u043d\u0430 \u0441\u0447\u0451\u0442\u0435";
            case 400 -> "\u0437\u0430\u043f\u0440\u043e\u0441 \u043e\u0442\u043a\u043b\u043e\u043d\u0451\u043d";
            default -> n >= 500 ? "\u0441\u0435\u0440\u0432\u0438\u0441 \u043d\u0435\u0439\u0440\u043e\u0441\u0435\u0442\u0438 \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d" : "\u043e\u0448\u0438\u0431\u043a\u0430 " + n;
        };
        return (String)object + (String)(((String)object2).isEmpty() ? "" : ": " + (String)object2);
    }

    private static String llII1lI1I1l(JsonObject jsonObject) {
        if (jsonObject.has("error")) {
            JsonElement jsonElement = jsonObject.get("error");
            if (jsonElement.isJsonObject()) {
                String string = lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI(jsonElement.getAsJsonObject(), "message");
                if (!string.isEmpty()) {
                    return string;
                }
            } else if (jsonElement.isJsonPrimitive()) {
                return jsonElement.getAsString();
            }
        }
        return lIIlIIl11Ill1l1l1IIIIII.lIll1Il1lll111l11l1I1llllI(jsonObject, "message");
    }

    private static String lIll1Il1lll111l11l1I1llllI(JsonObject jsonObject, String string) {
        return jsonObject != null && jsonObject.has(string) && jsonObject.get(string).isJsonPrimitive() ? jsonObject.get(string).getAsString() : "";
    }

    private static HttpRequest II1Il11l111II11IIl(String string, String string2, String string3, String string4, List<IllI1l1l1> list) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("model", string2);
        jsonObject.addProperty("max_tokens", (Number)32000);
        jsonObject.addProperty("stream", Boolean.valueOf(true));
        jsonObject.addProperty("system", string4);
        JsonArray jsonArray = new JsonArray();
        for (IllI1l1l1 illI1l1l1 : list) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("role", illI1l1l1.I1lIIlI1I11I1ll1l11II1llI1lIl1() ? "user" : "assistant");
            if (illI1l1l1.Ill1I11IIIlII1_R1().isEmpty()) {
                jsonObject2.addProperty("content", illI1l1l1.text());
            } else {
                JsonArray jsonArray2 = new JsonArray();
                for (l1I1IlllIlI l1I1IlllIlI2 : illI1l1l1.Ill1I11IIIlII1_R1()) {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("type", "base64");
                    jsonObject3.addProperty("media_type", l1I1IlllIlI2.I1II1II1IIIIl1lI1llIll1());
                    jsonObject3.addProperty("data", l1I1IlllIlI2.ll1llII11IIlIl1I1l1I1l1l());
                    JsonObject jsonObject4 = new JsonObject();
                    jsonObject4.addProperty("type", "image");
                    jsonObject4.add("source", (JsonElement)jsonObject3);
                    jsonArray2.add((JsonElement)jsonObject4);
                }
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.addProperty("type", "text");
                jsonObject5.addProperty("text", illI1l1l1.text().isBlank() ? "(\u043a\u0430\u0440\u0442\u0438\u043d\u043a\u0430)" : illI1l1l1.text());
                jsonArray2.add((JsonElement)jsonObject5);
                jsonObject2.add("content", (JsonElement)jsonArray2);
            }
            jsonArray.add((JsonElement)jsonObject2);
        }
        jsonObject.add("messages", (JsonElement)jsonArray);
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create(string3)).timeout(Duration.ofMinutes(10L)).header("content-type", "application/json").header("anthropic-version", "2023-06-01").header("x-api-key", string);
        if (IIllIII1I1I11I.contains(string2)) {
            jsonObject.addProperty("fallbacks", "default");
            builder.header("anthropic-beta", "server-side-fallback-2026-07-01");
        }
        return builder.POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString(), StandardCharsets.UTF_8)).build();
    }

    private lIIlIIl11Ill1l1l1IIIIII() {
    }

    private static HttpResponse<InputStream> II1Il11l111II11IIl(CompletableFuture<HttpResponse<InputStream>> completableFuture, BooleanSupplier booleanSupplier) throws IOException, InterruptedException {
        if (__avt == 23070) {
            while (true) {
                if (booleanSupplier.getAsBoolean()) {
                    completableFuture.cancel(true);
                    completableFuture.thenAccept(lIIlIIl11Ill1l1l1IIIIII::l1lll11l1l);
                    return null;
                }
                try {
                    return completableFuture.get(100L, TimeUnit.MILLISECONDS);
                }
                catch (TimeoutException timeoutException) {
                    continue;
                }
                catch (ExecutionException executionException) {
                    Throwable throwable = executionException.getCause();
                    while (throwable instanceof CompletionException && throwable.getCause() != null) {
                        throwable = throwable.getCause();
                    }
                    if (throwable instanceof IOException) {
                        IOException iOException = (IOException)throwable;
                        throw iOException;
                    }
                    if (throwable instanceof RuntimeException) {
                        RuntimeException runtimeException = (RuntimeException)throwable;
                        throw runtimeException;
                    }
                    if (throwable instanceof Error) {
                        Error error2 = (Error)throwable;
                        throw error2;
                    }
                    throw new IOException(throwable == null ? executionException.getMessage() : throwable.getMessage(), throwable);
                }
                break;
            }
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private static HttpRequest II1Il11l111II11IIl(l11l1111lll l11l1111lll2, String string, String string2, String string3, String string4, List<IllI1l1l1> list) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("model", IlIl1llI1II11lI111lIl1.clean(string2));
        jsonObject.addProperty("stream", Boolean.valueOf(true));
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("role", "system");
        jsonObject2.addProperty("content", string4);
        jsonArray.add((JsonElement)jsonObject2);
        for (IllI1l1l1 object2 : list) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("role", object2.I1lIIlI1I11I1ll1l11II1llI1lIl1() ? "user" : "assistant");
            if (object2.Ill1I11IIIlII1_R1().isEmpty()) {
                jsonObject3.addProperty("content", object2.text());
            } else {
                JsonArray jsonArray2 = new JsonArray();
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("type", "text");
                jsonObject4.addProperty("text", object2.text().isBlank() ? "(\u043a\u0430\u0440\u0442\u0438\u043d\u043a\u0430)" : object2.text());
                jsonArray2.add((JsonElement)jsonObject4);
                for (l1I1IlllIlI l1I1IlllIlI2 : object2.Ill1I11IIIlII1_R1()) {
                    JsonObject jsonObject5 = new JsonObject();
                    jsonObject5.addProperty("url", "data:" + l1I1IlllIlI2.I1II1II1IIIIl1lI1llIll1() + ";base64," + l1I1IlllIlI2.ll1llII11IIlIl1I1l1I1l1l());
                    JsonObject jsonObject6 = new JsonObject();
                    jsonObject6.addProperty("type", "image_url");
                    jsonObject6.add("image_url", (JsonElement)jsonObject5);
                    jsonArray2.add((JsonElement)jsonObject6);
                }
                jsonObject3.add("content", (JsonElement)jsonArray2);
            }
            jsonArray.add((JsonElement)jsonObject3);
        }
        jsonObject.add("messages", (JsonElement)jsonArray);
        Object object3 = IlIl1llI1II11lI111lIl1.clean(string3);
        while (((String)object3).endsWith("/")) {
            object3 = ((String)object3).substring(0, ((String)object3).length() - 1);
        }
        if (!((String)object3).endsWith("/chat/completions")) {
            object3 = (String)object3 + "/chat/completions";
        }
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create((String)object3)).timeout(Duration.ofMinutes(10L)).header("Content-Type", "application/json");
        if (string != null && !string.isBlank()) {
            builder.header("Authorization", "Bearer " + string);
        }
        if (l11l1111lll2 == l11l1111lll.llIlIl111Illll11Ill) {
            builder.header("HTTP-Referer", "https://zenithdlc.com").header("freeLookClip-Title", "Zenith Client");
        }
        return builder.POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString(), StandardCharsets.UTF_8)).build();
    }

    private static String II1Il11l111II11IIl(BufferedReader bufferedReader, BooleanSupplier booleanSupplier) throws IOException {
        try {
            return bufferedReader.readLine();
        }
        catch (IOException iOException) {
            if (booleanSupplier.getAsBoolean()) {
                return null;
            }
            throw iOException;
        }
    }

    public static final class II1Il11l111II11IIl
    extends IOException {
        private static final int __avt = 0;

        public II1Il11l111II11IIl(String string) {
            super(string);
        }

        private static int __aetherealVaultGate() {
            return 0;
        }
    }

    public static final class IllI1l1l1
    {
        private final boolean ll111Il1Il;
        private final String l1lIlIlIl1I1II1l11lI1I111I1I1I;
        private final List<l1I1IlllIlI> I11lllI1IIl;
        private static final int __avt = 23070;

        public IllI1l1l1(boolean bl, String string) {
            this(bl, string, List.of());
        }

        public boolean I1lIIlI1I11I1ll1l11II1llI1lIl1() {
            return this.ll111Il1Il;
        }

        public int Ill1I11IIIlII1() {
            return 0;
        }

        public List<l1I1IlllIlI> Ill1I11IIIlII1_R1() {
            return this.I11lllI1IIl;
        }

        public String text() {
            return this.l1lIlIlIl1I1II1l11lI1I111I1I1I;
        }

        public IllI1l1l1(boolean bl, String string, List<l1I1IlllIlI> list) {
            this.ll111Il1Il = bl;
            this.l1lIlIlIl1I1II1l11lI1I111I1I1I = string;
            this.I11lllI1IIl = list;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class l1I1IlllIlI
    {
        private final String l1lIlI1II11I;
        private final String l1IlIl1lIlll11IIlI11I1;
        private static final int __avt = 23070;

        public String ll1llII11IIlIl1I1l1I1l1l() {
            return this.l1IlIl1lIlll11IIlI11I1;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public String I1II1II1IIIIl1lI1llIll1() {
            return this.l1lIlI1II11I;
        }

        public l1I1IlllIlI(String string, String string2) {
            this.l1lIlI1II11I = string;
            this.l1IlIl1lIlll11IIlI11I1 = string2;
        }
    }
}

