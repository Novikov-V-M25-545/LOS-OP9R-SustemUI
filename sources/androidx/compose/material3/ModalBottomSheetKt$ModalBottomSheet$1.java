package androidx.compose.material3;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.UnionInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheetKt$ModalBottomSheet$1 implements Function2 {
    public static final ModalBottomSheetKt$ModalBottomSheet$1 INSTANCE = new ModalBottomSheetKt$ModalBottomSheet$1();

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj2, composer, -511854661)) {
            ComposerKt.traceEventStart("androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:134)");
        }
        BottomSheetDefaults bottomSheetDefaults = BottomSheetDefaults.INSTANCE;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:399)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:205)");
        }
        WindowInsetsHolder.Companion companion = WindowInsetsHolder.Companion;
        UnionInsets unionInsets = WindowInsetsHolder.Companion.current(composer).safeDrawing;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        LimitInsets limitInsetsM148onlybOOhFvg = WindowInsetsKt.m148onlybOOhFvg(unionInsets, 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return limitInsetsM148onlybOOhFvg;
    }
}
