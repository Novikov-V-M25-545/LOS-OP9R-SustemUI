package com.android.systemui.shade;

import com.android.systemui.CoreStartable;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareWithShadeWindowModule_ProvideShadeDisplaysInteractorCoreStartableFactory implements Provider {
    public static CoreStartable provideShadeDisplaysInteractorCoreStartable(Provider provider) {
        if (!ShadeWindowGoesAround.FLAG.isTrue()) {
            return CoreStartable.NOP;
        }
        Object obj = provider.get();
        obj.getClass();
        return (CoreStartable) obj;
    }
}
