/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.freedesktop.dbus.connections.impl.DBusConnection
 *  org.freedesktop.dbus.connections.impl.DBusConnectionBuilder
 *  org.freedesktop.dbus.interfaces.DBus
 *  org.freedesktop.dbus.interfaces.DBusInterface
 *  org.freedesktop.dbus.interfaces.Properties
 */
package dev.redstones.mediaplayerinfo.impl.linux;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import dev.redstones.mediaplayerinfo.impl.linux.LinuxMediaSession;
import dev.redstones.mediaplayerinfo.impl.linux.dbus.Player;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.freedesktop.dbus.connections.impl.DBusConnection;
import org.freedesktop.dbus.connections.impl.DBusConnectionBuilder;
import org.freedesktop.dbus.interfaces.DBus;
import org.freedesktop.dbus.interfaces.DBusInterface;
import org.freedesktop.dbus.interfaces.Properties;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000\u00a2\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0010*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0016"}, d2={"Ldev/redstones/mediaplayerinfo/impl/linux/LinuxMediaPlayerInfo;", "Ldev/redstones/mediaplayerinfo/MediaPlayerInfo;", "<init>", "()V", "", "Ldev/redstones/mediaplayerinfo/IMediaSession;", "getMediaSessions", "()Ljava/util/List;", "T", "", "owner", "property", "getProperty$MediaPlayerInfo", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "getProperty", "Lorg/freedesktop/dbus/connections/impl/DBusConnection;", "kotlin.jvm.PlatformType", "conn", "Lorg/freedesktop/dbus/connections/impl/DBusConnection;", "Lorg/freedesktop/dbus/interfaces/DBus;", "dbus", "Lorg/freedesktop/dbus/interfaces/DBus;", "MediaPlayerInfo"})
@SourceDebugExtension(value={"SMAP\nLinuxMediaPlayerInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinuxMediaPlayerInfo.kt\ndev/redstones/mediaplayerinfo/impl/linux/LinuxMediaPlayerInfo\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n3792#2:31\n4307#2,2:32\n1549#3:34\n1620#3,3:35\n766#3:38\n857#3,2:39\n*S KotlinDebug\n*F\n+ 1 LinuxMediaPlayerInfo.kt\ndev/redstones/mediaplayerinfo/impl/linux/LinuxMediaPlayerInfo\n*L\n19#1:31\n19#1:32,2\n20#1:34\n20#1:35,3\n21#1:38\n21#1:39,2\n*E\n"})
public final class LinuxMediaPlayerInfo
implements MediaPlayerInfo {
    @NotNull
    public static final LinuxMediaPlayerInfo INSTANCE = new LinuxMediaPlayerInfo();
    private static final DBusConnection conn = DBusConnectionBuilder.forSessionBus().build();
    private static final DBus dbus = (DBus)conn.getRemoteObject("org.freedesktop.DBus", "/", DBus.class);

    private LinuxMediaPlayerInfo() {
    }

    @Override
    @NotNull
    public List<IMediaSession> getMediaSessions() {
        Object object32;
        String[] stringArray = dbus.ListNames();
        Intrinsics.checkNotNullExpressionValue(stringArray, "");
        Object object2 = stringArray;
        boolean bl = false;
        Object[] objectArray = object2;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        for (Object object32 : objectArray) {
            String string = (String)object32;
            boolean bl3 = false;
            Intrinsics.checkNotNull(string);
            if (!StringsKt.startsWith$default(string, "org.mpris.MediaPlayer2.", false, 2, null)) continue;
            collection.add(object32);
        }
        object2 = (List)collection;
        bl = false;
        objectArray = object2;
        collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(object2, 10));
        bl2 = false;
        for (Object t : objectArray) {
            object32 = (String)t;
            Collection collection2 = collection;
            boolean bl4 = false;
            DBusInterface dBusInterface = conn.getRemoteObject((String)object32, "/org/mpris/MediaPlayer2", Player.class);
            Intrinsics.checkNotNullExpressionValue(dBusInterface, "");
            Player player = (Player)dBusInterface;
            Intrinsics.checkNotNull(object32);
            collection2.add(new LinuxMediaSession(player, StringsKt.removePrefix((String)object32, (CharSequence)"org.mpris.MediaPlayer2.")));
        }
        object2 = (List)collection;
        bl = false;
        objectArray = object2;
        collection = new ArrayList();
        bl2 = false;
        for (Object t : objectArray) {
            object32 = (LinuxMediaSession)t;
            boolean bl5 = false;
            if (!(!Intrinsics.areEqual(INSTANCE.getProperty$MediaPlayerInfo(((LinuxMediaSession)object32).getOwner(), "PlaybackStatus"), "Stopped"))) continue;
            collection.add(t);
        }
        return (List)collection;
    }

    public final <T> T getProperty$MediaPlayerInfo(@NotNull String string, @NotNull String string2) {
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        Properties properties = (Properties)conn.getRemoteObject("org.mpris.MediaPlayer2." + string, "/org/mpris/MediaPlayer2", Properties.class);
        return (T)properties.Get("org.mpris.MediaPlayer2.Player", string2);
    }
}

