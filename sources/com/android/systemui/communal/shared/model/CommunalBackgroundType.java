package com.android.systemui.communal.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalBackgroundType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommunalBackgroundType[] $VALUES;
    public static final CommunalBackgroundType ANIMATED;
    public static final CommunalBackgroundType BLUR;
    private final boolean opaque;
    private final int value;

    static {
        CommunalBackgroundType communalBackgroundType = new CommunalBackgroundType(0, 0, "STATIC", true);
        CommunalBackgroundType communalBackgroundType2 = new CommunalBackgroundType(1, 1, "STATIC_GRADIENT", true);
        CommunalBackgroundType communalBackgroundType3 = new CommunalBackgroundType(2, 2, "ANIMATED", true);
        ANIMATED = communalBackgroundType3;
        CommunalBackgroundType communalBackgroundType4 = new CommunalBackgroundType(3, 3, "NONE", false);
        CommunalBackgroundType communalBackgroundType5 = new CommunalBackgroundType(4, 4, "BLUR", false);
        BLUR = communalBackgroundType5;
        CommunalBackgroundType[] communalBackgroundTypeArr = {communalBackgroundType, communalBackgroundType2, communalBackgroundType3, communalBackgroundType4, communalBackgroundType5, new CommunalBackgroundType(5, 5, "SCRIM", false)};
        $VALUES = communalBackgroundTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(communalBackgroundTypeArr);
    }

    public CommunalBackgroundType(int i, int i2, String str, boolean z) {
        this.value = i2;
        this.opaque = z;
    }

    public static CommunalBackgroundType valueOf(String str) {
        return (CommunalBackgroundType) Enum.valueOf(CommunalBackgroundType.class, str);
    }

    public static CommunalBackgroundType[] values() {
        return (CommunalBackgroundType[]) $VALUES.clone();
    }

    public final boolean getOpaque() {
        return this.opaque;
    }

    public final int getValue() {
        return this.value;
    }
}
