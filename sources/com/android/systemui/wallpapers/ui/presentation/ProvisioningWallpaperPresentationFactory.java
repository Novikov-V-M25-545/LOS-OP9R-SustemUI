package com.android.systemui.wallpapers.ui.presentation;

import android.app.Presentation;
import android.view.Display;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProvisioningWallpaperPresentationFactory implements WallpaperPresentationFactory {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass189 presentationFactory;

    public ProvisioningWallpaperPresentationFactory(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass189 anonymousClass189) {
        this.presentationFactory = anonymousClass189;
    }

    @Override // com.android.systemui.wallpapers.ui.presentation.WallpaperPresentationFactory
    public final Presentation create(Display display) {
        return this.presentationFactory.create(display);
    }
}
