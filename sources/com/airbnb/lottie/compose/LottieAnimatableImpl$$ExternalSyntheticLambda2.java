package com.airbnb.lottie.compose;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.airbnb.lottie.LottieComposition;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieAnimatableImpl$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieAnimatableImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LottieAnimatableImpl lottieAnimatableImpl = this.f$0;
        switch (i) {
            case 0:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = lottieAnimatableImpl.speed$delegate;
                return Float.valueOf((((Boolean) lottieAnimatableImpl.reverseOnRepeat$delegate.getValue()).booleanValue() && lottieAnimatableImpl.getIteration() % 2 == 0) ? -((Number) parcelableSnapshotMutableState.getValue()).floatValue() : ((Number) parcelableSnapshotMutableState.getValue()).floatValue());
            case 1:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = lottieAnimatableImpl.clipSpec$delegate;
                LottieComposition lottieComposition = (LottieComposition) lottieAnimatableImpl.composition$delegate.getValue();
                float maxProgress$external__lottie__android_common__lottie_compose = 0.0f;
                if (lottieComposition != null) {
                    if (((Number) lottieAnimatableImpl.speed$delegate.getValue()).floatValue() < 0.0f) {
                        LottieClipSpec lottieClipSpec = (LottieClipSpec) parcelableSnapshotMutableState2.getValue();
                        if (lottieClipSpec != null) {
                            maxProgress$external__lottie__android_common__lottie_compose = lottieClipSpec.getMinProgress$external__lottie__android_common__lottie_compose(lottieComposition);
                        }
                    } else {
                        LottieClipSpec lottieClipSpec2 = (LottieClipSpec) parcelableSnapshotMutableState2.getValue();
                        maxProgress$external__lottie__android_common__lottie_compose = lottieClipSpec2 != null ? lottieClipSpec2.getMaxProgress$external__lottie__android_common__lottie_compose(lottieComposition) : 1.0f;
                    }
                }
                return Float.valueOf(maxProgress$external__lottie__android_common__lottie_compose);
            default:
                return Boolean.valueOf(lottieAnimatableImpl.getIteration() == ((Number) lottieAnimatableImpl.iterations$delegate.getValue()).intValue() && ((Number) lottieAnimatableImpl.progress$delegate.getValue()).floatValue() == ((Number) lottieAnimatableImpl.endProgress$delegate.getValue()).floatValue());
        }
    }
}
