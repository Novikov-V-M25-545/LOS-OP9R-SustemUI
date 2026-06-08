package com.android.systemui.unfold;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.util.WallpaperController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTransitionWallpaperController {
    public UnfoldTransitionProgressProvider unfoldTransitionProgressProvider;
    public WallpaperController wallpaperController;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public /* synthetic */ UnfoldTransitionWallpaperController this$0;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            this.this$0.wallpaperController.setUnfoldTransitionZoom(0.0f);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            this.this$0.wallpaperController.setUnfoldTransitionZoom(1 - f);
        }
    }
}
