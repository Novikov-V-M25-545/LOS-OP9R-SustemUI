package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ BatteryGlyph f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Stroke f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        long j;
        AndroidPath path;
        BatteryGlyph batteryGlyph = this.f$0;
        Function0 function0 = this.f$1;
        Stroke stroke = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        float fMin = Math.min(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) / batteryGlyph.getWidth(), Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) / batteryGlyph.getHeight());
        BatteryColors batteryColors = (BatteryColors) function0.invoke();
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.transform.m490scale0AR0LA0(fMin, fMin, 0L);
            DrawScope.m496drawPathLG529CI$default(drawScope, batteryGlyph.getPath(), Color.Black, stroke, 20);
            path = batteryGlyph.getPath();
            j = jM485getSizeNHjbRc;
        } catch (Throwable th) {
            th = th;
            j = jM485getSizeNHjbRc;
        }
        try {
            DrawScope.m496drawPathLG529CI$default(drawScope, path, batteryColors.mo2583getAttribution0d7_KjU(), null, 60);
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j);
            throw th;
        }
    }
}
