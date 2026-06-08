package com.android.systemui;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import android.util.Slog;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.internal.os.BinderInternal;
import com.android.systemui.application.impl.SystemUIApplicationImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.dump.LogBufferEulogizer;
import com.android.systemui.dump.LogBufferFreezer;
import com.android.systemui.dump.SystemUIAuxiliaryDumpService;
import com.android.systemui.shared.system.UncaughtExceptionPreHandlerManager;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.BatteryStateNotifier;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class SystemUIService extends Service {
    public final BatteryStateNotifier mBatteryStateNotifier;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final DumpHandler mDumpHandler;
    public final LogBufferEulogizer mLogBufferEulogizer;
    public final LogBufferFreezer mLogBufferFreezer;
    public final Handler mMainHandler;
    public final UncaughtExceptionPreHandlerManager mUncaughtExceptionPreHandlerManager;

    /* JADX INFO: renamed from: com.android.systemui.SystemUIService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BinderInternal.BinderProxyCountEventListener {
        public final void onLimitReached(int i) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "uid ", " sent too many Binder proxies to uid ");
            sbM.append(Process.myUid());
            Slog.w("SystemUIService", sbM.toString());
        }
    }

    public SystemUIService(Handler handler, DumpHandler dumpHandler, BroadcastDispatcher broadcastDispatcher, LogBufferEulogizer logBufferEulogizer, LogBufferFreezer logBufferFreezer, BatteryStateNotifier batteryStateNotifier, UncaughtExceptionPreHandlerManager uncaughtExceptionPreHandlerManager) {
        this.mMainHandler = handler;
        this.mDumpHandler = dumpHandler;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mLogBufferEulogizer = logBufferEulogizer;
        this.mLogBufferFreezer = logBufferFreezer;
        this.mBatteryStateNotifier = batteryStateNotifier;
        this.mUncaughtExceptionPreHandlerManager = uncaughtExceptionPreHandlerManager;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (strArr.length == 0) {
            strArr = new String[]{"--dump-priority", "CRITICAL"};
        }
        this.mDumpHandler.dump(fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((SystemUIApplicationImpl) getApplication()).startSystemUserServicesIfNeeded();
        final LogBufferFreezer logBufferFreezer = this.mLogBufferFreezer;
        BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
        logBufferFreezer.getClass();
        BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, new BroadcastReceiver() { // from class: com.android.systemui.dump.LogBufferFreezer$attach$1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                LogBufferFreezer logBufferFreezer2 = logBufferFreezer;
                logBufferFreezer2.getClass();
                Trace.instantForTrack(4096L, "bugreport", "BUGREPORT_STARTED broadcast received");
                ExecutorImpl.ExecutionToken executionToken = logBufferFreezer2.pendingToken;
                if (executionToken != null) {
                    executionToken.run();
                }
                Log.i("LogBufferFreezer", "Freezing log buffers");
                DumpManager dumpManager = logBufferFreezer2.dumpManager;
                synchronized (dumpManager) {
                    Iterator it = dumpManager.buffers.values().iterator();
                    while (it.hasNext()) {
                        ((DumpsysEntry.LogBufferEntry) it.next()).buffer.freeze();
                    }
                }
                DelayableExecutor delayableExecutor = logBufferFreezer2.executor;
                LogBufferFreezer$onBugreportStarted$1 logBufferFreezer$onBugreportStarted$1 = new LogBufferFreezer$onBugreportStarted$1();
                logBufferFreezer$onBugreportStarted$1.this$0 = logBufferFreezer2;
                VarHandle.storeStoreFence();
                logBufferFreezer2.pendingToken = delayableExecutor.executeDelayed(logBufferFreezer$onBugreportStarted$1, logBufferFreezer2.freezeDuration);
            }
        }, new IntentFilter("com.android.internal.intent.action.BUGREPORT_STARTED"), logBufferFreezer.executor, UserHandle.ALL, 0, 48);
        UncaughtExceptionPreHandlerManager uncaughtExceptionPreHandlerManager = this.mUncaughtExceptionPreHandlerManager;
        SystemUIService$$ExternalSyntheticLambda0 systemUIService$$ExternalSyntheticLambda0 = new SystemUIService$$ExternalSyntheticLambda0();
        systemUIService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        uncaughtExceptionPreHandlerManager.registerHandler(systemUIService$$ExternalSyntheticLambda0);
        if (getResources().getBoolean(R.bool.config_showNotificationForUnknownBatteryState)) {
            BatteryStateNotifier batteryStateNotifier = this.mBatteryStateNotifier;
            ((BatteryControllerImpl) batteryStateNotifier.controller).addCallback(batteryStateNotifier);
        }
        boolean z = Build.IS_DEBUGGABLE;
        if (z && SystemProperties.getBoolean("debug.crash_sysui", false)) {
            throw new RuntimeException();
        }
        if (z) {
            BinderInternal.nSetBinderProxyCountEnabled(true);
            BinderInternal.nSetBinderProxyCountWatermarks(1000, 900, 950);
            BinderInternal.setBinderProxyCountCallback(new AnonymousClass1(), this.mMainHandler);
        }
        startServiceAsUser(new Intent(getApplicationContext(), (Class<?>) SystemUIAuxiliaryDumpService.class), UserHandle.SYSTEM);
    }
}
