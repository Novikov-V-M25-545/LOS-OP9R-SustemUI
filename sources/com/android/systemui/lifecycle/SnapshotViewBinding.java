package com.android.systemui.lifecycle;

import android.view.View;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotViewBinding implements View.OnAttachStateChangeListener {
    public SnapshotViewBindingKt$$ExternalSyntheticLambda0 onError;
    public Function0 performBind;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
        if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
            try {
                SnapshotViewBindingRoot snapshotViewBindingRootAccess$getBindingRoot = SnapshotViewBindingKt.access$getBindingRoot(view.getRootView());
                snapshotViewBindingRootAccess$getBindingRoot.observer.observeReads(this, snapshotViewBindingRootAccess$getBindingRoot.onBindingChanged, this.performBind);
                mutableSnapshotTakeNestedMutableSnapshot.apply().check();
            } finally {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
            }
        } finally {
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        SnapshotViewBindingRoot snapshotViewBindingRootAccess$getBindingRoot = SnapshotViewBindingKt.access$getBindingRoot(view.getRootView());
        snapshotViewBindingRootAccess$getBindingRoot.observer.clear(this);
        snapshotViewBindingRootAccess$getBindingRoot.invalidatedBindings.remove(this);
    }
}
