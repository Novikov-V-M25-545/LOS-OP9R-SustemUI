package com.android.systemui.dump;

import android.os.Trace;
import java.io.PrintWriter;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DumpsysTableLogger {
    public final List columns;
    public final List rows;
    public final String sectionName;

    public DumpsysTableLogger(String str, List list, List list2) {
        this.sectionName = str;
        this.columns = list;
        this.rows = list2;
    }

    public final void printTableData(PrintWriter printWriter) {
        Trace.beginSection("DumpsysTableLogger#printTableData");
        PrintWriter printWriterAppend = printWriter.append("SystemUI TableSection START: ");
        String str = this.sectionName;
        printWriterAppend.println(str);
        printWriter.append("version ").println("1");
        CollectionsKt.joinTo$default(this.columns, printWriter, "|", null, 124);
        printWriter.println();
        int size = this.columns.size();
        for (List list : this.rows) {
            if (list.size() == size) {
                CollectionsKt.joinTo$default(list, printWriter, "|", null, 124);
                printWriter.println();
            }
        }
        printWriter.append("SystemUI TableSection END: ").println(str);
        Trace.endSection();
    }
}
