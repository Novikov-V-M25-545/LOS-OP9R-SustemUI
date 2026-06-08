package com.android.systemui.statusbar.phone.dagger;

import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.phone.AutoHideControllerStore;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPhoneModule_Companion_AutoHideStoreFactory implements Provider {
    public static AutoHideControllerStore autoHideStore(Lazy lazy, Lazy lazy2) {
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            Object obj = lazy2.get();
            obj.getClass();
            return (AutoHideControllerStore) obj;
        }
        Object obj2 = lazy.get();
        obj2.getClass();
        return (AutoHideControllerStore) obj2;
    }
}
