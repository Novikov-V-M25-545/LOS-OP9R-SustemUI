package androidx.compose.foundation.text;

import androidx.compose.runtime.StaticProvidableCompositionLocal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasicText_androidKt {
    public static final StaticProvidableCompositionLocal LocalBackgroundTextMeasurementExecutor = new StaticProvidableCompositionLocal(new BasicText_androidKt$$ExternalSyntheticLambda0());
    public static Boolean backingCoreCountSatisfactory;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[Catch: RejectedExecutionException -> 0x00a6, TryCatch #0 {RejectedExecutionException -> 0x00a6, blocks: (B:11:0x0043, B:17:0x0050, B:19:0x0065, B:24:0x0070, B:26:0x0082, B:29:0x00a1, B:28:0x008a, B:21:0x006b, B:13:0x0049), top: B:37:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a A[Catch: RejectedExecutionException -> 0x00a6, TryCatch #0 {RejectedExecutionException -> 0x00a6, blocks: (B:11:0x0043, B:17:0x0050, B:19:0x0065, B:24:0x0070, B:26:0x0082, B:29:0x00a1, B:28:0x008a, B:21:0x006b, B:13:0x0049), top: B:37:0x0043 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BackgroundTextMeasurement(androidx.compose.ui.text.AnnotatedString r8, androidx.compose.ui.text.TextStyle r9, androidx.compose.ui.text.font.FontFamilyResolverImpl r10, java.util.List r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:102)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            androidx.compose.runtime.StaticProvidableCompositionLocal r0 = androidx.compose.foundation.text.BasicText_androidKt.LocalBackgroundTextMeasurementExecutor
            java.lang.Object r0 = r12.consume(r0)
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            if (r0 == 0) goto Laa
            java.lang.String r1 = r8.text
            int r1 = r1.length()
            boolean r1 = shouldPrefetch(r1)
            if (r1 == 0) goto Laa
            r1 = -518708178(0xffffffffe115242e, float:-1.7194824E20)
            r12.startReplaceGroup(r1)
            androidx.compose.runtime.StaticProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.LocalLayoutDirection
            java.lang.Object r1 = r12.consume(r1)
            androidx.compose.ui.unit.LayoutDirection r1 = (androidx.compose.ui.unit.LayoutDirection) r1
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r2 = r12.consume(r2)
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            r3 = r13 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 0
            r5 = 1
            r6 = 32
            if (r3 <= r6) goto L49
            boolean r3 = r12.changed(r9)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            if (r3 != 0) goto L4d
        L49:
            r3 = r13 & 48
            if (r3 != r6) goto L4f
        L4d:
            r3 = r5
            goto L50
        L4f:
            r3 = r4
        L50:
            int r6 = r1.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            boolean r6 = r12.changed(r6)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3 = r3 | r6
            boolean r6 = r12.changedInstance(r11)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3 = r3 | r6
            r6 = r13 & 14
            r6 = r6 ^ 6
            r7 = 4
            if (r6 <= r7) goto L6b
            boolean r6 = r12.changed(r8)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            if (r6 != 0) goto L6f
        L6b:
            r13 = r13 & 6
            if (r13 != r7) goto L70
        L6f:
            r4 = r5
        L70:
            r13 = r3 | r4
            boolean r3 = r12.changed(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r13 = r13 | r3
            boolean r3 = r12.changedInstance(r10)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r13 = r13 | r3
            java.lang.Object r3 = r12.rememberedValue()     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            if (r13 != 0) goto L8a
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            java.lang.Object r13 = r13.getEmpty()     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            if (r3 != r13) goto La1
        L8a:
            androidx.compose.foundation.text.BasicText_androidKt$$ExternalSyntheticLambda2 r3 = new androidx.compose.foundation.text.BasicText_androidKt$$ExternalSyntheticLambda2     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3.<init>()     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3.f$0 = r9     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3.f$1 = r1     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3.f$2 = r11     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3.f$3 = r8     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3.f$4 = r2     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r3.f$5 = r10     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r12.updateRememberedValue(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
        La1:
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.util.concurrent.RejectedExecutionException -> La6
            r0.execute(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> La6
        La6:
            r12.endReplaceGroup()
            goto Lb3
        Laa:
            r8 = -517807721(0xffffffffe122e197, float:-1.8778925E20)
            r12.startReplaceGroup(r8)
            r12.endReplaceGroup()
        Lb3:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lbc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicText_androidKt.BackgroundTextMeasurement(androidx.compose.ui.text.AnnotatedString, androidx.compose.ui.text.TextStyle, androidx.compose.ui.text.font.FontFamilyResolverImpl, java.util.List, androidx.compose.runtime.Composer, int):void");
    }

    public static final boolean shouldPrefetch(int i) {
        if (i >= 8 && i < 1000) {
            if (backingCoreCountSatisfactory == null) {
                backingCoreCountSatisfactory = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = backingCoreCountSatisfactory;
            bool.getClass();
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
