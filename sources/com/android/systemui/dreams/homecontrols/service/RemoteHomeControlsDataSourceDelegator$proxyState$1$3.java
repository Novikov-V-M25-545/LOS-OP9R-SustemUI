package com.android.systemui.dreams.homecontrols.service;

import android.util.Log;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.util.service.ObservableServiceConnection;
import com.android.systemui.util.service.ObservableServiceConnection$$ExternalSyntheticLambda0;
import com.android.systemui.util.service.ObservableServiceConnection$$ExternalSyntheticLambda3;
import com.android.systemui.util.service.PersistentConnectionManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class RemoteHomeControlsDataSourceDelegator$proxyState$1$3 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ RemoteHomeControlsDataSourceDelegator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteHomeControlsDataSourceDelegator$proxyState$1$3(RemoteHomeControlsDataSourceDelegator remoteHomeControlsDataSourceDelegator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = remoteHomeControlsDataSourceDelegator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RemoteHomeControlsDataSourceDelegator$proxyState$1$3 remoteHomeControlsDataSourceDelegator$proxyState$1$3 = new RemoteHomeControlsDataSourceDelegator$proxyState$1$3(this.this$0, continuation);
        remoteHomeControlsDataSourceDelegator$proxyState$1$3.Z$0 = ((Boolean) obj).booleanValue();
        return remoteHomeControlsDataSourceDelegator$proxyState$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        RemoteHomeControlsDataSourceDelegator$proxyState$1$3 remoteHomeControlsDataSourceDelegator$proxyState$1$3 = (RemoteHomeControlsDataSourceDelegator$proxyState$1$3) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        remoteHomeControlsDataSourceDelegator$proxyState$1$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DreamLogger dreamLogger = this.this$0.logger;
        int i = 1;
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new RemoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0(1), null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        if (z) {
            PersistentConnectionManager persistentConnectionManager = (PersistentConnectionManager) this.this$0.connectionManager$delegate.getValue();
            DumpManager dumpManager = persistentConnectionManager.mDumpManager;
            ObservableServiceConnection observableServiceConnection = persistentConnectionManager.mConnection;
            dumpManager.registerCriticalDumpable(persistentConnectionManager.mDumpsysName, persistentConnectionManager);
            observableServiceConnection.addCallback(persistentConnectionManager.mConnectionCallback);
            persistentConnectionManager.mObserver.getClass();
            persistentConnectionManager.mConnectionReasonLogger.log("ConnectionReasonStart");
            persistentConnectionManager.mReconnectAttempts = 0;
            Executor executor = observableServiceConnection.mBgExecutor;
            ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(2);
            observableServiceConnection$$ExternalSyntheticLambda0.f$0 = observableServiceConnection;
            VarHandle.storeStoreFence();
            executor.execute(observableServiceConnection$$ExternalSyntheticLambda0);
        } else {
            PersistentConnectionManager persistentConnectionManager2 = (PersistentConnectionManager) this.this$0.connectionManager$delegate.getValue();
            ObservableServiceConnection observableServiceConnection2 = persistentConnectionManager2.mConnection;
            ObservableServiceConnection.Callback callback = persistentConnectionManager2.mConnectionCallback;
            if (ObservableServiceConnection.DEBUG) {
                observableServiceConnection2.getClass();
                Log.d("ObservableSvcConn", "removeCallback:" + callback);
            }
            Executor executor2 = observableServiceConnection2.mBgExecutor;
            ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(i);
            observableServiceConnection$$ExternalSyntheticLambda3.f$0 = observableServiceConnection2;
            observableServiceConnection$$ExternalSyntheticLambda3.f$1 = callback;
            VarHandle.storeStoreFence();
            executor2.execute(observableServiceConnection$$ExternalSyntheticLambda3);
            persistentConnectionManager2.mObserver.getClass();
            Executor executor3 = observableServiceConnection2.mBgExecutor;
            ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda02 = new ObservableServiceConnection$$ExternalSyntheticLambda0(1);
            observableServiceConnection$$ExternalSyntheticLambda02.f$0 = observableServiceConnection2;
            VarHandle.storeStoreFence();
            executor3.execute(observableServiceConnection$$ExternalSyntheticLambda02);
            persistentConnectionManager2.mDumpManager.unregisterDumpable(persistentConnectionManager2.mDumpsysName);
        }
        return Unit.INSTANCE;
    }
}
