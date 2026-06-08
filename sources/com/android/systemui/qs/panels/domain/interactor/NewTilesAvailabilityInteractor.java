package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NewTilesAvailabilityInteractor {
    public final Map availabilityInteractors;

    public NewTilesAvailabilityInteractor(Map map, UserRepositoryImpl userRepositoryImpl) {
        this.availabilityInteractors = map;
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = userRepositoryImpl.selectedUserInfo;
        NewTilesAvailabilityInteractor$special$$inlined$map$1 newTilesAvailabilityInteractor$special$$inlined$map$1 = new NewTilesAvailabilityInteractor$special$$inlined$map$1(0);
        newTilesAvailabilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        LatestConflatedKt.flatMapLatestConflated(newTilesAvailabilityInteractor$special$$inlined$map$1, new NewTilesAvailabilityInteractor$newTilesAvailable$2(this, null));
    }
}
