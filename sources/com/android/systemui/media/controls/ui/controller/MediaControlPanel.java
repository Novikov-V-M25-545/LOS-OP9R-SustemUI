package com.android.systemui.media.controls.ui.controller;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.WallpaperColors;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.logging.InstanceId;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.widgets.CommunalTransitionAnimatorController;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager$Entry$stop$1;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.animation.ColorSchemeTransition;
import com.android.systemui.media.controls.ui.animation.MetadataAnimationHandler;
import com.android.systemui.media.controls.ui.binder.SeekBarObserver;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onDestroy$1;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffect;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffectView;
import com.android.systemui.surfaceeffects.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.ripple.RippleAnimation;
import com.android.systemui.surfaceeffects.ripple.RippleAnimationConfig;
import com.android.systemui.surfaceeffects.ripple.RippleShader;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.wm.shell.R;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaControlPanel {
    public static final List SEMANTIC_ACTIONS_ALL;
    public static final List SEMANTIC_ACTIONS_COMPACT;
    public static final List SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING;
    public static final Intent SETTINGS_INTENT = new Intent("android.settings.ACTION_MEDIA_CONTROLS_SETTINGS");
    static final long TURBULENCE_NOISE_PLAY_DURATION = 7500;
    public final ActivityIntentHelper mActivityIntentHelper;
    public final ActivityStarter mActivityStarter;
    public final Executor mBackgroundExecutor;
    public boolean mButtonClicked;
    public ColorSchemeTransition mColorSchemeTransition;
    public final CommunalSceneInteractor mCommunalSceneInteractor;
    public final MediaControlPanel$$ExternalSyntheticLambda0 mContentDescriptionListener;
    public final Context mContext;
    public MediaController mController;
    public final MediaControlPanel$$ExternalSyntheticLambda0 mEnabledChangeListener;
    public final FalsingManager mFalsingManager;
    public final GlobalSettings mGlobalSettings;
    public InstanceId mInstanceId;
    public String mKey;
    public final KeyguardStateController mKeyguardStateController;
    public LoadingEffect mLoadingEffect;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final MediaUiEventLogger mLogger;
    public final DelayableExecutor mMainExecutor;
    public final MediaCarouselController mMediaCarouselController;
    public MediaData mMediaData;
    public final Lazy mMediaDataManagerLazy;
    public final MediaOutputDialogManager mMediaOutputDialogManager;
    public final MediaViewController mMediaViewController;
    public MediaViewHolder mMediaViewHolder;
    public MetadataAnimationHandler mMetadataAnimationHandler;
    public MultiRippleController mMultiRippleController;
    public final AnonymousClass1 mNoiseDrawCallback;
    public MediaDeviceManager$Entry$stop$1 mOnSuggestionSpaceVisibleRunnable;
    public String mPackageName;
    public final MediaControlPanel$$ExternalSyntheticLambda0 mScrubbingChangeListener;
    public SeekBarObserver mSeekBarObserver;
    public final SeekBarViewModel mSeekBarViewModel;
    public final AnonymousClass1 mStateChangedCallback;
    public MediaSession.Token mToken;
    public TurbulenceNoiseAnimationConfig mTurbulenceNoiseAnimationConfig;
    public boolean mWasPlaying;
    public int mUid = -1;
    public Drawable mPrevArtwork = null;
    public boolean mIsArtworkBound = false;
    public int mArtworkBoundId = 0;
    public int mArtworkNextBindRequestId = 0;
    public boolean mPageArrowsVisible = false;
    public boolean mIsScrubbing = false;
    public boolean mIsSeekBarEnabled = false;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaControlPanel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ MediaControlPanel this$0;

        public void onDraw(Paint paint) {
            LoadingEffectView loadingEffectView = this.this$0.mMediaViewHolder.loadingEffectView;
            loadingEffectView.paint = paint;
            paint.getClass();
            paint.setBlendMode(loadingEffectView.blendMode);
            loadingEffectView.invalidate();
        }
    }

    static {
        Integer numValueOf = Integer.valueOf(R.id.actionPlayPause);
        Integer numValueOf2 = Integer.valueOf(R.id.actionPrev);
        Integer numValueOf3 = Integer.valueOf(R.id.actionNext);
        SEMANTIC_ACTIONS_COMPACT = List.of(numValueOf, numValueOf2, numValueOf3);
        SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING = List.of(numValueOf2, numValueOf3);
        SEMANTIC_ACTIONS_ALL = List.of(numValueOf, numValueOf2, numValueOf3, Integer.valueOf(R.id.action0), Integer.valueOf(R.id.action1));
    }

    public MediaControlPanel(Context context, Executor executor, DelayableExecutor delayableExecutor, ActivityStarter activityStarter, MediaViewController mediaViewController, SeekBarViewModel seekBarViewModel, Lazy lazy, MediaOutputDialogManager mediaOutputDialogManager, MediaCarouselController mediaCarouselController, FalsingManager falsingManager, MediaUiEventLogger mediaUiEventLogger, KeyguardStateController keyguardStateController, ActivityIntentHelper activityIntentHelper, CommunalSceneInteractor communalSceneInteractor, NotificationLockscreenUserManager notificationLockscreenUserManager, GlobalSettings globalSettings) {
        MediaControlPanel$$ExternalSyntheticLambda0 mediaControlPanel$$ExternalSyntheticLambda0 = new MediaControlPanel$$ExternalSyntheticLambda0();
        mediaControlPanel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mScrubbingChangeListener = mediaControlPanel$$ExternalSyntheticLambda0;
        MediaControlPanel$$ExternalSyntheticLambda0 mediaControlPanel$$ExternalSyntheticLambda02 = new MediaControlPanel$$ExternalSyntheticLambda0();
        mediaControlPanel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEnabledChangeListener = mediaControlPanel$$ExternalSyntheticLambda02;
        MediaControlPanel$$ExternalSyntheticLambda0 mediaControlPanel$$ExternalSyntheticLambda03 = new MediaControlPanel$$ExternalSyntheticLambda0();
        mediaControlPanel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mContentDescriptionListener = mediaControlPanel$$ExternalSyntheticLambda03;
        this.mWasPlaying = false;
        this.mButtonClicked = false;
        this.mOnSuggestionSpaceVisibleRunnable = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNoiseDrawCallback = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateChangedCallback = anonymousClass12;
        this.mContext = context;
        this.mBackgroundExecutor = executor;
        this.mMainExecutor = delayableExecutor;
        this.mActivityStarter = activityStarter;
        this.mSeekBarViewModel = seekBarViewModel;
        this.mMediaViewController = mediaViewController;
        this.mMediaDataManagerLazy = lazy;
        this.mMediaOutputDialogManager = mediaOutputDialogManager;
        this.mMediaCarouselController = mediaCarouselController;
        this.mFalsingManager = falsingManager;
        this.mLogger = mediaUiEventLogger;
        this.mKeyguardStateController = keyguardStateController;
        this.mActivityIntentHelper = activityIntentHelper;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mCommunalSceneInteractor = communalSceneInteractor;
        MediaControlPanel$$ExternalSyntheticLambda3 mediaControlPanel$$ExternalSyntheticLambda3 = new MediaControlPanel$$ExternalSyntheticLambda3(0 == true ? 1 : 0);
        mediaControlPanel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        seekBarViewModel.logSeek = mediaControlPanel$$ExternalSyntheticLambda3;
        this.mGlobalSettings = globalSettings;
        SeekBarObserver seekBarObserver = this.mSeekBarObserver;
        if (seekBarObserver != null) {
            String string = ((GlobalSettingsImpl) globalSettings).getString("animator_duration_scale");
            float f = 1.0f;
            if (string != null) {
                try {
                    f = Float.parseFloat(string);
                } catch (NumberFormatException unused) {
                }
            }
            seekBarObserver.animationEnabled = f > 0.0f;
        }
    }

    public static void scaleTransitionDrawableLayer(TransitionDrawable transitionDrawable, int i, int i2, int i3) {
        Drawable drawable = transitionDrawable.getDrawable(i);
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Pair pair = new Pair(Integer.valueOf(intrinsicWidth), Integer.valueOf(intrinsicHeight));
        Pair pair2 = new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
        float fIntValue = ((Integer) pair.first).intValue();
        float fIntValue2 = ((Integer) pair.second).intValue();
        float fIntValue3 = ((Integer) pair2.first).intValue();
        float fIntValue4 = ((Integer) pair2.second).intValue();
        float f = (fIntValue == 0.0f || fIntValue2 == 0.0f || fIntValue3 == 0.0f || fIntValue4 == 0.0f) ? 0.0f : fIntValue / fIntValue2 > fIntValue3 / fIntValue4 ? fIntValue4 / fIntValue2 : fIntValue3 / fIntValue;
        if (f == 0.0f) {
            return;
        }
        transitionDrawable.setLayerSize(i, (int) (intrinsicWidth * f), (int) (f * intrinsicHeight));
    }

    public static void setVisibleAndAlpha(ConstraintSet constraintSet, int i, boolean z) {
        setVisibleAndAlpha(constraintSet, i, z, 8);
    }

    public LayerDrawable addGradientToPlayerAlbum(Icon icon, ColorScheme colorScheme, int i, int i2) {
        Drawable drawableLoadDrawable;
        if (icon == null) {
            drawableLoadDrawable = null;
        } else {
            drawableLoadDrawable = icon.loadDrawable(this.mContext);
            Rect rect = new Rect(0, 0, i, i2);
            if (rect.width() > i || rect.height() > i2) {
                rect.offset((int) (-((rect.width() - i) / 2.0f)), (int) (-((rect.height() - i2) / 2.0f)));
            }
            drawableLoadDrawable.setBounds(rect);
        }
        GradientDrawable gradientDrawable = (GradientDrawable) this.mContext.getDrawable(R.drawable.qs_media_scrim).mutate();
        DynamicScheme dynamicScheme = colorScheme.mMaterialScheme;
        dynamicScheme.getClass();
        int argb = MaterialDynamicColors.colorSpec.onSurface().getArgb(dynamicScheme);
        gradientDrawable.setColors(new int[]{ColorUtilKt.getColorWithAlpha(0.65f, argb), ColorUtilKt.getColorWithAlpha(0.75f, argb)});
        return new LayerDrawable(new Drawable[]{drawableLoadDrawable, gradientDrawable});
    }

    public final void bindButtonCommon(ImageButton imageButton, MediaAction mediaAction) {
        if (mediaAction == null) {
            imageButton.setImageDrawable(null);
            imageButton.setContentDescription(null);
            imageButton.setEnabled(false);
            imageButton.setBackground(null);
            return;
        }
        Drawable drawable = mediaAction.icon;
        imageButton.setImageDrawable(drawable);
        imageButton.setContentDescription(mediaAction.contentDescription);
        Drawable drawable2 = mediaAction.background;
        imageButton.setBackground(drawable2);
        Runnable runnable = mediaAction.action;
        if (runnable == null) {
            imageButton.setEnabled(false);
            return;
        }
        imageButton.setEnabled(true);
        MediaControlPanel$$ExternalSyntheticLambda18 mediaControlPanel$$ExternalSyntheticLambda18 = new MediaControlPanel$$ExternalSyntheticLambda18();
        mediaControlPanel$$ExternalSyntheticLambda18.f$0 = this;
        mediaControlPanel$$ExternalSyntheticLambda18.f$1 = imageButton;
        mediaControlPanel$$ExternalSyntheticLambda18.f$2 = runnable;
        mediaControlPanel$$ExternalSyntheticLambda18.f$3 = drawable;
        mediaControlPanel$$ExternalSyntheticLambda18.f$4 = drawable2;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(mediaControlPanel$$ExternalSyntheticLambda18);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0398  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindPlayer(com.android.systemui.media.controls.shared.model.MediaData r19, java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 1486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaControlPanel.bindPlayer(com.android.systemui.media.controls.shared.model.MediaData, java.lang.String):void");
    }

    public final void bindPlayerContentDescription(MediaData mediaData) {
        MediaViewHolder mediaViewHolder = this.mMediaViewHolder;
        if (mediaViewHolder == null) {
            return;
        }
        this.mMediaViewHolder.player.setContentDescription(this.mMediaViewController.isGutsVisible ? mediaViewHolder.gutsViewHolder.gutsText.getText() : mediaData != null ? this.mContext.getString(R.string.controls_media_playing_item_description, mediaData.song, mediaData.artist, mediaData.app) : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindScrubbingTime(com.android.systemui.media.controls.shared.model.MediaData r6) {
        /*
            r5 = this;
            com.android.systemui.media.controls.ui.controller.MediaViewController r0 = r5.mMediaViewController
            androidx.constraintlayout.widget.ConstraintSet r0 = r0.expandedLayout
            com.android.systemui.media.controls.ui.view.MediaViewHolder r1 = r5.mMediaViewHolder
            android.widget.TextView r1 = r1.scrubbingElapsedTimeView
            int r1 = r1.getId()
            com.android.systemui.media.controls.ui.view.MediaViewHolder r2 = r5.mMediaViewHolder
            android.widget.TextView r2 = r2.scrubbingTotalTimeView
            int r2 = r2.getId()
            com.android.systemui.media.controls.shared.model.MediaButton r6 = r6.semanticActions
            if (r6 == 0) goto L34
            java.util.List r3 = com.android.systemui.media.controls.ui.controller.MediaControlPanel.SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING
            java.util.stream.Stream r3 = r3.stream()
            com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda17 r4 = new com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda17
            r4.<init>()
            r4.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r6 = r3.allMatch(r4)
            if (r6 == 0) goto L34
            boolean r5 = r5.mIsScrubbing
            if (r5 == 0) goto L34
            r5 = 1
            goto L35
        L34:
            r5 = 0
        L35:
            setVisibleAndAlpha(r0, r1, r5)
            r6 = 8
            setVisibleAndAlpha(r0, r2, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaControlPanel.bindScrubbingTime(com.android.systemui.media.controls.shared.model.MediaData):void");
    }

    public final ActivityTransitionAnimator.Controller buildLaunchAnimatorController(TransitionLayout transitionLayout) {
        if (!(transitionLayout.getParent() instanceof ViewGroup)) {
            Log.wtf("MediaControlPanel", "Skipping player animation as it is not attached to a ViewGroup", new Exception());
            return null;
        }
        GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorController = new GhostedViewTransitionAnimatorController(transitionLayout) { // from class: com.android.systemui.media.controls.ui.controller.MediaControlPanel.3
            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController
            public final float getCurrentBottomCornerRadius() {
                return getCurrentTopCornerRadius();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController
            public final float getCurrentTopCornerRadius() {
                return MediaControlPanel.this.mContext.getResources().getDimension(R.dimen.notification_corner_radius);
            }
        };
        if (this.mMediaViewController.currentEndLocation != 4) {
            return ghostedViewTransitionAnimatorController;
        }
        CommunalSceneInteractor communalSceneInteractor = this.mCommunalSceneInteractor;
        communalSceneInteractor.setIsLaunchingWidget(true);
        return new CommunalTransitionAnimatorController(ghostedViewTransitionAnimatorController, communalSceneInteractor);
    }

    public final void closeGuts(boolean z) {
        MediaViewHolder mediaViewHolder = this.mMediaViewHolder;
        if (mediaViewHolder != null) {
            mediaViewHolder.marquee(false);
        }
        MediaViewController mediaViewController = this.mMediaViewController;
        if (mediaViewController.isGutsVisible) {
            mediaViewController.isGutsVisible = false;
            if (!z) {
                mediaViewController.animateNextStateChange = true;
                mediaViewController.animationDuration = 234L;
                mediaViewController.animationDelay = 0L;
            }
            mediaViewController.setCurrentState(mediaViewController.currentStartLocation, mediaViewController.currentEndLocation, mediaViewController.currentTransitionProgress, z, true);
        }
        if (this.mMediaViewHolder != null) {
            bindPlayerContentDescription(this.mMediaData);
        }
    }

    public final RippleAnimation createTouchRippleAnimation(ImageButton imageButton) {
        float width = this.mMediaViewHolder.multiRippleView.getWidth() * 2;
        RippleShader.RippleShape rippleShape = RippleShader.RippleShape.CIRCLE;
        float width2 = (imageButton.getWidth() * 0.5f) + imageButton.getX();
        float height = (imageButton.getHeight() * 0.5f) + imageButton.getY();
        float f = this.mContext.getResources().getDisplayMetrics().density;
        int i = this.mColorSchemeTransition.getPrimaryColor().targetColor;
        RippleAnimationConfig rippleAnimationConfig = new RippleAnimationConfig();
        rippleAnimationConfig.centerX = width2;
        rippleAnimationConfig.centerY = height;
        rippleAnimationConfig.maxWidth = width;
        rippleAnimationConfig.maxHeight = width;
        rippleAnimationConfig.pixelDensity = f;
        rippleAnimationConfig.color = i;
        VarHandle.storeStoreFence();
        RippleAnimation rippleAnimation = new RippleAnimation();
        rippleAnimation.config = rippleAnimationConfig;
        rippleAnimation.rippleShader = new RippleShader(rippleShape);
        rippleAnimation.animator = ValueAnimator.ofFloat(0.0f, 1.0f);
        rippleAnimation.applyConfigToShader();
        VarHandle.storeStoreFence();
        return rippleAnimation;
    }

    public boolean getListening() {
        return this.mSeekBarViewModel.listening;
    }

    public WallpaperColors getWallpaperColor(Icon icon) {
        if (icon != null) {
            if (icon.getType() == 1 || icon.getType() == 5) {
                Bitmap bitmap = icon.getBitmap();
                if (!bitmap.isRecycled()) {
                    return WallpaperColors.fromBitmap(bitmap);
                }
                Log.d("MediaControlPanel", "Cannot load wallpaper color from a recycled bitmap");
                return null;
            }
            Drawable drawableLoadDrawable = icon.loadDrawable(this.mContext);
            if (drawableLoadDrawable != null) {
                return WallpaperColors.fromDrawable(drawableLoadDrawable);
            }
        }
        return null;
    }

    public final boolean isPlaying() {
        PlaybackState playbackState;
        MediaController mediaController = this.mController;
        return (mediaController == null || (playbackState = mediaController.getPlaybackState()) == null || playbackState.getState() != 3) ? false : true;
    }

    public AnimatorSet loadAnimator(int i, Interpolator interpolator, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        for (View view : viewArr) {
            AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(this.mContext, i);
            animatorSet.getChildAnimations().get(0).setInterpolator(interpolator);
            animatorSet.setTarget(view);
            arrayList.add(animatorSet);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        return animatorSet2;
    }

    public final void onDestroy() {
        SeekBarObserver seekBarObserver = this.mSeekBarObserver;
        SeekBarViewModel seekBarViewModel = this.mSeekBarViewModel;
        if (seekBarObserver != null) {
            seekBarViewModel._progress.removeObserver(seekBarObserver);
        }
        if (Intrinsics.areEqual(this.mScrubbingChangeListener, seekBarViewModel.scrubbingChangeListener)) {
            seekBarViewModel.scrubbingChangeListener = null;
        }
        if (Intrinsics.areEqual(this.mEnabledChangeListener, seekBarViewModel.enabledChangeListener)) {
            seekBarViewModel.enabledChangeListener = null;
        }
        if (Intrinsics.areEqual(this.mContentDescriptionListener, seekBarViewModel.contentDescriptionListener)) {
            seekBarViewModel.contentDescriptionListener = null;
        }
        RepeatableExecutorImpl repeatableExecutorImpl = seekBarViewModel.bgExecutor;
        SeekBarViewModel$onDestroy$1 seekBarViewModel$onDestroy$1 = new SeekBarViewModel$onDestroy$1(0);
        seekBarViewModel$onDestroy$1.this$0 = seekBarViewModel;
        VarHandle.storeStoreFence();
        repeatableExecutorImpl.execute(seekBarViewModel$onDestroy$1);
        MediaViewController mediaViewController = this.mMediaViewController;
        mediaViewController.mediaHostStatesManager.controllers.remove(mediaViewController);
        mediaViewController.configurationController.removeCallback(mediaViewController.configurationListener);
    }

    public final void setPageArrowsVisible(boolean z) {
        if (this.mPageArrowsVisible == z) {
            return;
        }
        this.mPageArrowsVisible = z;
        MediaViewController mediaViewController = this.mMediaViewController;
        ConstraintSet constraintSet = mediaViewController.expandedLayout;
        setVisibleAndAlpha(constraintSet, R.id.page_left, z);
        setVisibleAndAlpha(constraintSet, R.id.page_right, z, 8);
        ConstraintSet constraintSet2 = mediaViewController.collapsedLayout;
        setVisibleAndAlpha(constraintSet2, R.id.page_left, z);
        setVisibleAndAlpha(constraintSet2, R.id.page_right, z, 8);
        constraintSet2.setGuidelineEnd(R.id.action_button_guideline, this.mContext.getResources().getDimensionPixelSize(z ? R.dimen.qs_media_session_collapsed_guideline_with_arrows : R.dimen.qs_media_session_collapsed_guideline));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSemanticButtonVisibleAndAlpha(int r9, com.android.systemui.media.controls.shared.model.MediaAction r10, com.android.systemui.media.controls.shared.model.MediaButton r11) {
        /*
            r8 = this;
            com.android.systemui.media.controls.ui.controller.MediaViewController r0 = r8.mMediaViewController
            androidx.constraintlayout.widget.ConstraintSet r1 = r0.collapsedLayout
            androidx.constraintlayout.widget.ConstraintSet r0 = r0.expandedLayout
            java.util.List r2 = com.android.systemui.media.controls.ui.controller.MediaControlPanel.SEMANTIC_ACTIONS_COMPACT
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            boolean r2 = r2.contains(r3)
            java.util.List r3 = com.android.systemui.media.controls.ui.controller.MediaControlPanel.SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            boolean r4 = r3.contains(r4)
            r5 = 0
            r6 = 1
            if (r11 == 0) goto L3a
            java.util.stream.Stream r3 = r3.stream()
            com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda17 r7 = new com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda17
            r7.<init>()
            r7.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r3 = r3.allMatch(r7)
            if (r3 == 0) goto L3a
            if (r4 == 0) goto L3a
            boolean r3 = r8.mIsScrubbing
            if (r3 == 0) goto L3a
            r3 = r6
            goto L3b
        L3a:
            r3 = r5
        L3b:
            if (r10 == 0) goto L41
            if (r3 != 0) goto L41
            r10 = r6
            goto L42
        L41:
            r10 = r5
        L42:
            if (r3 != 0) goto L6a
            r3 = 2131361882(0x7f0a005a, float:1.8343529E38)
            if (r9 != r3) goto L4d
            boolean r3 = r11.reservePrev
            if (r3 != 0) goto L56
        L4d:
            r3 = 2131361880(0x7f0a0058, float:1.8343525E38)
            if (r9 != r3) goto L6a
            boolean r11 = r11.reserveNext
            if (r11 == 0) goto L6a
        L56:
            com.android.systemui.media.controls.ui.view.MediaViewHolder r11 = r8.mMediaViewHolder
            android.widget.ImageButton r11 = r11.getAction(r9)
            r11.setFocusable(r10)
            com.android.systemui.media.controls.ui.view.MediaViewHolder r8 = r8.mMediaViewHolder
            android.widget.ImageButton r8 = r8.getAction(r9)
            r8.setClickable(r10)
            r8 = 4
            goto L6c
        L6a:
            r8 = 8
        L6c:
            setVisibleAndAlpha(r0, r9, r10, r8)
            if (r10 == 0) goto L74
            if (r2 == 0) goto L74
            r5 = r6
        L74:
            setVisibleAndAlpha(r1, r9, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaControlPanel.setSemanticButtonVisibleAndAlpha(int, com.android.systemui.media.controls.shared.model.MediaAction, com.android.systemui.media.controls.shared.model.MediaButton):void");
    }

    public final void updateSeekBarVisibility() {
        ConstraintSet constraintSet = this.mMediaViewController.expandedLayout;
        constraintSet.setVisibility(R.id.media_progress_bar, this.mIsSeekBarEnabled ? 0 : 4);
        constraintSet.setAlpha(R.id.media_progress_bar, this.mIsSeekBarEnabled ? 1.0f : 0.0f);
    }

    public static void setVisibleAndAlpha(ConstraintSet constraintSet, int i, boolean z, int i2) {
        if (z) {
            i2 = 0;
        }
        constraintSet.setVisibility(i, i2);
        constraintSet.setAlpha(i, z ? 1.0f : 0.0f);
    }
}
