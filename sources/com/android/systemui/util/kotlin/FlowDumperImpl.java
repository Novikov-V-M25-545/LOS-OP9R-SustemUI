package com.android.systemui.util.kotlin;

import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FlowDumperImpl extends SimpleFlowDumper {
    public final DumpManager dumpManager;
    public final String dumpManagerName = TraceContextElement$$ExternalSyntheticOutline0.m("[", Integer.toHexString(System.identityHashCode(this)), "] ", getClass().getSimpleName());
    public final AtomicBoolean registered = new AtomicBoolean(false);

    public FlowDumperImpl(DumpManager dumpManager) {
        this.dumpManager = dumpManager;
    }

    @Override // com.android.systemui.util.kotlin.SimpleFlowDumper
    public final void onMapKeysChanged(boolean z) {
        if (z && this.registered.get()) {
            return;
        }
        synchronized (this.registered) {
            try {
                boolean z2 = (this.stateFlowMap.isEmpty() && this.sharedFlowMap.isEmpty() && this.flowCollectionMap.isEmpty()) ? false : true;
                if (this.registered.getAndSet(z2) != z2) {
                    if (z2) {
                        this.dumpManager.registerCriticalDumpable(this.dumpManagerName, this);
                    } else {
                        this.dumpManager.unregisterDumpable(this.dumpManagerName);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
