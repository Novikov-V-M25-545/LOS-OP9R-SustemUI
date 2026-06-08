package com.android.systemui.lifecycle;

import android.view.Choreographer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotViewBindingRoot$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ SnapshotViewBindingRoot this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        try {
            SnapshotViewBindingRoot.access$bindInvalidatedBindings(this.this$0);
        } finally {
            this.this$0.isFrameScheduled = false;
        }
    }
}
