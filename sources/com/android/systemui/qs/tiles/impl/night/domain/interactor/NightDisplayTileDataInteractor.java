package com.android.systemui.qs.tiles.impl.night.domain.interactor;

import android.content.Context;
import android.hardware.display.ColorDisplayManager;
import android.os.UserHandle;
import com.android.systemui.accessibility.data.repository.NightDisplayRepository;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.util.time.DateFormatUtil;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NightDisplayTileDataInteractor implements QSTileDataInteractor {
    public Context context;
    public DateFormatUtil dateFormatUtil;
    public NightDisplayRepository nightDisplayRepository;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(ColorDisplayManager.isNightDisplayAvailable(this.context)));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        Flow flowNightDisplayState = this.nightDisplayRepository.nightDisplayState(userHandle);
        NightDisplayTileDataInteractor$tileData$$inlined$map$1 nightDisplayTileDataInteractor$tileData$$inlined$map$1 = new NightDisplayTileDataInteractor$tileData$$inlined$map$1();
        nightDisplayTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowNightDisplayState;
        nightDisplayTileDataInteractor$tileData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return nightDisplayTileDataInteractor$tileData$$inlined$map$1;
    }
}
