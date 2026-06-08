package com.android.systemui.media.remedia.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCardActionButtonLayout {
    public static final /* synthetic */ MediaCardActionButtonLayout[] $VALUES;
    public static final MediaCardActionButtonLayout SecondaryActionsOnly;
    public static final MediaCardActionButtonLayout WithPlayPause;

    static {
        MediaCardActionButtonLayout mediaCardActionButtonLayout = new MediaCardActionButtonLayout("WithPlayPause", 0);
        WithPlayPause = mediaCardActionButtonLayout;
        MediaCardActionButtonLayout mediaCardActionButtonLayout2 = new MediaCardActionButtonLayout("SecondaryActionsOnly", 1);
        SecondaryActionsOnly = mediaCardActionButtonLayout2;
        MediaCardActionButtonLayout[] mediaCardActionButtonLayoutArr = {mediaCardActionButtonLayout, mediaCardActionButtonLayout2};
        $VALUES = mediaCardActionButtonLayoutArr;
        EnumEntriesKt.enumEntries(mediaCardActionButtonLayoutArr);
    }

    public static MediaCardActionButtonLayout valueOf(String str) {
        return (MediaCardActionButtonLayout) Enum.valueOf(MediaCardActionButtonLayout.class, str);
    }

    public static MediaCardActionButtonLayout[] values() {
        return (MediaCardActionButtonLayout[]) $VALUES.clone();
    }
}
