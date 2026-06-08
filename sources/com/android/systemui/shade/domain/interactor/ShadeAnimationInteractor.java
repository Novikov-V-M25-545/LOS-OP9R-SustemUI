package com.android.systemui.shade.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.shade.data.repository.ShadeAnimationRepository;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeAnimationInteractor {
    public final ReadonlyStateFlow isLaunchingActivity;
    public final ShadeAnimationRepository shadeAnimationRepository;

    public ShadeAnimationInteractor(ShadeAnimationRepository shadeAnimationRepository) {
        this.shadeAnimationRepository = shadeAnimationRepository;
        this.isLaunchingActivity = new ReadonlyStateFlow(shadeAnimationRepository.isLaunchingActivity);
    }

    public abstract StateFlow isAnyCloseAnimationRunning();

    public final void setIsLaunchingActivity(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this.shadeAnimationRepository.isLaunchingActivity, null);
    }
}
