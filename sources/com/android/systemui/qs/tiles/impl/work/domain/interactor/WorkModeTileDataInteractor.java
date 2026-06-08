package com.android.systemui.qs.tiles.impl.work.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.android.systemui.util.kotlin.ManagedProfileControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkModeTileDataInteractor implements QSTileDataInteractor {
    public ManagedProfileController profileController;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return ManagedProfileControllerExtKt.getHasActiveWorkProfile(this.profileController);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        Flow hasActiveWorkProfile = ManagedProfileControllerExtKt.getHasActiveWorkProfile(this.profileController);
        WorkModeTileDataInteractor$tileData$$inlined$map$1 workModeTileDataInteractor$tileData$$inlined$map$1 = new WorkModeTileDataInteractor$tileData$$inlined$map$1();
        workModeTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = hasActiveWorkProfile;
        workModeTileDataInteractor$tileData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return workModeTileDataInteractor$tileData$$inlined$map$1;
    }
}
