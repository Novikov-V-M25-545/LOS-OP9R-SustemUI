package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarConfigurationControllerModule_StoreFactory implements Provider {
    public static StatusBarConfigurationControllerStore store(Lazy lazy, Lazy lazy2) {
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            Object obj = lazy2.get();
            obj.getClass();
            return (StatusBarConfigurationControllerStore) obj;
        }
        Object obj2 = lazy.get();
        obj2.getClass();
        return (StatusBarConfigurationControllerStore) obj2;
    }
}
