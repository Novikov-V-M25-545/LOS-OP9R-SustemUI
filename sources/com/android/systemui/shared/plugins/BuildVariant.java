package com.android.systemui.shared.plugins;

import android.os.Build;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BuildVariant {
    public static final /* synthetic */ BuildVariant[] $VALUES;
    public static final BuildVariant CURRENT;
    public static final Companion Companion;
    public static final BuildVariant Eng;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    static {
        BuildVariant buildVariant = new BuildVariant("Eng", 0);
        Eng = buildVariant;
        BuildVariant buildVariant2 = new BuildVariant("UserDebug", 1);
        BuildVariant buildVariant3 = new BuildVariant("User", 2);
        BuildVariant[] buildVariantArr = {buildVariant, buildVariant2, buildVariant3};
        $VALUES = buildVariantArr;
        EnumEntriesKt.enumEntries(buildVariantArr);
        Companion = new Companion();
        CURRENT = Build.IS_ENG ? buildVariant : Build.IS_USERDEBUG ? buildVariant2 : buildVariant3;
    }

    public static BuildVariant valueOf(String str) {
        return (BuildVariant) Enum.valueOf(BuildVariant.class, str);
    }

    public static BuildVariant[] values() {
        return (BuildVariant[]) $VALUES.clone();
    }
}
