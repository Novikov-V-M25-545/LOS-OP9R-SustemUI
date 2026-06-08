package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBarKt$SearchBarImpl$surface$1 implements Function2 {
    public /* synthetic */ Shape $animatedShape;
    public /* synthetic */ SearchBarColors $colors;
    public /* synthetic */ float $shadowElevation;
    public /* synthetic */ float $tonalElevation;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2119)");
            }
            Shape shape = this.$animatedShape;
            long j = this.$colors.containerColor;
            SurfaceKt.m300SurfaceT9BRK9s(null, shape, j, ColorSchemeKt.m257contentColorForek8zF_U(j, composer), this.$tonalElevation, this.$shadowElevation, ComposableSingletons$SearchBarKt.lambda$1165377840, composer, 12582912, 65);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
