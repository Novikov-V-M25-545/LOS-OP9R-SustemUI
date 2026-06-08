package com.android.systemui.biometrics;

import android.content.Context;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.RemoteException;
import android.os.Trace;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.util.concurrency.ExecutionImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsDisplayMode {
    public AuthController authController;
    public Context context;
    public Request currentRequest;
    public ExecutionImpl execution;
    public UdfpsLogger logger;

    public final void disable() {
        this.execution.mainLooper.isCurrentThread();
        UdfpsLogger udfpsLogger = this.logger;
        udfpsLogger.getClass();
        LogLevel logLevel = LogLevel.VERBOSE;
        LogBuffer logBuffer = udfpsLogger.logBuffer;
        logBuffer.log("UdfpsDisplayMode", logLevel, "disable", null);
        Request request = this.currentRequest;
        if (request == null) {
            logBuffer.log("UdfpsDisplayMode", LogLevel.WARNING, "disable | already disabled", null);
            return;
        }
        Trace.beginSection("UdfpsDisplayMode.disable");
        try {
            IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback = this.authController.mUdfpsRefreshRateRequestCallback;
            iUdfpsRefreshRateRequestCallback.getClass();
            iUdfpsRefreshRateRequestCallback.onRequestDisabled(request.displayId);
            logBuffer.log("UdfpsDisplayMode", logLevel, "disable | removed the UDFPS refresh rate request", null);
        } catch (RemoteException e) {
            LogLevel logLevel2 = LogLevel.ERROR;
            KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 = new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6();
            keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6.f$0 = "disable";
            VarHandle.storeStoreFence();
            logBuffer.commit(logBuffer.obtain("UdfpsDisplayMode", logLevel2, keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6, e));
        }
        this.currentRequest = null;
        logBuffer.log("UdfpsDisplayMode", LogLevel.WARNING, "disable | onDisabled is null", null);
        Trace.endSection();
    }
}
