package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BoxWithConstraintsKt {
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BoxWithConstraints(androidx.compose.ui.Modifier r6, androidx.compose.ui.Alignment r7, kotlin.jvm.functions.Function3 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = 380139498(0x16a877ea, float:2.721754E-25)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L16
            boolean r0 = r9.changed(r6)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r10
            goto L17
        L16:
            r0 = r10
        L17:
            r0 = r0 | 432(0x1b0, float:6.05E-43)
            r1 = r10 & 3072(0xc00, float:4.305E-42)
            r2 = 2048(0x800, float:2.87E-42)
            if (r1 != 0) goto L2a
            boolean r1 = r9.changedInstance(r8)
            if (r1 == 0) goto L27
            r1 = r2
            goto L29
        L27:
            r1 = 1024(0x400, float:1.435E-42)
        L29:
            r0 = r0 | r1
        L2a:
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            r4 = 0
            r5 = 1
            if (r1 == r3) goto L34
            r1 = r5
            goto L35
        L34:
            r1 = r4
        L35:
            r3 = r0 & 1
            boolean r1 = r9.shouldExecute(r1, r3)
            if (r1 == 0) goto L8c
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            r7.getClass()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L4d
            java.lang.String r7 = "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        L4d:
            androidx.compose.ui.BiasAlignment r7 = androidx.compose.ui.Alignment.Companion.TopStart
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r4)
            r3 = r0 & 7168(0x1c00, float:1.0045E-41)
            if (r3 != r2) goto L58
            goto L59
        L58:
            r5 = r4
        L59:
            boolean r2 = r9.changed(r1)
            r2 = r2 | r5
            java.lang.Object r3 = r9.rememberedValue()
            if (r2 != 0) goto L6c
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L7b
        L6c:
            androidx.compose.foundation.layout.BoxWithConstraintsKt$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.layout.BoxWithConstraintsKt$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r1
            r3.f$1 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r3)
        L7b:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r0 = r0 & 14
            androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeLayout(r6, r3, r9, r0, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8f
        L8c:
            r9.skipToGroupEnd()
        L8f:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto La8
            androidx.compose.foundation.layout.BoxWithConstraintsKt$$ExternalSyntheticLambda1 r0 = new androidx.compose.foundation.layout.BoxWithConstraintsKt$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r6
            r0.f$1 = r7
            r0.f$3 = r8
            r0.f$4 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r0)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.BoxWithConstraintsKt.BoxWithConstraints(androidx.compose.ui.Modifier, androidx.compose.ui.Alignment, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }
}
