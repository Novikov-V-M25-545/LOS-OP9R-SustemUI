package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AnchoredDraggableState.AnonymousClass2;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableNode extends DragGestureNode {
    public Density density;
    public FlingBehavior flingBehavior;
    public Orientation orientation;
    public FlingBehavior resolvedFlingBehavior;
    public AnchoredDraggableState state;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2 $forEachDelta;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AnchoredDraggableNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, AnchoredDraggableNode anchoredDraggableNode, Continuation continuation) {
            super(3, continuation);
            this.$forEachDelta = function2;
            this.this$0 = anchoredDraggableNode;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$forEachDelta, this.this$0, (Continuation) obj3);
            anonymousClass2.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) this.L$0;
                Function2 function2 = this.$forEachDelta;
                AnchoredDraggableNode anchoredDraggableNode = this.this$0;
                AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 = new AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0();
                anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0.f$0 = anchoredDraggableNode;
                anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0.f$1 = anchoredDraggableState$anchoredDragScope$1;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (function2.invoke(anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$fling(androidx.compose.foundation.gestures.AnchoredDraggableNode r6, float r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1
            if (r0 == 0) goto L16
            r0 = r8
            androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            if (r2 == 0) goto L3d
            r6 = 1
            if (r2 == r6) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.internal.Ref$FloatRef r6 = (kotlin.jvm.internal.Ref$FloatRef) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableState r8 = r6.state
            r8.getClass()
            kotlin.jvm.internal.Ref$FloatRef r8 = new kotlin.jvm.internal.Ref$FloatRef
            r8.<init>()
            r8.element = r7
            androidx.compose.foundation.gestures.AnchoredDraggableState r2 = r6.state
            androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2 r4 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2
            r5 = 0
            r4.<init>(r6, r8, r7, r5)
            r0.L$0 = r8
            r0.label = r3
            androidx.compose.foundation.MutatePriority r6 = androidx.compose.foundation.MutatePriority.Default
            androidx.compose.foundation.MutatorMutex r7 = r2.dragMutex
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2 r3 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2
            r3.<init>(r5, r4)
            java.lang.Object r6 = r7.mutate(r6, r3, r0)
            if (r6 != r1) goto L68
            goto L6a
        L68:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L6a:
            if (r6 != r1) goto L6d
            return r1
        L6d:
            r6 = r8
        L6e:
            float r6 = r6.element
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableNode.access$fling(androidx.compose.foundation.gestures.AnchoredDraggableNode, float, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public final Object drag(Continuation continuation, Function2 function2) {
        AnchoredDraggableState anchoredDraggableState = this.state;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(function2, this, null);
        Object objMutate = anchoredDraggableState.dragMutex.mutate(MutatePriority.Default, anchoredDraggableState.new AnonymousClass2(null, anonymousClass2), (ContinuationImpl) continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objMutate != coroutineSingletons) {
            objMutate = unit;
        }
        return objMutate == coroutineSingletons ? objMutate : unit;
    }

    public final boolean isReverseDirection() {
        return DelegatableNodeKt.requireLayoutNode(this).layoutDirection == LayoutDirection.Rtl && this.orientation == Orientation.Horizontal;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        updateFlingBehavior(this.flingBehavior);
    }

    @Override // androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onDensityChange() {
        onCancelPointerInput();
        if (this.isAttached) {
            Density density = DelegatableNodeKt.requireLayoutNode(this).density;
            Density density2 = this.density;
            if (density2 == null || !density2.equals(density)) {
                this.density = density;
                updateFlingBehavior(this.flingBehavior);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0, reason: not valid java name */
    public final void mo63onDragStoppedTH1AsA0(long j) {
        if (this.isAttached) {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new AnchoredDraggableNode$onDragStopped$1(this, j, null), 3);
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public final boolean startDragImmediately() {
        return this.state.dragTarget$delegate.getValue() != null;
    }

    public final void updateFlingBehavior(FlingBehavior flingBehavior) {
        if (flingBehavior == null) {
            TweenSpec tweenSpec = AnchoredDraggableDefaults.SnapAnimationSpec;
            AnchoredDraggableDefaults$$ExternalSyntheticLambda0 anchoredDraggableDefaults$$ExternalSyntheticLambda0 = AnchoredDraggableDefaults.PositionalThreshold;
            Density density = DelegatableNodeKt.requireLayoutNode(this).density;
            this.density = density;
            flingBehavior = AnchoredDraggableKt.anchoredDraggableFlingBehavior(this.state, density, anchoredDraggableDefaults$$ExternalSyntheticLambda0, tweenSpec);
        }
        this.resolvedFlingBehavior = flingBehavior;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M, reason: not valid java name */
    public final void mo62onDragStartedk4lQ0M(long j) {
    }
}
