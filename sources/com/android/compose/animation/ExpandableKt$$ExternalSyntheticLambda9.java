package com.android.compose.animation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableControllerImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ExpandableKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ExpandableControllerImpl expandableControllerImpl = this.f$0;
                GraphicsLayer graphicsLayer = (GraphicsLayer) this.f$1;
                Modifier.Companion companion = Modifier.Companion;
                DrawExpandableInOverlayElement drawExpandableInOverlayElement = new DrawExpandableInOverlayElement();
                drawExpandableInOverlayElement.overlayComposeView = (ComposeView) obj;
                drawExpandableInOverlayElement.controller = expandableControllerImpl;
                drawExpandableInOverlayElement.contentGraphicsLayer = graphicsLayer;
                VarHandle.storeStoreFence();
                companion.getClass();
                return drawExpandableInOverlayElement;
            default:
                ExpandableControllerImpl expandableControllerImpl2 = this.f$0;
                Function0 function0 = (Function0) this.f$1;
                ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                TransitionAnimator.State state = (TransitionAnimator.State) expandableControllerImpl2.animatorState$delegate.getValue();
                if (state != null && state.visible) {
                    LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                    ExpandableKt.m823drawBackgroundHilfTbk(contentDrawScope, state, ((Color) function0.invoke()).value, expandableControllerImpl2.borderStroke, layoutNodeDrawScope.canvasDrawScope.mo504getSizeNHjbRc());
                    layoutNodeDrawScope.drawContent();
                }
                return Unit.INSTANCE;
        }
    }
}
