package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.uimode.data.repository.ForceInvertRepositoryImpl;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarRegionSamplingInteractorImpl {
    public final Flow isRegionSamplingEnabled;
    public final StatusBarModeRepositoryStore statusBarModeRepositoryStore;

    public StatusBarRegionSamplingInteractorImpl(StatusBarModeRepositoryStore statusBarModeRepositoryStore, ForceInvertRepositoryImpl forceInvertRepositoryImpl) {
        this.statusBarModeRepositoryStore = statusBarModeRepositoryStore;
        this.isRegionSamplingEnabled = forceInvertRepositoryImpl.isForceInvertDark;
    }
}
