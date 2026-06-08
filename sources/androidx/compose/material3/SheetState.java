package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.AnchoredDraggableState$$ExternalSyntheticLambda0;
import androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1;
import androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$dragScope$1;
import androidx.compose.material3.internal.InternalMutatorMutex;
import androidx.compose.material3.internal.MapDraggableAnchors;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SheetState {
    public AnimationSpec anchoredDraggableMotionSpec = SheetDefaultsKt.BottomSheetAnimationSpec;
    public final AnchoredDraggableState anchoredDraggableState;
    public final Function1 confirmValueChange;
    public FiniteAnimationSpec hideMotionSpec;
    public FiniteAnimationSpec showMotionSpec;

    public SheetState(Function0 function0, Function0 function02, SheetValue sheetValue, Function1 function1) {
        this.confirmValueChange = function1;
        SheetState$$ExternalSyntheticLambda0 sheetState$$ExternalSyntheticLambda0 = new SheetState$$ExternalSyntheticLambda0();
        sheetState$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        SheetState$$ExternalSyntheticLambda1 sheetState$$ExternalSyntheticLambda1 = new SheetState$$ExternalSyntheticLambda1();
        sheetState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        AnchoredDraggableState anchoredDraggableState = new AnchoredDraggableState();
        anchoredDraggableState.positionalThreshold = sheetState$$ExternalSyntheticLambda0;
        anchoredDraggableState.velocityThreshold = function02;
        anchoredDraggableState.animationSpec = sheetState$$ExternalSyntheticLambda1;
        anchoredDraggableState.confirmValueChange = function1;
        InternalMutatorMutex internalMutatorMutex = new InternalMutatorMutex();
        internalMutatorMutex.currentMutator = new AtomicReference(null);
        internalMutatorMutex.mutex = MutexKt.Mutex(false);
        VarHandle.storeStoreFence();
        anchoredDraggableState.dragMutex = internalMutatorMutex;
        AnchoredDraggableState$draggableState$1 anchoredDraggableState$draggableState$1 = new AnchoredDraggableState$draggableState$1();
        anchoredDraggableState$draggableState$1.this$0 = anchoredDraggableState;
        AnchoredDraggableState$draggableState$1$dragScope$1 anchoredDraggableState$draggableState$1$dragScope$1 = new AnchoredDraggableState$draggableState$1$dragScope$1();
        anchoredDraggableState$draggableState$1$dragScope$1.this$0 = anchoredDraggableState;
        VarHandle.storeStoreFence();
        anchoredDraggableState$draggableState$1.dragScope = anchoredDraggableState$draggableState$1$dragScope$1;
        VarHandle.storeStoreFence();
        anchoredDraggableState.draggableState = anchoredDraggableState$draggableState$1;
        anchoredDraggableState.currentValue$delegate = SnapshotStateKt.mutableStateOf$default(sheetValue);
        AnchoredDraggableState$$ExternalSyntheticLambda0 anchoredDraggableState$$ExternalSyntheticLambda0 = new AnchoredDraggableState$$ExternalSyntheticLambda0(0);
        anchoredDraggableState$$ExternalSyntheticLambda0.f$0 = anchoredDraggableState;
        VarHandle.storeStoreFence();
        anchoredDraggableState.targetValue$delegate = SnapshotStateKt.derivedStateOf(anchoredDraggableState$$ExternalSyntheticLambda0);
        AnchoredDraggableState$$ExternalSyntheticLambda0 anchoredDraggableState$$ExternalSyntheticLambda02 = new AnchoredDraggableState$$ExternalSyntheticLambda0(1);
        anchoredDraggableState$$ExternalSyntheticLambda02.f$0 = anchoredDraggableState;
        VarHandle.storeStoreFence();
        anchoredDraggableState.closestValue$delegate = SnapshotStateKt.derivedStateOf(anchoredDraggableState$$ExternalSyntheticLambda02);
        anchoredDraggableState.offset$delegate = new ParcelableSnapshotMutableFloatState(Float.NaN);
        AnchoredDraggableState$$ExternalSyntheticLambda0 anchoredDraggableState$$ExternalSyntheticLambda03 = new AnchoredDraggableState$$ExternalSyntheticLambda0(2);
        anchoredDraggableState$$ExternalSyntheticLambda03.f$0 = anchoredDraggableState;
        VarHandle.storeStoreFence();
        SnapshotStateKt.derivedStateOf(StructuralEqualityPolicy.INSTANCE, anchoredDraggableState$$ExternalSyntheticLambda03);
        anchoredDraggableState.lastVelocity$delegate = new ParcelableSnapshotMutableFloatState(0.0f);
        anchoredDraggableState.dragTarget$delegate = SnapshotStateKt.mutableStateOf$default(null);
        anchoredDraggableState.anchors$delegate = SnapshotStateKt.mutableStateOf$default(new MapDraggableAnchors(MapsKt.emptyMap()));
        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = new AnchoredDraggableState$anchoredDragScope$1();
        anchoredDraggableState$anchoredDragScope$1.this$0 = anchoredDraggableState;
        VarHandle.storeStoreFence();
        anchoredDraggableState.anchoredDragScope = anchoredDraggableState$anchoredDragScope$1;
        VarHandle.storeStoreFence();
        this.anchoredDraggableState = anchoredDraggableState;
        this.showMotionSpec = AnimationSpecKt.snap$default();
        this.hideMotionSpec = AnimationSpecKt.snap$default();
    }

    public static Object animateTo$material3$default(SheetState sheetState, SheetValue sheetValue, FiniteAnimationSpec finiteAnimationSpec, SuspendLambda suspendLambda) {
        Object objAnchoredDrag = sheetState.anchoredDraggableState.anchoredDrag(sheetValue, MutatePriority.Default, new SheetState$animateTo$2(sheetState, sheetState.anchoredDraggableState.lastVelocity$delegate.getFloatValue(), finiteAnimationSpec, null), suspendLambda);
        return objAnchoredDrag == CoroutineSingletons.COROUTINE_SUSPENDED ? objAnchoredDrag : Unit.INSTANCE;
    }

    public final Object expand(SuspendLambda suspendLambda) {
        Object objAnimateTo$material3$default;
        SheetValue sheetValue = SheetValue.Expanded;
        return (((Boolean) this.confirmValueChange.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3$default = animateTo$material3$default(this, sheetValue, this.showMotionSpec, suspendLambda)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objAnimateTo$material3$default : Unit.INSTANCE;
    }

    public final Object hide(SuspendLambda suspendLambda) {
        Object objAnimateTo$material3$default;
        SheetValue sheetValue = SheetValue.Hidden;
        return (((Boolean) this.confirmValueChange.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3$default = animateTo$material3$default(this, sheetValue, this.hideMotionSpec, suspendLambda)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objAnimateTo$material3$default : Unit.INSTANCE;
    }

    public final boolean isVisible() {
        return this.anchoredDraggableState.currentValue$delegate.getValue() != SheetValue.Hidden;
    }

    public final Object partialExpand(SuspendLambda suspendLambda) {
        Object objAnimateTo$material3$default;
        SheetValue sheetValue = SheetValue.PartiallyExpanded;
        return (((Boolean) this.confirmValueChange.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3$default = animateTo$material3$default(this, sheetValue, this.hideMotionSpec, suspendLambda)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objAnimateTo$material3$default : Unit.INSTANCE;
    }

    public final Object show(SuspendLambda suspendLambda) {
        Object objAnimateTo$material3$default;
        MapDraggableAnchors anchors = this.anchoredDraggableState.getAnchors();
        SheetValue sheetValue = SheetValue.PartiallyExpanded;
        if (!anchors.anchors.containsKey(sheetValue)) {
            sheetValue = SheetValue.Expanded;
        }
        return (((Boolean) this.confirmValueChange.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3$default = animateTo$material3$default(this, sheetValue, this.showMotionSpec, suspendLambda)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objAnimateTo$material3$default : Unit.INSTANCE;
    }
}
