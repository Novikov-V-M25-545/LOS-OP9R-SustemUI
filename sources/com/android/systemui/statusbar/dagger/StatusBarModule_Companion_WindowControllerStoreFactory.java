package com.android.systemui.statusbar.dagger;

import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarModule_Companion_WindowControllerStoreFactory implements Provider {
    public static StatusBarWindowControllerStore windowControllerStore(Lazy lazy, Lazy lazy2) {
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            Object obj = lazy.get();
            obj.getClass();
            return (StatusBarWindowControllerStore) obj;
        }
        Object obj2 = lazy2.get();
        obj2.getClass();
        return (StatusBarWindowControllerStore) obj2;
    }
}
