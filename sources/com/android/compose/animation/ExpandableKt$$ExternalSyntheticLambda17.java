package com.android.compose.animation;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda17 implements Function1 {
    public /* synthetic */ ExpandableControllerImpl f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExpandableControllerImpl expandableControllerImpl = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        if (((TransitionAnimator.State) expandableControllerImpl.animatorState$delegate.getValue()) != null) {
            float fMin = Math.min(f == 0.0f ? 1.0f : r0.getWidth() / f, f2 != 0.0f ? r0.getHeight() / f2 : 1.0f);
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            long jMo503getCenterF1C5BW0 = layoutNodeDrawScope.canvasDrawScope.mo503getCenterF1C5BW0();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = layoutNodeDrawScope.canvasDrawScope.drawContext;
            long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                canvasDrawScope$drawContext$1.transform.m490scale0AR0LA0(fMin, fMin, jMo503getCenterF1C5BW0);
                layoutNodeDrawScope.drawContent();
            } finally {
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
            }
        }
        return Unit.INSTANCE;
    }
}
