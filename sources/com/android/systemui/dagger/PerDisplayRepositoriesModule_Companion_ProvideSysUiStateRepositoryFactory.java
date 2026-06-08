package com.android.systemui.dagger;

import com.android.app.displaylib.DefaultDisplayOnlyInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.model.SysUIStateInstanceProvider;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PerDisplayRepositoriesModule_Companion_ProvideSysUiStateRepositoryFactory implements Provider {
    public static PerDisplayRepository provideSysUiStateRepository(PerDisplayInstanceRepositoryImpl.Factory factory, SysUIStateInstanceProvider sysUIStateInstanceProvider) {
        return ShadeWindowGoesAround.FLAG.isTrue() ? factory.create("SysUiStatePerDisplayRepo", sysUIStateInstanceProvider, null, false) : new DefaultDisplayOnlyInstanceRepositoryImpl("SysUiStatePerDisplayRepo", sysUIStateInstanceProvider);
    }
}
