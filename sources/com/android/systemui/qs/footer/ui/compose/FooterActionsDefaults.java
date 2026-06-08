package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FooterActionsDefaults {
    public static final float FooterButtonHeight = Dp.m739constructorimpl(40);

    public static TextButtonColors blurTextButtonColors(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.footer.ui.compose.FooterActionsDefaults.blurTextButtonColors (FooterActions.kt:706)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        long j = colorScheme.onSurface;
        long j2 = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.LocalAndroidColorScheme)).surfaceEffect1;
        TextButtonColors textButtonColors = new TextButtonColors();
        textButtonColors.content = j;
        textButtonColors.background = j2;
        textButtonColors.border = null;
        VarHandle.storeStoreFence();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textButtonColors;
    }
}
