package com.android.systemui.media.controls.ui.controller;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TraceStateLogger;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.animation.ColorSchemeTransition;
import com.android.systemui.media.controls.ui.animation.MetadataAnimationHandler;
import com.android.systemui.media.controls.ui.binder.SeekBarObserver;
import com.android.systemui.media.controls.ui.drawable.SquigglyProgress;
import com.android.systemui.media.controls.ui.view.GutsViewHolder;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$listening$1;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffectView;
import com.android.systemui.surfaceeffects.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.ripple.MultiRippleView;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseController;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseController$Companion$AnimationState;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseView;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$addOrUpdatePlayer$1$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ String $key;
    public /* synthetic */ Runnable $onUiExecutionEnd;
    public /* synthetic */ MediaCarouselController this$0;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$addOrUpdatePlayer$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ String $key;
        public /* synthetic */ MediaViewHolder $mediaViewHolder;
        public /* synthetic */ Runnable $onUiExecutionEnd;
        public /* synthetic */ MediaCarouselController this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            long j;
            char c;
            Paint paint;
            MediaCarouselController mediaCarouselController = this.this$0;
            String str = this.$key;
            MediaData mediaData = this.$data;
            MediaViewHolder mediaViewHolder = this.$mediaViewHolder;
            MediaControlPanel mediaControlPanel = (MediaControlPanel) mediaCarouselController.mediaControlPanelFactory.get();
            SeekBarViewModel seekBarViewModel = mediaControlPanel.mSeekBarViewModel;
            MediaViewController mediaViewController = mediaControlPanel.mMediaViewController;
            mediaControlPanel.mMediaViewHolder = mediaViewHolder;
            TransitionLayout transitionLayout = mediaViewHolder.player;
            SeekBarObserver seekBarObserver = new SeekBarObserver();
            seekBarObserver.holder = mediaViewHolder;
            seekBarObserver.playingStateLogger = new TraceStateLogger(14, "SeekBarObserver#playing", false);
            seekBarObserver.listeningStateLogger = new TraceStateLogger(14, "SeekBarObserver#listening", false);
            seekBarObserver.seekBarEnabledMaxHeight = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_enabled_seekbar_height);
            seekBarObserver.seekBarDisabledHeight = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_disabled_seekbar_height);
            seekBarObserver.seekBarEnabledVerticalPadding = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_session_enabled_seekbar_vertical_padding);
            seekBarObserver.seekBarDisabledVerticalPadding = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_session_disabled_seekbar_vertical_padding);
            seekBarObserver.animationEnabled = true;
            float dimensionPixelSize = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_wavelength);
            float dimensionPixelSize2 = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_amplitude);
            float dimensionPixelSize3 = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_phase);
            float dimensionPixelSize4 = mediaViewHolder.seekBar.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_stroke_width);
            Drawable progressDrawable = mediaViewHolder.seekBar.getProgressDrawable();
            SquigglyProgress squigglyProgress = progressDrawable instanceof SquigglyProgress ? (SquigglyProgress) progressDrawable : null;
            if (squigglyProgress != null) {
                squigglyProgress.waveLength = dimensionPixelSize;
                squigglyProgress.lineAmplitude = dimensionPixelSize2;
                squigglyProgress.phaseSpeed = dimensionPixelSize3;
                if (squigglyProgress.strokeWidth != dimensionPixelSize4) {
                    squigglyProgress.strokeWidth = dimensionPixelSize4;
                    squigglyProgress.wavePaint.setStrokeWidth(dimensionPixelSize4);
                    squigglyProgress.linePaint.setStrokeWidth(dimensionPixelSize4);
                }
            }
            VarHandle.storeStoreFence();
            mediaControlPanel.mSeekBarObserver = seekBarObserver;
            seekBarViewModel._progress.observeForever(seekBarObserver);
            SeekBar seekBar = mediaViewHolder.seekBar;
            FalsingManager falsingManager = seekBarViewModel.falsingManager;
            SeekBarViewModel.SeekBarChangeListener seekBarChangeListener = new SeekBarViewModel.SeekBarChangeListener();
            seekBarChangeListener.viewModel = seekBarViewModel;
            seekBarChangeListener.falsingManager = falsingManager;
            VarHandle.storeStoreFence();
            seekBar.setOnSeekBarChangeListener(seekBarChangeListener);
            SeekBarViewModel.SeekBarTouchListener seekBarTouchListener = new SeekBarViewModel.SeekBarTouchListener();
            seekBarTouchListener.viewModel = seekBarViewModel;
            seekBarTouchListener.bar = seekBar;
            Context context = seekBar.getContext();
            GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat();
            gestureDetectorCompat.mDetector = new GestureDetector(context, seekBarTouchListener, null);
            VarHandle.storeStoreFence();
            seekBarTouchListener.detector = gestureDetectorCompat;
            seekBarTouchListener.flingVelocity = ViewConfiguration.get(seekBar.getContext()).getScaledMinimumFlingVelocity() * 10;
            VarHandle.storeStoreFence();
            seekBar.setOnTouchListener(seekBarTouchListener);
            seekBarViewModel.scrubbingChangeListener = mediaControlPanel.mScrubbingChangeListener;
            seekBarViewModel.enabledChangeListener = mediaControlPanel.mEnabledChangeListener;
            seekBarViewModel.contentDescriptionListener = mediaControlPanel.mContentDescriptionListener;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "MediaViewController#attach");
            }
            try {
                mediaViewController.collapsedLayout.load(mediaViewController.context, R.xml.media_session_collapsed);
                mediaViewController.expandedLayout.load(mediaViewController.context, R.xml.media_session_expanded);
                mediaViewController.refreshState();
                mediaViewController.logger.logMediaLocation(mediaViewController.currentStartLocation, "attach", mediaViewController.currentEndLocation);
                mediaViewController.transitionLayout = transitionLayout;
                mediaViewController.layoutController.transitionLayout = transitionLayout;
                int i = mediaViewController.currentEndLocation;
                if (i == -1) {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                    paint = null;
                    c = 0;
                } else {
                    c = 0;
                    j = 4096;
                    paint = null;
                    try {
                        mediaViewController.setCurrentState(mediaViewController.currentStartLocation, i, mediaViewController.currentTransitionProgress, true, false);
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (zIsTagEnabled) {
                            Trace.traceEnd(j);
                        }
                        throw th;
                    }
                }
                MediaControlPanel$$ExternalSyntheticLambda6 mediaControlPanel$$ExternalSyntheticLambda6 = new MediaControlPanel$$ExternalSyntheticLambda6();
                mediaControlPanel$$ExternalSyntheticLambda6.f$0 = mediaControlPanel;
                VarHandle.storeStoreFence();
                transitionLayout.setOnLongClickListener(mediaControlPanel$$ExternalSyntheticLambda6);
                mediaControlPanel.mMediaViewHolder.albumView.setLayerType(2, paint);
                MediaViewHolder mediaViewHolder2 = mediaControlPanel.mMediaViewHolder;
                TextView textView = mediaViewHolder2.titleText;
                TextView textView2 = mediaViewHolder2.artistText;
                CachingIconView cachingIconView = mediaViewHolder2.explicitIndicator;
                Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
                View[] viewArr = new View[3];
                viewArr[c] = textView;
                viewArr[1] = textView2;
                viewArr[2] = cachingIconView;
                AnimatorSet animatorSetLoadAnimator = mediaControlPanel.loadAnimator(R.anim.media_metadata_enter, interpolator, viewArr);
                Interpolator interpolator2 = Interpolators.EMPHASIZED_ACCELERATE;
                View[] viewArr2 = new View[3];
                viewArr2[c] = textView;
                viewArr2[1] = textView2;
                viewArr2[2] = cachingIconView;
                AnimatorSet animatorSetLoadAnimator2 = mediaControlPanel.loadAnimator(R.anim.media_metadata_exit, interpolator2, viewArr2);
                MultiRippleView multiRippleView = mediaViewHolder.multiRippleView;
                MultiRippleController multiRippleController = new MultiRippleController();
                multiRippleController.multipleRippleView = multiRippleView;
                VarHandle.storeStoreFence();
                mediaControlPanel.mMultiRippleController = multiRippleController;
                TurbulenceNoiseView turbulenceNoiseView = mediaViewHolder.turbulenceNoiseView;
                BlendMode blendMode = BlendMode.SCREEN;
                turbulenceNoiseView.paint.setBlendMode(blendMode);
                LoadingEffectView loadingEffectView = mediaViewHolder.loadingEffectView;
                loadingEffectView.blendMode = blendMode;
                loadingEffectView.setVisibility(4);
                TurbulenceNoiseController turbulenceNoiseController = new TurbulenceNoiseController();
                turbulenceNoiseController.turbulenceNoiseView = turbulenceNoiseView;
                turbulenceNoiseController.state = TurbulenceNoiseController$Companion$AnimationState.NOT_PLAYING;
                turbulenceNoiseView.setVisibility(4);
                VarHandle.storeStoreFence();
                mediaControlPanel.mColorSchemeTransition = new ColorSchemeTransition(mediaControlPanel.mContext, mediaControlPanel.mMediaViewHolder, mediaControlPanel.mMultiRippleController, turbulenceNoiseController);
                MetadataAnimationHandler metadataAnimationHandler = new MetadataAnimationHandler();
                metadataAnimationHandler.exitAnimator = animatorSetLoadAnimator2;
                metadataAnimationHandler.enterAnimator = animatorSetLoadAnimator;
                animatorSetLoadAnimator2.addListener(metadataAnimationHandler);
                animatorSetLoadAnimator.addListener(metadataAnimationHandler);
                VarHandle.storeStoreFence();
                mediaControlPanel.mMetadataAnimationHandler = metadataAnimationHandler;
                mediaViewController.sizeChangedListener = new MediaCarouselController$setupNewPlayer$1(0, mediaCarouselController, MediaCarouselController.class, "updateCarouselDimensions", "updateCarouselDimensions()V", 0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                MediaViewHolder mediaViewHolder3 = mediaControlPanel.mMediaViewHolder;
                if (mediaViewHolder3 != null) {
                    mediaViewHolder3.player.setLayoutParams(layoutParams);
                }
                mediaControlPanel.bindPlayer(mediaData, str);
                boolean z = (mediaCarouselController.mediaCarouselScrollHandler.visibleToUser && mediaCarouselController.currentlyExpanded) ? 1 : c;
                SeekBarViewModel seekBarViewModel2 = mediaControlPanel.mSeekBarViewModel;
                RepeatableExecutorImpl repeatableExecutorImpl = seekBarViewModel2.bgExecutor;
                SeekBarViewModel$listening$1 seekBarViewModel$listening$1 = new SeekBarViewModel$listening$1();
                seekBarViewModel$listening$1.this$0 = seekBarViewModel2;
                seekBarViewModel$listening$1.$value = z;
                VarHandle.storeStoreFence();
                repeatableExecutorImpl.execute(seekBarViewModel$listening$1);
                MediaPlayerData.INSTANCE.addMediaPlayer(str, mediaData, mediaControlPanel, mediaCarouselController.systemClock, mediaCarouselController.debugLogger);
                mediaViewController.setCurrentState(mediaCarouselController.currentStartLocation, mediaCarouselController.currentEndLocation, mediaCarouselController.currentTransitionProgress, true, false);
                if (mediaData.active) {
                    mediaCarouselController.reorderAllPlayers();
                } else {
                    mediaCarouselController.needsReordering = true;
                }
                this.this$0.updatePageIndicator$1();
                this.this$0.mediaCarouselScrollHandler.onPlayersChanged();
                this.this$0.mediaControlChipInteractor.updateMediaControlChipModelLegacy(MediaPlayerData.getFirstActiveMediaData());
                this.this$0.mediaFrame.setTag(R.id.requires_remeasuring, Boolean.TRUE);
                this.$onUiExecutionEnd.run();
            } catch (Throwable th2) {
                th = th2;
                j = 4096;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaCarouselController mediaCarouselController = this.this$0;
        mediaCarouselController.getClass();
        Set set = MediaViewHolder.controlsIds;
        View viewInflate = LayoutInflater.from(mediaCarouselController.context).inflate(R.layout.media_session_view_with_suggestion, mediaCarouselController.mediaContent, false);
        viewInflate.setLayerType(2, null);
        viewInflate.setLayoutDirection(3);
        MediaViewHolder mediaViewHolder = new MediaViewHolder();
        mediaViewHolder.player = (TransitionLayout) viewInflate;
        mediaViewHolder.albumView = (ImageView) viewInflate.requireViewById(R.id.album_art);
        mediaViewHolder.multiRippleView = (MultiRippleView) viewInflate.requireViewById(R.id.touch_ripple_view);
        mediaViewHolder.turbulenceNoiseView = (TurbulenceNoiseView) viewInflate.requireViewById(R.id.turbulence_noise_view);
        mediaViewHolder.loadingEffectView = (LoadingEffectView) viewInflate.requireViewById(R.id.loading_effect_view);
        mediaViewHolder.appIcon = (ImageView) viewInflate.requireViewById(R.id.icon);
        TextView textView = (TextView) viewInflate.requireViewById(R.id.header_title);
        mediaViewHolder.titleText = textView;
        TextView textView2 = (TextView) viewInflate.requireViewById(R.id.header_artist);
        mediaViewHolder.artistText = textView2;
        mediaViewHolder.explicitIndicator = viewInflate.requireViewById(R.id.media_explicit_indicator);
        mediaViewHolder.seamless = (ViewGroup) viewInflate.requireViewById(R.id.media_seamless);
        mediaViewHolder.seamlessIcon = (ImageView) viewInflate.requireViewById(R.id.media_seamless_image);
        mediaViewHolder.seamlessText = (TextView) viewInflate.requireViewById(R.id.media_seamless_text);
        mediaViewHolder.seamlessButton = viewInflate.requireViewById(R.id.media_seamless_button);
        mediaViewHolder.deviceSuggestionContainer = (ViewGroup) viewInflate.findViewById(R.id.device_suggestion_container);
        mediaViewHolder.deviceSuggestionText = (TextView) viewInflate.findViewById(R.id.device_suggestion_text);
        mediaViewHolder.deviceSuggestionIcon = (ImageView) viewInflate.findViewById(R.id.device_suggestion_icon);
        mediaViewHolder.deviceSuggestionConnectingIcon = (ProgressBar) viewInflate.findViewById(R.id.device_suggestion_progressbar);
        mediaViewHolder.deviceSuggestionButton = viewInflate.findViewById(R.id.device_suggestion_button);
        SeekBar seekBar = (SeekBar) viewInflate.requireViewById(R.id.media_progress_bar);
        mediaViewHolder.seekBar = seekBar;
        mediaViewHolder.scrubbingElapsedTimeView = (TextView) viewInflate.requireViewById(R.id.media_scrubbing_elapsed_time);
        mediaViewHolder.scrubbingTotalTimeView = (TextView) viewInflate.requireViewById(R.id.media_scrubbing_total_time);
        GutsViewHolder gutsViewHolder = new GutsViewHolder();
        gutsViewHolder.gutsText = (TextView) viewInflate.requireViewById(R.id.remove_text);
        gutsViewHolder.cancel = viewInflate.requireViewById(R.id.cancel);
        gutsViewHolder.cancelText = (TextView) viewInflate.requireViewById(R.id.cancel_text);
        gutsViewHolder.dismiss = (ViewGroup) viewInflate.requireViewById(R.id.dismiss);
        gutsViewHolder.dismissText = (TextView) viewInflate.requireViewById(R.id.dismiss_text);
        gutsViewHolder.settings = (ImageButton) viewInflate.requireViewById(R.id.settings);
        gutsViewHolder.isDismissible = true;
        VarHandle.storeStoreFence();
        mediaViewHolder.gutsViewHolder = gutsViewHolder;
        mediaViewHolder.actionPlayPause = (ImageButton) viewInflate.requireViewById(R.id.actionPlayPause);
        mediaViewHolder.actionNext = (ImageButton) viewInflate.requireViewById(R.id.actionNext);
        mediaViewHolder.actionPrev = (ImageButton) viewInflate.requireViewById(R.id.actionPrev);
        mediaViewHolder.action0 = (ImageButton) viewInflate.requireViewById(R.id.action0);
        mediaViewHolder.action1 = (ImageButton) viewInflate.requireViewById(R.id.action1);
        mediaViewHolder.action2 = (ImageButton) viewInflate.requireViewById(R.id.action2);
        mediaViewHolder.action3 = (ImageButton) viewInflate.requireViewById(R.id.action3);
        mediaViewHolder.action4 = (ImageButton) viewInflate.requireViewById(R.id.action4);
        mediaViewHolder.pageLeft = (ImageButton) viewInflate.requireViewById(R.id.page_left);
        mediaViewHolder.pageRight = (ImageButton) viewInflate.requireViewById(R.id.page_right);
        VarHandle.storeStoreFence();
        seekBar.setLayoutDirection(0);
        textView.setGravity(this.this$0.isRtl ? 5 : 3);
        textView2.setGravity(this.this$0.isRtl ? 5 : 3);
        MediaCarouselController mediaCarouselController2 = this.this$0;
        DelayableExecutor delayableExecutor = mediaCarouselController2.uiExecutor;
        String str = this.$key;
        MediaData mediaData = this.$data;
        Runnable runnable = this.$onUiExecutionEnd;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = mediaCarouselController2;
        anonymousClass1.$key = str;
        anonymousClass1.$data = mediaData;
        anonymousClass1.$mediaViewHolder = mediaViewHolder;
        anonymousClass1.$onUiExecutionEnd = runnable;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }
}
