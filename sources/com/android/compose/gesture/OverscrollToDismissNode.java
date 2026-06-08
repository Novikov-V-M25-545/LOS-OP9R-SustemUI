package com.android.compose.gesture;

import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.MotionScheme;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.compose.gesture.NestedDraggable;
import com.android.mechanics.DistanceGestureContext;
import com.android.mechanics.MotionValue;
import com.android.mechanics.debug.DebugMotionValueNode;
import com.android.mechanics.effects.MagneticDetach;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.builder.ComposeMotionBuilderContext;
import com.android.mechanics.spec.builder.MaterialSprings;
import com.android.mechanics.spring.MaterialSpringParametersKt;
import com.android.mechanics.spring.SpringParametersKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OverscrollToDismissNode extends DelegatingNode implements LayoutModifierNode, CompositionLocalConsumerModifierNode, ObserverModifierNode, NestedDraggable, NestedDraggable.Controller {
    public int contentBoxWidth;
    public NestedDraggableRootNode delegateNode;
    public ParcelableSnapshotMutableState dragState$delegate;
    public DistanceGestureContext gestureContext;
    public ComposeMotionBuilderContext motionBuilderContext;
    public MotionValue motionValue;
    public Job motionValueJob;
    public Function0 onDismissed;
    public float overscrollSign;
    public static final SemanticKey isDismissedState = new SemanticKey(new Object(), "isDismissed");
    public static final float AbortVelocity = Dp.m739constructorimpl(100);
    public static final long SnapBackSpring = SpringParametersKt.SpringParameters(550.0f, 0.95f);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DragState {
        public static final /* synthetic */ DragState[] $VALUES;
        public static final DragState Dismissed;
        public static final DragState Dragging;
        public static final DragState Idle;

        static {
            DragState dragState = new DragState("Idle", 0);
            Idle = dragState;
            DragState dragState2 = new DragState("Dragging", 1);
            Dragging = dragState2;
            DragState dragState3 = new DragState("Dismissed", 2);
            Dismissed = dragState3;
            DragState[] dragStateArr = {dragState, dragState2, dragState3};
            $VALUES = dragStateArr;
            EnumEntriesKt.enumEntries(dragStateArr);
        }

        public static DragState valueOf(String str) {
            return (DragState) Enum.valueOf(DragState.class, str);
        }

        public static DragState[] values() {
            return (DragState[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.compose.gesture.OverscrollToDismissNode$onAttach$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends PropertyReference0Impl {
        @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
        public final Object get() {
            return ((State) this.receiver).getValue();
        }
    }

    /* JADX INFO: renamed from: com.android.compose.gesture.OverscrollToDismissNode$onAttach$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OverscrollToDismissNode.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OverscrollToDismissNode overscrollToDismissNode = OverscrollToDismissNode.this;
                this.label = 1;
                if (OverscrollToDismissNode.access$keepRunningUntilDismissed(overscrollToDismissNode, this) == coroutineSingletons) {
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
    public static final java.lang.Object access$keepRunningUntilDismissed(com.android.compose.gesture.OverscrollToDismissNode r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1 r0 = (com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1 r0 = new com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.mechanics.MotionValue r6 = r5.motionValue
            if (r6 != 0) goto L3a
            r6 = 0
        L3a:
            com.android.compose.gesture.OverscrollToDismissNode$$ExternalSyntheticLambda4 r2 = new com.android.compose.gesture.OverscrollToDismissNode$$ExternalSyntheticLambda4
            r4 = 0
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = r6.keepRunningWhile(r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            kotlin.jvm.functions.Function0 r5 = r5.onDismissed
            r5.invoke()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.OverscrollToDismissNode.access$keepRunningUntilDismissed(com.android.compose.gesture.OverscrollToDismissNode, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final boolean getAutoStopNestedDrags() {
        return true;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        this.contentBoxWidth = placeableMo549measureBRTryo0.getMeasuredWidth();
        int measuredWidth = placeableMo549measureBRTryo0.getMeasuredWidth();
        int measuredHeight = placeableMo549measureBRTryo0.getMeasuredHeight();
        OverscrollToDismissNode$$ExternalSyntheticLambda0 overscrollToDismissNode$$ExternalSyntheticLambda0 = new OverscrollToDismissNode$$ExternalSyntheticLambda0();
        overscrollToDismissNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        overscrollToDismissNode$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, overscrollToDismissNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        MotionScheme motionScheme = (MotionScheme) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, MaterialThemeKt._localMotionScheme);
        Density density = (Density) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalDensity());
        ComposeMotionBuilderContext composeMotionBuilderContext = new ComposeMotionBuilderContext();
        composeMotionBuilderContext.$$delegate_0 = density;
        composeMotionBuilderContext.spatial = new MaterialSprings(MaterialSpringParametersKt.SpringParameters(motionScheme.defaultSpatialSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.fastSpatialSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.slowSpatialSpec()), 1.0f);
        composeMotionBuilderContext.effects = new MaterialSprings(MaterialSpringParametersKt.SpringParameters(motionScheme.defaultEffectsSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.fastEffectsSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.slowEffectsSpec()), 0.01f);
        VarHandle.storeStoreFence();
        this.motionBuilderContext = composeMotionBuilderContext;
        OverscrollToDismissNode$$ExternalSyntheticLambda1 overscrollToDismissNode$$ExternalSyntheticLambda1 = new OverscrollToDismissNode$$ExternalSyntheticLambda1(0);
        overscrollToDismissNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DerivedSnapshotState derivedSnapshotStateDerivedStateOf = SnapshotStateKt.derivedStateOf(overscrollToDismissNode$$ExternalSyntheticLambda1);
        OverscrollToDismissNode$$ExternalSyntheticLambda1 overscrollToDismissNode$$ExternalSyntheticLambda12 = new OverscrollToDismissNode$$ExternalSyntheticLambda1(1);
        overscrollToDismissNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        MotionValue motionValue = new MotionValue(overscrollToDismissNode$$ExternalSyntheticLambda12, this.gestureContext, new AnonymousClass2(derivedSnapshotStateDerivedStateOf, State.class, "value", "getValue()Ljava/lang/Object;", 0), null, 0.0f, 56);
        this.motionValue = motionValue;
        DebugMotionValueNode debugMotionValueNode = new DebugMotionValueNode();
        debugMotionValueNode.motionValue = motionValue;
        delegate(debugMotionValueNode);
        onObservedReadsChanged();
        this.motionValueJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass3(null), 3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        Job job = this.motionValueJob;
        if (job != null) {
            job.cancel(null);
        }
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final float onDrag(float f) {
        DistanceGestureContext distanceGestureContext = this.gestureContext;
        float floatValue = distanceGestureContext._dragOffset$delegate.getFloatValue();
        float floatValue2 = (f * this.overscrollSign) + distanceGestureContext._dragOffset$delegate.getFloatValue();
        if (floatValue2 < 0.0f) {
            floatValue2 = 0.0f;
        }
        distanceGestureContext.setDragOffset(floatValue2);
        return (floatValue2 - floatValue) * this.overscrollSign;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    /* JADX INFO: renamed from: onDragStarted-w4f02Oo */
    public final NestedDraggable.Controller mo829onDragStartedw4f02Oo(long j, float f, int i, PointerType pointerType) {
        this.overscrollSign = f;
        DistanceGestureContext distanceGestureContext = this.gestureContext;
        MotionValue motionValue = this.motionValue;
        if (motionValue == null) {
            motionValue = null;
        }
        float computedOutput = motionValue.impl.getComputedOutput();
        InputDirection inputDirection = InputDirection.Max;
        distanceGestureContext.setDragOffset(computedOutput);
        distanceGestureContext.direction$delegate.setValue(inputDirection);
        distanceGestureContext.setFurthestDragOffset(computedOutput);
        this.dragState$delegate.setValue(DragState.Dragging);
        return this;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final Object onDragStopped(float f, Function1 function1, SuspendLambda suspendLambda) {
        MotionValue motionValue = this.motionValue;
        if (motionValue == null) {
            motionValue = null;
        }
        MagneticDetach.State state = (MagneticDetach.State) motionValue.impl.computedSemanticState(MagneticDetach.Defaults.AttachDetachState);
        this.dragState$delegate.setValue((state == MagneticDetach.State.Attached || (state == MagneticDetach.State.Detached && ((Math.abs(f) > DelegatableNodeKt.requireLayoutNode(this).density.mo58toPx0680j_4(AbortVelocity) ? 1 : (Math.abs(f) == DelegatableNodeKt.requireLayoutNode(this).density.mo58toPx0680j_4(AbortVelocity) ? 0 : -1)) > 0 && (Math.signum(f) > this.overscrollSign ? 1 : (Math.signum(f) == this.overscrollSign ? 0 : -1)) != 0))) ? DragState.Idle : DragState.Dismissed);
        return new Float(f);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        OverscrollToDismissNode$$ExternalSyntheticLambda1 overscrollToDismissNode$$ExternalSyntheticLambda1 = new OverscrollToDismissNode$$ExternalSyntheticLambda1(2);
        overscrollToDismissNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, overscrollToDismissNode$$ExternalSyntheticLambda1);
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPreScroll(float f) {
        MotionValue motionValue = this.motionValue;
        if (motionValue == null) {
            motionValue = null;
        }
        Boolean bool = (Boolean) motionValue.impl.computedSemanticState(isDismissedState);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
