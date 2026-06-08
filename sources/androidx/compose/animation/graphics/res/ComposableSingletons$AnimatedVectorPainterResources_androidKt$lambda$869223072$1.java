package androidx.compose.animation.graphics.res;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.VectorGroup;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: renamed from: androidx.compose.animation.graphics.res.ComposableSingletons$AnimatedVectorPainterResources_androidKt$lambda$-869223072$1, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$AnimatedVectorPainterResources_androidKt$lambda$869223072$1 implements Function4 {
    public static final ComposableSingletons$AnimatedVectorPainterResources_androidKt$lambda$869223072$1 INSTANCE = new ComposableSingletons$AnimatedVectorPainterResources_androidKt$lambda$869223072$1();

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        VectorGroup vectorGroup = (VectorGroup) obj;
        Map map = (Map) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Number) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.res.ComposableSingletons$AnimatedVectorPainterResources_androidKt.lambda$-869223072.<anonymous> (AnimatedVectorPainterResources.android.kt:46)");
        }
        VectorPainterKt.RenderVectorGroup(vectorGroup, map, composer, iIntValue & 126, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
