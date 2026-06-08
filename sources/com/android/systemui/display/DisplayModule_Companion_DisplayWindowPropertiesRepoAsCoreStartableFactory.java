package com.android.systemui.display;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DisplayModule_Companion_DisplayWindowPropertiesRepoAsCoreStartableFactory implements Provider {
    public static CoreStartable displayWindowPropertiesRepoAsCoreStartable(Lazy lazy) {
        CoreStartable coreStartable = StatusBarConnectedDisplays.FLAG.isTrue() ? (CoreStartable) lazy.get() : CoreStartable.NOP;
        coreStartable.getClass();
        return coreStartable;
    }
}
