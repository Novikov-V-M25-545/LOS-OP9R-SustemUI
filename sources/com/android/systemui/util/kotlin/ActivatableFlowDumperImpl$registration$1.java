package com.android.systemui.util.kotlin;

import com.android.systemui.lifecycle.ExclusiveActivatable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivatableFlowDumperImpl$registration$1 extends ExclusiveActivatable {
    public final /* synthetic */ ActivatableFlowDumperImpl this$0;

    public ActivatableFlowDumperImpl$registration$1(ActivatableFlowDumperImpl activatableFlowDumperImpl) {
        this.this$0 = activatableFlowDumperImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            com.android.systemui.util.kotlin.ActivatableFlowDumperImpl r0 = r7.this$0
            java.lang.String r1 = r0.dumpManagerName
            com.android.systemui.dump.DumpManager r2 = r0.dumpManager
            boolean r3 = r8 instanceof com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1$onActivated$1
            if (r3 == 0) goto L19
            r3 = r8
            com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1$onActivated$1 r3 = (com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1$onActivated$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L20
        L19:
            com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1$onActivated$1 r3 = new com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r8 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r8
            r3.<init>(r7, r8)
        L20:
            java.lang.Object r7 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r3.label
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 == r5) goto L33
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L3c
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L3c
            r7.<init>()     // Catch: java.lang.Throwable -> L3c
            throw r7     // Catch: java.lang.Throwable -> L3c
        L3c:
            r7 = move-exception
            goto L4a
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            r2.registerCriticalDumpable(r1, r0)     // Catch: java.lang.Throwable -> L3c
            r3.label = r5     // Catch: java.lang.Throwable -> L3c
            kotlinx.coroutines.DelayKt.awaitCancellation(r3)     // Catch: java.lang.Throwable -> L3c
            return r8
        L4a:
            r2.unregisterDumpable(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.ActivatableFlowDumperImpl$registration$1.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
