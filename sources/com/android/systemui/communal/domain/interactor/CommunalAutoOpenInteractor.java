package com.android.systemui.communal.domain.interactor;

import com.android.systemui.common.domain.interactor.BatteryInteractorDeprecated;
import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAutoOpenInteractor {
    public final boolean allowSwipeAlways;
    public final DockManager dockManager;
    public final ReadonlyStateFlow isDevicePluggedIn;
    public final PosturingInteractor posturingInteractor;
    public final CommunalAutoOpenInteractor$special$$inlined$map$1 suppressionReason;

    public CommunalAutoOpenInteractor(CommunalSettingsInteractor communalSettingsInteractor, CoroutineContext coroutineContext, BatteryInteractorDeprecated batteryInteractorDeprecated, BatteryInteractor batteryInteractor, PosturingInteractor posturingInteractor, DockManager dockManager, boolean z) {
        this.posturingInteractor = posturingInteractor;
        this.dockManager = dockManager;
        this.allowSwipeAlways = z;
        this.isDevicePluggedIn = batteryInteractor.isPluggedIn;
        Flow flowFlowOn = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(communalSettingsInteractor.whenToStartHub, new CommunalAutoOpenInteractor$shouldAutoOpen$1(this, null)), coroutineContext);
        CommunalAutoOpenInteractor$special$$inlined$map$1 communalAutoOpenInteractor$special$$inlined$map$1 = new CommunalAutoOpenInteractor$special$$inlined$map$1();
        communalAutoOpenInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOn;
        communalAutoOpenInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.suppressionReason = communalAutoOpenInteractor$special$$inlined$map$1;
    }
}
