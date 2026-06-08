package androidx.compose.material3;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$4;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ Stroke f$7;
    public /* synthetic */ long f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        float f;
        char c;
        long j;
        InfiniteTransition.TransitionAnimationState transitionAnimationState = this.f$0;
        int i = this.f$1;
        float fM739constructorimpl = this.f$2;
        float f2 = this.f$3;
        InfiniteTransition.TransitionAnimationState transitionAnimationState2 = this.f$4;
        InfiniteTransition.TransitionAnimationState transitionAnimationState3 = this.f$5;
        long j2 = this.f$6;
        Stroke stroke = this.f$7;
        long j3 = this.f$8;
        DrawScope drawScope = (DrawScope) obj;
        float fFloatValue = ((Number) transitionAnimationState.value$delegate.getValue()).floatValue() * 360.0f;
        if (i == 0) {
            f = 360.0f;
            c = ' ';
        } else {
            f = 360.0f;
            c = ' ';
            if (Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) <= Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32))) {
                fM739constructorimpl = Dp.m739constructorimpl(fM739constructorimpl + f2);
            }
        }
        float fMo54toDpu2uoSUM = (fM739constructorimpl / ((float) (((double) drawScope.mo54toDpu2uoSUM(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> c)))) * 3.141592653589793d))) * f;
        float fFloatValue2 = ((Number) transitionAnimationState3.value$delegate.getValue()).floatValue() + ((Number) transitionAnimationState2.value$delegate.getValue()).floatValue();
        long jMo503getCenterF1C5BW0 = drawScope.mo503getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.transform.m489rotateUv8p0NA(fFloatValue2, jMo503getCenterF1C5BW0);
            j = jM485getSizeNHjbRc;
        } catch (Throwable th) {
            th = th;
            j = jM485getSizeNHjbRc;
        }
        try {
            ProgressIndicatorKt.m282drawCircularIndicator42QJj7c(drawScope, Math.min(fFloatValue, fMo54toDpu2uoSUM) + fFloatValue, (f - fFloatValue) - (Math.min(fFloatValue, fMo54toDpu2uoSUM) * 2), j2, stroke);
            ProgressIndicatorKt.m282drawCircularIndicator42QJj7c(drawScope, 0.0f, fFloatValue, j3, stroke);
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j);
            throw th;
        }
    }
}
