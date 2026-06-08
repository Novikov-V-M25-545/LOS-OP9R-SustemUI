package com.android.systemui.statusbar.phone;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ ComponentSystemUIDialog f$1;

    public /* synthetic */ SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 2;
        int i3 = 1;
        switch (i) {
            case 0:
                Function3 function3 = this.f$0;
                ComponentSystemUIDialog componentSystemUIDialog = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.statusbar.phone.create.<anonymous>.<anonymous> (SystemUIDialogFactoryExt.kt:242)");
                    }
                    SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(i3);
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$0 = function3;
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$1 = componentSystemUIDialog;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1991354508, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 1:
                Function3 function32 = this.f$0;
                ComponentSystemUIDialog componentSystemUIDialog2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.statusbar.phone.create.<anonymous>.<anonymous>.<anonymous> (SystemUIDialogFactoryExt.kt:243)");
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                    }
                    ColorScheme colorScheme = (ColorScheme) composer2.consume(ColorSchemeKt.LocalColorScheme);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ProvidedValue providedValueProvides = ContentColorKt.LocalContentColor.provides(Color.m434boximpl(colorScheme.onSurfaceVariant));
                    SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(i2);
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02.f$0 = function32;
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02.f$1 = componentSystemUIDialog2;
                    VarHandle.storeStoreFence();
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(955047244, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02, composer2, 54), composer2, 56);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                Function3 function33 = this.f$0;
                ComponentSystemUIDialog componentSystemUIDialog3 = this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    composer3.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.statusbar.phone.create.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SystemUIDialogFactoryExt.kt:245)");
                    }
                    function33.invoke(componentSystemUIDialog3, composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
