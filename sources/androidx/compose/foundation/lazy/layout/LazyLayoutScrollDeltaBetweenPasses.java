package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutScrollDeltaBetweenPasses {
    public AnimationState _scrollDeltaBetweenPasses;
    public StandaloneCoroutine job;

    public LazyLayoutScrollDeltaBetweenPasses() {
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        Float fValueOf = Float.valueOf(0.0f);
        this._scrollDeltaBetweenPasses = new AnimationState(twoWayConverterImpl, fValueOf, (AnimationVector) twoWayConverterImpl.convertToVector.invoke(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final void updateScrollDeltaForApproach$foundation(float f, Density density, CoroutineScope coroutineScope) {
        if (f <= density.mo58toPx0680j_4(LazyLayoutScrollDeltaBetweenPassesKt.DeltaThresholdForScrollAnimation)) {
            return;
        }
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            float fFloatValue = ((Number) this._scrollDeltaBetweenPasses.value$delegate.getValue()).floatValue();
            StandaloneCoroutine standaloneCoroutine = this.job;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            AnimationState animationState = this._scrollDeltaBetweenPasses;
            if (animationState.isRunning) {
                this._scrollDeltaBetweenPasses = AnimationStateKt.copy$default(animationState, fFloatValue - f, 0.0f, 30);
            } else {
                this._scrollDeltaBetweenPasses = new AnimationState(VectorConvertersKt.FloatToVector, Float.valueOf(-f), null, 60);
            }
            this.job = BuildersKt.launch$default(coroutineScope, null, null, new LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1(this, null), 3);
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        } catch (Throwable th) {
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
