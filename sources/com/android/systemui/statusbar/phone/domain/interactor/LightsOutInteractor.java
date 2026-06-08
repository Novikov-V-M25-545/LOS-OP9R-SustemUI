package com.android.systemui.statusbar.phone.domain.interactor;

import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LightsOutInteractor {
    public final StatusBarModeRepositoryStore repository;

    public LightsOutInteractor(StatusBarModeRepositoryStore statusBarModeRepositoryStore) {
        this.repository = statusBarModeRepositoryStore;
    }
}
