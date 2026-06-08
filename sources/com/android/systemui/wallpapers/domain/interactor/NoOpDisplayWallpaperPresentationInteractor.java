package com.android.systemui.wallpapers.domain.interactor;

import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpDisplayWallpaperPresentationInteractor implements DisplayWallpaperPresentationInteractor {
    public static final NoOpDisplayWallpaperPresentationInteractor INSTANCE = new NoOpDisplayWallpaperPresentationInteractor();
    public static final StateFlowImpl presentationFactoryFlow = StateFlowKt.MutableStateFlow(DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE);

    @Override // com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor
    public final StateFlow getPresentationFactoryFlow() {
        return presentationFactoryFlow;
    }
}
