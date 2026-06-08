package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarContentInsetsViewModel {
    public final Flow contentArea = FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new StatusBarContentInsetsViewModel$contentArea$1(this, null)), new StatusBarContentInsetsViewModel$contentArea$2(this, null)));
    public final StatusBarContentInsetsProvider statusBarContentInsetsProvider;

    public StatusBarContentInsetsViewModel(StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
        this.statusBarContentInsetsProvider = statusBarContentInsetsProvider;
    }
}
