package com.android.systemui.media.controls.ui.view;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselScrollHandler$touchListener$1 implements Gefingerpoken {
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.this$0;
        motionEvent.getClass();
        return mediaCarouselScrollHandler.gestureDetector.onTouchEvent(motionEvent);
    }

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float fSignum;
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.this$0;
        motionEvent.getClass();
        DelayableExecutor delayableExecutor = mediaCarouselScrollHandler.mainExecutor;
        MediaScrollView mediaScrollView = mediaCarouselScrollHandler.scrollView;
        if (!mediaCarouselScrollHandler.scrollingDisabled) {
            int i = 1;
            boolean z = motionEvent.getAction() == 1;
            if (mediaCarouselScrollHandler.gestureDetector.onTouchEvent(motionEvent)) {
                if (z) {
                    mediaScrollView.cancelCurrentScroll();
                    return true;
                }
            } else {
                if (motionEvent.getAction() == 2) {
                    PhysicsAnimator.Companion.getInstance(mediaCarouselScrollHandler).cancel();
                    return false;
                }
                if (z || motionEvent.getAction() == 3) {
                    int scrollX = mediaScrollView.getScrollX();
                    if (mediaScrollView.isLayoutRtl()) {
                        ViewGroup viewGroup = mediaScrollView.contentContainer;
                        if (viewGroup == null) {
                            viewGroup = null;
                        }
                        scrollX = (viewGroup.getWidth() - mediaScrollView.getWidth()) - scrollX;
                    }
                    int i2 = mediaCarouselScrollHandler.playerWidthPlusPadding;
                    int i3 = scrollX % i2;
                    int i4 = i3 > i2 / 2 ? i2 - i3 : i3 * (-1);
                    if (i4 != 0) {
                        if (mediaScrollView.isLayoutRtl()) {
                            i4 = -i4;
                        }
                        int scrollX2 = mediaScrollView.getScrollX() + i4;
                        MediaCarouselScrollHandler$onTouch$1 mediaCarouselScrollHandler$onTouch$1 = new MediaCarouselScrollHandler$onTouch$1();
                        mediaCarouselScrollHandler$onTouch$1.this$0 = mediaCarouselScrollHandler;
                        mediaCarouselScrollHandler$onTouch$1.$newScrollX = scrollX2;
                        VarHandle.storeStoreFence();
                        ((ExecutorImpl) delayableExecutor).execute(mediaCarouselScrollHandler$onTouch$1);
                    }
                    float contentTranslation = mediaScrollView.getContentTranslation();
                    if (contentTranslation != 0.0f) {
                        if (Math.abs(contentTranslation) < mediaCarouselScrollHandler.getMaxTranslation() / 2 || (mediaCarouselScrollHandler.falsingProtectionNeeded && mediaCarouselScrollHandler.falsingManager.isFalseTouch(21))) {
                            fSignum = 0.0f;
                        } else {
                            fSignum = Math.signum(contentTranslation) * mediaCarouselScrollHandler.getMaxTranslation();
                            if (!mediaCarouselScrollHandler.showsSettingsButton) {
                                MediaCarouselScrollHandler$onFling$1 mediaCarouselScrollHandler$onFling$1 = new MediaCarouselScrollHandler$onFling$1(i);
                                mediaCarouselScrollHandler$onFling$1.this$0 = mediaCarouselScrollHandler;
                                VarHandle.storeStoreFence();
                                delayableExecutor.executeDelayed(mediaCarouselScrollHandler$onFling$1, 100L);
                            }
                        }
                        PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(mediaCarouselScrollHandler);
                        companion.spring(MediaCarouselScrollHandler.CONTENT_TRANSLATION, fSignum, 0.0f, MediaCarouselScrollHandlerKt.translationConfig);
                        companion.start();
                        mediaScrollView.animationTargetX = fSignum;
                        return false;
                    }
                }
            }
        }
        return false;
    }
}
