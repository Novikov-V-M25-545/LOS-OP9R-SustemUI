package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.systemui.display.data.repository.PerDisplayStore;
import com.android.systemui.display.data.repository.SingleDisplayStore;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleDisplayStatusBarContentInsetsViewModelStore implements StatusBarContentInsetsViewModelStore, PerDisplayStore {
    public final /* synthetic */ SingleDisplayStore $$delegate_0;

    public SingleDisplayStatusBarContentInsetsViewModelStore(StatusBarContentInsetsViewModel statusBarContentInsetsViewModel) {
        this.$$delegate_0 = new SingleDisplayStore(statusBarContentInsetsViewModel);
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        return (StatusBarContentInsetsViewModel) this.$$delegate_0.defaultDisplay;
    }
}
