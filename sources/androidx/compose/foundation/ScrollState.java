package androidx.compose.foundation;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.SaverKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollState implements ScrollableState {
    public static final SaverKt.AnonymousClass1 Saver = SaverKt.Saver(new ScrollState$$ExternalSyntheticLambda3(), new ScrollState$$ExternalSyntheticLambda4());
    public float accumulator;
    public final DerivedSnapshotState canScrollBackward$delegate;
    public final DerivedSnapshotState canScrollForward$delegate;
    public final DefaultScrollableState scrollableState;
    public final ParcelableSnapshotMutableIntState value$delegate;
    public final ParcelableSnapshotMutableIntState viewportSize$delegate = new ParcelableSnapshotMutableIntState(0);
    public final MutableInteractionSourceImpl internalInteractionSource = InteractionSourceKt.MutableInteractionSource();
    public ParcelableSnapshotMutableIntState _maxValueState = new ParcelableSnapshotMutableIntState(Integer.MAX_VALUE);

    public ScrollState(int i) {
        this.value$delegate = new ParcelableSnapshotMutableIntState(i);
        ScrollState$$ExternalSyntheticLambda0 scrollState$$ExternalSyntheticLambda0 = new ScrollState$$ExternalSyntheticLambda0();
        scrollState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollableState = ScrollableStateKt.ScrollableState(scrollState$$ExternalSyntheticLambda0);
        ScrollState$$ExternalSyntheticLambda1 scrollState$$ExternalSyntheticLambda1 = new ScrollState$$ExternalSyntheticLambda1(0);
        scrollState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.canScrollForward$delegate = SnapshotStateKt.derivedStateOf(scrollState$$ExternalSyntheticLambda1);
        ScrollState$$ExternalSyntheticLambda1 scrollState$$ExternalSyntheticLambda12 = new ScrollState$$ExternalSyntheticLambda1(1);
        scrollState$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.canScrollBackward$delegate = SnapshotStateKt.derivedStateOf(scrollState$$ExternalSyntheticLambda12);
    }

    public static Object animateScrollTo$default(ScrollState scrollState, int i, SuspendLambda suspendLambda) {
        Object objAnimateScrollBy = ScrollExtensionsKt.animateScrollBy(scrollState, i - scrollState.value$delegate.getIntValue(), new SpringSpec(7, null), suspendLambda);
        return objAnimateScrollBy == CoroutineSingletons.COROUTINE_SUSPENDED ? objAnimateScrollBy : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float dispatchRawDelta(float f) {
        return this.scrollableState.dispatchRawDelta(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objScroll = this.scrollableState.scroll(mutatePriority, function2, continuation);
        return objScroll == CoroutineSingletons.COROUTINE_SUSPENDED ? objScroll : Unit.INSTANCE;
    }
}
