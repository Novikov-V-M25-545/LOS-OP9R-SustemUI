package com.android.systemui.statusbar.notification.row;

import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$2;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRebindingTracker implements CoreStartable {
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 activeKeys;
    public final CoroutineScope bgScope;
    public final ReadonlyStateFlow rebindingInProgressCount;
    public final StateFlowImpl rebindingKeys;

    public NotificationRebindingTracker(ActiveNotificationsInteractor activeNotificationsInteractor, CoroutineScope coroutineScope, CoroutineScope coroutineScope2) {
        this.bgScope = coroutineScope;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(EmptySet.INSTANCE);
        this.rebindingKeys = stateFlowImplMutableStateFlow;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$2 = activeNotificationsInteractor.allRepresentativeNotifications;
        NotificationRebindingTracker$special$$inlined$map$1 notificationRebindingTracker$special$$inlined$map$1 = new NotificationRebindingTracker$special$$inlined$map$1(0);
        notificationRebindingTracker$special$$inlined$map$1.$this_unsafeTransform$inlined = activeNotificationsInteractor$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.activeKeys = FlowKt.onEach(notificationRebindingTracker$special$$inlined$map$1, new NotificationRebindingTracker$special$$inlined$traceEach$default$1(new TraceStateLogger(6, TrackGroupUtils.trackGroup("shade", "activeKeys"), false), null));
        NotificationRebindingTracker$special$$inlined$map$1 notificationRebindingTracker$special$$inlined$map$12 = new NotificationRebindingTracker$special$$inlined$map$1(1);
        notificationRebindingTracker$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        String strTrackGroup = TrackGroupUtils.trackGroup("shade", "rebindingInProgressCount");
        this.rebindingInProgressCount = FlowKt.stateIn(FlowKt.onEach(FlowTracing.traceEmissionCount(notificationRebindingTracker$special$$inlined$map$12, strTrackGroup, false), new NotificationRebindingTracker$special$$inlined$traceEach$default$2(new TraceStateLogger(6, strTrackGroup, false), null)), coroutineScope2, SharingStarted.Companion.Eagerly, 0);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.bgScope, null, null, new NotificationRebindingTracker$syncRebindingKeysWithActiveKeys$1(this, null), 3);
    }
}
