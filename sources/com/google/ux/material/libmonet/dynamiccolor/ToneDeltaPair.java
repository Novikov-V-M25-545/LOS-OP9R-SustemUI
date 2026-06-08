package com.google.ux.material.libmonet.dynamiccolor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToneDeltaPair {
    public final DeltaConstraint constraint;
    public final double delta;
    public final TonePolarity polarity;
    public final DynamicColor roleA;
    public final DynamicColor roleB;
    public final boolean stayTogether;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeltaConstraint {
        public static final /* synthetic */ DeltaConstraint[] $VALUES;
        public static final DeltaConstraint EXACT;
        public static final DeltaConstraint FARTHER;

        static {
            DeltaConstraint deltaConstraint = new DeltaConstraint("EXACT", 0);
            EXACT = deltaConstraint;
            DeltaConstraint deltaConstraint2 = new DeltaConstraint("NEARER", 1);
            DeltaConstraint deltaConstraint3 = new DeltaConstraint("FARTHER", 2);
            FARTHER = deltaConstraint3;
            $VALUES = new DeltaConstraint[]{deltaConstraint, deltaConstraint2, deltaConstraint3};
        }

        public static DeltaConstraint valueOf(String str) {
            return (DeltaConstraint) Enum.valueOf(DeltaConstraint.class, str);
        }

        public static DeltaConstraint[] values() {
            return (DeltaConstraint[]) $VALUES.clone();
        }
    }

    public ToneDeltaPair(DynamicColor dynamicColor, DynamicColor dynamicColor2, TonePolarity tonePolarity, boolean z) {
        this.roleA = dynamicColor;
        this.roleB = dynamicColor2;
        this.delta = 10.0d;
        this.polarity = tonePolarity;
        this.stayTogether = z;
        this.constraint = DeltaConstraint.EXACT;
    }

    public ToneDeltaPair(DynamicColor dynamicColor, DynamicColor dynamicColor2, double d, TonePolarity tonePolarity, DeltaConstraint deltaConstraint) {
        this.roleA = dynamicColor;
        this.roleB = dynamicColor2;
        this.delta = d;
        this.polarity = tonePolarity;
        this.stayTogether = true;
        this.constraint = deltaConstraint;
    }
}
