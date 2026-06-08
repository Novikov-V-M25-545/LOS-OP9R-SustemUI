package com.android.systemui.statusbar.dagger;

import com.android.systemui.statusbar.data.repository.LightBarControllerStoreImpl;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarModule_Companion_LightBarControllerFactory implements Provider {
    public static LightBarControllerImpl lightBarController(LightBarControllerStoreImpl lightBarControllerStoreImpl) {
        return (LightBarControllerImpl) lightBarControllerStoreImpl.getDefaultDisplay();
    }
}
