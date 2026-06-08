package com.android.systemui.broadcast;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class UserBroadcastDispatcher$createActionReceiver$3 extends FunctionReferenceImpl implements Function2 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            android.content.BroadcastReceiver r3 = (android.content.BroadcastReceiver) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r2 = r2.receiver
            com.android.systemui.broadcast.PendingRemovalStore r2 = (com.android.systemui.broadcast.PendingRemovalStore) r2
            android.util.SparseSetArray r0 = r2.pendingRemoval
            monitor-enter(r0)
            android.util.SparseSetArray r1 = r2.pendingRemoval     // Catch: java.lang.Throwable -> L23
            boolean r4 = r1.contains(r4, r3)     // Catch: java.lang.Throwable -> L23
            if (r4 != 0) goto L25
            android.util.SparseSetArray r2 = r2.pendingRemoval     // Catch: java.lang.Throwable -> L23
            r4 = -1
            boolean r2 = r2.contains(r4, r3)     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L21
            goto L25
        L21:
            r2 = 0
            goto L26
        L23:
            r2 = move-exception
            goto L2c
        L25:
            r2 = 1
        L26:
            monitor-exit(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L2c:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.broadcast.UserBroadcastDispatcher$createActionReceiver$3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
