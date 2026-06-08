package com.android.wm.shell.common.pip;

import android.window.SystemPerformanceHinter;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipPerfHintController {
    public ShellExecutor mMainExecutor;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public SystemPerformanceHinter mSystemPerformanceHinter;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipHighPerfSession implements AutoCloseable {
        public static final Map sActiveSessions = new WeakHashMap();
        public String mReason;
        public SystemPerformanceHinter.HighPerfSession mSession;

        @Override // java.lang.AutoCloseable
        public final void close() {
            sActiveSessions.remove(this);
            this.mSession.close();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7222560070951514468L, 0, "PipPerfHintController", toString());
            }
        }

        public final void finalize() {
            this.mSession.close();
        }

        public final String toString() {
            return "[" + super.toString() + "] initially started due to: " + this.mReason;
        }
    }

    public final PipHighPerfSession startSession(Consumer consumer, String str) {
        Map map = PipHighPerfSession.sActiveSessions;
        if (map.size() == 20) {
            return null;
        }
        SystemPerformanceHinter.HighPerfSession highPerfSessionStartSession = this.mSystemPerformanceHinter.startSession(3, this.mPipDisplayLayoutState.mDisplayId, "pip-high-perf-session");
        PipHighPerfSession pipHighPerfSession = new PipHighPerfSession();
        pipHighPerfSession.mSession = highPerfSessionStartSession;
        pipHighPerfSession.mReason = str;
        map.put(pipHighPerfSession, Boolean.TRUE);
        VarHandle.storeStoreFence();
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipPerfHintController$$ExternalSyntheticLambda0 pipPerfHintController$$ExternalSyntheticLambda0 = new PipPerfHintController$$ExternalSyntheticLambda0();
        pipPerfHintController$$ExternalSyntheticLambda0.f$0 = pipHighPerfSession;
        pipPerfHintController$$ExternalSyntheticLambda0.f$1 = consumer;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).executeDelayed(pipPerfHintController$$ExternalSyntheticLambda0, 20000L);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2113210064412554747L, 0, "PipPerfHintController", pipHighPerfSession.toString());
        }
        return pipHighPerfSession;
    }
}
