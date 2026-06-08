package androidx.room;

import android.os.RemoteException;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class InvalidationTracker$implementation$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Collection collectionBuild;
        Set set = (Set) obj;
        InvalidationTracker invalidationTracker = (InvalidationTracker) this.receiver;
        ReentrantLock reentrantLock = invalidationTracker.observerMapLock;
        reentrantLock.lock();
        try {
            List<ObserverWrapper> list = CollectionsKt.toList(invalidationTracker.observerMap.values());
            reentrantLock.unlock();
            for (ObserverWrapper observerWrapper : list) {
                int[] iArr = observerWrapper.tableIds;
                int length = iArr.length;
                if (length == 0) {
                    collectionBuild = EmptySet.INSTANCE;
                } else if (length != 1) {
                    SetBuilder setBuilder = new SetBuilder();
                    int length2 = iArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length2) {
                        int i3 = i2 + 1;
                        if (set.contains(Integer.valueOf(iArr[i]))) {
                            setBuilder.add(observerWrapper.tableNames[i2]);
                        }
                        i++;
                        i2 = i3;
                    }
                    collectionBuild = setBuilder.build();
                } else {
                    collectionBuild = set.contains(Integer.valueOf(iArr[0])) ? observerWrapper.singleTableSet : EmptySet.INSTANCE;
                }
                if (!collectionBuild.isEmpty()) {
                    MultiInstanceInvalidationClient multiInstanceInvalidationClient = observerWrapper.observer.this$0;
                    if (!multiInstanceInvalidationClient.stopped.get()) {
                        try {
                            IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient.invalidationService;
                            if (iMultiInstanceInvalidationService != null) {
                                iMultiInstanceInvalidationService.broadcastInvalidation(multiInstanceInvalidationClient.clientId, (String[]) collectionBuild.toArray(new String[0]));
                            }
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Cannot broadcast invalidation", e);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
