package com.android.systemui;

import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.assist.PhoneStateMonitor;
import com.android.systemui.assist.PhoneStateMonitor$$ExternalSyntheticLambda0;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BootCompleteCacheImpl implements Dumpable {
    public final AtomicBoolean bootComplete;
    public final List listeners;

    public BootCompleteCacheImpl(DumpManager dumpManager) {
        dumpManager.registerNormalDumpable("BootCompleteCacheImpl", this);
        this.listeners = new ArrayList();
        this.bootComplete = new AtomicBoolean(false);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("BootCompleteCache state:");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  boot complete: ", this.bootComplete.get());
        if (this.bootComplete.get()) {
            return;
        }
        printWriter.println("  listeners:");
        synchronized (this.listeners) {
            Iterator it = this.listeners.iterator();
            while (it.hasNext()) {
                printWriter.println("    " + ((WeakReference) it.next()));
            }
        }
    }

    public final void setBootComplete() {
        if (this.bootComplete.compareAndSet(false, true)) {
            synchronized (this.listeners) {
                try {
                    Iterator it = this.listeners.iterator();
                    while (it.hasNext()) {
                        PhoneStateMonitor$$ExternalSyntheticLambda0 phoneStateMonitor$$ExternalSyntheticLambda0 = (PhoneStateMonitor$$ExternalSyntheticLambda0) ((WeakReference) it.next()).get();
                        if (phoneStateMonitor$$ExternalSyntheticLambda0 != null) {
                            PhoneStateMonitor phoneStateMonitor = phoneStateMonitor$$ExternalSyntheticLambda0.f$0;
                            phoneStateMonitor.getClass();
                            phoneStateMonitor.mDefaultHome = PhoneStateMonitor.getCurrentDefaultHome();
                        }
                    }
                    this.listeners.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
