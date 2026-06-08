package androidx.compose.foundation.text.selection;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ AndroidImageBitmap f$2;
    public /* synthetic */ BlendModeColorFilter f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        boolean z = this.f$1;
        AndroidImageBitmap androidImageBitmap = this.f$2;
        BlendModeColorFilter blendModeColorFilter = this.f$3;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        if (((Boolean) function0.invoke()).booleanValue()) {
            if (z) {
                long jMo503getCenterF1C5BW0 = canvasDrawScope.mo503getCenterF1C5BW0();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
                long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
                canvasDrawScope$drawContext$1.getCanvas().save();
                try {
                    canvasDrawScope$drawContext$1.transform.m490scale0AR0LA0(-1.0f, 1.0f, jMo503getCenterF1C5BW0);
                    canvasDrawScope.m477drawImagegbVJVH8(androidImageBitmap, blendModeColorFilter);
                } finally {
                    SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
                }
            } else {
                canvasDrawScope.m477drawImagegbVJVH8(androidImageBitmap, blendModeColorFilter);
            }
        }
        return Unit.INSTANCE;
    }
}
