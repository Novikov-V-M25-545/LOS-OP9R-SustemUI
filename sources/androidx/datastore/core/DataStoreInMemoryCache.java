package androidx.datastore.core;

import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DataStoreInMemoryCache {
    public StateFlowImpl cachedValue;

    public final State getCurrentState() {
        return (State) this.cachedValue.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void tryUpdate(androidx.datastore.core.State r5) {
        /*
            r4 = this;
            kotlinx.coroutines.flow.StateFlowImpl r4 = r4.cachedValue
        L2:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            androidx.datastore.core.State r1 = (androidx.datastore.core.State) r1
            boolean r2 = r1 instanceof androidx.datastore.core.ReadException
            if (r2 != 0) goto L2f
            androidx.datastore.core.UnInitialized r2 = androidx.datastore.core.UnInitialized.INSTANCE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L16
            goto L2f
        L16:
            boolean r2 = r1 instanceof androidx.datastore.core.Data
            if (r2 == 0) goto L24
            int r2 = r5.version
            r3 = r1
            androidx.datastore.core.Data r3 = (androidx.datastore.core.Data) r3
            int r3 = r3.version
            if (r2 <= r3) goto L30
            goto L2f
        L24:
            boolean r2 = r1 instanceof androidx.datastore.core.Final
            if (r2 == 0) goto L29
            goto L30
        L29:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L2f:
            r1 = r5
        L30:
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreInMemoryCache.tryUpdate(androidx.datastore.core.State):void");
    }
}
