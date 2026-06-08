package com.android.systemui.statusbar.events;

import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SystemEventChipAnimationControllerModule_Companion_ControllerFactory implements Provider {
    public static SystemEventChipAnimationController controller(Lazy lazy, Lazy lazy2) {
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            Object obj = lazy2.get();
            obj.getClass();
            return (SystemEventChipAnimationController) obj;
        }
        Object obj2 = lazy.get();
        obj2.getClass();
        return (SystemEventChipAnimationController) obj2;
    }
}
