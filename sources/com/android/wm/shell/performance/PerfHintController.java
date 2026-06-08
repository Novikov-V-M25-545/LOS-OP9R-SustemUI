package com.android.wm.shell.performance;

import android.content.Context;
import android.os.PerformanceHintManager;
import android.os.Process;
import android.window.SystemPerformanceHinter;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.lang.invoke.VarHandle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PerfHintController {
    public SystemPerformanceHinter hinter;
    public Context mContext;
    public ShellCommandHandler mShellCommandHandler;

    /* JADX INFO: renamed from: com.android.wm.shell.performance.PerfHintController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ PerfHintController $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            PerformanceHintManager.Session sessionCreateHintSession;
            PerfHintController perfHintController = this.$tmp0;
            ShellCommandHandler shellCommandHandler = perfHintController.mShellCommandHandler;
            PerfHintController$onInit$1 perfHintController$onInit$1 = new PerfHintController$onInit$1();
            perfHintController$onInit$1.$tmp0 = perfHintController;
            VarHandle.storeStoreFence();
            shellCommandHandler.addDumpCallback(perfHintController$onInit$1, perfHintController);
            PerformanceHintManager performanceHintManager = (PerformanceHintManager) perfHintController.mContext.getSystemService(PerformanceHintManager.class);
            if (performanceHintManager == null || (sessionCreateHintSession = performanceHintManager.createHintSession(new int[]{Process.myTid()}, TimeUnit.SECONDS.toNanos(1L))) == null) {
                return;
            }
            perfHintController.hinter.setAdpfSession(sessionCreateHintSession);
        }
    }
}
