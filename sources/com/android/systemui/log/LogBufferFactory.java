package com.android.systemui.log;

import android.app.ActivityManager;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpPriority;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.log.echo.LogcatEchoTrackerAlways;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogBufferFactory {
    public final DumpManager dumpManager;
    public final LogcatEchoTracker logcatEchoTracker;

    public LogBufferFactory(DumpManager dumpManager, LogcatEchoTracker logcatEchoTracker) {
        this.dumpManager = dumpManager;
        this.logcatEchoTracker = logcatEchoTracker;
    }

    public static LogBuffer create$default(LogBufferFactory logBufferFactory, String str, int i, boolean z, String str2, int i2) {
        LogcatEchoTracker logcatEchoTracker;
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = (i2 & 8) == 0;
        if ((i2 & 16) != 0) {
            str2 = "UI Events";
        }
        if (z2) {
            logBufferFactory.getClass();
            logcatEchoTracker = LogcatEchoTrackerAlways.INSTANCE;
        } else {
            logcatEchoTracker = logBufferFactory.logcatEchoTracker;
        }
        if (ActivityManager.isLowRamDeviceStatic()) {
            i = Math.min(i, 20);
        }
        LogBuffer logBuffer = new LogBuffer();
        logBuffer.name = str;
        logBuffer.maxSize = i;
        logBuffer.logcatEchoTracker = logcatEchoTracker;
        logBuffer.systrace = z;
        logBuffer.systraceTrackName = str2;
        logBuffer.buffer = new RingBuffer(i, new LogBuffer$$ExternalSyntheticLambda1());
        VarHandle.storeStoreFence();
        DumpManager dumpManager = logBufferFactory.dumpManager;
        synchronized (dumpManager) {
            if (!dumpManager.canAssignToNameLocked(logBuffer, str)) {
                throw new IllegalArgumentException("'" + str + "' is already registered");
            }
            Map map = dumpManager.buffers;
            DumpsysEntry.LogBufferEntry logBufferEntry = new DumpsysEntry.LogBufferEntry();
            logBufferEntry.buffer = logBuffer;
            logBufferEntry.name = str;
            DumpPriority dumpPriority = DumpPriority.CRITICAL;
            VarHandle.storeStoreFence();
            map.put(str, logBufferEntry);
        }
        return logBuffer;
    }

    public final LogBuffer create(int i, String str) {
        return create$default(this, str, i, false, null, 28);
    }

    public final LogBuffer create(int i, String str, boolean z) {
        return create$default(this, str, i, z, null, 24);
    }
}
