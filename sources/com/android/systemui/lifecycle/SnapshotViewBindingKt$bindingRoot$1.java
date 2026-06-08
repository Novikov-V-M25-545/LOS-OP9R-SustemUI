package com.android.systemui.lifecycle;

import android.view.View;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotViewBindingKt$bindingRoot$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ SnapshotViewBindingRoot $newRoot;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$newRoot.observer.start();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        SnapshotViewBindingRoot snapshotViewBindingRoot = this.$newRoot;
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = snapshotViewBindingRoot.observer.applyUnsubscribe;
        if (snapshot$Companion$$ExternalSyntheticLambda0 != null) {
            snapshot$Companion$$ExternalSyntheticLambda0.dispose();
        }
        snapshotViewBindingRoot.choreographer.removeFrameCallback(snapshotViewBindingRoot.frameCallback);
        snapshotViewBindingRoot.isFrameScheduled = false;
        snapshotViewBindingRoot.invalidatedBindings.clear();
    }
}
