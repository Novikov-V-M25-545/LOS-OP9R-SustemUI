package com.android.systemui.media.remedia.ui.compose;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPresentationStyle {
    public static final /* synthetic */ MediaPresentationStyle[] $VALUES;
    public static final MediaPresentationStyle Compact = null;
    public static final MediaPresentationStyle Compressed;
    public static final MediaPresentationStyle Default;

    static {
        MediaPresentationStyle mediaPresentationStyle = new MediaPresentationStyle("Default", 0);
        Default = mediaPresentationStyle;
        MediaPresentationStyle mediaPresentationStyle2 = new MediaPresentationStyle("Large", 1);
        MediaPresentationStyle mediaPresentationStyle3 = new MediaPresentationStyle("Compressed", 2);
        Compressed = mediaPresentationStyle3;
        MediaPresentationStyle[] mediaPresentationStyleArr = {mediaPresentationStyle, mediaPresentationStyle2, mediaPresentationStyle3, new MediaPresentationStyle("Compact", 3)};
        $VALUES = mediaPresentationStyleArr;
        EnumEntriesKt.enumEntries(mediaPresentationStyleArr);
    }

    public static MediaPresentationStyle valueOf(String str) {
        return (MediaPresentationStyle) Enum.valueOf(MediaPresentationStyle.class, str);
    }

    public static MediaPresentationStyle[] values() {
        return (MediaPresentationStyle[]) $VALUES.clone();
    }
}
