package androidx.compose.runtime.snapshots;

import androidx.collection.MutableObjectIntMap;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotStateObserver$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ SnapshotStateObserver f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SnapshotStateObserver snapshotStateObserver = this.f$0;
        synchronized (snapshotStateObserver.observedScopeMapsLock) {
            SnapshotStateObserver.ObservedScopeMap observedScopeMap = snapshotStateObserver.currentMap;
            observedScopeMap.getClass();
            Object obj2 = observedScopeMap.currentScope;
            obj2.getClass();
            int i = observedScopeMap.currentToken;
            MutableObjectIntMap mutableObjectIntMap = observedScopeMap.currentScopeReads;
            if (mutableObjectIntMap == null) {
                mutableObjectIntMap = new MutableObjectIntMap();
                observedScopeMap.currentScopeReads = mutableObjectIntMap;
                observedScopeMap.scopeToValues.set(obj2, mutableObjectIntMap);
            }
            observedScopeMap.recordRead(obj, i, obj2, mutableObjectIntMap);
        }
        return Unit.INSTANCE;
    }
}
