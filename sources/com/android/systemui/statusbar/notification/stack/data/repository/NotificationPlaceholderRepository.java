package com.android.systemui.statusbar.notification.stack.data.repository;

import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.state.SynchronouslyObservableState;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationPlaceholderRepository {
    public final Consumer accessibilityScrollEventConsumer;
    public final SynchronouslyObservableState qsPanelShapeInWindow;
    public final StateFlowImpl alphaForBrightnessMirror = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
    public final StateFlowImpl alphaForLockscreenFadeIn = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
    public final StateFlowImpl notificationShadeScrimBounds = StateFlowKt.MutableStateFlow(null);
    public final StateFlowImpl constrainedAvailableSpace = StateFlowKt.MutableStateFlow(0);
    public final StateFlowImpl shadeScrollState = StateFlowKt.MutableStateFlow(new ShadeScrollState());

    public NotificationPlaceholderRepository() {
        SynchronouslyObservableState synchronouslyObservableState = new SynchronouslyObservableState();
        synchronouslyObservableState.subscriptions = new ListenerSet();
        synchronouslyObservableState.value = null;
        VarHandle.storeStoreFence();
        this.qsPanelShapeInWindow = synchronouslyObservableState;
    }
}
