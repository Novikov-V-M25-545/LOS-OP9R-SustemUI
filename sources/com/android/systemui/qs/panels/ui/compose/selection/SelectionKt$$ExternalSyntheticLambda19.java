package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ AndroidPath f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        AndroidPath androidPath = this.f$1;
        State state = this.f$2;
        State state2 = this.f$3;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        Rect rectM395Recttz77jQw = RectKt.m395Recttz77jQw(Offset.m383minusMKHz9U(((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.mo503getCenterF1C5BW0(), SizeKt.m405getCenteruvyYCjk(((Size) state.getValue()).packedValue)), ((Size) state.getValue()).packedValue);
        DrawScope.m500drawRoundRectuAw5IA$default(contentDrawScope, ((Color) state2.getValue()).value, rectM395Recttz77jQw.m393getTopLeftF1C5BW0(), rectM395Recttz77jQw.m392getSizeNHjbRc(), j, null, 0.0f, 240);
        androidPath.reset();
        AndroidPath.addRoundRect$default(androidPath, RoundRectKt.m397RoundRectsniSvfs(rectM395Recttz77jQw, j));
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = ((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.drawContext;
        long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            canvasDrawScope$drawContext$1.transform.m487clipPathmtrdDE(androidPath);
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
            throw th;
        }
    }
}
