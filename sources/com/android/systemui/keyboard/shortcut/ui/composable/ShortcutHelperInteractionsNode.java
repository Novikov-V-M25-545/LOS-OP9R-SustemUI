package com.android.systemui.keyboard.shortcut.ui.composable;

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
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Dp;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperInteractionsNode extends Modifier.Node implements DrawModifierNode {
    public InteractionSource interactionSource;
    public InteractionsConfig interactionsConfig;
    public ParcelableSnapshotMutableState isFocused;
    public ParcelableSnapshotMutableState isHovered;
    public ParcelableSnapshotMutableState isPressed;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperInteractionsNode$onAttach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperInteractionsNode$onAttach$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01421 implements FlowCollector {
            public /* synthetic */ List $focusInteractions;
            public /* synthetic */ List $hoverInteractions;
            public /* synthetic */ List $pressInteractions;
            public /* synthetic */ ShortcutHelperInteractionsNode this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Interaction interaction = (Interaction) obj;
                ShortcutHelperInteractionsNode shortcutHelperInteractionsNode = this.this$0;
                if (interaction instanceof FocusInteraction$Focus) {
                    this.$focusInteractions.add(interaction);
                } else if (interaction instanceof FocusInteraction$Unfocus) {
                    this.$focusInteractions.remove(((FocusInteraction$Unfocus) interaction).focus);
                } else if (interaction instanceof HoverInteraction$Enter) {
                    this.$hoverInteractions.add(interaction);
                } else if (interaction instanceof HoverInteraction$Exit) {
                    this.$hoverInteractions.remove(((HoverInteraction$Exit) interaction).enter);
                } else if (interaction instanceof PressInteraction$Press) {
                    this.$pressInteractions.add(interaction);
                } else if (interaction instanceof PressInteraction$Release) {
                    this.$pressInteractions.remove(((PressInteraction$Release) interaction).press);
                } else if (interaction instanceof PressInteraction$Cancel) {
                    this.$pressInteractions.remove(((PressInteraction$Cancel) interaction).press);
                }
                shortcutHelperInteractionsNode.isHovered.setValue(Boolean.valueOf(!this.$hoverInteractions.isEmpty()));
                shortcutHelperInteractionsNode.isPressed.setValue(Boolean.valueOf(!this.$pressInteractions.isEmpty()));
                shortcutHelperInteractionsNode.isFocused.setValue(Boolean.valueOf(!this.$focusInteractions.isEmpty()));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShortcutHelperInteractionsNode.this.new AnonymousClass1(continuation);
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
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ShortcutHelperInteractionsNode shortcutHelperInteractionsNode = ShortcutHelperInteractionsNode.this;
            SharedFlowImpl sharedFlowImpl = ((MutableInteractionSourceImpl) shortcutHelperInteractionsNode.interactionSource).interactions;
            C01421 c01421 = new C01421();
            c01421.$focusInteractions = arrayList2;
            c01421.$hoverInteractions = arrayList;
            c01421.$pressInteractions = arrayList3;
            c01421.this$0 = shortcutHelperInteractionsNode;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            sharedFlowImpl.collect(c01421, this);
            return coroutineSingletons;
        }
    }

    public static final Rect draw$getRectangleWithPadding(ShortcutHelperInteractionsNode shortcutHelperInteractionsNode, LayoutNodeDrawScope layoutNodeDrawScope, float f, long j) {
        Rect rectM395Recttz77jQw = RectKt.m395Recttz77jQw(0L, j);
        return Float.compare(shortcutHelperInteractionsNode.interactionsConfig.focusOutlinePadding, Dp.m739constructorimpl((float) 0)) > 0 ? rectM395Recttz77jQw.inflate(layoutNodeDrawScope.mo58toPx0680j_4(f)) : rectM395Recttz77jQw.inflate(-layoutNodeDrawScope.mo58toPx0680j_4(Dp.m739constructorimpl(-f)));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        InteractionsConfig interactionsConfig = this.interactionsConfig;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        if (((Boolean) this.isHovered.getValue()).booleanValue()) {
            Rect rectDraw$getRectangleWithPadding = draw$getRectangleWithPadding(this, layoutNodeDrawScope, interactionsConfig.pressedPadding, canvasDrawScope.mo504getSizeNHjbRc());
            long j = interactionsConfig.hoverOverlayColor;
            float f = interactionsConfig.hoverOverlayAlpha;
            float fMo58toPx0680j_4 = layoutNodeDrawScope.mo58toPx0680j_4(interactionsConfig.surfaceCornerRadius);
            DrawScope.m500drawRoundRectuAw5IA$default(layoutNodeDrawScope, j, rectDraw$getRectangleWithPadding.m393getTopLeftF1C5BW0(), rectDraw$getRectangleWithPadding.m392getSizeNHjbRc(), (((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) & 4294967295L), null, f, 208);
        }
        if (((Boolean) this.isPressed.getValue()).booleanValue()) {
            Rect rectDraw$getRectangleWithPadding2 = draw$getRectangleWithPadding(this, layoutNodeDrawScope, interactionsConfig.pressedPadding, canvasDrawScope.mo504getSizeNHjbRc());
            long j2 = interactionsConfig.pressedOverlayColor;
            float f2 = interactionsConfig.pressedOverlayAlpha;
            float fMo58toPx0680j_42 = layoutNodeDrawScope.mo58toPx0680j_4(interactionsConfig.surfaceCornerRadius);
            DrawScope.m500drawRoundRectuAw5IA$default(layoutNodeDrawScope, j2, rectDraw$getRectangleWithPadding2.m393getTopLeftF1C5BW0(), rectDraw$getRectangleWithPadding2.m392getSizeNHjbRc(), (((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) << 32) | (((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) & 4294967295L), null, f2, 208);
        }
        if (((Boolean) this.isFocused.getValue()).booleanValue()) {
            Rect rectDraw$getRectangleWithPadding3 = draw$getRectangleWithPadding(this, layoutNodeDrawScope, interactionsConfig.focusOutlinePadding, canvasDrawScope.mo504getSizeNHjbRc());
            long j3 = interactionsConfig.focusOutlineColor;
            Stroke stroke = new Stroke(layoutNodeDrawScope.mo58toPx0680j_4(interactionsConfig.focusOutlineStrokeWidth), 0.0f, 0, 0, null, 30);
            long jM393getTopLeftF1C5BW0 = rectDraw$getRectangleWithPadding3.m393getTopLeftF1C5BW0();
            long jM392getSizeNHjbRc = rectDraw$getRectangleWithPadding3.m392getSizeNHjbRc();
            float fMo58toPx0680j_43 = layoutNodeDrawScope.mo58toPx0680j_4(interactionsConfig.focusOutlineCornerRadius);
            DrawScope.m500drawRoundRectuAw5IA$default(layoutNodeDrawScope, j3, jM393getTopLeftF1C5BW0, jM392getSizeNHjbRc, (((long) Float.floatToRawIntBits(fMo58toPx0680j_43)) & 4294967295L) | (Float.floatToRawIntBits(fMo58toPx0680j_43) << 32), stroke, 0.0f, 224);
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        CoroutineTracingKt.launchTraced$default(getCoroutineScope(), null, null, null, new AnonymousClass1(null), 7);
    }
}
