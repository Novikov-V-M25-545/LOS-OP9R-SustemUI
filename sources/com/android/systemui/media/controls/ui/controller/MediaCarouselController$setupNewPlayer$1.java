package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler;
import com.android.systemui.util.animation.TransitionLayout;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class MediaCarouselController$setupNewPlayer$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaCarouselController mediaCarouselController = (MediaCarouselController) this.receiver;
        mediaCarouselController.getClass();
        MediaPlayerData.INSTANCE.getClass();
        Iterator it = MediaPlayerData.mediaPlayers.values().iterator();
        int iMax = 0;
        int iMax2 = 0;
        while (it.hasNext()) {
            MediaViewController mediaViewController = ((MediaControlPanel) it.next()).mMediaViewController;
            int i = mediaViewController.currentWidth;
            TransitionLayout transitionLayout = mediaViewController.transitionLayout;
            float translationY = 0.0f;
            iMax = Math.max(iMax, i + ((int) (transitionLayout != null ? transitionLayout.getTranslationX() : 0.0f)));
            int i2 = mediaViewController.currentHeight;
            TransitionLayout transitionLayout2 = mediaViewController.transitionLayout;
            if (transitionLayout2 != null) {
                translationY = transitionLayout2.getTranslationY();
            }
            iMax2 = Math.max(iMax2, i2 + ((int) translationY));
        }
        if (iMax != mediaCarouselController.currentCarouselWidth || iMax2 != mediaCarouselController.currentCarouselHeight) {
            mediaCarouselController.currentCarouselWidth = iMax;
            mediaCarouselController.currentCarouselHeight = iMax2;
            MediaCarouselScrollHandler mediaCarouselScrollHandler = mediaCarouselController.mediaCarouselScrollHandler;
            int i3 = mediaCarouselScrollHandler.carouselHeight;
            if (iMax2 != i3 || iMax != i3) {
                mediaCarouselScrollHandler.carouselWidth = iMax;
                mediaCarouselScrollHandler.carouselHeight = iMax2;
                mediaCarouselScrollHandler.scrollView.invalidateOutline();
            }
            mediaCarouselController.updatePageIndicatorLocation();
            mediaCarouselController.updatePageIndicatorAlpha();
        }
        return Unit.INSTANCE;
    }
}
