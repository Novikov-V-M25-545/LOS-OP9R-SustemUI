package androidx.compose.foundation;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.ui.node.DelegatableNode;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WrappedOverscrollEffect implements OverscrollEffect {
    public OffsetOverscrollEffect innerOverscrollEffect;
    public DelegatableNode node;

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    public final Object mo24applyToFlingBMRW4eQ(long j, Function2 function2, ContinuationImpl continuationImpl) {
        Object objMo24applyToFlingBMRW4eQ = this.innerOverscrollEffect.mo24applyToFlingBMRW4eQ(j, function2, continuationImpl);
        return objMo24applyToFlingBMRW4eQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objMo24applyToFlingBMRW4eQ : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    public final long mo25applyToScrollRhakbz0(long j, int i, Function1 function1) {
        return this.innerOverscrollEffect.mo25applyToScrollRhakbz0(j, i, function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WrappedOverscrollEffect) && Intrinsics.areEqual(this.innerOverscrollEffect, ((WrappedOverscrollEffect) obj).innerOverscrollEffect);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final DelegatableNode getNode() {
        return this.node;
    }

    public final int hashCode() {
        return this.innerOverscrollEffect.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(false) * 31, 31, true);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        return this.innerOverscrollEffect.isInProgress();
    }
}
