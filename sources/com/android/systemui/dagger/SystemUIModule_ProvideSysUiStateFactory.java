package com.android.systemui.dagger;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.model.SysUiState;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SystemUIModule_ProvideSysUiStateFactory implements Provider {
    public static SysUiState provideSysUiState(PerDisplayRepository perDisplayRepository) {
        SysUiState sysUiState = (SysUiState) perDisplayRepository.get(0);
        sysUiState.getClass();
        return sysUiState;
    }
}
