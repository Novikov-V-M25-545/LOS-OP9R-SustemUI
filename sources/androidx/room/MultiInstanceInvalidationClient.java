package androidx.room;

import android.content.Context;
import android.content.Intent;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationClient {
    public Context appContext;
    public int clientId;
    public CoroutineScope coroutineScope;
    public SharedFlowImpl invalidatedTables;
    public MultiInstanceInvalidationClient$invalidationCallback$1 invalidationCallback;
    public IMultiInstanceInvalidationService invalidationService;
    public InvalidationTracker invalidationTracker;
    public String name;
    public MultiInstanceInvalidationClient$observer$1 observer;
    public MultiInstanceInvalidationClient$serviceConnection$1 serviceConnection;
    public AtomicBoolean stopped;

    public final void start(Intent intent) {
        if (this.stopped.compareAndSet(true, false)) {
            this.appContext.bindService(intent, this.serviceConnection, 1);
            InvalidationTracker invalidationTracker = this.invalidationTracker;
            MultiInstanceInvalidationClient$observer$1 multiInstanceInvalidationClient$observer$1 = this.observer;
            multiInstanceInvalidationClient$observer$1.getClass();
            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = invalidationTracker.implementation;
            Pair pairValidateTableNames$room_runtime = triggerBasedInvalidationTracker.validateTableNames$room_runtime(multiInstanceInvalidationClient$observer$1.tables);
            String[] strArr = (String[]) pairValidateTableNames$room_runtime.component1();
            int[] iArr = (int[]) pairValidateTableNames$room_runtime.component2();
            ObserverWrapper observerWrapper = new ObserverWrapper();
            observerWrapper.observer = multiInstanceInvalidationClient$observer$1;
            observerWrapper.tableIds = iArr;
            observerWrapper.tableNames = strArr;
            if (iArr.length != strArr.length) {
                throw new IllegalStateException("Check failed.");
            }
            observerWrapper.singleTableSet = strArr.length == 0 ? EmptySet.INSTANCE : Collections.singleton(strArr[0]);
            VarHandle.storeStoreFence();
            ReentrantLock reentrantLock = invalidationTracker.observerMapLock;
            reentrantLock.lock();
            try {
                ObserverWrapper observerWrapper2 = invalidationTracker.observerMap.containsKey(multiInstanceInvalidationClient$observer$1) ? (ObserverWrapper) MapsKt.getValue(invalidationTracker.observerMap, multiInstanceInvalidationClient$observer$1) : (ObserverWrapper) invalidationTracker.observerMap.put(multiInstanceInvalidationClient$observer$1, observerWrapper);
                reentrantLock.unlock();
                if (observerWrapper2 == null) {
                    triggerBasedInvalidationTracker.observedTableStates.onObserverAdded$room_runtime(iArr);
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }
}
