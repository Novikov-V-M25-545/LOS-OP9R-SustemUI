package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GradientType {
    public static final /* synthetic */ GradientType[] $VALUES;
    public static final GradientType LINEAR;
    public static final GradientType RADIAL;

    static {
        GradientType gradientType = new GradientType("LINEAR", 0);
        LINEAR = gradientType;
        GradientType gradientType2 = new GradientType("RADIAL", 1);
        RADIAL = gradientType2;
        $VALUES = new GradientType[]{gradientType, gradientType2};
    }

    public static GradientType valueOf(String str) {
        return (GradientType) Enum.valueOf(GradientType.class, str);
    }

    public static GradientType[] values() {
        return (GradientType[]) $VALUES.clone();
    }
}
