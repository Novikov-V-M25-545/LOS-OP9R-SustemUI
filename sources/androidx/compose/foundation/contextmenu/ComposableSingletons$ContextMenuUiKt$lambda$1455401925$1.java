package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt$lambda$-1455401925$1, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$ContextMenuUiKt$lambda$1455401925$1 implements Function3 {
    public static final ComposableSingletons$ContextMenuUiKt$lambda$1455401925$1 INSTANCE = new ComposableSingletons$ContextMenuUiKt$lambda$1455401925$1();

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ContextMenuColors contextMenuColors = (ContextMenuColors) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(contextMenuColors) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1455401925.<anonymous> (ContextMenuUi.kt:305)");
            }
            BoxKt.Box(BackgroundKt.m32backgroundbw27NRU(SizeKt.m131height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m126paddingVpY3zN4$default(Modifier.Companion, 0.0f, ContextMenuSpec.DividerVerticalPadding, 1, null), 0.0f, 1, null), ContextMenuSpec.DividerHeight), contextMenuColors.iconColor, RectangleShapeKt.RectangleShape), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
