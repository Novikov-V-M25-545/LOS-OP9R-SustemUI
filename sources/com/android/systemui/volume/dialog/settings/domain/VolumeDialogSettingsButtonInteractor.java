package com.android.systemui.volume.dialog.settings.domain;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.volume.dialog.domain.interactor.DesktopAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSettingsButtonInteractor {
    public DesktopAudioTileDetailsFeatureInteractor desktopAudioTileDetailsFeatureInteractor;
    public DeviceProvisionedController deviceProvisionedController;
    public ReadonlyStateFlow isVisible;
    public VolumeDialogVisibilityInteractor visibilityInteractor;
    public VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;
}
