package com.android.systemui.statusbar.pipeline.mobile.ui;

import android.view.View;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileViewLogger implements Dumpable {
    public final LogBuffer buffer;
    public final Map collectionStatuses;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger$dump$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BiConsumer {
        public /* synthetic */ PrintWriter $pw;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            this.$pw.println("viewId=" + ((String) obj) + ", isCollecting=" + ((Boolean) obj2));
        }
    }

    public MobileViewLogger(LogBuffer logBuffer, DumpManager dumpManager) {
        this.buffer = logBuffer;
        dumpManager.registerNormalDumpable(this);
        this.collectionStatuses = new LinkedHashMap();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Collection statuses per view:---");
        Map map = this.collectionStatuses;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pw = printWriter;
        VarHandle.storeStoreFence();
        map.forEach(anonymousClass1);
    }

    public final void logNewViewBinding(View view, Object obj, String str) {
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(1);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = Integer.toHexString(System.identityHashCode(view));
        logMessageImpl.str2 = Integer.toHexString(System.identityHashCode(obj));
        logMessageImpl.str3 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logUiAdapterSubIdsSentToIconController(List list, boolean z) {
        LogLevel logLevel = LogLevel.INFO;
        MobileViewLogger$$ExternalSyntheticLambda0 mobileViewLogger$$ExternalSyntheticLambda0 = new MobileViewLogger$$ExternalSyntheticLambda0(2);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", logLevel, mobileViewLogger$$ExternalSyntheticLambda0, null);
        ((LogMessageImpl) logMessageObtain).str1 = list.toString();
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
    }
}
