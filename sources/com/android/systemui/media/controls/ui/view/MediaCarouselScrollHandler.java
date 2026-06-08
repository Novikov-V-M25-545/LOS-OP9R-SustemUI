package com.android.systemui.media.controls.ui.view;

import android.util.MathUtils;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.tracing.TraceStateLogger;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.PageIndicator;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselScrollHandler {
    public static final MediaCarouselScrollHandler$Companion$CONTENT_TRANSLATION$1 CONTENT_TRANSLATION = new MediaCarouselScrollHandler$Companion$CONTENT_TRANSLATION$1();
    public int carouselHeight;
    public int carouselWidth;
    public Function1 closeGuts;
    public float contentTranslation;
    public int cornerRadius;
    public Function0 dismissCallback;
    public FalsingManager falsingManager;
    public boolean falsingProtectionNeeded;
    public GestureDetector gestureDetector;
    public MediaUiEventLogger logger;
    public DelayableExecutor mainExecutor;
    public ViewGroup mediaContent;
    public Function0 onVisibleCardChanged;
    public PageIndicator pageIndicator;
    public int playerWidthPlusPadding;
    public MediaCarouselScrollHandler$scrollChangedListener$1 scrollChangedListener;
    public int scrollIntoCurrentMedia;
    public MediaScrollView scrollView;
    public boolean scrollingDisabled;
    public Function1 seekBarUpdateListener;
    public View settingsButton;
    public boolean showsSettingsButton;
    public MediaCarouselScrollHandler$touchListener$1 touchListener;
    public Function0 translationChangedListener;
    public int visibleMediaIndex;
    public TraceStateLogger visibleStateLogger;
    public boolean visibleToUser;

    public static void scrollToPlayer$default(MediaCarouselScrollHandler mediaCarouselScrollHandler, int i) {
        if (mediaCarouselScrollHandler.scrollingDisabled) {
            return;
        }
        View childAt = mediaCarouselScrollHandler.mediaContent.getChildAt(Math.min(mediaCarouselScrollHandler.mediaContent.getChildCount() - 1, i));
        DelayableExecutor delayableExecutor = mediaCarouselScrollHandler.mainExecutor;
        MediaCarouselScrollHandler$onFling$2 mediaCarouselScrollHandler$onFling$2 = new MediaCarouselScrollHandler$onFling$2(1);
        mediaCarouselScrollHandler$onFling$2.this$0 = mediaCarouselScrollHandler;
        mediaCarouselScrollHandler$onFling$2.$view = childAt;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(mediaCarouselScrollHandler$onFling$2, 100L);
    }

    public final int getMaxTranslation() {
        if (!this.showsSettingsButton) {
            return this.playerWidthPlusPadding;
        }
        View view = this.settingsButton;
        if (view == null) {
            view = null;
        }
        return view.getWidth();
    }

    public final void onPlayersChanged() {
        updatePlayerVisibilities();
        int dimensionPixelSize = this.scrollView.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_padding);
        int childCount = this.mediaContent.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = this.mediaContent.getChildAt(i);
            int i2 = i == childCount + (-1) ? 0 : dimensionPixelSize;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            if (marginLayoutParams.getMarginEnd() != i2) {
                marginLayoutParams.setMarginEnd(i2);
                childAt.setLayoutParams(marginLayoutParams);
            }
            i++;
        }
    }

    public final void resetTranslation(boolean z) {
        MediaScrollView mediaScrollView = this.scrollView;
        if (mediaScrollView.getContentTranslation() == 0.0f) {
            return;
        }
        if (!z) {
            PhysicsAnimator.Companion.getInstance(this).cancel();
            setContentTranslation(0.0f);
        } else {
            PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(this);
            companion.spring(CONTENT_TRANSLATION, 0.0f, 0.0f, MediaCarouselScrollHandlerKt.translationConfig);
            companion.start();
            mediaScrollView.animationTargetX = 0.0f;
        }
    }

    public final void scrollByStep(int i) {
        MediaScrollView mediaScrollView = this.scrollView;
        if (this.scrollingDisabled) {
            return;
        }
        int i2 = this.visibleMediaIndex + i;
        if (i2 < this.mediaContent.getChildCount() && i2 >= 0) {
            if (mediaScrollView.getContentTranslation() == 0.0f) {
                scrollToPlayer$default(this, i2);
                return;
            } else {
                resetTranslation(true);
                return;
            }
        }
        if (this.showsSettingsButton) {
            float fSignum = Math.signum(-i) * getMaxTranslation();
            if (mediaScrollView.isLayoutRtl()) {
                fSignum = -fSignum;
            }
            PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(this);
            companion.spring(CONTENT_TRANSLATION, fSignum, 0.0f, MediaCarouselScrollHandlerKt.translationConfig);
            companion.start();
            mediaScrollView.animationTargetX = fSignum;
        }
    }

    public final void setContentTranslation(float f) {
        this.contentTranslation = f;
        this.mediaContent.setTranslationX(f);
        updateSettingsPresentation();
        this.translationChangedListener.invoke();
        this.scrollView.setClipToOutline((this.contentTranslation == 0.0f && this.scrollIntoCurrentMedia == 0) ? false : true);
    }

    public final void setVisibleMediaIndex(int i) {
        this.visibleMediaIndex = i;
    }

    public final void updatePlayerVisibilities() {
        boolean z = this.scrollIntoCurrentMedia != 0;
        int childCount = this.mediaContent.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = this.mediaContent.getChildAt(i);
            int i2 = this.visibleMediaIndex;
            childAt.setVisibility((i == i2 || (i == i2 + 1 && z)) ? 0 : 4);
            i++;
        }
        if (z) {
            return;
        }
        this.onVisibleCardChanged.invoke();
    }

    public final void updateSettingsPresentation() {
        MediaScrollView mediaScrollView = this.scrollView;
        if (this.showsSettingsButton) {
            View view = this.settingsButton;
            if (view == null) {
                view = null;
            }
            if (view.getWidth() > 0) {
                float map = MathUtils.map(0.0f, getMaxTranslation(), 0.0f, 1.0f, Math.abs(this.contentTranslation));
                float f = 1.0f - map;
                View view2 = this.settingsButton;
                if (view2 == null) {
                    view2 = null;
                }
                float width = (-view2.getWidth()) * f * 0.3f;
                if (mediaScrollView.isLayoutRtl()) {
                    if (this.contentTranslation > 0.0f) {
                        float width2 = mediaScrollView.getWidth() - width;
                        View view3 = this.settingsButton;
                        if (view3 == null) {
                            view3 = null;
                        }
                        width = -(width2 - view3.getWidth());
                    } else {
                        width = -width;
                    }
                } else if (this.contentTranslation <= 0.0f) {
                    float width3 = mediaScrollView.getWidth() - width;
                    View view4 = this.settingsButton;
                    if (view4 == null) {
                        view4 = null;
                    }
                    width = width3 - view4.getWidth();
                }
                float f2 = f * 50;
                View view5 = this.settingsButton;
                if (view5 == null) {
                    view5 = null;
                }
                view5.setRotation(f2 * (-Math.signum(this.contentTranslation)));
                float fSaturate = MathUtils.saturate(MathUtils.map(0.5f, 1.0f, 0.0f, 1.0f, map));
                View view6 = this.settingsButton;
                if (view6 == null) {
                    view6 = null;
                }
                view6.setAlpha(fSaturate);
                View view7 = this.settingsButton;
                if (view7 == null) {
                    view7 = null;
                }
                view7.setVisibility(fSaturate != 0.0f ? 0 : 4);
                View view8 = this.settingsButton;
                if (view8 == null) {
                    view8 = null;
                }
                view8.setTranslationX(width);
                View view9 = this.settingsButton;
                if (view9 == null) {
                    view9 = null;
                }
                int height = mediaScrollView.getHeight();
                view9.setTranslationY((height - (this.settingsButton != null ? r10 : null).getHeight()) / 2.0f);
                return;
            }
        }
        View view10 = this.settingsButton;
        (view10 != null ? view10 : null).setVisibility(4);
    }

    public static /* synthetic */ void getScrollChangedListener$annotations() {
    }

    public static /* synthetic */ void getTouchListener$annotations() {
    }
}
