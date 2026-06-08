package com.android.compose.theme;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PlatformThemeKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AndroidColorScheme f$0;
    public /* synthetic */ WindowSizeClass f$1;
    public /* synthetic */ Function2 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AndroidColorScheme androidColorScheme = this.f$0;
        WindowSizeClass windowSizeClass = this.f$1;
        Function2 function2 = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.theme.PlatformTheme.<anonymous> (PlatformTheme.kt:81)");
            }
            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{AndroidColorSchemeKt.LocalAndroidColorScheme.provides(androidColorScheme), WindowSizeClassKt.LocalWindowSizeClass.provides(windowSizeClass)}, function2, composer, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
