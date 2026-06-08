package com.android.systemui.statusbar.notification.row.shared;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageModelProvider$ImageSizeClass {
    public static final /* synthetic */ ImageModelProvider$ImageSizeClass[] $VALUES;
    public static final ImageModelProvider$ImageSizeClass MediumSquare;
    public static final ImageModelProvider$ImageSizeClass SmallSquare;

    static {
        ImageModelProvider$ImageSizeClass imageModelProvider$ImageSizeClass = new ImageModelProvider$ImageSizeClass("SmallSquare", 0);
        SmallSquare = imageModelProvider$ImageSizeClass;
        ImageModelProvider$ImageSizeClass imageModelProvider$ImageSizeClass2 = new ImageModelProvider$ImageSizeClass("MediumSquare", 1);
        MediumSquare = imageModelProvider$ImageSizeClass2;
        ImageModelProvider$ImageSizeClass[] imageModelProvider$ImageSizeClassArr = {imageModelProvider$ImageSizeClass, imageModelProvider$ImageSizeClass2, new ImageModelProvider$ImageSizeClass("LargeWide", 2)};
        $VALUES = imageModelProvider$ImageSizeClassArr;
        EnumEntriesKt.enumEntries(imageModelProvider$ImageSizeClassArr);
    }

    public static ImageModelProvider$ImageSizeClass valueOf(String str) {
        return (ImageModelProvider$ImageSizeClass) Enum.valueOf(ImageModelProvider$ImageSizeClass.class, str);
    }

    public static ImageModelProvider$ImageSizeClass[] values() {
        return (ImageModelProvider$ImageSizeClass[]) $VALUES.clone();
    }
}
