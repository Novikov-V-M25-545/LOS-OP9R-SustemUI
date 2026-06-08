package com.android.systemui.statusbar.core;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.PluginDependencyProvider;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.core.StatusBarOrchestrator;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractor;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepositoryImpl;
import java.io.PrintWriter;
import java.util.Optional;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt$$ExternalSyntheticLambda1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarOrchestrator implements Dumpable {
    public final AutoHideController autoHideController;
    public final DistinctFlowImpl autoHideUpdate;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 barModeAppearance;
    public final DistinctFlowImpl barModeUpdate;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 barTransitionsAndDeviceAsleep;
    public final Optional bubblesOptional;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 controllerAndBouncerShowing;
    public final CoroutineScope coroutineScope;
    public final DemoModeController demoModeController;
    public final int displayId;
    public final DumpManager dumpManager;
    public final String dumpableName;
    public final CoroutineContext mainContext;
    public final StateFlowImpl phoneStatusBarTransitions;
    public final StateFlowImpl phoneStatusBarViewController;
    public final PluginDependencyProvider pluginDependencyProvider;
    public final NotificationRemoteInputManager remoteInputManager;
    public final ShadeSurface shadeSurface;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 shouldAnimateNextBarModeChange;
    public Job startJob;
    public final StatusBarIconRefreshInteractor statusBarIconRefreshInteractor;
    public final StatusBarInitializer statusBarInitializer;
    public final StatusBarModePerDisplayRepository statusBarModeRepository;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 statusBarVisible;
    public final StatusBarWindowController statusBarWindowController;
    public final StatusBarWindowStatePerDisplayRepository statusBarWindowStateRepository;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BarModeAppearance {
        public boolean animate;
        public PhoneStatusBarTransitions barTransitions;
        public boolean isTransientShown;
        public StatusBarMode statusBarMode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BarModeAppearance)) {
                return false;
            }
            BarModeAppearance barModeAppearance = (BarModeAppearance) obj;
            return this.animate == barModeAppearance.animate && Intrinsics.areEqual(this.barTransitions, barModeAppearance.barTransitions) && this.statusBarMode == barModeAppearance.statusBarMode && this.isTransientShown == barModeAppearance.isTransientShown;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isTransientShown) + ((this.statusBarMode.hashCode() + ((this.barTransitions.hashCode() + (Boolean.hashCode(this.animate) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "BarModeAppearance(animate=" + this.animate + ", barTransitions=" + this.barTransitions + ", statusBarMode=" + this.statusBarMode + ", isTransientShown=" + this.isTransientShown + ")";
        }
    }

    public StatusBarOrchestrator(int i, CoroutineScope coroutineScope, StatusBarWindowStatePerDisplayRepository statusBarWindowStatePerDisplayRepository, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarInitializer statusBarInitializer, StatusBarWindowController statusBarWindowController, StatusBarIconRefreshInteractor statusBarIconRefreshInteractor, CoroutineContext coroutineContext, AutoHideController autoHideController, DemoModeController demoModeController, PluginDependencyProvider pluginDependencyProvider, NotificationRemoteInputManager notificationRemoteInputManager, ShadeSurface shadeSurface, Optional optional, DumpManager dumpManager, PowerInteractor powerInteractor, PrimaryBouncerInteractor primaryBouncerInteractor) {
        this.displayId = i;
        this.coroutineScope = coroutineScope;
        this.statusBarWindowStateRepository = statusBarWindowStatePerDisplayRepository;
        this.statusBarModeRepository = statusBarModePerDisplayRepository;
        this.statusBarInitializer = statusBarInitializer;
        this.statusBarWindowController = statusBarWindowController;
        this.statusBarIconRefreshInteractor = statusBarIconRefreshInteractor;
        this.mainContext = coroutineContext;
        this.autoHideController = autoHideController;
        this.demoModeController = demoModeController;
        this.pluginDependencyProvider = pluginDependencyProvider;
        this.remoteInputManager = notificationRemoteInputManager;
        this.shadeSurface = shadeSurface;
        this.bubblesOptional = optional;
        this.dumpManager = dumpManager;
        this.dumpableName = i != 0 ? SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "StatusBarOrchestrator") : "StatusBarOrchestrator";
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.phoneStatusBarViewController = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.phoneStatusBarTransitions = stateFlowImplMutableStateFlow2;
        StatusBarModePerDisplayRepositoryImpl statusBarModePerDisplayRepositoryImpl = (StatusBarModePerDisplayRepositoryImpl) statusBarModePerDisplayRepository;
        StatusBarWindowStatePerDisplayRepositoryImpl statusBarWindowStatePerDisplayRepositoryImpl = (StatusBarWindowStatePerDisplayRepositoryImpl) statusBarWindowStatePerDisplayRepository;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(statusBarModePerDisplayRepositoryImpl.isTransientShown, powerInteractor.isAwake, statusBarWindowStatePerDisplayRepositoryImpl.windowState, new StatusBarOrchestrator$shouldAnimateNextBarModeChange$1(4, null));
        this.shouldAnimateNextBarModeChange = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        this.controllerAndBouncerShowing = FlowKt.flowCombine(FlowKt.filterNotNull(stateFlowImplMutableStateFlow), primaryBouncerInteractor.isShowing, StatusBarOrchestrator$controllerAndBouncerShowing$3.INSTANCE);
        this.barTransitionsAndDeviceAsleep = FlowKt.flowCombine(FlowKt.filterNotNull(stateFlowImplMutableStateFlow2), powerInteractor.isAsleep, StatusBarOrchestrator$barTransitionsAndDeviceAsleep$3.INSTANCE);
        this.statusBarVisible = FlowKt.flowCombine(statusBarModePerDisplayRepositoryImpl.statusBarMode, statusBarWindowStatePerDisplayRepositoryImpl.windowState, new StatusBarOrchestrator$statusBarVisible$1(3, null));
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2 = FlowKt.combine(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, FlowKt.filterNotNull(stateFlowImplMutableStateFlow2), statusBarModePerDisplayRepositoryImpl.statusBarMode, statusBarModePerDisplayRepositoryImpl.isTransientShown, StatusBarOrchestrator$barModeAppearance$3.INSTANCE);
        this.barModeAppearance = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2;
        final int i2 = 0;
        Function1 function1 = new Function1() { // from class: com.android.systemui.statusbar.core.StatusBarOrchestrator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                StatusBarOrchestrator.BarModeAppearance barModeAppearance = (StatusBarOrchestrator.BarModeAppearance) obj;
                switch (i2) {
                    case 0:
                        return new Pair(barModeAppearance.barTransitions, barModeAppearance.statusBarMode);
                    default:
                        return new Triple(barModeAppearance.barTransitions, barModeAppearance.statusBarMode, Boolean.valueOf(barModeAppearance.isTransientShown));
                }
            }
        };
        FlowKt__DistinctKt$$ExternalSyntheticLambda1 flowKt__DistinctKt$$ExternalSyntheticLambda1 = FlowKt__DistinctKt.defaultAreEquivalent;
        this.barModeUpdate = FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2, function1, flowKt__DistinctKt$$ExternalSyntheticLambda1);
        final int i3 = 1;
        this.autoHideUpdate = FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2, new Function1() { // from class: com.android.systemui.statusbar.core.StatusBarOrchestrator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                StatusBarOrchestrator.BarModeAppearance barModeAppearance = (StatusBarOrchestrator.BarModeAppearance) obj;
                switch (i3) {
                    case 0:
                        return new Pair(barModeAppearance.barTransitions, barModeAppearance.statusBarMode);
                    default:
                        return new Triple(barModeAppearance.barTransitions, barModeAppearance.statusBarMode, Boolean.valueOf(barModeAppearance.isTransientShown));
                }
            }
        }, flowKt__DistinctKt$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(((StatusBarWindowStatePerDisplayRepositoryImpl) this.statusBarWindowStateRepository).windowState.$$delegate_0.getValue());
        CentralSurfaces.dumpBarTransitions(printWriter, "PhoneStatusBarTransitions", (BarTransitions) this.phoneStatusBarTransitions.getValue());
    }
}
