package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridState$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LazyGridState f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$1;
        LazyLayoutPrefetchState.NestedPrefetchScopeImpl nestedPrefetchScopeImpl = (LazyLayoutPrefetchState.NestedPrefetchScopeImpl) obj;
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot), currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null);
        int i2 = nestedPrefetchScopeImpl.nestedPrefetchItemCount;
        if (i2 == -1) {
            i2 = 2;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            nestedPrefetchScopeImpl.schedulePrecomposition(i + i3);
        }
        return Unit.INSTANCE;
    }
}
