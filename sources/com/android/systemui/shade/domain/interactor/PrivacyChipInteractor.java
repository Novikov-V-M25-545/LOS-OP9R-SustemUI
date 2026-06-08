package com.android.systemui.shade.domain.interactor;

import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.PrivacyDialogControllerV2;
import com.android.systemui.shade.data.repository.PrivacyChipRepositoryImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyChipInteractor {
    public final CoroutineScope applicationScope;
    public final DeviceProvisionedController deviceProvisionedController;
    public final ReadonlyStateFlow isLocationIndicationEnabled;
    public final ReadonlyStateFlow isMicCameraIndicationEnabled;
    public final PrivacyDialogController privacyDialogController;
    public final PrivacyDialogControllerV2 privacyDialogControllerV2;
    public final ReadonlyStateFlow privacyItems;
    public final PrivacyChipRepositoryImpl repository;
    public final ShadeDialogContextInteractorImpl shadeDialogContextInteractor;

    public PrivacyChipInteractor(CoroutineScope coroutineScope, PrivacyChipRepositoryImpl privacyChipRepositoryImpl, PrivacyDialogController privacyDialogController, PrivacyDialogControllerV2 privacyDialogControllerV2, DeviceProvisionedController deviceProvisionedController, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        this.applicationScope = coroutineScope;
        this.repository = privacyChipRepositoryImpl;
        this.privacyDialogController = privacyDialogController;
        this.privacyDialogControllerV2 = privacyDialogControllerV2;
        this.deviceProvisionedController = deviceProvisionedController;
        this.shadeDialogContextInteractor = shadeDialogContextInteractorImpl;
        this.privacyItems = privacyChipRepositoryImpl.privacyItems;
        this.isMicCameraIndicationEnabled = privacyChipRepositoryImpl.isMicCameraIndicationEnabled;
        this.isLocationIndicationEnabled = privacyChipRepositoryImpl.isLocationIndicationEnabled;
    }
}
