package com.android.systemui.qs.tiles.impl.reducebrightness.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.ReduceBrightColorsController;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.util.kotlin.ReduceBrightColorsControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReduceBrightColorsTileDataInteractor implements QSTileDataInteractor {
    public CoroutineContext bgCoroutineContext;
    public boolean isAvailable;
    public ReduceBrightColorsController reduceBrightColorsController;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(this.isAvailable));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(ReduceBrightColorsControllerExtKt.isEnabled(this.reduceBrightColorsController));
        ReduceBrightColorsTileDataInteractor$tileData$$inlined$map$1 reduceBrightColorsTileDataInteractor$tileData$$inlined$map$1 = new ReduceBrightColorsTileDataInteractor$tileData$$inlined$map$1();
        reduceBrightColorsTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(reduceBrightColorsTileDataInteractor$tileData$$inlined$map$1, this.bgCoroutineContext);
    }
}
