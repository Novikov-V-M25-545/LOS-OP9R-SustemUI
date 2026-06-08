package com.android.systemui.dump;

import android.util.Log;
import com.android.systemui.dump.DumpsysEntry;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogBufferFreezer$onBugreportStarted$1 implements Runnable {
    public /* synthetic */ LogBufferFreezer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Log.i("LogBufferFreezer", "Unfreezing log buffers");
        LogBufferFreezer logBufferFreezer = this.this$0;
        logBufferFreezer.pendingToken = null;
        DumpManager dumpManager = logBufferFreezer.dumpManager;
        synchronized (dumpManager) {
            Iterator it = dumpManager.buffers.values().iterator();
            while (it.hasNext()) {
                ((DumpsysEntry.LogBufferEntry) it.next()).buffer.unfreeze();
            }
        }
    }
}
