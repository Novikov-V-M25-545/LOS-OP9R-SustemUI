package com.android.systemui.statusbar.notification;

import android.icu.text.SimpleDateFormat;
import android.util.IndentingPrintWriter;
import com.android.systemui.DisplayCutoutBaseView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ColorUpdateLogger implements Dumpable {
    public static final Companion Companion = null;
    public static final SimpleDateFormat dateFormat = null;
    public final List frames = new ArrayList();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Frame {
        public abstract void dump(IndentingPrintWriter indentingPrintWriter);
    }

    static {
        new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
    }

    public ColorUpdateLogger(DumpManager dumpManager) {
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("enabled: ", false, indentingPrintWriterAsIndenting);
        List list = this.frames;
        indentingPrintWriterAsIndenting.append("frames").append((CharSequence) ": ").println(list.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Frame) it.next()).dump(indentingPrintWriterAsIndenting);
            }
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }
}
