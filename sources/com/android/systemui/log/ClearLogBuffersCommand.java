package com.android.systemui.log;

import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClearLogBuffersCommand implements Command, CoreStartable {
    public final CommandRegistry commandRegistry;
    public final DumpManager dumpManager;

    public ClearLogBuffersCommand(DumpManager dumpManager, CommandRegistry commandRegistry) {
        this.dumpManager = dumpManager;
        this.commandRegistry = commandRegistry;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        Log.i("ClearLogBuffers", "Clearing all LogBuffers");
        DumpManager dumpManager = this.dumpManager;
        synchronized (dumpManager) {
            Iterator it = dumpManager.buffers.values().iterator();
            while (it.hasNext()) {
                LogBuffer logBuffer = ((DumpsysEntry.LogBufferEntry) it.next()).buffer;
                synchronized (logBuffer) {
                    RingBuffer ringBuffer = logBuffer.buffer;
                    ringBuffer.omega = 0L;
                    Collections.fill(ringBuffer.buffer, null);
                }
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ClearLogBuffersCommand$$ExternalSyntheticLambda0 clearLogBuffersCommand$$ExternalSyntheticLambda0 = new ClearLogBuffersCommand$$ExternalSyntheticLambda0();
        clearLogBuffersCommand$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("clear-log-buffers", clearLogBuffersCommand$$ExternalSyntheticLambda0);
    }
}
