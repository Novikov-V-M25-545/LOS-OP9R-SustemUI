package com.android.systemui.qs.tiles.base.domain.interactor;

import android.os.UserHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface QSTileDataInteractor extends QSTileAvailabilityInteractor {
    Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow);
}
