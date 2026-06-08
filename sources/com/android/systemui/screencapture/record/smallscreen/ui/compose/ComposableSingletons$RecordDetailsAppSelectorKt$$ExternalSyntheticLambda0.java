package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.RectangleShapeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ComposableSingletons$RecordDetailsAppSelectorKt$$ExternalSyntheticLambda0 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Bitmap bitmap = (Bitmap) obj2;
        Composer composer = (Composer) obj3;
        ((Integer) obj4).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.ComposableSingletons$RecordDetailsAppSelectorKt.lambda$-1396420836.<anonymous> (RecordDetailsAppSelector.kt:167)");
        }
        if (bitmap == null) {
            composer.startReplaceGroup(280165720);
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            SpacerKt.Spacer(BackgroundKt.m32backgroundbw27NRU(companion, colorScheme.surfaceContainerHigh, RectangleShapeKt.RectangleShape), composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(280434490);
            ImageKt.m46Image5hnEew(new AndroidImageBitmap(bitmap), null, null, null, composer, 48, 252);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
