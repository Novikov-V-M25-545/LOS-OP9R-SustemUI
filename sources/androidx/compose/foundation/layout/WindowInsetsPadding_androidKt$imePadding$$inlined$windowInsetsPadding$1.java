package androidx.compose.foundation.layout;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj2;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer, 359872873)) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:240)");
                }
                WindowInsetsHolder.Companion companion = WindowInsetsHolder.Companion;
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(composer);
                boolean zChanged = composer.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.ime);
                    composer.updateRememberedValue(objRememberedValue);
                }
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return insetsPaddingModifier;
            case 1:
                Composer composer2 = (Composer) obj2;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer2, 359872873)) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:240)");
                }
                WindowInsetsHolder.Companion companion2 = WindowInsetsHolder.Companion;
                WindowInsetsHolder windowInsetsHolderCurrent2 = WindowInsetsHolder.Companion.current(composer2);
                boolean zChanged2 = composer2.changed(windowInsetsHolderCurrent2);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new InsetsPaddingModifier(windowInsetsHolderCurrent2.navigationBars);
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                InsetsPaddingModifier insetsPaddingModifier2 = (InsetsPaddingModifier) objRememberedValue2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2.endReplaceGroup();
                return insetsPaddingModifier2;
            case 2:
                Composer composer3 = (Composer) obj2;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer3, 359872873)) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:240)");
                }
                WindowInsetsHolder.Companion companion3 = WindowInsetsHolder.Companion;
                WindowInsetsHolder windowInsetsHolderCurrent3 = WindowInsetsHolder.Companion.current(composer3);
                boolean zChanged3 = composer3.changed(windowInsetsHolderCurrent3);
                Object objRememberedValue3 = composer3.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    objRememberedValue3 = new InsetsPaddingModifier(windowInsetsHolderCurrent3.safeDrawing);
                    composer3.updateRememberedValue(objRememberedValue3);
                }
                InsetsPaddingModifier insetsPaddingModifier3 = (InsetsPaddingModifier) objRememberedValue3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer3.endReplaceGroup();
                return insetsPaddingModifier3;
            default:
                Composer composer4 = (Composer) obj2;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer4, 359872873)) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:240)");
                }
                WindowInsetsHolder.Companion companion4 = WindowInsetsHolder.Companion;
                WindowInsetsHolder windowInsetsHolderCurrent4 = WindowInsetsHolder.Companion.current(composer4);
                boolean zChanged4 = composer4.changed(windowInsetsHolderCurrent4);
                Object objRememberedValue4 = composer4.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    objRememberedValue4 = new InsetsPaddingModifier(windowInsetsHolderCurrent4.statusBars);
                    composer4.updateRememberedValue(objRememberedValue4);
                }
                InsetsPaddingModifier insetsPaddingModifier4 = (InsetsPaddingModifier) objRememberedValue4;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer4.endReplaceGroup();
                return insetsPaddingModifier4;
        }
    }
}
