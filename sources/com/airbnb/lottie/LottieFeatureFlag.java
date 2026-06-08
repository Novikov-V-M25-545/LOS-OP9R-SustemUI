package com.airbnb.lottie;

import java.lang.invoke.VarHandle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieFeatureFlag {
    public static final /* synthetic */ LottieFeatureFlag[] $VALUES;
    public static final LottieFeatureFlag MergePathsApi19;
    public int minRequiredSdkVersion;

    /* JADX INFO: Fake field, exist only in values array */
    LottieFeatureFlag EF0;

    static {
        LottieFeatureFlag lottieFeatureFlag = new LottieFeatureFlag("MergePathsApi19", 0);
        lottieFeatureFlag.minRequiredSdkVersion = 19;
        VarHandle.storeStoreFence();
        MergePathsApi19 = lottieFeatureFlag;
        $VALUES = new LottieFeatureFlag[]{lottieFeatureFlag};
    }

    public static LottieFeatureFlag valueOf(String str) {
        return (LottieFeatureFlag) Enum.valueOf(LottieFeatureFlag.class, str);
    }

    public static LottieFeatureFlag[] values() {
        return (LottieFeatureFlag[]) $VALUES.clone();
    }
}
