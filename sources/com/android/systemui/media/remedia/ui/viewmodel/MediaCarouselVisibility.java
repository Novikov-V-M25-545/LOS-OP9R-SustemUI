package com.android.systemui.media.remedia.ui.viewmodel;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselVisibility {
    public static final /* synthetic */ MediaCarouselVisibility[] $VALUES;
    public static final MediaCarouselVisibility WhenAnyCardIsActive;
    public static final MediaCarouselVisibility WhenNotEmpty;

    static {
        MediaCarouselVisibility mediaCarouselVisibility = new MediaCarouselVisibility("WhenNotEmpty", 0);
        WhenNotEmpty = mediaCarouselVisibility;
        MediaCarouselVisibility mediaCarouselVisibility2 = new MediaCarouselVisibility("WhenAnyCardIsActive", 1);
        WhenAnyCardIsActive = mediaCarouselVisibility2;
        MediaCarouselVisibility[] mediaCarouselVisibilityArr = {mediaCarouselVisibility, mediaCarouselVisibility2};
        $VALUES = mediaCarouselVisibilityArr;
        EnumEntriesKt.enumEntries(mediaCarouselVisibilityArr);
    }

    public static MediaCarouselVisibility valueOf(String str) {
        return (MediaCarouselVisibility) Enum.valueOf(MediaCarouselVisibility.class, str);
    }

    public static MediaCarouselVisibility[] values() {
        return (MediaCarouselVisibility[]) $VALUES.clone();
    }
}
