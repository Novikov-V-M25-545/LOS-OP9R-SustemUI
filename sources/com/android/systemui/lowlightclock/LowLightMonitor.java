package com.android.systemui.lowlightclock;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.dreams.domain.interactor.DreamSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.user.domain.interactor.UserLockedInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightMonitor implements CoreStartable {
    public final LowLightMonitor$special$$inlined$map$1 anyDoze;
    public final CommandRegistry commandRegistry;
    public final LowLightMonitor$special$$inlined$map$1 dreamEnabled;
    public final Flow isDeviceIdleAndNotDozing;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isLowLight;
    public final StateFlowImpl isLowLightForced;
    public final StateFlowImpl isLowLightFromSensor;
    public final Flow isScreenOn;
    public final LowLightLogger logger;
    public final Lazy lowLightDreamManager;
    public final ComponentName lowLightDreamService;
    public final PackageManager packageManager;
    public final UiEventLogger uiEventLogger;
    public final UserLockedInteractor userLockedInteractor;

    public LowLightMonitor(Lazy lazy, DreamSettingsInteractor dreamSettingsInteractor, DisplayStateInteractor displayStateInteractor, LowLightLogger lowLightLogger, ComponentName componentName, PackageManager packageManager, CoroutineScope coroutineScope, CommandRegistry commandRegistry, UserLockedInteractor userLockedInteractor, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, UiEventLogger uiEventLogger) {
        this.lowLightDreamManager = lazy;
        this.logger = lowLightLogger;
        this.lowLightDreamService = componentName;
        this.packageManager = packageManager;
        this.commandRegistry = commandRegistry;
        this.userLockedInteractor = userLockedInteractor;
        this.uiEventLogger = uiEventLogger;
        this.isScreenOn = FlowKt.distinctUntilChanged(BooleanFlowOperators.not(((DisplayStateInteractorImpl) displayStateInteractor).isDefaultDisplayOff));
        Flow flow = dreamSettingsInteractor.whenToDream;
        LowLightMonitor$special$$inlined$map$1 lowLightMonitor$special$$inlined$map$1 = new LowLightMonitor$special$$inlined$map$1(0);
        lowLightMonitor$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.dreamEnabled = lowLightMonitor$special$$inlined$map$1;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.isLowLightForced = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isLowLightFromSensor = stateFlowImplMutableStateFlow2;
        this.isLowLight = FlowKt.flowCombine(stateFlowImplMutableStateFlow, stateFlowImplMutableStateFlow2, new LowLightMonitor$isLowLight$1(3, null));
        Flow flow2 = keyguardInteractor.dozeTransitionModel;
        LowLightMonitor$special$$inlined$map$1 lowLightMonitor$special$$inlined$map$12 = new LowLightMonitor$special$$inlined$map$1(1);
        lowLightMonitor$special$$inlined$map$12.$this_unsafeTransform$inlined = flow2;
        VarHandle.storeStoreFence();
        this.anyDoze = lowLightMonitor$special$$inlined$map$12;
        this.isDeviceIdleAndNotDozing = BooleanFlowOperators.allOf(BooleanFlowOperators.not(lowLightMonitor$special$$inlined$map$12), BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{keyguardInteractor.isDreaming, keyguardInteractor.isKeyguardShowing, powerInteractor.isAsleep})));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
