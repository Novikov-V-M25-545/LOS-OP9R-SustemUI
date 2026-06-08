package com.android.systemui.shade;

import android.os.UserHandle;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeModule_Companion_ProvidesBrightnessMirrorInteractorFactory implements Provider {
    public static BrightnessMirrorShowingInteractor providesBrightnessMirrorInteractor(Provider provider, Provider provider2) {
        if (UserHandle.myUserId() != 0) {
            Object obj = provider.get();
            obj.getClass();
            return (BrightnessMirrorShowingInteractor) obj;
        }
        Object obj2 = provider2.get();
        obj2.getClass();
        return (BrightnessMirrorShowingInteractor) obj2;
    }
}
