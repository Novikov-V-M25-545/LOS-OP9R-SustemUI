package com.android.systemui.shade.domain.startable;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.shade.DispatchTouchLogger;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.transition.ScrimShadeTransitionController;
import com.android.systemui.shade.transition.ScrimShadeTransitionController$init$1;
import com.android.systemui.shade.transition.ScrimShadeTransitionController$init$2;
import com.android.systemui.shade.transition.ScrimShadeTransitionController$init$currentState$1;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeStartable implements CoreStartable {
    public final CoroutineScope applicationScope;
    public final ConfigurationRepository configurationRepository;
    public final Context context;
    public final NotificationShadeDepthController depthController;
    public final NotificationStackScrollLayoutController nsslc;
    public final PulseExpansionHandler pulseExpansionHandler;
    public final ScrimShadeTransitionController scrimShadeTransitionController;
    public final ShadeExpansionStateManager shadeExpansionStateManager;
    public final ShadeRepository shadeRepository;
    public final SplitShadeStateControllerImpl splitShadeStateController;
    public final LogBuffer touchLog;

    public ShadeStartable(CoroutineScope coroutineScope, Context context, LogBuffer logBuffer, ConfigurationRepository configurationRepository, ShadeRepository shadeRepository, Provider provider, Provider provider2, SplitShadeStateControllerImpl splitShadeStateControllerImpl, ScrimShadeTransitionController scrimShadeTransitionController, Provider provider3, ShadeExpansionStateManager shadeExpansionStateManager, PulseExpansionHandler pulseExpansionHandler, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationShadeDepthController notificationShadeDepthController) {
        this.applicationScope = coroutineScope;
        this.context = context;
        this.touchLog = logBuffer;
        this.configurationRepository = configurationRepository;
        this.shadeRepository = shadeRepository;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.scrimShadeTransitionController = scrimShadeTransitionController;
        this.shadeExpansionStateManager = shadeExpansionStateManager;
        this.pulseExpansionHandler = pulseExpansionHandler;
        this.nsslc = notificationStackScrollLayoutController;
        this.depthController = notificationShadeDepthController;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new ShadeStartable$hydrateShadeLayoutWidth$1(this, null), 7);
        DispatchTouchLogger dispatchTouchLogger = new DispatchTouchLogger();
        dispatchTouchLogger.buffer = this.touchLog;
        VarHandle.storeStoreFence();
        TouchLogger.touchLogger = dispatchTouchLogger;
        ScrimShadeTransitionController scrimShadeTransitionController = this.scrimShadeTransitionController;
        ShadeExpansionStateManager shadeExpansionStateManager = scrimShadeTransitionController.shadeExpansionStateManager;
        ScrimShadeTransitionController$init$currentState$1 scrimShadeTransitionController$init$currentState$1 = new ScrimShadeTransitionController$init$currentState$1();
        scrimShadeTransitionController$init$currentState$1.$tmp0 = scrimShadeTransitionController;
        VarHandle.storeStoreFence();
        scrimShadeTransitionController.lastExpansionEvent = shadeExpansionStateManager.addExpansionListener(scrimShadeTransitionController$init$currentState$1);
        scrimShadeTransitionController.onStateChanged();
        ScrimShadeTransitionController$init$1 scrimShadeTransitionController$init$1 = new ScrimShadeTransitionController$init$1();
        scrimShadeTransitionController$init$1.$tmp0 = scrimShadeTransitionController;
        VarHandle.storeStoreFence();
        shadeExpansionStateManager.stateListeners.add(scrimShadeTransitionController$init$1);
        DumpManager dumpManager = scrimShadeTransitionController.dumpManager;
        ScrimShadeTransitionController$init$2 scrimShadeTransitionController$init$2 = new ScrimShadeTransitionController$init$2();
        scrimShadeTransitionController$init$2.$tmp0 = scrimShadeTransitionController;
        VarHandle.storeStoreFence();
        dumpManager.registerNormalDumpable("ScrimShadeTransitionController", scrimShadeTransitionController$init$2);
        this.pulseExpansionHandler.stackScrollerController = this.nsslc;
    }
}
