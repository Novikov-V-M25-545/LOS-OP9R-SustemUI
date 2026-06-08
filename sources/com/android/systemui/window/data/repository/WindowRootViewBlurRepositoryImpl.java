package com.android.systemui.window.data.repository;

import android.view.CrossWindowBlurListeners;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowRootViewBlurRepositoryImpl {
    public NotificationShadeDepthController.AnonymousClass1 blurAppliedListener;
    public final StateFlowImpl blurRequestedByShade;
    public final Executor executor;
    public final ReadonlyStateFlow isBlurSupported;
    public final StateFlowImpl scaleRequestedByShade;
    public final StateFlowImpl trackingShadeMotion;

    public WindowRootViewBlurRepositoryImpl(CrossWindowBlurListeners crossWindowBlurListeners, Executor executor, CoroutineScope coroutineScope) {
        this.executor = executor;
        Boolean bool = Boolean.FALSE;
        this.trackingShadeMotion = StateFlowKt.MutableStateFlow(bool);
        this.blurRequestedByShade = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this.scaleRequestedByShade = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this.isBlurSupported = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new WindowRootViewBlurRepositoryImpl$isBlurSupported$1(crossWindowBlurListeners, this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
    }
}
