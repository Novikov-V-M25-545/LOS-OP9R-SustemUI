package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction$Cancel;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.foundation.interaction.PressInteraction$Release;
import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ThumbNode extends Modifier.Node implements LayoutModifierNode {
    public FiniteAnimationSpec animationSpec;
    public boolean checked;
    public float initialOffset;
    public float initialSize;
    public InteractionSource interactionSource;
    public boolean isPressed;
    public Animatable offsetAnim;
    public Animatable sizeAnim;

    /* JADX INFO: renamed from: androidx.compose.material3.ThumbNode$onAttach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.ThumbNode$onAttach$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00191 implements FlowCollector {
            public /* synthetic */ Ref$IntRef $pressCount;
            public /* synthetic */ ThumbNode this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Interaction interaction = (Interaction) obj;
                Ref$IntRef ref$IntRef = this.$pressCount;
                if (interaction instanceof PressInteraction$Press) {
                    ref$IntRef.element++;
                } else if ((interaction instanceof PressInteraction$Release) || (interaction instanceof PressInteraction$Cancel)) {
                    ref$IntRef.element--;
                }
                boolean z = ref$IntRef.element > 0;
                ThumbNode thumbNode = this.this$0;
                if (thumbNode.isPressed != z) {
                    thumbNode.isPressed = z;
                    LayoutModifierNodeKt.invalidateMeasurement(thumbNode);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ThumbNode.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ThumbNode thumbNode = ThumbNode.this;
            SharedFlowImpl sharedFlowImpl = ((MutableInteractionSourceImpl) thumbNode.interactionSource).interactions;
            C00191 c00191 = new C00191();
            c00191.$pressCount = ref$IntRef;
            c00191.this$0 = thumbNode;
            VarHandle.storeStoreFence();
            this.label = 1;
            sharedFlowImpl.collect(c00191, this);
            return coroutineSingletons;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float fMo58toPx0680j_4 = measureScope.mo58toPx0680j_4(this.isPressed ? SwitchTokens.PressedHandleWidth : ((measurable.maxIntrinsicHeight(Constraints.m726getMaxWidthimpl(j)) != 0 && measurable.maxIntrinsicWidth(Constraints.m725getMaxHeightimpl(j)) != 0) || this.checked) ? SwitchKt.ThumbDiameter : SwitchKt.UncheckedThumbDiameter);
        Animatable animatable = this.sizeAnim;
        int iFloatValue = (int) (animatable != null ? ((Number) animatable.internalState.value$delegate.getValue()).floatValue() : fMo58toPx0680j_4);
        if (!((iFloatValue >= 0) & (iFloatValue >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.createConstraints(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fMo58toPx0680j_42 = measureScope.mo58toPx0680j_4(Dp.m739constructorimpl(Dp.m739constructorimpl(SwitchKt.SwitchHeight - measureScope.mo54toDpu2uoSUM(fMo58toPx0680j_4)) / 2.0f));
        float fMo58toPx0680j_43 = measureScope.mo58toPx0680j_4(Dp.m739constructorimpl(Dp.m739constructorimpl(SwitchKt.SwitchWidth - SwitchKt.ThumbDiameter) - SwitchKt.ThumbPadding));
        boolean z = this.isPressed;
        if (z && this.checked) {
            fMo58toPx0680j_42 = fMo58toPx0680j_43 - measureScope.mo58toPx0680j_4(SwitchTokens.TrackOutlineWidth);
        } else if (z && !this.checked) {
            fMo58toPx0680j_42 = measureScope.mo58toPx0680j_4(SwitchTokens.TrackOutlineWidth);
        } else if (this.checked) {
            fMo58toPx0680j_42 = fMo58toPx0680j_43;
        }
        Animatable animatable2 = this.sizeAnim;
        if (!Intrinsics.areEqual(animatable2 != null ? (Float) animatable2.targetValue$delegate.getValue() : null, fMo58toPx0680j_4)) {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new ThumbNode$measure$1(this, fMo58toPx0680j_4, null), 3);
        }
        Animatable animatable3 = this.offsetAnim;
        if (!Intrinsics.areEqual(animatable3 != null ? (Float) animatable3.targetValue$delegate.getValue() : null, fMo58toPx0680j_42)) {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new ThumbNode$measure$2(this, fMo58toPx0680j_42, null), 3);
        }
        if (Float.isNaN(this.initialSize) && Float.isNaN(this.initialOffset)) {
            this.initialSize = fMo58toPx0680j_4;
            this.initialOffset = fMo58toPx0680j_42;
        }
        ThumbNode$$ExternalSyntheticLambda0 thumbNode$$ExternalSyntheticLambda0 = new ThumbNode$$ExternalSyntheticLambda0();
        thumbNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        thumbNode$$ExternalSyntheticLambda0.f$1 = this;
        thumbNode$$ExternalSyntheticLambda0.f$2 = fMo58toPx0680j_42;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iFloatValue, iFloatValue, null, thumbNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
    }
}
