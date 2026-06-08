package com.android.systemui.dump;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface DumpsysEntry {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DumpableEntry implements DumpsysEntry {
        public Dumpable dumpable;
        public String name;
        public DumpPriority priority;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DumpableEntry)) {
                return false;
            }
            DumpableEntry dumpableEntry = (DumpableEntry) obj;
            return Intrinsics.areEqual(this.dumpable, dumpableEntry.dumpable) && Intrinsics.areEqual(this.name, dumpableEntry.name) && this.priority == dumpableEntry.priority;
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.priority.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.dumpable.hashCode() * 31, this.name, 31);
        }

        public final String toString() {
            return "DumpableEntry(dumpable=" + this.dumpable + ", name=" + this.name + ", priority=" + this.priority + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LogBufferEntry implements DumpsysEntry {
        public LogBuffer buffer;
        public String name;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogBufferEntry)) {
                return false;
            }
            LogBufferEntry logBufferEntry = (LogBufferEntry) obj;
            return Intrinsics.areEqual(this.buffer, logBufferEntry.buffer) && Intrinsics.areEqual(this.name, logBufferEntry.name);
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode() + (this.buffer.hashCode() * 31);
        }

        public final String toString() {
            return "LogBufferEntry(buffer=" + this.buffer + ", name=" + this.name + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TableLogBufferEntry implements DumpsysEntry {
        public String name;
        public TableLogBufferImpl table;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TableLogBufferEntry)) {
                return false;
            }
            TableLogBufferEntry tableLogBufferEntry = (TableLogBufferEntry) obj;
            return Intrinsics.areEqual(this.table, tableLogBufferEntry.table) && Intrinsics.areEqual(this.name, tableLogBufferEntry.name);
        }

        @Override // com.android.systemui.dump.DumpsysEntry
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode() + (this.table.hashCode() * 31);
        }

        public final String toString() {
            return "TableLogBufferEntry(table=" + this.table + ", name=" + this.name + ")";
        }
    }

    String getName();
}
