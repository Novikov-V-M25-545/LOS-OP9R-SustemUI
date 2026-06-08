package com.android.systemui.qs.tiles.impl.airplane.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AirplaneModeTileDataInteractor implements QSTileDataInteractor {
    public AirplaneModeRepositoryImpl airplaneModeRepository;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        ReadonlyStateFlow readonlyStateFlow2 = this.airplaneModeRepository.isAirplaneMode;
        AirplaneModeTileDataInteractor$tileData$$inlined$map$1 airplaneModeTileDataInteractor$tileData$$inlined$map$1 = new AirplaneModeTileDataInteractor$tileData$$inlined$map$1();
        airplaneModeTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        return airplaneModeTileDataInteractor$tileData$$inlined$map$1;
    }
}
