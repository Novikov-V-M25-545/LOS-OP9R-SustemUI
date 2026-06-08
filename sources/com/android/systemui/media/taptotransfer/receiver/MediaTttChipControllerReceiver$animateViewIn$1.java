package com.android.systemui.media.taptotransfer.receiver;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttChipControllerReceiver$animateViewIn$1 implements Runnable {
    public /* synthetic */ ViewGroup $iconContainerView;
    public /* synthetic */ float $translationYBy;
    public /* synthetic */ MediaTttChipControllerReceiver this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MediaTttChipControllerReceiver mediaTttChipControllerReceiver = this.this$0;
        ViewGroup viewGroup = this.$iconContainerView;
        float f = this.$translationYBy * 0.15f;
        if (mediaTttChipControllerReceiver.bounceAnimator.isStarted()) {
            return;
        }
        float translationY = viewGroup.getTranslationY();
        ValueAnimator valueAnimator = mediaTttChipControllerReceiver.bounceAnimator;
        MediaTttChipControllerReceiver$addViewToBounceAnimation$1 mediaTttChipControllerReceiver$addViewToBounceAnimation$1 = new MediaTttChipControllerReceiver$addViewToBounceAnimation$1();
        mediaTttChipControllerReceiver$addViewToBounceAnimation$1.$view = viewGroup;
        mediaTttChipControllerReceiver$addViewToBounceAnimation$1.$prevTranslationY = translationY;
        mediaTttChipControllerReceiver$addViewToBounceAnimation$1.$translationYBy = f;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(mediaTttChipControllerReceiver$addViewToBounceAnimation$1);
        viewGroup.setAccessibilityLiveRegion(0);
        mediaTttChipControllerReceiver.bounceAnimator.start();
    }
}
