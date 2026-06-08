package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.qs.panels.ui.compose.selection.QSDragAnchor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt__ArraysJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnchoredDraggableKt {
    public static final AnchoredDraggableKt$$ExternalSyntheticLambda0 AlwaysDrag = new AnchoredDraggableKt$$ExternalSyntheticLambda0(0);
    public static final AnchoredDraggableKt$$ExternalSyntheticLambda0 GetOrNan = new AnchoredDraggableKt$$ExternalSyntheticLambda0(1);
    public static final DecayAnimationSpecImpl NoOpDecayAnimationSpec;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(4, (Continuation) obj4);
            anonymousClass2.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
            anonymousClass2.L$1 = (DefaultDraggableAnchors) obj2;
            anonymousClass2.L$2 = obj3;
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) this.L$0;
            float fPositionOf = ((DefaultDraggableAnchors) this.L$1).positionOf(this.L$2);
            if (!Float.isNaN(fPositionOf)) {
                anchoredDraggableState$anchoredDragScope$1.dragTo(fPositionOf, 0.0f);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        Dp.m739constructorimpl(125);
        AnchoredDraggableKt$NoOpDecayAnimationSpec$1 anchoredDraggableKt$NoOpDecayAnimationSpec$1 = new AnchoredDraggableKt$NoOpDecayAnimationSpec$1();
        DecayAnimationSpecImpl decayAnimationSpecImpl = new DecayAnimationSpecImpl();
        decayAnimationSpecImpl.floatDecaySpec = anchoredDraggableKt$NoOpDecayAnimationSpec$1;
        VarHandle.storeStoreFence();
        NoOpDecayAnimationSpec = decayAnimationSpecImpl;
    }

    public static final DefaultDraggableAnchors DraggableAnchors(Function1 function1) {
        DraggableAnchorsConfig draggableAnchorsConfig = new DraggableAnchorsConfig();
        draggableAnchorsConfig.keys = new ArrayList();
        float[] fArr = new float[5];
        for (int i = 0; i < 5; i++) {
            fArr[i] = Float.NaN;
        }
        draggableAnchorsConfig.positions = fArr;
        VarHandle.storeStoreFence();
        function1.invoke(draggableAnchorsConfig);
        List list = draggableAnchorsConfig.keys;
        float[] fArr2 = draggableAnchorsConfig.positions;
        int size = ((ArrayList) list).size();
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(size, fArr2.length);
        return new DefaultDraggableAnchors(list, Arrays.copyOfRange(fArr2, 0, size));
    }

    public static final Object access$animateTo(AnchoredDraggableState anchoredDraggableState, float f, AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1, DefaultDraggableAnchors defaultDraggableAnchors, Object obj, AnimationSpec animationSpec, SuspendLambda suspendLambda) {
        float fPositionOf = defaultDraggableAnchors.positionOf(obj);
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = Float.isNaN(anchoredDraggableState.offset$delegate.getFloatValue()) ? 0.0f : anchoredDraggableState.offset$delegate.getFloatValue();
        if (!Float.isNaN(fPositionOf)) {
            float f2 = ref$FloatRef.element;
            if (f2 != fPositionOf) {
                AnchoredDraggableKt$$ExternalSyntheticLambda3 anchoredDraggableKt$$ExternalSyntheticLambda3 = new AnchoredDraggableKt$$ExternalSyntheticLambda3();
                anchoredDraggableKt$$ExternalSyntheticLambda3.f$0 = anchoredDraggableState$anchoredDragScope$1;
                anchoredDraggableKt$$ExternalSyntheticLambda3.f$1 = ref$FloatRef;
                VarHandle.storeStoreFence();
                Object objAnimate = SuspendAnimationKt.animate(f2, fPositionOf, f, animationSpec, anchoredDraggableKt$$ExternalSyntheticLambda3, suspendLambda);
                if (objAnimate == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objAnimate;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$restartable(kotlin.jvm.functions.Function0 r4, kotlin.jvm.functions.Function2 r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2 r6 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            r0.label = r3     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L41
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableKt.access$restartable(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static Modifier anchoredDraggable$default(Modifier modifier, AnchoredDraggableState anchoredDraggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, SnapFlingBehavior snapFlingBehavior, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            mutableInteractionSource = null;
        }
        if ((i & 32) != 0) {
            snapFlingBehavior = null;
        }
        AnchoredDraggableElement anchoredDraggableElement = new AnchoredDraggableElement();
        anchoredDraggableElement.state = anchoredDraggableState;
        anchoredDraggableElement.orientation = orientation;
        anchoredDraggableElement.enabled = z;
        anchoredDraggableElement.interactionSource = mutableInteractionSource;
        anchoredDraggableElement.flingBehavior = snapFlingBehavior;
        VarHandle.storeStoreFence();
        return modifier.then(anchoredDraggableElement);
    }

    public static final SnapFlingBehavior anchoredDraggableFlingBehavior(AnchoredDraggableState anchoredDraggableState, Density density, Function1 function1, AnimationSpec animationSpec) {
        AnchoredDraggableKt$$ExternalSyntheticLambda2 anchoredDraggableKt$$ExternalSyntheticLambda2 = new AnchoredDraggableKt$$ExternalSyntheticLambda2();
        anchoredDraggableKt$$ExternalSyntheticLambda2.f$0 = density;
        VarHandle.storeStoreFence();
        AnchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1 anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1 = new AnchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1();
        anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1.$state = anchoredDraggableState;
        anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1.$positionalThreshold = function1;
        anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1.$velocityThreshold = anchoredDraggableKt$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        return SnapFlingBehaviorKt.snapFlingBehavior(anchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1, NoOpDecayAnimationSpec, animationSpec);
    }

    public static Object animateTo$default(AnchoredDraggableState anchoredDraggableState, QSDragAnchor qSDragAnchor, SuspendLambda suspendLambda) {
        anchoredDraggableState.getClass();
        Object objAnchoredDrag = anchoredDraggableState.anchoredDrag(qSDragAnchor, MutatePriority.Default, new AnchoredDraggableKt$animateTo$4(anchoredDraggableState, AnchoredDraggableDefaults.SnapAnimationSpec, null), suspendLambda);
        return objAnchoredDrag == CoroutineSingletons.COROUTINE_SUSPENDED ? objAnchoredDrag : Unit.INSTANCE;
    }

    public static final Object snapTo(AnchoredDraggableState anchoredDraggableState, Object obj, SuspendLambda suspendLambda) {
        Object objAnchoredDrag = anchoredDraggableState.anchoredDrag(obj, MutatePriority.Default, new AnonymousClass2(4, null), suspendLambda);
        return objAnchoredDrag == CoroutineSingletons.COROUTINE_SUSPENDED ? objAnchoredDrag : Unit.INSTANCE;
    }
}
