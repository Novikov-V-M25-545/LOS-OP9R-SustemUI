package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCursorHandle_androidKt$drawCursorHandle$1 implements Function3 {
    public static final AndroidCursorHandle_androidKt$drawCursorHandle$1 INSTANCE = new AndroidCursorHandle_androidKt$drawCursorHandle$1();

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            r3 = this;
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Number r6 = (java.lang.Number) r6
            r3 = -2126899193(0xffffffff813a1807, float:-3.4180043E-38)
            boolean r3 = androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m(r6, r5, r3)
            if (r3 == 0) goto L14
            java.lang.String r3 = "androidx.compose.foundation.text.drawCursorHandle.<anonymous> (AndroidCursorHandle.android.kt:87)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3)
        L14:
            androidx.compose.runtime.DynamicProvidableCompositionLocal r3 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.LocalTextSelectionColors
            java.lang.Object r3 = r5.consume(r3)
            androidx.compose.foundation.text.selection.TextSelectionColors r3 = (androidx.compose.foundation.text.selection.TextSelectionColors) r3
            long r0 = r3.handleColor
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            boolean r6 = r5.changed(r0)
            java.lang.Object r2 = r5.rememberedValue()
            if (r6 != 0) goto L32
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r2 != r6) goto L3f
        L32:
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$$ExternalSyntheticLambda0 r2 = new androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r2)
        L3f:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.draw.DrawModifierKt.drawWithCache(r3, r2)
            androidx.compose.ui.Modifier r3 = r4.then(r3)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L52
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L52:
            r5.endReplaceGroup()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
