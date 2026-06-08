package com.airbnb.lottie.compose;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.airbnb.lottie.LottieComposition;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieAnimatableImpl implements LottieAnimatable {
    public ParcelableSnapshotMutableState clipSpec$delegate;
    public ParcelableSnapshotMutableState composition$delegate;
    public DerivedSnapshotState endProgress$delegate;
    public DerivedSnapshotState frameSpeed$delegate;
    public ParcelableSnapshotMutableState isPlaying$delegate;
    public ParcelableSnapshotMutableState iteration$delegate;
    public ParcelableSnapshotMutableState iterations$delegate;
    public ParcelableSnapshotMutableState lastFrameNanos$delegate;
    public MutatorMutex mutex;
    public ParcelableSnapshotMutableState progress$delegate;
    public ParcelableSnapshotMutableState progressRaw$delegate;
    public ParcelableSnapshotMutableState reverseOnRepeat$delegate;
    public ParcelableSnapshotMutableState speed$delegate;
    public ParcelableSnapshotMutableState useCompositionFrameRate$delegate;

    public final int getIteration() {
        return ((Number) this.iteration$delegate.getValue()).intValue();
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return Float.valueOf(((Number) this.progress$delegate.getValue()).floatValue());
    }

    public final boolean onFrame(int i, long j) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.clipSpec$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.progressRaw$delegate;
        DerivedSnapshotState derivedSnapshotState = this.frameSpeed$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.lastFrameNanos$delegate;
        LottieComposition lottieComposition = (LottieComposition) this.composition$delegate.getValue();
        if (lottieComposition == null) {
            return true;
        }
        long jLongValue = ((Number) parcelableSnapshotMutableState3.getValue()).longValue() == Long.MIN_VALUE ? 0L : j - ((Number) parcelableSnapshotMutableState3.getValue()).longValue();
        parcelableSnapshotMutableState3.setValue(Long.valueOf(j));
        LottieClipSpec lottieClipSpec = (LottieClipSpec) parcelableSnapshotMutableState.getValue();
        float minProgress$external__lottie__android_common__lottie_compose = lottieClipSpec != null ? lottieClipSpec.getMinProgress$external__lottie__android_common__lottie_compose(lottieComposition) : 0.0f;
        LottieClipSpec lottieClipSpec2 = (LottieClipSpec) parcelableSnapshotMutableState.getValue();
        float maxProgress$external__lottie__android_common__lottie_compose = lottieClipSpec2 != null ? lottieClipSpec2.getMaxProgress$external__lottie__android_common__lottie_compose(lottieComposition) : 1.0f;
        float fFloatValue = ((Number) derivedSnapshotState.getValue()).floatValue() * ((jLongValue / ((long) 1000000)) / lottieComposition.getDuration());
        float fFloatValue2 = ((Number) derivedSnapshotState.getValue()).floatValue() < 0.0f ? minProgress$external__lottie__android_common__lottie_compose - (((Number) parcelableSnapshotMutableState2.getValue()).floatValue() + fFloatValue) : (((Number) parcelableSnapshotMutableState2.getValue()).floatValue() + fFloatValue) - maxProgress$external__lottie__android_common__lottie_compose;
        if (fFloatValue2 < 0.0f) {
            updateProgress(RangesKt.coerceIn(((Number) parcelableSnapshotMutableState2.getValue()).floatValue(), minProgress$external__lottie__android_common__lottie_compose, maxProgress$external__lottie__android_common__lottie_compose) + fFloatValue);
            return true;
        }
        float f = maxProgress$external__lottie__android_common__lottie_compose - minProgress$external__lottie__android_common__lottie_compose;
        int i2 = (int) (fFloatValue2 / f);
        int i3 = i2 + 1;
        if (getIteration() + i3 > i) {
            updateProgress(((Number) this.endProgress$delegate.getValue()).floatValue());
            setIteration(i);
            return false;
        }
        setIteration(getIteration() + i3);
        float f2 = fFloatValue2 - (i2 * f);
        updateProgress(((Number) derivedSnapshotState.getValue()).floatValue() < 0.0f ? maxProgress$external__lottie__android_common__lottie_compose - f2 : minProgress$external__lottie__android_common__lottie_compose + f2);
        return true;
    }

    public final void setIteration(int i) {
        this.iteration$delegate.setValue(Integer.valueOf(i));
    }

    public final void updateProgress(float f) {
        LottieComposition lottieComposition;
        this.progressRaw$delegate.setValue(Float.valueOf(f));
        if (((Boolean) this.useCompositionFrameRate$delegate.getValue()).booleanValue() && (lottieComposition = (LottieComposition) this.composition$delegate.getValue()) != null) {
            f -= f % (1 / lottieComposition.frameRate);
        }
        this.progress$delegate.setValue(Float.valueOf(f));
    }
}
