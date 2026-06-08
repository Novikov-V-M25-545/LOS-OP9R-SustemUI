package com.android.systemui.statusbar.featurepods.av;

import com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AvControlsChipModule_ProvideAvControlsChipInteractorFactory implements Provider {
    public static AvControlsChipInteractor provideAvControlsChipInteractor(AvControlsChipModule avControlsChipModule, Provider provider) {
        avControlsChipModule.getClass();
        Object obj = provider.get();
        obj.getClass();
        return (AvControlsChipInteractor) obj;
    }
}
