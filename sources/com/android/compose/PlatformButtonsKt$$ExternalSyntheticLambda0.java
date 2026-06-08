package com.android.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PlatformButtonsKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Drawable f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ IconButtonColors f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Drawable drawable = this.f$0;
        String str = this.f$1;
        IconButtonColors iconButtonColors = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.PlatformIconButton.<anonymous> (PlatformButtons.kt:141)");
            }
            IconKt.m269Iconww6aTOc(DrawablePainterKt.rememberDrawablePainter(drawable, composer), str, (Modifier) null, iconButtonColors.contentColor, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
