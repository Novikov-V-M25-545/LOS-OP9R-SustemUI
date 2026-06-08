package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SelectionKt$InteractiveTileContainer$$inlined$animateSize$1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public static final SelectionKt$InteractiveTileContainer$$inlined$animateSize$1 INSTANCE$1 = new SelectionKt$InteractiveTileContainer$$inlined$animateSize$1(1);
    public static final SelectionKt$InteractiveTileContainer$$inlined$animateSize$1 INSTANCE = new SelectionKt$InteractiveTileContainer$$inlined$animateSize$1(0);

    public /* synthetic */ SelectionKt$InteractiveTileContainer$$inlined$animateSize$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj2;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer, 493329511)) {
                    ComposerKt.traceEventStart("androidx.compose.animation.core.animateSize.<anonymous> (Transition.kt:2037)");
                }
                SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, Size.m398boximpl((((long) Float.floatToRawIntBits(0.5f)) & 4294967295L) | (Float.floatToRawIntBits(0.5f) << 32)), 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return springSpecSpring$default;
            default:
                Composer composer2 = (Composer) obj2;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer2, -1662821959)) {
                    ComposerKt.traceEventStart("androidx.compose.animation.core.animateOffset.<anonymous> (Transition.kt:2007)");
                }
                SpringSpec springSpecSpring$default2 = AnimationSpecKt.spring$default(0.0f, 0.0f, Offset.m379boximpl((((long) Float.floatToRawIntBits(0.5f)) & 4294967295L) | (Float.floatToRawIntBits(0.5f) << 32)), 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2.endReplaceGroup();
                return springSpecSpring$default2;
        }
    }
}
