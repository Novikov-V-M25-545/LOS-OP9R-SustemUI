package com.android.systemui.wallpapers.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayWallpaperPresentationInteractorImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplayWallpaperPresentationInteractorImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl = this.f$0;
        return FlowKt.stateIn(FlowKt.flowCombine(((KeyguardInteractor) displayWallpaperPresentationInteractorImpl.keyguardInteractor.get()).isKeyguardShowing, ((DeviceProvisioningRepositoryImpl) displayWallpaperPresentationInteractorImpl.deviceProvisioningRepository.get()).isDeviceProvisioned, new DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1(displayWallpaperPresentationInteractorImpl, null)), displayWallpaperPresentationInteractorImpl.displayCoroutineScope, SharingStarted.Companion.Eagerly, DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE);
    }
}
