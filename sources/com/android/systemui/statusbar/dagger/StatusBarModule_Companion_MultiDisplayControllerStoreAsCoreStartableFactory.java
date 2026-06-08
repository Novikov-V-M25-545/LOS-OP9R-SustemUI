package com.android.systemui.statusbar.dagger;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarModule_Companion_MultiDisplayControllerStoreAsCoreStartableFactory implements Provider {
    public static CoreStartable multiDisplayControllerStoreAsCoreStartable(Lazy lazy) {
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            return CoreStartable.NOP;
        }
        Object obj = lazy.get();
        obj.getClass();
        return (CoreStartable) obj;
    }
}
