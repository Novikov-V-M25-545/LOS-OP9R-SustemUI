package com.android.systemui.dump;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpsysEntry;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DumpManager {
    public Map buffers;
    public Map dumpables;
    public Map tableLogBuffers;

    public final boolean canAssignToNameLocked(Object obj, String str) {
        Object obj2;
        DumpsysEntry.DumpableEntry dumpableEntry = (DumpsysEntry.DumpableEntry) this.dumpables.get(str);
        if (dumpableEntry == null || (obj2 = dumpableEntry.dumpable) == null) {
            DumpsysEntry.LogBufferEntry logBufferEntry = (DumpsysEntry.LogBufferEntry) this.buffers.get(str);
            if (logBufferEntry != null) {
                obj2 = logBufferEntry.buffer;
            } else {
                DumpsysEntry.TableLogBufferEntry tableLogBufferEntry = (DumpsysEntry.TableLogBufferEntry) this.tableLogBuffers.get(str);
                obj2 = tableLogBufferEntry != null ? tableLogBufferEntry.table : null;
            }
        }
        return obj2 == null || Intrinsics.areEqual(obj, obj2);
    }

    public final synchronized Collection getDumpables() {
        return CollectionsKt.toList(this.dumpables.values());
    }

    public final synchronized Collection getLogBuffers() {
        return CollectionsKt.toList(this.buffers.values());
    }

    public final synchronized Collection getTableLogBuffers() {
        return CollectionsKt.toList(this.tableLogBuffers.values());
    }

    public final void registerCriticalDumpable(String str, Dumpable dumpable) {
        registerDumpable(str, dumpable, DumpPriority.CRITICAL);
    }

    public final void registerDumpable(String str, Dumpable dumpable) {
        registerDumpable(str, dumpable, DumpPriority.CRITICAL);
    }

    public final void registerNormalDumpable(Dumpable dumpable) {
        registerNormalDumpable(dumpable.getClass().getName(), dumpable);
    }

    public final synchronized void unregisterDumpable(String str) {
        this.dumpables.remove(str);
    }

    public final void registerNormalDumpable(String str, Dumpable dumpable) {
        registerDumpable(str, dumpable, DumpPriority.NORMAL);
    }

    public final synchronized void registerDumpable(String str, Dumpable dumpable, DumpPriority dumpPriority) {
        if (canAssignToNameLocked(dumpable, str)) {
            Map map = this.dumpables;
            DumpsysEntry.DumpableEntry dumpableEntry = new DumpsysEntry.DumpableEntry();
            dumpableEntry.dumpable = dumpable;
            dumpableEntry.name = str;
            dumpableEntry.priority = dumpPriority;
            VarHandle.storeStoreFence();
            map.put(str, dumpableEntry);
        } else {
            throw new IllegalArgumentException("'" + str + "' is already registered");
        }
    }

    public final synchronized void registerDumpable(Dumpable dumpable) {
        registerDumpable(dumpable.getClass().getName(), dumpable, DumpPriority.CRITICAL);
    }
}
