package com.android.wm.shell.shared;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TypefaceUtils$FontFamily {
    public static final /* synthetic */ TypefaceUtils$FontFamily[] $VALUES;
    public static final TypefaceUtils$FontFamily GSF_BODY_MEDIUM;
    public static final TypefaceUtils$FontFamily GSF_BODY_MEDIUM_EMPHASIZED;
    public static final TypefaceUtils$FontFamily GSF_HEADLINE_SMALL_EMPHASIZED;
    public static final TypefaceUtils$FontFamily GSF_LABEL_LARGE;
    public static final TypefaceUtils$FontFamily GSF_LABEL_LARGE_EMPHASIZED;
    public static final TypefaceUtils$FontFamily GSF_TITLE_MEDIUM;
    private final String value;

    static {
        TypefaceUtils$FontFamily typefaceUtils$FontFamily = new TypefaceUtils$FontFamily(0, "GSF_DISPLAY_LARGE", "variable-display-large");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily2 = new TypefaceUtils$FontFamily(1, "GSF_DISPLAY_MEDIUM", "variable-display-medium");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily3 = new TypefaceUtils$FontFamily(2, "GSF_DISPLAY_SMALL", "variable-display-small");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily4 = new TypefaceUtils$FontFamily(3, "GSF_HEADLINE_LARGE", "variable-headline-large");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily5 = new TypefaceUtils$FontFamily(4, "GSF_HEADLINE_MEDIUM", "variable-headline-medium");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily6 = new TypefaceUtils$FontFamily(5, "GSF_HEADLINE_SMALL", "variable-headline-small");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily7 = new TypefaceUtils$FontFamily(6, "GSF_TITLE_LARGE", "variable-title-large");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily8 = new TypefaceUtils$FontFamily(7, "GSF_TITLE_MEDIUM", "variable-title-medium");
        GSF_TITLE_MEDIUM = typefaceUtils$FontFamily8;
        TypefaceUtils$FontFamily typefaceUtils$FontFamily9 = new TypefaceUtils$FontFamily(8, "GSF_TITLE_SMALL", "variable-title-small");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily10 = new TypefaceUtils$FontFamily(9, "GSF_LABEL_LARGE", "variable-label-large");
        GSF_LABEL_LARGE = typefaceUtils$FontFamily10;
        TypefaceUtils$FontFamily typefaceUtils$FontFamily11 = new TypefaceUtils$FontFamily(10, "GSF_LABEL_MEDIUM", "variable-label-medium");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily12 = new TypefaceUtils$FontFamily(11, "GSF_LABEL_SMALL", "variable-label-small");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily13 = new TypefaceUtils$FontFamily(12, "GSF_BODY_LARGE", "variable-body-large");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily14 = new TypefaceUtils$FontFamily(13, "GSF_BODY_MEDIUM", "variable-body-medium");
        GSF_BODY_MEDIUM = typefaceUtils$FontFamily14;
        TypefaceUtils$FontFamily typefaceUtils$FontFamily15 = new TypefaceUtils$FontFamily(14, "GSF_BODY_SMALL", "variable-body-small");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily16 = new TypefaceUtils$FontFamily(15, "GSF_DISPLAY_LARGE_EMPHASIZED", "variable-display-large-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily17 = new TypefaceUtils$FontFamily(16, "GSF_DISPLAY_MEDIUM_EMPHASIZED", "variable-display-medium-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily18 = new TypefaceUtils$FontFamily(17, "GSF_DISPLAY_SMALL_EMPHASIZED", "variable-display-small-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily19 = new TypefaceUtils$FontFamily(18, "GSF_HEADLINE_LARGE_EMPHASIZED", "variable-headline-large-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily20 = new TypefaceUtils$FontFamily(19, "GSF_HEADLINE_MEDIUM_EMPHASIZED", "variable-headline-medium-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily21 = new TypefaceUtils$FontFamily(20, "GSF_HEADLINE_SMALL_EMPHASIZED", "variable-headline-small-emphasized");
        GSF_HEADLINE_SMALL_EMPHASIZED = typefaceUtils$FontFamily21;
        TypefaceUtils$FontFamily typefaceUtils$FontFamily22 = new TypefaceUtils$FontFamily(21, "GSF_TITLE_LARGE_EMPHASIZED", "variable-title-large-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily23 = new TypefaceUtils$FontFamily(22, "GSF_TITLE_MEDIUM_EMPHASIZED", "variable-title-medium-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily24 = new TypefaceUtils$FontFamily(23, "GSF_TITLE_SMALL_EMPHASIZED", "variable-title-small-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily25 = new TypefaceUtils$FontFamily(24, "GSF_LABEL_LARGE_EMPHASIZED", "variable-label-large-emphasized");
        GSF_LABEL_LARGE_EMPHASIZED = typefaceUtils$FontFamily25;
        TypefaceUtils$FontFamily typefaceUtils$FontFamily26 = new TypefaceUtils$FontFamily(25, "GSF_LABEL_MEDIUM_EMPHASIZED", "variable-label-medium-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily27 = new TypefaceUtils$FontFamily(26, "GSF_LABEL_SMALL_EMPHASIZED", "variable-label-small-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily28 = new TypefaceUtils$FontFamily(27, "GSF_BODY_LARGE_EMPHASIZED", "variable-body-large-emphasized");
        TypefaceUtils$FontFamily typefaceUtils$FontFamily29 = new TypefaceUtils$FontFamily(28, "GSF_BODY_MEDIUM_EMPHASIZED", "variable-body-medium-emphasized");
        GSF_BODY_MEDIUM_EMPHASIZED = typefaceUtils$FontFamily29;
        TypefaceUtils$FontFamily[] typefaceUtils$FontFamilyArr = {typefaceUtils$FontFamily, typefaceUtils$FontFamily2, typefaceUtils$FontFamily3, typefaceUtils$FontFamily4, typefaceUtils$FontFamily5, typefaceUtils$FontFamily6, typefaceUtils$FontFamily7, typefaceUtils$FontFamily8, typefaceUtils$FontFamily9, typefaceUtils$FontFamily10, typefaceUtils$FontFamily11, typefaceUtils$FontFamily12, typefaceUtils$FontFamily13, typefaceUtils$FontFamily14, typefaceUtils$FontFamily15, typefaceUtils$FontFamily16, typefaceUtils$FontFamily17, typefaceUtils$FontFamily18, typefaceUtils$FontFamily19, typefaceUtils$FontFamily20, typefaceUtils$FontFamily21, typefaceUtils$FontFamily22, typefaceUtils$FontFamily23, typefaceUtils$FontFamily24, typefaceUtils$FontFamily25, typefaceUtils$FontFamily26, typefaceUtils$FontFamily27, typefaceUtils$FontFamily28, typefaceUtils$FontFamily29, new TypefaceUtils$FontFamily(29, "GSF_BODY_SMALL_EMPHASIZED", "variable-body-small-emphasized")};
        $VALUES = typefaceUtils$FontFamilyArr;
        EnumEntriesKt.enumEntries(typefaceUtils$FontFamilyArr);
    }

    public TypefaceUtils$FontFamily(int i, String str, String str2) {
        this.value = str2;
    }

    public static TypefaceUtils$FontFamily valueOf(String str) {
        return (TypefaceUtils$FontFamily) Enum.valueOf(TypefaceUtils$FontFamily.class, str);
    }

    public static TypefaceUtils$FontFamily[] values() {
        return (TypefaceUtils$FontFamily[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
