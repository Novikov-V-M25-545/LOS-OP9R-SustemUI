package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Transition$animateTo$1$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Transition f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Transition transition = this.f$0;
        float f = this.f$1;
        long jLongValue = ((Long) obj).longValue();
        boolean zIsSeeking = transition.isSeeking();
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = transition.startTimeNanos$delegate;
        if (!zIsSeeking) {
            if (parcelableSnapshotMutableLongState.getLongValue() == Long.MIN_VALUE) {
                parcelableSnapshotMutableLongState.setLongValue(jLongValue);
                transition.transitionState.isRunning$delegate.setValue(Boolean.TRUE);
            }
            long longValue = jLongValue - parcelableSnapshotMutableLongState.getLongValue();
            if (f != 0.0f) {
                longValue = MathKt.roundToLong(longValue / ((double) f));
            }
            if (transition.parentTransition == null) {
                transition._playTimeNanos$delegate.setLongValue(longValue);
            }
            transition.onFrame$animation_core_release(longValue, f == 0.0f);
        }
        return Unit.INSTANCE;
    }
}
