package com.android.systemui.globalactions;

import androidx.lifecycle.Observer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$$ExternalSyntheticLambda1 implements Observer {
    public /* synthetic */ GlobalActionsDialogLite f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f$0.mHandler.sendEmptyMessage(1);
    }
}
