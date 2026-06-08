package androidx.compose.material3.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AccessibilityServiceStateProvider_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ObserveState(androidx.lifecycle.LifecycleOwner r6, kotlin.jvm.functions.Function1 r7, kotlin.jvm.functions.Function0 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = -1868327245(0xffffffff90a396b3, float:-6.452435E-29)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            boolean r0 = r9.changedInstance(r6)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r10 = r10 | r0
            boolean r0 = r9.changedInstance(r7)
            r1 = 32
            if (r0 == 0) goto L1b
            r0 = r1
            goto L1d
        L1b:
            r0 = 16
        L1d:
            r10 = r10 | r0
            boolean r0 = r9.changedInstance(r8)
            r2 = 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L28
            r0 = r2
            goto L2a
        L28:
            r0 = 128(0x80, float:1.8E-43)
        L2a:
            r10 = r10 | r0
            r0 = r10 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            r5 = 1
            if (r0 == r3) goto L35
            r0 = r5
            goto L36
        L35:
            r0 = r4
        L36:
            r3 = r10 & 1
            boolean r0 = r9.shouldExecute(r0, r3)
            if (r0 == 0) goto L8a
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L49
            java.lang.String r0 = "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:82)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        L49:
            r0 = r10 & 112(0x70, float:1.57E-43)
            if (r0 != r1) goto L4f
            r0 = r5
            goto L50
        L4f:
            r0 = r4
        L50:
            boolean r1 = r9.changedInstance(r6)
            r0 = r0 | r1
            r10 = r10 & 896(0x380, float:1.256E-42)
            if (r10 != r2) goto L5a
            r4 = r5
        L5a:
            r10 = r0 | r4
            java.lang.Object r0 = r9.rememberedValue()
            if (r10 != 0) goto L6a
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L7b
        L6a:
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda2 r0 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r6
            r0.f$1 = r7
            r0.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L7b:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r0, r9)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L8d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8d
        L8a:
            r9.skipToGroupEnd()
        L8d:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto La4
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda3 r10 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda3
            r10.<init>()
            r10.f$0 = r6
            r10.f$1 = r7
            r10.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt.ObserveState(androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }
}
