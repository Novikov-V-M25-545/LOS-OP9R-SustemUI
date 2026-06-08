package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyCycleOscillator$WavePoint {
    public final float mOffset;
    public final float mPeriod;
    public final float mPhase;
    public final int mPosition;
    public final float mValue;

    public KeyCycleOscillator$WavePoint(float f, float f2, float f3, float f4, int i) {
        this.mPosition = i;
        this.mValue = f4;
        this.mOffset = f2;
        this.mPeriod = f;
        this.mPhase = f3;
    }
}
