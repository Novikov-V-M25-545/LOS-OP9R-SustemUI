package com.android.systemui.media.dialog;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapterBase$ConnectionState {
    public static final /* synthetic */ MediaOutputAdapterBase$ConnectionState[] $VALUES;
    public static final MediaOutputAdapterBase$ConnectionState CONNECTED;
    public static final MediaOutputAdapterBase$ConnectionState CONNECTING;
    public static final MediaOutputAdapterBase$ConnectionState DISCONNECTED;

    static {
        MediaOutputAdapterBase$ConnectionState mediaOutputAdapterBase$ConnectionState = new MediaOutputAdapterBase$ConnectionState("CONNECTED", 0);
        CONNECTED = mediaOutputAdapterBase$ConnectionState;
        MediaOutputAdapterBase$ConnectionState mediaOutputAdapterBase$ConnectionState2 = new MediaOutputAdapterBase$ConnectionState("CONNECTING", 1);
        CONNECTING = mediaOutputAdapterBase$ConnectionState2;
        MediaOutputAdapterBase$ConnectionState mediaOutputAdapterBase$ConnectionState3 = new MediaOutputAdapterBase$ConnectionState("DISCONNECTED", 2);
        DISCONNECTED = mediaOutputAdapterBase$ConnectionState3;
        $VALUES = new MediaOutputAdapterBase$ConnectionState[]{mediaOutputAdapterBase$ConnectionState, mediaOutputAdapterBase$ConnectionState2, mediaOutputAdapterBase$ConnectionState3};
    }

    public static MediaOutputAdapterBase$ConnectionState valueOf(String str) {
        return (MediaOutputAdapterBase$ConnectionState) Enum.valueOf(MediaOutputAdapterBase$ConnectionState.class, str);
    }

    public static MediaOutputAdapterBase$ConnectionState[] values() {
        return (MediaOutputAdapterBase$ConnectionState[]) $VALUES.clone();
    }
}
