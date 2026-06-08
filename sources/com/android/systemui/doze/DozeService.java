package com.android.systemui.doze;

import android.content.Context;
import android.service.dreams.DreamService;
import android.util.Log;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.dagger.DozeComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.DozeServicePlugin;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class DozeService extends DreamService implements DozeMachine.Service, DozeServicePlugin.RequestDoze, PluginListener {
    public static final boolean DEBUG = Log.isLoggable("DozeService", 3);
    public final Executor mBgExecutor;
    public final DozeComponent.Builder mDozeComponentBuilder;
    public final DozeLog mDozeLog;
    public DozeMachine mDozeMachine;
    public DozeServicePlugin mDozePlugin;
    public final PluginManager mPluginManager;

    public static void $r8$lambda$WyOLEbIwvU4m6kUdHMSex0W1n8s(DozeService dozeService, float f) {
        LogBuffer logBuffer = dozeService.mDozeLog.mLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", logLevel, new DozeLogger$$ExternalSyntheticLambda3(0), null);
        double d = f;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.double1 = d;
        logMessageImpl.bool1 = false;
        logBuffer.commit(logMessageObtain);
        super.setDozeScreenBrightness(f);
        LogBuffer logBuffer2 = dozeService.mDozeLog.mLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("DozeLog", logLevel, new DozeLogger$$ExternalSyntheticLambda3(0), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.double1 = d;
        logMessageImpl2.bool1 = true;
        logBuffer2.commit(logMessageObtain2);
    }

    public DozeService(DozeComponent.Builder builder, PluginManager pluginManager, DozeLog dozeLog, Executor executor) {
        this.mDozeLog = dozeLog;
        this.mBgExecutor = executor;
        this.mDozeComponentBuilder = builder;
        setDebug(DEBUG);
        this.mPluginManager = pluginManager;
    }

    public final void dumpOnHandler(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dumpOnHandler(fileDescriptor, printWriter, strArr);
        DozeMachine dozeMachine = this.mDozeMachine;
        if (dozeMachine != null) {
            printWriter.print(" state=");
            printWriter.println(dozeMachine.mState);
            printWriter.print(" wakeLockHeldForCurrentState=");
            printWriter.println(dozeMachine.mWakeLockHeldForCurrentState);
            printWriter.print(" wakeLock=");
            printWriter.println(dozeMachine.mWakeLock);
            printWriter.println("Parts:");
            for (DozeMachine.Part part : dozeMachine.mParts) {
                part.dump(printWriter);
            }
        }
    }

    @Override // android.service.dreams.DreamService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        setWindowless(true);
        this.mPluginManager.addPluginListener(this, DozeServicePlugin.class, false);
        this.mDozeMachine = ((DaggerReferenceGlobalRootComponent.DozeComponentImpl) this.mDozeComponentBuilder.build(this)).getDozeMachine();
    }

    @Override // android.service.dreams.DreamService, android.app.Service
    public final void onDestroy() {
        PluginManager pluginManager = this.mPluginManager;
        if (pluginManager != null) {
            pluginManager.removePluginListener(this);
        }
        super.onDestroy();
        for (DozeMachine.Part part : this.mDozeMachine.mParts) {
            part.destroy();
        }
        this.mDozeMachine = null;
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStarted() {
        super.onDreamingStarted();
        this.mDozeMachine.requestState(DozeMachine.State.INITIALIZED);
        startDozing();
        DozeServicePlugin dozeServicePlugin = this.mDozePlugin;
        if (dozeServicePlugin != null) {
            dozeServicePlugin.onDreamingStarted();
        }
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStopped() {
        super.onDreamingStopped();
        this.mDozeMachine.requestState(DozeMachine.State.FINISH);
        DozeServicePlugin dozeServicePlugin = this.mDozePlugin;
        if (dozeServicePlugin != null) {
            dozeServicePlugin.onDreamingStopped();
        }
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginConnected(Plugin plugin, Context context) {
        DozeServicePlugin dozeServicePlugin = (DozeServicePlugin) plugin;
        this.mDozePlugin = dozeServicePlugin;
        dozeServicePlugin.setDozeRequester(this);
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginDisconnected(Plugin plugin) {
        DozeServicePlugin dozeServicePlugin = this.mDozePlugin;
        if (dozeServicePlugin != null) {
            dozeServicePlugin.onDreamingStopped();
            this.mDozePlugin = null;
        }
    }

    @Override // com.android.systemui.plugins.DozeServicePlugin.RequestDoze
    public final void onRequestHideDoze() {
        DozeMachine dozeMachine = this.mDozeMachine;
        if (dozeMachine != null) {
            dozeMachine.requestState(DozeMachine.State.DOZE);
        }
    }

    @Override // com.android.systemui.plugins.DozeServicePlugin.RequestDoze
    public final void onRequestShowDoze() {
        DozeMachine dozeMachine = this.mDozeMachine;
        if (dozeMachine != null) {
            dozeMachine.requestState(DozeMachine.State.DOZE_AOD);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    @Override // com.android.systemui.doze.DozeMachine.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void requestWakeUp(int r7) {
        /*
            r6 = this;
            java.lang.Class<android.os.PowerManager> r0 = android.os.PowerManager.class
            java.lang.Object r6 = r6.getSystemService(r0)
            android.os.PowerManager r6 = (android.os.PowerManager) r6
            long r0 = android.os.SystemClock.uptimeMillis()
            r2 = 3
            if (r7 == r2) goto L2a
            r3 = 15
            r4 = 4
            if (r7 == r4) goto L28
            r5 = 6
            if (r7 == r5) goto L2c
            if (r7 == r3) goto L26
            r2 = 9
            if (r7 == r2) goto L28
            r2 = 10
            if (r7 == r2) goto L23
            r2 = r4
            goto L2c
        L23:
            r2 = 17
            goto L2c
        L26:
            r2 = 1
            goto L2c
        L28:
            r2 = r3
            goto L2c
        L2a:
            r2 = 16
        L2c:
            java.lang.String r7 = com.android.systemui.doze.DozeLog.reasonToString(r7)
            java.lang.String r3 = "com.android.systemui:NODOZE "
            java.lang.String r7 = r3.concat(r7)
            r6.wakeUp(r0, r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeService.requestWakeUp(int):void");
    }

    @Override // com.android.systemui.doze.DozeMachine.Service
    public final void setDozeScreenBrightness(float f) {
        Executor executor = this.mBgExecutor;
        DozeService$$ExternalSyntheticLambda0 dozeService$$ExternalSyntheticLambda0 = new DozeService$$ExternalSyntheticLambda0();
        dozeService$$ExternalSyntheticLambda0.f$0 = this;
        dozeService$$ExternalSyntheticLambda0.f$1 = f;
        VarHandle.storeStoreFence();
        executor.execute(dozeService$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.doze.DozeMachine.Service
    public final void setDozeScreenState(int i) {
        this.mDozeLog.traceDisplayState(i, false);
        super.setDozeScreenState(i);
        this.mDozeLog.traceDisplayState(i, true);
        DozeMachine dozeMachine = this.mDozeMachine;
        if (dozeMachine != null) {
            for (DozeMachine.Part part : dozeMachine.mParts) {
                part.onScreenState(i);
            }
        }
    }
}
