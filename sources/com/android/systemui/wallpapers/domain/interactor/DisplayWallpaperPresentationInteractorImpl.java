package com.android.systemui.wallpapers.domain.interactor;

import android.view.Display;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayWallpaperPresentationInteractorImpl implements DisplayWallpaperPresentationInteractor {
    public Lazy deviceProvisioningRepository;
    public Display display;
    public CoroutineScope displayCoroutineScope;
    public Lazy keyguardDisplayManager;
    public Lazy keyguardInteractor;
    public kotlin.Lazy presentationFactoryFlow$delegate;

    @Override // com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor
    public final StateFlow getPresentationFactoryFlow() {
        return (StateFlow) this.presentationFactoryFlow$delegate.getValue();
    }
}
