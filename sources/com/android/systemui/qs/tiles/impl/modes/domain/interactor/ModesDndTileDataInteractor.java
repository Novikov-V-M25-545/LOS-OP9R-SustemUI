package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.os.UserHandle;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.settingslib.notification.modes.ZenModeDescriptions;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDndTileDataInteractor implements QSTileDataInteractor {
    public CoroutineDispatcher bgDispatcher;
    public ZenModeDescriptions zenModeDescriptions;
    public ZenModeInteractor zenModeInteractor;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.FALSE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return tileData();
    }

    public final Flow tileData() {
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(this.zenModeInteractor.dndMode);
        ModesDndTileDataInteractor$tileData$$inlined$map$1 modesDndTileDataInteractor$tileData$$inlined$map$1 = new ModesDndTileDataInteractor$tileData$$inlined$map$1();
        modesDndTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        modesDndTileDataInteractor$tileData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowExtKt.traceAs(modesDndTileDataInteractor$tileData$$inlined$map$1, "tileData"), this.bgDispatcher));
    }
}
