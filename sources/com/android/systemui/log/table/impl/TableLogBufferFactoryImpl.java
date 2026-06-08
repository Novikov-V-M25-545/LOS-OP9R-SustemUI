package com.android.systemui.log.table.impl;

import android.app.ActivityManager;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpPriority;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.impl.LogProxyDefault;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import com.android.systemui.log.table.TableLogBufferImpl$$ExternalSyntheticLambda0;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TableLogBufferFactoryImpl {
    public final DumpManager dumpManager;
    public final ConcurrentHashMap existingBuffers = new ConcurrentHashMap();
    public final LogProxyDefault logProxy;
    public final LogcatEchoTracker logcatEchoTracker;
    public final SystemClock systemClock;

    public TableLogBufferFactoryImpl(DumpManager dumpManager, SystemClock systemClock, LogcatEchoTracker logcatEchoTracker, LogProxyDefault logProxyDefault) {
        this.dumpManager = dumpManager;
        this.systemClock = systemClock;
        this.logcatEchoTracker = logcatEchoTracker;
        this.logProxy = logProxyDefault;
    }

    public final TableLogBufferImpl create(int i, String str) {
        if (ActivityManager.isLowRamDeviceStatic()) {
            i = Math.min(i, 20);
        }
        SystemClock systemClock = this.systemClock;
        LogcatEchoTracker logcatEchoTracker = this.logcatEchoTracker;
        LogProxyDefault logProxyDefault = this.logProxy;
        TableLogBufferImpl tableLogBufferImpl = new TableLogBufferImpl();
        tableLogBufferImpl.name = str;
        tableLogBufferImpl.systemClock = systemClock;
        tableLogBufferImpl.logcatEchoTracker = logcatEchoTracker;
        tableLogBufferImpl.localLogcat = logProxyDefault;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize must be > 0");
        }
        tableLogBufferImpl.buffer = new RingBuffer(i, new TableLogBufferImpl$$ExternalSyntheticLambda0());
        tableLogBufferImpl.lastEvictedValues = new LinkedHashMap();
        TableLogBufferImpl.TableRowLoggerImpl tableRowLoggerImpl = new TableLogBufferImpl.TableRowLoggerImpl();
        tableRowLoggerImpl.timestamp = 0L;
        tableRowLoggerImpl.columnPrefix = "";
        tableRowLoggerImpl.isInitial = false;
        tableRowLoggerImpl.tableLogBuffer = tableLogBufferImpl;
        VarHandle.storeStoreFence();
        tableLogBufferImpl.tempRow = tableRowLoggerImpl;
        VarHandle.storeStoreFence();
        DumpManager dumpManager = this.dumpManager;
        synchronized (dumpManager) {
            if (!dumpManager.canAssignToNameLocked(tableLogBufferImpl, str)) {
                throw new IllegalArgumentException("'" + str + "' is already registered");
            }
            Map map = dumpManager.tableLogBuffers;
            DumpsysEntry.TableLogBufferEntry tableLogBufferEntry = new DumpsysEntry.TableLogBufferEntry();
            tableLogBufferEntry.table = tableLogBufferImpl;
            tableLogBufferEntry.name = str;
            DumpPriority dumpPriority = DumpPriority.CRITICAL;
            VarHandle.storeStoreFence();
            map.put(str, tableLogBufferEntry);
        }
        return tableLogBufferImpl;
    }

    public final TableLogBuffer getOrCreate(int i, String str) {
        TableLogBuffer tableLogBuffer;
        synchronized (this.existingBuffers) {
            try {
                Object objCreate = this.existingBuffers.get(str);
                if (objCreate == null) {
                    objCreate = create(i, str);
                    this.existingBuffers.put(str, objCreate);
                }
                tableLogBuffer = (TableLogBuffer) objCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tableLogBuffer;
    }
}
