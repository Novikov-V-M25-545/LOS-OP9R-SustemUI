package com.android.systemui.media.nearby;

import android.os.IBinder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NearbyMediaDevicesManager$deathRecipient$1 implements IBinder.DeathRecipient {
    public /* synthetic */ NearbyMediaDevicesManager this$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r5.providers.remove(r1);
        r6 = r5.logger;
        r5 = ((java.util.ArrayList) r5.providers).size();
        r6 = r6.buffer;
        r1 = r6.obtain("NearbyMediaDevices", com.android.systemui.log.core.LogLevel.DEBUG, new com.android.systemui.media.nearby.NearbyMediaDevicesLogger$$ExternalSyntheticLambda0(0), null);
        ((com.android.systemui.log.LogMessageImpl) r1).int1 = r5;
        r6.commit(r1);
     */
    @Override // android.os.IBinder.DeathRecipient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void binderDied(android.os.IBinder r6) {
        /*
            r5 = this;
            com.android.systemui.media.nearby.NearbyMediaDevicesManager r5 = r5.this$0
            java.util.List r0 = r5.providers
            monitor-enter(r0)
            java.util.List r1 = r5.providers     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L4f
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L4f
            int r1 = r1 + (-1)
        Lf:
            r2 = -1
            if (r2 >= r1) goto L54
            java.util.List r2 = r5.providers     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L4f
            android.media.INearbyMediaDevicesProvider r2 = (android.media.INearbyMediaDevicesProvider) r2     // Catch: java.lang.Throwable -> L4f
            android.os.IBinder r2 = r2.asBinder()     // Catch: java.lang.Throwable -> L4f
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L51
            java.util.List r6 = r5.providers     // Catch: java.lang.Throwable -> L4f
            r6.remove(r1)     // Catch: java.lang.Throwable -> L4f
            com.android.systemui.media.nearby.NearbyMediaDevicesLogger r6 = r5.logger     // Catch: java.lang.Throwable -> L4f
            java.util.List r5 = r5.providers     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayList r5 = (java.util.ArrayList) r5     // Catch: java.lang.Throwable -> L4f
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L4f
            com.android.systemui.log.LogBuffer r6 = r6.buffer     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "NearbyMediaDevices"
            com.android.systemui.log.core.LogLevel r2 = com.android.systemui.log.core.LogLevel.DEBUG     // Catch: java.lang.Throwable -> L4f
            com.android.systemui.media.nearby.NearbyMediaDevicesLogger$$ExternalSyntheticLambda0 r3 = new com.android.systemui.media.nearby.NearbyMediaDevicesLogger$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L4f
            r4 = 0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L4f
            r4 = 0
            com.android.systemui.log.core.LogMessage r1 = r6.obtain(r1, r2, r3, r4)     // Catch: java.lang.Throwable -> L4f
            r2 = r1
            com.android.systemui.log.LogMessageImpl r2 = (com.android.systemui.log.LogMessageImpl) r2     // Catch: java.lang.Throwable -> L4f
            r2.int1 = r5     // Catch: java.lang.Throwable -> L4f
            r6.commit(r1)     // Catch: java.lang.Throwable -> L4f
            goto L54
        L4f:
            r5 = move-exception
            goto L56
        L51:
            int r1 = r1 + (-1)
            goto Lf
        L54:
            monitor-exit(r0)
            return
        L56:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.nearby.NearbyMediaDevicesManager$deathRecipient$1.binderDied(android.os.IBinder):void");
    }
}
