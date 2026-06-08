package androidx.compose.material.ripple;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.DragInteraction$Cancel;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.DragInteraction$Stop;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction$Cancel;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.foundation.interaction.PressInteraction$Release;
import androidx.compose.material3.DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0;
import androidx.compose.material3.DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RippleNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, DrawModifierNode {
    public final boolean bounded;
    public final DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 color;
    public final InteractionSource interactionSource;
    public final float radius;
    public final DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 rippleAlpha;
    public StateLayer stateLayer;
    public float targetRadius;

    /* JADX INFO: renamed from: androidx.compose.material.ripple.RippleNode$onAttach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material.ripple.RippleNode$onAttach$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00171 implements FlowCollector {
            public /* synthetic */ CoroutineScope $$this$launch;
            public /* synthetic */ RippleNode this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Interaction interaction = (Interaction) obj;
                RippleNode rippleNode = this.this$0;
                if (interaction instanceof PressInteraction$Press) {
                    rippleNode.addRipple((PressInteraction$Press) interaction);
                } else if (interaction instanceof PressInteraction$Release) {
                    rippleNode.removeRipple(((PressInteraction$Release) interaction).press);
                } else if (interaction instanceof PressInteraction$Cancel) {
                    rippleNode.removeRipple(((PressInteraction$Cancel) interaction).press);
                } else {
                    CoroutineScope coroutineScope = this.$$this$launch;
                    StateLayer stateLayer = rippleNode.stateLayer;
                    float f = 0.0f;
                    if (stateLayer == null) {
                        boolean z = rippleNode.bounded;
                        DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 = rippleNode.rippleAlpha;
                        stateLayer = new StateLayer();
                        stateLayer.bounded = z;
                        stateLayer.rippleAlpha = delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0;
                        stateLayer.animatedAlpha = AnimatableKt.Animatable(0.0f, 0.01f);
                        stateLayer.interactions = new ArrayList();
                        VarHandle.storeStoreFence();
                        DrawModifierNodeKt.invalidateDraw(rippleNode);
                        rippleNode.stateLayer = stateLayer;
                    }
                    boolean z2 = interaction instanceof HoverInteraction$Enter;
                    if (z2) {
                        stateLayer.interactions.add(interaction);
                    } else if (interaction instanceof HoverInteraction$Exit) {
                        stateLayer.interactions.remove(((HoverInteraction$Exit) interaction).enter);
                    } else if (interaction instanceof FocusInteraction$Focus) {
                        stateLayer.interactions.add(interaction);
                    } else if (interaction instanceof FocusInteraction$Unfocus) {
                        stateLayer.interactions.remove(((FocusInteraction$Unfocus) interaction).focus);
                    } else if (interaction instanceof DragInteraction$Start) {
                        stateLayer.interactions.add(interaction);
                    } else if (interaction instanceof DragInteraction$Stop) {
                        stateLayer.interactions.remove(((DragInteraction$Stop) interaction).start);
                    } else if (interaction instanceof DragInteraction$Cancel) {
                        stateLayer.interactions.remove(((DragInteraction$Cancel) interaction).start);
                    }
                    Interaction interaction2 = (Interaction) CollectionsKt.lastOrNull(stateLayer.interactions);
                    if (!Intrinsics.areEqual(stateLayer.currentInteraction, interaction2)) {
                        if (interaction2 != null) {
                            stateLayer.rippleAlpha.invoke();
                            if (z2) {
                                f = 0.08f;
                            } else if (interaction instanceof FocusInteraction$Focus) {
                                f = 0.1f;
                            } else if (interaction instanceof DragInteraction$Start) {
                                f = 0.16f;
                            }
                            TweenSpec tweenSpec = RippleKt.DefaultTweenSpec;
                            if (!(interaction2 instanceof HoverInteraction$Enter) && ((interaction2 instanceof FocusInteraction$Focus) || (interaction2 instanceof DragInteraction$Start))) {
                                tweenSpec = new TweenSpec(45, 0, EasingKt.LinearEasing);
                            }
                            BuildersKt.launch$default(coroutineScope, null, null, new StateLayer$handleInteraction$1(stateLayer, f, tweenSpec, null), 3);
                        } else {
                            Interaction interaction3 = stateLayer.currentInteraction;
                            TweenSpec tweenSpec2 = RippleKt.DefaultTweenSpec;
                            if (!(interaction3 instanceof HoverInteraction$Enter) && !(interaction3 instanceof FocusInteraction$Focus) && (interaction3 instanceof DragInteraction$Start)) {
                                tweenSpec2 = new TweenSpec(150, 0, EasingKt.LinearEasing);
                            }
                            BuildersKt.launch$default(coroutineScope, null, null, new StateLayer$handleInteraction$2(stateLayer, tweenSpec2, null), 3);
                        }
                        stateLayer.currentInteraction = interaction2;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = RippleNode.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            RippleNode rippleNode = RippleNode.this;
            SharedFlowImpl sharedFlowImpl = ((MutableInteractionSourceImpl) rippleNode.interactionSource).interactions;
            C00171 c00171 = new C00171();
            c00171.this$0 = rippleNode;
            c00171.$$this$launch = coroutineScope;
            VarHandle.storeStoreFence();
            this.label = 1;
            sharedFlowImpl.collect(c00171, this);
            return coroutineSingletons;
        }
    }

    public RippleNode(InteractionSource interactionSource, boolean z, float f, DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1, DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0) {
        this.interactionSource = interactionSource;
        this.bounded = z;
        this.radius = f;
        this.color = delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1;
        this.rippleAlpha = delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0;
    }

    public abstract void addRipple(PressInteraction$Press pressInteraction$Press);

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        float fMo58toPx0680j_4;
        float f = this.radius;
        if (Float.isNaN(f)) {
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            long jMo504getSizeNHjbRc = layoutNodeDrawScope.canvasDrawScope.mo504getSizeNHjbRc();
            float f2 = RippleAnimationKt.BoundedRippleExtraRadius;
            fMo58toPx0680j_4 = Offset.m382getDistanceimpl(OffsetKt.Offset(Size.m402getWidthimpl(jMo504getSizeNHjbRc), Size.m400getHeightimpl(jMo504getSizeNHjbRc))) / 2.0f;
            if (this.bounded) {
                fMo58toPx0680j_4 += layoutNodeDrawScope.mo58toPx0680j_4(RippleAnimationKt.BoundedRippleExtraRadius);
            }
        } else {
            fMo58toPx0680j_4 = ((LayoutNodeDrawScope) contentDrawScope).mo58toPx0680j_4(f);
        }
        this.targetRadius = fMo58toPx0680j_4;
        LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) contentDrawScope;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope2.canvasDrawScope;
        layoutNodeDrawScope2.drawContent();
        StateLayer stateLayer = this.stateLayer;
        if (stateLayer != null) {
            float f3 = this.targetRadius;
            long jMo260invoke0d7_KjU = this.color.mo260invoke0d7_KjU();
            float fFloatValue = ((Number) stateLayer.animatedAlpha.internalState.value$delegate.getValue()).floatValue();
            if (fFloatValue > 0.0f) {
                long jColor = ColorKt.Color(Color.m441getRedimpl(jMo260invoke0d7_KjU), Color.m440getGreenimpl(jMo260invoke0d7_KjU), Color.m438getBlueimpl(jMo260invoke0d7_KjU), fFloatValue, Color.m439getColorSpaceimpl(jMo260invoke0d7_KjU));
                if (stateLayer.bounded) {
                    float fM402getWidthimpl = Size.m402getWidthimpl(canvasDrawScope.mo504getSizeNHjbRc());
                    float fM400getHeightimpl = Size.m400getHeightimpl(canvasDrawScope.mo504getSizeNHjbRc());
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
                    long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
                    canvasDrawScope$drawContext$1.getCanvas().save();
                    canvasDrawScope$drawContext$1.transform.m488clipRectN_I0leg(0.0f, 0.0f, fM402getWidthimpl, fM400getHeightimpl, 1);
                    DrawScope.m492drawCircleVaOC9Bg$default(layoutNodeDrawScope2, jColor, f3, 0L, 0.0f, null, 0, 124);
                    SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
                } else {
                    DrawScope.m492drawCircleVaOC9Bg$default(layoutNodeDrawScope2, jColor, f3, 0L, 0.0f, null, 0, 124);
                }
            }
        }
        drawRipples(layoutNodeDrawScope2);
    }

    public abstract void drawRipples(LayoutNodeDrawScope layoutNodeDrawScope);

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
    }

    public abstract void removeRipple(PressInteraction$Press pressInteraction$Press);
}
