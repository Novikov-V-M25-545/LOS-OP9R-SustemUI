package com.android.systemui.navigation.data.repository;

import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NavigationRepository {
    public final NavigationModeController controller;
    public final Flow isGesturalMode = FlowConflatedKt.conflatedCallbackFlow(new NavigationRepository$isGesturalMode$1(this, null));

    public NavigationRepository(NavigationModeController navigationModeController) {
        this.controller = navigationModeController;
    }
}
