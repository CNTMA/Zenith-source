// 
// Decompiled by Procyon v0.6.0
// 

package dev.redstones.mediaplayerinfo;

import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import java.util.Arrays;
import kotlin.LazyKt;
import org.jetbrains.annotations.Nullable;
import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.Lambda;
import java.awt.image.BufferedImage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;

@Serializable
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000N
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0012
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0017
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0010\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002?>BQ\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010
                                                   \u001a\u00020	\u0012\u0006\u0010\u000b\u001a\u00020	\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010
                                                   \u001a\u00020	\u0012\u0006\u0010\u000b\u001a\u00020	\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004H\u00c6\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004H\u00c6\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020	H\u00c6\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020	H\u00c6\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\fH\u00c6\u0003¢\u0006\u0004\b\u001b\u0010\u001cJL\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010
                                                   \u001a\u00020	2\b\b\u0002\u0010\u000b\u001a\u00020	2\b\b\u0002\u0010\r\u001a\u00020\fH\u00c6\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0014J(\u0010-\u001a\u00020*2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u00c1\u0001¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f
                                                   \u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u0014R\u001d\u00105\u001a\u0004\u0018\u0001008FX\u0086\u0084\u0002¢\u0006\f
                                                   \u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f
                                                   \u0004\b\b\u00106\u001a\u0004\b7\u0010\u0017R\u0017\u0010\u000b\u001a\u00020	8\u0006¢\u0006\f
                                                   \u0004\b\u000b\u00108\u001a\u0004\b9\u0010\u0019R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f
                                                   \u0004\b\r\u0010:\u001a\u0004\b;\u0010\u001cR\u0017\u0010
                                                   \u001a\u00020	8\u0006¢\u0006\f
                                                   \u0004\b
                                                   \u00108\u001a\u0004\b<\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f
                                                   \u0004\b\u0005\u0010.\u001a\u0004\b=\u0010\u0014¨\u0006@""" }, d2 = { "Ldev/redstones/mediaplayerinfo/MediaInfo;", "", "", "seen1", "", "title", "artist", "", "artworkPng", "", "position", "duration", "", "playing", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;[BJJZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;[BJJZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()[B", "component4", "()J", "component5", "component6", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;[BJJZ)Ldev/redstones/mediaplayerinfo/MediaInfo;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$MediaPlayerInfo", "(Ldev/redstones/mediaplayerinfo/MediaInfo;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getArtist", "Ljava/awt/image/BufferedImage;", "artwork$delegate", "Lkotlin/Lazy;", "getArtwork", "()Ljava/awt/image/BufferedImage;", "artwork", "[B", "getArtworkPng", "J", "getDuration", "Z", "getPlaying", "getPosition", "getTitle", "Companion", "$serializer", "MediaPlayerInfo" })
public final class MediaInfo
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String title = title;
    @NotNull
    private final String artist = artist;
    @NotNull
    private final byte[] artworkPng = artworkPng;
    private final long position = position;
    private final long duration = duration;
    private final boolean playing = playing;
    @NotNull
    private final Lazy artwork$delegate = LazyKt.lazy((Function0)new Function0<BufferedImage>() {
        final /* synthetic */ MediaInfo this$0;
        
        @Nullable
        public final BufferedImage invoke() {
            System.currentTimeMillis();
            BufferedImage read;
            try {
                read = ImageIO.read(new ByteArrayInputStream(this.this$0.getArtworkPng()));
            }
            catch (final Exception ex) {
                read = null;
            }
            return read;
        }
    });
    
    public MediaInfo(@NotNull final String title, @NotNull final String artist, @NotNull final byte[] artworkPng, final long position, final long duration, final boolean playing) {
        Intrinsics.checkNotNullParameter((Object)title, "");
        Intrinsics.checkNotNullParameter((Object)artist, "");
        Intrinsics.checkNotNullParameter((Object)artworkPng, "");
        this.title = title;
        this.artist = artist;
        this.artworkPng = artworkPng;
        this.position = position;
        this.duration = duration;
        this.playing = playing;
        this.artwork$delegate = LazyKt.lazy((Function0)new Function0<BufferedImage>() {
            final /* synthetic */ MediaInfo this$0;
            
            @Nullable
            public final BufferedImage invoke() {
                System.currentTimeMillis();
                BufferedImage read;
                try {
                    read = ImageIO.read(new ByteArrayInputStream(this.this$0.getArtworkPng()));
                }
                catch (final Exception ex) {
                    read = null;
                }
                return read;
            }
        });
    }
    
    @NotNull
    public final String getTitle() {
        return this.title;
    }
    
    @NotNull
    public final String getArtist() {
        return this.artist;
    }
    
    @NotNull
    public final byte[] getArtworkPng() {
        return this.artworkPng;
    }
    
    public final long getPosition() {
        return this.position;
    }
    
    public final long getDuration() {
        return this.duration;
    }
    
    public final boolean getPlaying() {
        return this.playing;
    }
    
    @Nullable
    public final BufferedImage getArtwork() {
        return (BufferedImage)this.artwork$delegate.getValue();
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (!Intrinsics.areEqual((Object)this.getClass(), (Object)((o != null) ? o.getClass() : null))) {
            return false;
        }
        Intrinsics.checkNotNull(o);
        final MediaInfo mediaInfo = (MediaInfo)o;
        return Intrinsics.areEqual((Object)this.title, (Object)((MediaInfo)o).title) && Intrinsics.areEqual((Object)this.artist, (Object)((MediaInfo)o).artist) && Arrays.equals(this.artworkPng, ((MediaInfo)o).artworkPng) && this.position == ((MediaInfo)o).position && this.duration == ((MediaInfo)o).duration && this.playing == ((MediaInfo)o).playing;
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 * (31 * (31 * this.title.hashCode() + this.artist.hashCode()) + Arrays.hashCode(this.artworkPng)) + Long.hashCode(this.position)) + Long.hashCode(this.duration)) + Boolean.hashCode(this.playing);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MediaInfo(title='" + this.title + "', artist='" + this.artist + "', position=" + this.position + ", duration=" + this.duration + ", playing=" + this.playing;
    }
    
    @NotNull
    public final String component1() {
        return this.title;
    }
    
    @NotNull
    public final String component2() {
        return this.artist;
    }
    
    @NotNull
    public final byte[] component3() {
        return this.artworkPng;
    }
    
    public final long component4() {
        return this.position;
    }
    
    public final long component5() {
        return this.duration;
    }
    
    public final boolean component6() {
        return this.playing;
    }
    
    @NotNull
    public final MediaInfo copy(@NotNull final String s, @NotNull final String s2, @NotNull final byte[] array, final long n, final long n2, final boolean b) {
        Intrinsics.checkNotNullParameter((Object)s, "");
        Intrinsics.checkNotNullParameter((Object)s2, "");
        Intrinsics.checkNotNullParameter((Object)array, "");
        return new MediaInfo(s, s2, array, n, n2, b);
    }
    
    @JvmStatic
    public static final /* synthetic */ void write$Self$MediaPlayerInfo(final MediaInfo mediaInfo, final CompositeEncoder compositeEncoder, final SerialDescriptor serialDescriptor) {
        compositeEncoder.encodeStringElement(serialDescriptor, 0, mediaInfo.title);
        compositeEncoder.encodeStringElement(serialDescriptor, 1, mediaInfo.artist);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 2, (SerializationStrategy)ByteArraySerializer.INSTANCE, (Object)mediaInfo.artworkPng);
        compositeEncoder.encodeLongElement(serialDescriptor, 3, mediaInfo.position);
        compositeEncoder.encodeLongElement(serialDescriptor, 4, mediaInfo.duration);
        compositeEncoder.encodeBooleanElement(serialDescriptor, 5, mediaInfo.playing);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Deprecated(message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}), level = DeprecationLevel.HIDDEN)
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000:
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u0011
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H\u00d6\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010
                                                       \u001a\u00020	H\u00d6\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u000202\u0006\u0010\u000f\u001a\u00020\u0002H\u00d6\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VX\u00d6\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017""" }, d2 = { "dev/redstones/mediaplayerinfo/MediaInfo.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Ldev/redstones/mediaplayerinfo/MediaInfo;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ldev/redstones/mediaplayerinfo/MediaInfo;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ldev/redstones/mediaplayerinfo/MediaInfo;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "MediaPlayerInfo" })
    public static final class $serializer implements GeneratedSerializer<MediaInfo>
    {
        @NotNull
        public static final $serializer INSTANCE;
        private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;
        
        private $serializer() {
        }
        
        @NotNull
        public KSerializer<?>[] typeParametersSerializers() {
            return (KSerializer<?>[])GeneratedSerializer.DefaultImpls.typeParametersSerializers((GeneratedSerializer)this);
        }
        
        @NotNull
        public SerialDescriptor getDescriptor() {
            return (SerialDescriptor)$serializer.descriptor;
        }
        
        @NotNull
        public KSerializer<?>[] childSerializers() {
            return (KSerializer<?>[])new KSerializer[] { (KSerializer)StringSerializer.INSTANCE, (KSerializer)StringSerializer.INSTANCE, (KSerializer)ByteArraySerializer.INSTANCE, (KSerializer)LongSerializer.INSTANCE, (KSerializer)LongSerializer.INSTANCE, (KSerializer)BooleanSerializer.INSTANCE };
        }
        
        @NotNull
        public MediaInfo deserialize(@NotNull final Decoder decoder) {
            Intrinsics.checkNotNullParameter((Object)decoder, "");
            final SerialDescriptor descriptor = this.getDescriptor();
            int i = 1;
            int n = 0;
            String s = null;
            String s2 = null;
            byte[] array = null;
            long n2 = 0L;
            long n3 = 0L;
            boolean b = false;
            final CompositeDecoder beginStructure = decoder.beginStructure(descriptor);
            if (beginStructure.decodeSequentially()) {
                s = beginStructure.decodeStringElement(descriptor, 0);
                final int n4 = n | 0x1;
                s2 = beginStructure.decodeStringElement(descriptor, 1);
                final int n5 = n4 | 0x2;
                array = (byte[])beginStructure.decodeSerializableElement(descriptor, 2, (DeserializationStrategy)ByteArraySerializer.INSTANCE, (Object)array);
                final int n6 = n5 | 0x4;
                n2 = beginStructure.decodeLongElement(descriptor, 3);
                final int n7 = n6 | 0x8;
                n3 = beginStructure.decodeLongElement(descriptor, 4);
                final int n8 = n7 | 0x10;
                b = beginStructure.decodeBooleanElement(descriptor, 5);
                n = (n8 | 0x20);
            }
            else {
                while (i != 0) {
                    final int decodeElementIndex = beginStructure.decodeElementIndex(descriptor);
                    switch (decodeElementIndex) {
                        case -1: {
                            i = 0;
                            continue;
                        }
                        case 0: {
                            s = beginStructure.decodeStringElement(descriptor, 0);
                            n |= 0x1;
                            continue;
                        }
                        case 1: {
                            s2 = beginStructure.decodeStringElement(descriptor, 1);
                            n |= 0x2;
                            continue;
                        }
                        case 2: {
                            array = (byte[])beginStructure.decodeSerializableElement(descriptor, 2, (DeserializationStrategy)ByteArraySerializer.INSTANCE, (Object)array);
                            n |= 0x4;
                            continue;
                        }
                        case 3: {
                            n2 = beginStructure.decodeLongElement(descriptor, 3);
                            n |= 0x8;
                            continue;
                        }
                        case 4: {
                            n3 = beginStructure.decodeLongElement(descriptor, 4);
                            n |= 0x10;
                            continue;
                        }
                        case 5: {
                            b = beginStructure.decodeBooleanElement(descriptor, 5);
                            n |= 0x20;
                            continue;
                        }
                        default: {
                            throw new UnknownFieldException(decodeElementIndex);
                        }
                    }
                }
            }
            beginStructure.endStructure(descriptor);
            return new MediaInfo(n, s, s2, array, n2, n3, b, null);
        }
        
        public void serialize(@NotNull final Encoder encoder, @NotNull final MediaInfo mediaInfo) {
            Intrinsics.checkNotNullParameter((Object)encoder, "");
            Intrinsics.checkNotNullParameter((Object)mediaInfo, "");
            final SerialDescriptor descriptor = this.getDescriptor();
            final CompositeEncoder beginStructure = encoder.beginStructure(descriptor);
            MediaInfo.write$Self$MediaPlayerInfo(mediaInfo, beginStructure, descriptor);
            beginStructure.endStructure(descriptor);
        }
        
        static {
            INSTANCE = new $serializer();
            final PluginGeneratedSerialDescriptor descriptor2 = new PluginGeneratedSerialDescriptor("dev.redstones.mediaplayerinfo.MediaInfo", (GeneratedSerializer)$serializer.INSTANCE, 6);
            descriptor2.addElement("title", false);
            descriptor2.addElement("artist", false);
            descriptor2.addElement("artworkPng", false);
            descriptor2.addElement("position", false);
            descriptor2.addElement("duration", false);
            descriptor2.addElement("playing", false);
            descriptor = descriptor2;
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00c6\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "Ldev/redstones/mediaplayerinfo/MediaInfo$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Ldev/redstones/mediaplayerinfo/MediaInfo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "MediaPlayerInfo" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final KSerializer<MediaInfo> serializer() {
            return (KSerializer<MediaInfo>)$serializer.INSTANCE;
        }
    }
}
