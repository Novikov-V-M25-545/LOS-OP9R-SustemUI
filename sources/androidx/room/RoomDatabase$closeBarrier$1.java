package androidx.room;

import android.os.RemoteException;
import android.util.Log;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class RoomDatabase$closeBarrier$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        RoomDatabase roomDatabase = (RoomDatabase) this.receiver;
        ContextScope contextScope = roomDatabase.coroutineScope;
        if (contextScope == null) {
            contextScope = null;
        }
        CoroutineScopeKt.cancel(contextScope, null);
        InvalidationTracker invalidationTracker = roomDatabase.internalTracker;
        if (invalidationTracker == null) {
            invalidationTracker = null;
        }
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = invalidationTracker.multiInstanceInvalidationClient;
        if (multiInstanceInvalidationClient != null && multiInstanceInvalidationClient.stopped.compareAndSet(false, true)) {
            InvalidationTracker invalidationTracker2 = multiInstanceInvalidationClient.invalidationTracker;
            MultiInstanceInvalidationClient$observer$1 multiInstanceInvalidationClient$observer$1 = multiInstanceInvalidationClient.observer;
            ReentrantLock reentrantLock = invalidationTracker2.observerMapLock;
            reentrantLock.lock();
            try {
                ObserverWrapper observerWrapper = (ObserverWrapper) invalidationTracker2.observerMap.remove(multiInstanceInvalidationClient$observer$1);
                if (observerWrapper != null) {
                    if (invalidationTracker2.implementation.observedTableStates.onObserverRemoved$room_runtime(observerWrapper.tableIds)) {
                        RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new InvalidationTracker$removeObserver$1(invalidationTracker2, null));
                    }
                }
                try {
                    IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient.invalidationService;
                    if (iMultiInstanceInvalidationService != null) {
                        iMultiInstanceInvalidationService.unregisterCallback(multiInstanceInvalidationClient.invalidationCallback, multiInstanceInvalidationClient.clientId);
                    }
                } catch (RemoteException e) {
                    Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e);
                }
                multiInstanceInvalidationClient.appContext.unbindService(multiInstanceInvalidationClient.serviceConnection);
            } finally {
                reentrantLock.unlock();
            }
        }
        RoomConnectionManager roomConnectionManager = roomDatabase.connectionManager;
        RoomConnectionManager roomConnectionManager2 = roomConnectionManager != null ? roomConnectionManager : null;
        roomConnectionManager2.connectionPool.close();
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = roomConnectionManager2.supportOpenHelper;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.close();
        }
        return Unit.INSTANCE;
    }
}
