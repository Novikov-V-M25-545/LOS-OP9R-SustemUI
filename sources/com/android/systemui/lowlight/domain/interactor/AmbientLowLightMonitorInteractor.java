package com.android.systemui.lowlight.domain.interactor;

import com.android.systemui.lowlight.data.repository.NoOpAmbientLightModeMonitorRepository;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AmbientLowLightMonitorInteractor {
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 currentMonitor = FlowKt.flowOf(null);

    public AmbientLowLightMonitorInteractor(NoOpAmbientLightModeMonitorRepository noOpAmbientLightModeMonitorRepository) {
    }
}
