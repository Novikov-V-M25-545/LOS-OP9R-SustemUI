package com.android.systemui.volume.ui.navigation;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.volume.VolumePanelFactory;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeNavigator {
    public final ActivityStarter activityStarter;
    public final SystemUIDialogFactory dialogFactory;
    public final CoroutineContext mainContext;
    public final UiEventLogger uiEventLogger;
    public final VolumePanelViewModel.Factory viewModelFactory;
    public final VolumePanelFactory volumePanelFactory;
    public final VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;

    public VolumeNavigator(CoroutineScope coroutineScope, CoroutineContext coroutineContext, VolumePanelFactory volumePanelFactory, ActivityStarter activityStarter, VolumePanelViewModel.Factory factory, SystemUIDialogFactory systemUIDialogFactory, UiEventLogger uiEventLogger, VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor) {
        this.mainContext = coroutineContext;
        this.volumePanelFactory = volumePanelFactory;
        this.activityStarter = activityStarter;
        this.viewModelFactory = factory;
        this.dialogFactory = systemUIDialogFactory;
        this.uiEventLogger = uiEventLogger;
        this.volumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
        ReadonlyStateFlow readonlyStateFlow = volumePanelGlobalStateInteractor.repository.globalState;
        VolumeNavigator$special$$inlined$map$1 volumeNavigator$special$$inlined$map$1 = new VolumeNavigator$special$$inlined$map$1();
        volumeNavigator$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.transformLatest(FlowKt.distinctUntilChanged(volumeNavigator$special$$inlined$map$1), new VolumeNavigator$special$$inlined$flatMapLatest$1(this, null)), coroutineScope);
    }
}
