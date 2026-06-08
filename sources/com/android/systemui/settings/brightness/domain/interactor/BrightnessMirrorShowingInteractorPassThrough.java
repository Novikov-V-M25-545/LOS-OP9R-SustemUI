package com.android.systemui.settings.brightness.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.settings.brightness.data.repository.BrightnessMirrorShowingRepository;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BrightnessMirrorShowingInteractorPassThrough implements BrightnessMirrorShowingInteractor {
    public final BrightnessMirrorShowingRepository brightnessMirrorShowingRepository;
    public final ReadonlyStateFlow isShowing;

    public BrightnessMirrorShowingInteractorPassThrough(BrightnessMirrorShowingRepository brightnessMirrorShowingRepository) {
        this.brightnessMirrorShowingRepository = brightnessMirrorShowingRepository;
        this.isShowing = brightnessMirrorShowingRepository.isShowing;
    }

    @Override // com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public final StateFlow isShowing() {
        return this.isShowing;
    }

    @Override // com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public final void setMirrorShowing(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this.brightnessMirrorShowingRepository._isShowing, null);
    }
}
