package com.android.systemui.util.service;

import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.app.tracing.TraceStateLogger;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dreams.homecontrols.dagger.HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesObserver$1;
import com.android.systemui.dreams.homecontrols.service.HomeControlsRemoteProxy;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.service.ObservableServiceConnection;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PersistentConnectionManager implements Dumpable {
    public int mBaseReconnectDelayMs;
    public DelayableExecutor mBgExecutor;
    public AnonymousClass1 mConnectRunnable;
    public ObservableServiceConnection mConnection;
    public ObservableServiceConnection.Callback mConnectionCallback;
    public TraceStateLogger mConnectionReasonLogger;
    public ExecutorImpl.ExecutionToken mCurrentReconnectCancelable;
    public DumpManager mDumpManager;
    public String mDumpsysName;
    public int mMaxReconnectAttempts;
    public int mMinConnectionDuration;
    public HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesObserver$1 mObserver;
    public Observer$Callback mObserverCallback;
    public int mReconnectAttempts;
    public SystemClock mSystemClock;

    /* JADX INFO: renamed from: com.android.systemui.util.service.PersistentConnectionManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PersistentConnectionManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mConnectionReasonLogger.log("ConnectionReasonRetry");
            PersistentConnectionManager persistentConnectionManager = this.this$0;
            persistentConnectionManager.mCurrentReconnectCancelable = null;
            ObservableServiceConnection observableServiceConnection = persistentConnectionManager.mConnection;
            Executor executor = observableServiceConnection.mBgExecutor;
            ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(2);
            observableServiceConnection$$ExternalSyntheticLambda0.f$0 = observableServiceConnection;
            VarHandle.storeStoreFence();
            executor.execute(observableServiceConnection$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.service.PersistentConnectionManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ObservableServiceConnection.Callback {
        public long mStartTime;
        public /* synthetic */ PersistentConnectionManager this$0;

        @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
        public final void onConnected(HomeControlsRemoteProxy homeControlsRemoteProxy) {
            ((SystemClockImpl) this.this$0.mSystemClock).getClass();
            this.mStartTime = System.currentTimeMillis();
        }

        @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
        public final void onDisconnected(int i) {
            PersistentConnectionManager persistentConnectionManager = this.this$0;
            int i2 = persistentConnectionManager.mMinConnectionDuration;
            if (i == 4) {
                return;
            }
            if (this.mStartTime <= 0) {
                Log.e("PersistentConnManager", "onDisconnected called with invalid connection start time: " + this.mStartTime);
                return;
            }
            ((SystemClockImpl) persistentConnectionManager.mSystemClock).getClass();
            float fCurrentTimeMillis = System.currentTimeMillis() - this.mStartTime;
            this.mStartTime = -1L;
            if (fCurrentTimeMillis > i2) {
                Log.i("PersistentConnManager", "immediately reconnecting since service was connected for " + fCurrentTimeMillis + "ms which is longer than the min duration of " + i2 + "ms");
                persistentConnectionManager.mConnectionReasonLogger.log("ConnectionReasonMinDurationMet");
                persistentConnectionManager.mReconnectAttempts = 0;
                ObservableServiceConnection observableServiceConnection = persistentConnectionManager.mConnection;
                Executor executor = observableServiceConnection.mBgExecutor;
                ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(2);
                observableServiceConnection$$ExternalSyntheticLambda0.f$0 = observableServiceConnection;
                VarHandle.storeStoreFence();
                executor.execute(observableServiceConnection$$ExternalSyntheticLambda0);
                return;
            }
            ExecutorImpl.ExecutionToken executionToken = persistentConnectionManager.mCurrentReconnectCancelable;
            if (executionToken != null) {
                executionToken.run();
                persistentConnectionManager.mCurrentReconnectCancelable = null;
            }
            int i3 = persistentConnectionManager.mReconnectAttempts;
            if (i3 >= persistentConnectionManager.mMaxReconnectAttempts) {
                Log.d("PersistentConnManager", "exceeded max connection attempts.");
                return;
            }
            long jScalb = (long) Math.scalb(persistentConnectionManager.mBaseReconnectDelayMs, i3);
            Log.d("PersistentConnManager", "scheduling connection attempt in " + jScalb + "milliseconds");
            persistentConnectionManager.mCurrentReconnectCancelable = persistentConnectionManager.mBgExecutor.executeDelayed(persistentConnectionManager.mConnectRunnable, jScalb);
            persistentConnectionManager.mReconnectAttempts = persistentConnectionManager.mReconnectAttempts + 1;
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("mMaxReconnectAttempts: "), this.mMaxReconnectAttempts, printWriter, "mBaseReconnectDelayMs: "), this.mBaseReconnectDelayMs, printWriter, "mMinConnectionDuration: "), this.mMinConnectionDuration, printWriter, "mReconnectAttempts: ");
        sbM.append(this.mReconnectAttempts);
        printWriter.println(sbM.toString());
        ObservableServiceConnection observableServiceConnection = this.mConnection;
        observableServiceConnection.getClass();
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("ObservableServiceConnection state:");
        ObservableServiceConnection$$ExternalSyntheticLambda6 observableServiceConnection$$ExternalSyntheticLambda6 = new ObservableServiceConnection$$ExternalSyntheticLambda6(0);
        observableServiceConnection$$ExternalSyntheticLambda6.f$0 = observableServiceConnection;
        observableServiceConnection$$ExternalSyntheticLambda6.f$1 = indentingPrintWriterAsIndenting;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, observableServiceConnection$$ExternalSyntheticLambda6);
    }
}
