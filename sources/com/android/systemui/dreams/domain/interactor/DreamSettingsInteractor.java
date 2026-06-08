package com.android.systemui.dreams.domain.interactor;

import com.android.systemui.dreams.data.repository.DreamSettingsRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamSettingsInteractor {
    public final DreamSettingsInteractor$special$$inlined$map$1 dreamingEnabled;
    public final Flow whenToDream;

    public DreamSettingsInteractor(DreamSettingsRepositoryImpl dreamSettingsRepositoryImpl) {
        Flow whenToDreamState = dreamSettingsRepositoryImpl.getWhenToDreamState();
        this.whenToDream = whenToDreamState;
        DreamSettingsInteractor$special$$inlined$map$1 dreamSettingsInteractor$special$$inlined$map$1 = new DreamSettingsInteractor$special$$inlined$map$1();
        dreamSettingsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = whenToDreamState;
        VarHandle.storeStoreFence();
        this.dreamingEnabled = dreamSettingsInteractor$special$$inlined$map$1;
    }
}
