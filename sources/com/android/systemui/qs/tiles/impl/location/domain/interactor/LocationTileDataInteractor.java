package com.android.systemui.qs.tiles.impl.location.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.util.kotlin.LocationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LocationTileDataInteractor implements QSTileDataInteractor {
    public LocationController locationController;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1IsLocationEnabledFlow = LocationControllerExtKt.isLocationEnabledFlow(this.locationController);
        LocationTileDataInteractor$tileData$$inlined$map$1 locationTileDataInteractor$tileData$$inlined$map$1 = new LocationTileDataInteractor$tileData$$inlined$map$1();
        locationTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1IsLocationEnabledFlow;
        VarHandle.storeStoreFence();
        return locationTileDataInteractor$tileData$$inlined$map$1;
    }
}
