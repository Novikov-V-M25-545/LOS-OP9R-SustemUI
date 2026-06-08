package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidSelectionHandles_androidKt$drawSelectionHandle$1 implements Function3 {
    public /* synthetic */ Function0 $iconVisible;
    public /* synthetic */ boolean $isLeft;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r4 = this;
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Number r7 = (java.lang.Number) r7
            r7.intValue()
            boolean r7 = r4.$isLeft
            kotlin.jvm.functions.Function0 r4 = r4.$iconVisible
            r0 = -196777734(0xfffffffff44568fa, float:-6.2561747E31)
            r6.startReplaceGroup(r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1e
            java.lang.String r0 = "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:129)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        L1e:
            androidx.compose.runtime.DynamicProvidableCompositionLocal r0 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.LocalTextSelectionColors
            java.lang.Object r0 = r6.consume(r0)
            androidx.compose.foundation.text.selection.TextSelectionColors r0 = (androidx.compose.foundation.text.selection.TextSelectionColors) r0
            long r0 = r0.handleColor
            boolean r2 = r6.changed(r0)
            boolean r3 = r6.changed(r4)
            r2 = r2 | r3
            boolean r3 = r6.changed(r7)
            r2 = r2 | r3
            java.lang.Object r3 = r6.rememberedValue()
            if (r2 != 0) goto L44
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L55
        L44:
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r0
            r3.f$1 = r4
            r3.f$2 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r3)
        L55:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.draw.DrawModifierKt.drawWithCache(r5, r3)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L64
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L64:
            r6.endReplaceGroup()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
