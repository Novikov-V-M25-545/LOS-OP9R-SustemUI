package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.PathSpec;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ PathSpec f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        Function0 function02 = this.f$1;
        Function0 function03 = this.f$2;
        PathSpec pathSpec = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        BatteryColors batteryColors = (BatteryColors) function0.invoke();
        long jMo2586getFill0d7_KjU = ((Boolean) function02.invoke()).booleanValue() ? batteryColors.mo2586getFill0d7_KjU() : !((Collection) function03.invoke()).isEmpty() ? batteryColors.mo2585getBackgroundWithGlyph0d7_KjU() : batteryColors.mo2584getBackgroundOnly0d7_KjU();
        float fMin = Math.min(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) / pathSpec.viewportWidth, Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) / pathSpec.viewportHeight);
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.transform.m490scale0AR0LA0(fMin, fMin, 0L);
            DrawScope.m496drawPathLG529CI$default(drawScope, pathSpec.path, jMo2586getFill0d7_KjU, null, 60);
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            throw th;
        }
    }
}
