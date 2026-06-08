package com.android.systemui.log.table;

import android.os.Trace;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.impl.LogProxyDefault;
import com.android.systemui.log.table.TableChange;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TableLogBufferImpl implements TableLogBuffer {
    public RingBuffer buffer;
    public Map lastEvictedValues;
    public LogProxyDefault localLogcat;
    public LogcatEchoTracker logcatEchoTracker;
    public String name;
    public SystemClock systemClock;
    public TableRowLoggerImpl tempRow;

    @Override // com.android.systemui.Dumpable
    public final synchronized void dump(PrintWriter printWriter, String[] strArr) {
        try {
            printWriter.append("SystemUI StateChangeTableSection START: ").println(this.name);
            printWriter.append("version ").println("1");
            Iterator it = CollectionsKt.sortedWith(this.lastEvictedValues.values(), new TableLogBufferImpl$dump$$inlined$sortedBy$1()).iterator();
            while (it.hasNext()) {
                dump((TableChange) it.next(), printWriter);
            }
            int size = this.buffer.getSize();
            for (int i = 0; i < size; i++) {
                dump((TableChange) this.buffer.get(i), printWriter);
            }
            printWriter.append("SystemUI StateChangeTableSection END: ").println(this.name);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void echoToDesiredEndpoints(TableChange tableChange) {
        LogcatEchoTracker logcatEchoTracker = this.logcatEchoTracker;
        String str = this.name;
        LogLevel logLevel = LogLevel.DEBUG;
        if ((logcatEchoTracker.isBufferLoggable(logLevel, str) || logcatEchoTracker.isTagLoggable(logLevel, tableChange.columnName)) && tableChange.hasData()) {
            LogProxyDefault logProxyDefault = this.localLogcat;
            String str2 = TableLogBufferImplKt.TABLE_LOG_DATE_FORMAT.format(Long.valueOf(tableChange.timestamp)) + "|" + tableChange.getName() + "|" + tableChange.getVal();
            logProxyDefault.getClass();
            Log.d(str, str2);
        }
    }

    public final synchronized void logChange(String str, boolean z, Function1 function1) {
        TableRowLoggerImpl tableRowLoggerImpl = this.tempRow;
        ((SystemClockImpl) this.systemClock).getClass();
        tableRowLoggerImpl.timestamp = System.currentTimeMillis();
        tableRowLoggerImpl.columnPrefix = str;
        tableRowLoggerImpl.isInitial = z;
        function1.invoke(tableRowLoggerImpl);
    }

    public final synchronized void logDiffs(String str, Diffable diffable, Diffable diffable2) {
        TableRowLoggerImpl tableRowLoggerImpl = this.tempRow;
        ((SystemClockImpl) this.systemClock).getClass();
        tableRowLoggerImpl.timestamp = System.currentTimeMillis();
        tableRowLoggerImpl.columnPrefix = str;
        tableRowLoggerImpl.isInitial = false;
        diffable2.logDiffs(diffable, tableRowLoggerImpl);
    }

    public final synchronized TableChange obtain(long j, String str, String str2, boolean z) {
        TableChange tableChange;
        try {
            if (StringsKt.contains(str, "|", false)) {
                throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("columnPrefix cannot contain | but was ", str));
            }
            if (StringsKt.contains(str2, "|", false)) {
                throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("columnName cannot contain | but was ", str2));
            }
            tableChange = (TableChange) this.buffer.advance();
            if (tableChange.hasData()) {
                saveEvictedValue(tableChange);
            }
            tableChange.reset(j, str, str2, z);
        } catch (Throwable th) {
            throw th;
        }
        return tableChange;
    }

    public final void saveEvictedValue(TableChange tableChange) {
        Trace.beginSection("TableLogBuffer#saveEvictedValue");
        String name = tableChange.getName();
        TableChange tableChange2 = (TableChange) this.lastEvictedValues.get(name);
        if (tableChange2 == null) {
            tableChange2 = new TableChange();
            this.lastEvictedValues.put(name, tableChange2);
        }
        TableChange tableChange3 = tableChange2;
        tableChange3.reset(tableChange.timestamp, tableChange.columnPrefix, tableChange.columnName, tableChange.isInitial);
        int iOrdinal = tableChange.type.ordinal();
        if (iOrdinal == 0) {
            String str = tableChange.str;
            tableChange3.type = TableChange.DataType.STRING;
            tableChange3.str = str != null ? StringsKt.take(500, str) : null;
        } else if (iOrdinal == 1) {
            boolean z = tableChange.bool;
            tableChange3.type = TableChange.DataType.BOOLEAN;
            tableChange3.bool = z;
        } else if (iOrdinal == 2) {
            Integer num = tableChange.f39int;
            tableChange3.type = TableChange.DataType.INT;
            tableChange3.f39int = num;
        } else if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Trace.endSection();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TableRowLoggerImpl implements TableRowLogger {
        public String columnPrefix;
        public boolean isInitial;
        public TableLogBufferImpl tableLogBuffer;
        public long timestamp;

        @Override // com.android.systemui.log.table.TableRowLogger
        public final void logChange(String str, String str2) {
            TableLogBufferImpl tableLogBufferImpl = this.tableLogBuffer;
            long j = this.timestamp;
            String str3 = this.columnPrefix;
            boolean z = this.isInitial;
            Trace.beginSection("TableLogBuffer#logChange(string)");
            TableChange tableChangeObtain = tableLogBufferImpl.obtain(j, str3, str, z);
            tableChangeObtain.type = TableChange.DataType.STRING;
            tableChangeObtain.str = str2 != null ? StringsKt.take(500, str2) : null;
            tableLogBufferImpl.echoToDesiredEndpoints(tableChangeObtain);
            Trace.endSection();
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public final void logChange(String str, boolean z) {
            TableLogBufferImpl tableLogBufferImpl = this.tableLogBuffer;
            long j = this.timestamp;
            String str2 = this.columnPrefix;
            boolean z2 = this.isInitial;
            Trace.beginSection("TableLogBuffer#logChange(boolean)");
            TableChange tableChangeObtain = tableLogBufferImpl.obtain(j, str2, str, z2);
            tableChangeObtain.type = TableChange.DataType.BOOLEAN;
            tableChangeObtain.bool = z;
            tableLogBufferImpl.echoToDesiredEndpoints(tableChangeObtain);
            Trace.endSection();
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public final void logChange(int i, String str) {
            TableLogBufferImpl tableLogBufferImpl = this.tableLogBuffer;
            long j = this.timestamp;
            String str2 = this.columnPrefix;
            Integer numValueOf = Integer.valueOf(i);
            boolean z = this.isInitial;
            Trace.beginSection("TableLogBuffer#logChange(int)");
            TableChange tableChangeObtain = tableLogBufferImpl.obtain(j, str2, str, z);
            tableChangeObtain.type = TableChange.DataType.INT;
            tableChangeObtain.f39int = numValueOf;
            tableLogBufferImpl.echoToDesiredEndpoints(tableChangeObtain);
            Trace.endSection();
        }
    }

    public final void logChange(String str, String str2, String str3, boolean z) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("TableLogBuffer#logChange(string)");
        TableChange tableChangeObtain = obtain(jCurrentTimeMillis, str, str2, z);
        tableChangeObtain.type = TableChange.DataType.STRING;
        tableChangeObtain.str = str3 != null ? StringsKt.take(500, str3) : null;
        echoToDesiredEndpoints(tableChangeObtain);
        Trace.endSection();
    }

    public static void dump(TableChange tableChange, PrintWriter printWriter) {
        if (tableChange.hasData()) {
            printWriter.print(TableLogBufferImplKt.TABLE_LOG_DATE_FORMAT.format(Long.valueOf(tableChange.timestamp)));
            printWriter.print("|");
            printWriter.print(tableChange.getName());
            printWriter.print("|");
            printWriter.print(tableChange.getVal());
            printWriter.println();
        }
    }

    public final void logChange(String str, String str2, boolean z, boolean z2) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("TableLogBuffer#logChange(boolean)");
        TableChange tableChangeObtain = obtain(jCurrentTimeMillis, str, str2, z2);
        tableChangeObtain.type = TableChange.DataType.BOOLEAN;
        tableChangeObtain.bool = z;
        echoToDesiredEndpoints(tableChangeObtain);
        Trace.endSection();
    }

    public final void logChange(String str, String str2, Integer num, boolean z) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("TableLogBuffer#logChange(int)");
        TableChange tableChangeObtain = obtain(jCurrentTimeMillis, str, str2, z);
        tableChangeObtain.type = TableChange.DataType.INT;
        tableChangeObtain.f39int = num;
        echoToDesiredEndpoints(tableChangeObtain);
        Trace.endSection();
    }
}
