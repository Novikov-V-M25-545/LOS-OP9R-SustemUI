package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.DerivedStateObserver;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 implements DerivedStateObserver {
    public /* synthetic */ SnapshotStateObserver.ObservedScopeMap this$0;

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void done() {
        SnapshotStateObserver.ObservedScopeMap observedScopeMap = this.this$0;
        observedScopeMap.deriveStateScopeCount--;
    }

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void start() {
        this.this$0.deriveStateScopeCount++;
    }
}
