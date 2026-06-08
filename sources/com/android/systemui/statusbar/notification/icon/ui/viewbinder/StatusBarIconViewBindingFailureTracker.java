package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.util.IndentingPrintWriter;
import com.android.systemui.CoreStartable;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconViewBindingFailureTracker implements CoreStartable {
    public Collection aodFailures;
    public Collection shelfFailures;
    public Collection statusBarFailures;

    public StatusBarIconViewBindingFailureTracker() {
        EmptyList emptyList = EmptyList.INSTANCE;
        this.aodFailures = emptyList;
        this.statusBarFailures = emptyList;
        this.shelfFailures = emptyList;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        Collection collection = this.aodFailures;
        indentingPrintWriterAsIndenting.append("AOD Icon binding failures:").append((CharSequence) ": ").println(collection.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            Collection collection2 = this.statusBarFailures;
            indentingPrintWriterAsIndenting.append("Status Bar Icon binding failures:").append((CharSequence) ": ").println(collection2.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    indentingPrintWriterAsIndenting.println(it2.next());
                }
                indentingPrintWriterAsIndenting.decreaseIndent();
                Collection collection3 = this.shelfFailures;
                indentingPrintWriterAsIndenting.append("Shelf Icon binding failures:").append((CharSequence) ": ").println(collection3.size());
                indentingPrintWriterAsIndenting.increaseIndent();
                try {
                    Iterator it3 = collection3.iterator();
                    while (it3.hasNext()) {
                        indentingPrintWriterAsIndenting.println(it3.next());
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
