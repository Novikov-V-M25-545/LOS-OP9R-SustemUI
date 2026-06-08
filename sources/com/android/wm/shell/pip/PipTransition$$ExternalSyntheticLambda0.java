package com.android.wm.shell.pip;

import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda0 implements SurfaceControl.TransactionCommittedListener {
    public /* synthetic */ PipTransition f$0;

    @Override // android.view.SurfaceControl.TransactionCommittedListener
    public final void onTransactionCommitted() {
        this.f$0.fadeExistingPip(true);
    }
}
