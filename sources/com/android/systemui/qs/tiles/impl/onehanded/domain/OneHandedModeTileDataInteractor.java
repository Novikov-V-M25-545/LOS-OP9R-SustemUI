package com.android.systemui.qs.tiles.impl.onehanded.domain;

import android.os.UserHandle;
import com.android.systemui.accessibility.data.repository.OneHandedModeRepositoryImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.wm.shell.onehanded.OneHanded;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneHandedModeTileDataInteractor implements QSTileDataInteractor {
    public OneHandedModeRepositoryImpl oneHandedModeRepository;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(OneHanded.sIsSupportOneHandedMode));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        Flow flowIsEnabled = this.oneHandedModeRepository.isEnabled(userHandle);
        OneHandedModeTileDataInteractor$tileData$$inlined$map$1 oneHandedModeTileDataInteractor$tileData$$inlined$map$1 = new OneHandedModeTileDataInteractor$tileData$$inlined$map$1();
        oneHandedModeTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowIsEnabled;
        VarHandle.storeStoreFence();
        return oneHandedModeTileDataInteractor$tileData$$inlined$map$1;
    }
}
