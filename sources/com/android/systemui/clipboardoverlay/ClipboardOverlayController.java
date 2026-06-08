package com.android.systemui.clipboardoverlay;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityOptions;
import android.app.ExitTransitionCoordinator;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.DeviceConfig;
import android.util.Log;
import android.util.Pair;
import android.view.IWindowManager;
import android.view.InputMonitor;
import android.view.RemoteAnimationAdapter;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import android.view.WindowManagerGlobal;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.clipboardoverlay.ClipboardModel;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissCallbacks;
import com.android.systemui.screenshot.TimeoutHandler;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClipboardOverlayController implements DraggableConstraintLayout$SwipeDismissCallbacks {
    public ActivityStarter mActivityStarter;
    public Executor mBgExecutor;
    public BroadcastDispatcher mBroadcastDispatcher;
    public ClipboardImageLoader mClipboardImageLoader;
    public ClipboardInputEventReceiver mClipboardInputEventReceiver;
    public ClipboardLogger mClipboardLogger;
    public ClipboardModel mClipboardModel;
    public ClipboardOverlayUtils mClipboardUtils;
    public AnonymousClass2 mCloseDialogsReceiver;
    public Context mContext;
    public Animator mEnterAnimator;
    public Animator mExitAnimator;
    public IntentCreator mIntentCreator;
    public boolean mIsMinimized;
    public ClipboardListener$$ExternalSyntheticLambda0 mOnSessionCompleteListener;
    public ClipboardOverlayController$$ExternalSyntheticLambda7 mOnUiUpdate;
    public AnonymousClass2 mScreenshotReceiver;
    public boolean mShowingUi;
    public TimeoutHandler mTimeoutHandler;
    public ClipboardTransitionExecutor mTransitionExecutor;
    public ClipboardOverlayView mView;
    public ClipboardOverlayWindow mWindow;

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ClipboardOverlayController this$0;

        public /* synthetic */ AnonymousClass4(ClipboardOverlayController clipboardOverlayController, int i) {
            this.$r8$classId = i;
            this.this$0 = clipboardOverlayController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationEnd(animator);
                    ClipboardOverlayController clipboardOverlayController = this.this$0;
                    if (clipboardOverlayController.mIsMinimized) {
                        ClipboardLogger clipboardLogger = clipboardOverlayController.mClipboardLogger;
                        clipboardLogger.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_EXPANDED_FROM_MINIMIZED, 0, clipboardLogger.mClipSource);
                        this.this$0.mIsMinimized = false;
                    }
                    ClipboardOverlayController clipboardOverlayController2 = this.this$0;
                    ClipboardOverlayController$$ExternalSyntheticLambda7 clipboardOverlayController$$ExternalSyntheticLambda7 = new ClipboardOverlayController$$ExternalSyntheticLambda7(1);
                    clipboardOverlayController$$ExternalSyntheticLambda7.f$0 = this;
                    VarHandle.storeStoreFence();
                    clipboardOverlayController2.setExpandedView(clipboardOverlayController$$ExternalSyntheticLambda7);
                    break;
                default:
                    super.onAnimationEnd(animator);
                    ClipboardOverlayController clipboardOverlayController3 = this.this$0;
                    if (clipboardOverlayController3.mIsMinimized && clipboardOverlayController3.mWindow.mWindowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.ime()).bottom <= 0) {
                        this.this$0.animateFromMinimized();
                    }
                    ClipboardOverlayController$$ExternalSyntheticLambda7 clipboardOverlayController$$ExternalSyntheticLambda72 = this.this$0.mOnUiUpdate;
                    if (clipboardOverlayController$$ExternalSyntheticLambda72 != null) {
                        clipboardOverlayController$$ExternalSyntheticLambda72.run();
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    super.onAnimationStart(animator);
                    this.this$0.mShowingUi = true;
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 extends AnimatorListenerAdapter {
        public final /* synthetic */ ClipboardModel.Type val$type;

        public AnonymousClass5(ClipboardModel.Type type) {
            this.val$type = type;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ClipboardOverlayController clipboardOverlayController = ClipboardOverlayController.this;
            ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
            ClipboardModel.Type type = this.val$type;
            clipboardOverlayController.getClass();
            String string = type == ClipboardModel.Type.TEXT ? clipboardOverlayController.mContext.getString(R.string.clipboard_text_copied) : type == ClipboardModel.Type.IMAGE ? clipboardOverlayController.mContext.getString(R.string.clipboard_image_copied) : clipboardOverlayController.mContext.getString(R.string.clipboard_content_copied);
            View viewFindViewById = clipboardOverlayView.findViewById(R.id.clipboard_announcement_live_region);
            viewFindViewById.setContentDescription("");
            viewFindViewById.setContentDescription(string);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClipboardLogger {
        public String mClipSource;
        public boolean mGuarded;
        public UiEventLogger mUiEventLogger;

        public final void logSessionComplete(UiEventLogger.UiEventEnum uiEventEnum) {
            if (this.mGuarded) {
                return;
            }
            this.mGuarded = true;
            this.mUiEventLogger.log(uiEventEnum, 0, this.mClipSource);
        }
    }

    public final void animateFromMinimized() {
        Animator animator = this.mEnterAnimator;
        if (animator != null && animator.isRunning()) {
            this.mEnterAnimator.cancel();
        }
        ClipboardOverlayView clipboardOverlayView = this.mView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(clipboardOverlayView.mMinimizedPreview, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(66L);
        int i = 0;
        objectAnimatorOfFloat.addListener(new ClipboardOverlayView.AnonymousClass3(clipboardOverlayView, i));
        this.mEnterAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.addListener(new AnonymousClass4(this, i));
        this.mEnterAnimator.start();
    }

    public final Animator animateIn() {
        Animator animator = this.mEnterAnimator;
        if (animator != null && animator.isRunning()) {
            return this.mEnterAnimator;
        }
        ClipboardOverlayView clipboardOverlayView = this.mView;
        clipboardOverlayView.getClass();
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(66L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda1 = new ClipboardOverlayView$$ExternalSyntheticLambda1(3);
        clipboardOverlayView$$ExternalSyntheticLambda1.f$0 = clipboardOverlayView;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat2.setDuration(333L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda12 = new ClipboardOverlayView$$ExternalSyntheticLambda1(4);
        clipboardOverlayView$$ExternalSyntheticLambda12.f$0 = clipboardOverlayView;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda12);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(283L);
        ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda13 = new ClipboardOverlayView$$ExternalSyntheticLambda1(5);
        clipboardOverlayView$$ExternalSyntheticLambda13.f$0 = clipboardOverlayView;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda13);
        clipboardOverlayView.mMinimizedPreview.setAlpha(0.0f);
        clipboardOverlayView.mActionContainer.setAlpha(0.0f);
        clipboardOverlayView.mPreviewBorder.setAlpha(0.0f);
        clipboardOverlayView.mClipboardPreview.setAlpha(0.0f);
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        animatorSet.play(valueAnimatorOfFloat3).after(50L).after(valueAnimatorOfFloat);
        int i = 1;
        animatorSet.addListener(new ClipboardOverlayView.AnonymousClass3(clipboardOverlayView, i));
        this.mEnterAnimator = animatorSet;
        animatorSet.addListener(new AnonymousClass4(this, i));
        this.mEnterAnimator.start();
        return this.mEnterAnimator;
    }

    public final void finish(final ClipboardOverlayEvent clipboardOverlayEvent, final Intent intent) {
        Animator animator = this.mExitAnimator;
        if (animator == null || !animator.isRunning()) {
            ClipboardOverlayView clipboardOverlayView = this.mView;
            clipboardOverlayView.getClass();
            LinearInterpolator linearInterpolator = new LinearInterpolator();
            PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(linearInterpolator);
            valueAnimatorOfFloat.setDuration(100L);
            ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda1 = new ClipboardOverlayView$$ExternalSyntheticLambda1(0);
            clipboardOverlayView$$ExternalSyntheticLambda1.f$0 = clipboardOverlayView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda1);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
            valueAnimatorOfFloat2.setDuration(250L);
            ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda12 = new ClipboardOverlayView$$ExternalSyntheticLambda1(1);
            clipboardOverlayView$$ExternalSyntheticLambda12.f$0 = clipboardOverlayView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda12);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
            valueAnimatorOfFloat3.setDuration(166L);
            ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda13 = new ClipboardOverlayView$$ExternalSyntheticLambda1(2);
            clipboardOverlayView$$ExternalSyntheticLambda13.f$0 = clipboardOverlayView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat3.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda13);
            animatorSet.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat2);
            animatorSet.play(valueAnimatorOfFloat).after(150L).after(valueAnimatorOfFloat3);
            this.mExitAnimator = animatorSet;
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.clipboardoverlay.ClipboardOverlayController.7
                public boolean mCancelled;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    super.onAnimationCancel(animator2);
                    this.mCancelled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (this.mCancelled) {
                        return;
                    }
                    ClipboardOverlayController.this.mClipboardLogger.logSessionComplete(clipboardOverlayEvent);
                    Intent intent2 = intent;
                    if (intent2 != null) {
                        ClipboardOverlayController.this.mContext.startActivity(intent2);
                    }
                    ClipboardOverlayController.this.hideImmediate();
                }
            });
            this.mExitAnimator.start();
        }
    }

    public final void finishWithSharedTransition(ClipboardOverlayEvent clipboardOverlayEvent, Intent intent) {
        ClipboardOverlayView clipboardOverlayView = this.mView;
        Animator animator = this.mExitAnimator;
        if (animator == null || !animator.isRunning()) {
            this.mClipboardLogger.logSessionComplete(clipboardOverlayEvent);
            clipboardOverlayView.getClass();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ClipboardOverlayView$$ExternalSyntheticLambda1 clipboardOverlayView$$ExternalSyntheticLambda1 = new ClipboardOverlayView$$ExternalSyntheticLambda1(6);
            clipboardOverlayView$$ExternalSyntheticLambda1.f$0 = clipboardOverlayView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(clipboardOverlayView$$ExternalSyntheticLambda1);
            valueAnimatorOfFloat.setDuration(300L);
            this.mExitAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            ClipboardTransitionExecutor clipboardTransitionExecutor = this.mTransitionExecutor;
            ViewRootImpl.ActivityConfigCallback activityConfigCallback = this.mWindow;
            View view = clipboardOverlayView.mClipboardPreview;
            ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1 = new ClipboardOverlayController$$ExternalSyntheticLambda1(5);
            clipboardOverlayController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            clipboardTransitionExecutor.getClass();
            ClipboardTransitionExecutor$startSharedTransition$transition$1 clipboardTransitionExecutor$startSharedTransition$transition$1 = new ClipboardTransitionExecutor$startSharedTransition$transition$1();
            clipboardTransitionExecutor$startSharedTransition$transition$1.$onReady = clipboardOverlayController$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            Pair pairStartSharedElementAnimation = ActivityOptions.startSharedElementAnimation(activityConfigCallback, clipboardTransitionExecutor$startSharedTransition$transition$1, null, new Pair[]{Pair.create(view, "screenshot_preview_image")});
            ((ExitTransitionCoordinator) pairStartSharedElementAnimation.second).startExit();
            clipboardTransitionExecutor.context.startActivity(intent, ((ActivityOptions) pairStartSharedElementAnimation.first).toBundle());
            RemoteAnimationAdapter remoteAnimationAdapter = new RemoteAnimationAdapter(clipboardTransitionExecutor.NULL_ACTIVITY_TRANSITION, 0L, 0L);
            try {
                IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
                if (windowManagerService == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                clipboardTransitionExecutor.displayTracker.getClass();
                windowManagerService.overridePendingAppTransitionRemote(remoteAnimationAdapter, 0);
            } catch (Exception e) {
                Log.e("ClipboardTransitionExec", "Error overriding clipboard app transition", e);
            }
        }
    }

    public final void hideImmediate() {
        BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
        this.mTimeoutHandler.removeMessages(2);
        ClipboardOverlayWindow clipboardOverlayWindow = this.mWindow;
        View viewPeekDecorView = clipboardOverlayWindow.peekDecorView();
        if (viewPeekDecorView != null && viewPeekDecorView.isAttachedToWindow()) {
            clipboardOverlayWindow.mWindowManager.removeViewImmediate(viewPeekDecorView);
        }
        AnonymousClass2 anonymousClass2 = this.mCloseDialogsReceiver;
        if (anonymousClass2 != null) {
            broadcastDispatcher.unregisterReceiver(anonymousClass2);
            this.mCloseDialogsReceiver = null;
        }
        AnonymousClass2 anonymousClass22 = this.mScreenshotReceiver;
        if (anonymousClass22 != null) {
            broadcastDispatcher.unregisterReceiver(anonymousClass22);
            this.mScreenshotReceiver = null;
        }
        ClipboardInputEventReceiver clipboardInputEventReceiver = this.mClipboardInputEventReceiver;
        InputMonitor inputMonitor = clipboardInputEventReceiver.inputMonitor;
        if (inputMonitor != null) {
            inputMonitor.dispose();
        }
        clipboardInputEventReceiver.inputMonitor = null;
        ClipboardInputEventReceiver$monitorOutsideTouches$1$1 clipboardInputEventReceiver$monitorOutsideTouches$1$1 = clipboardInputEventReceiver.inputEventReceiver;
        if (clipboardInputEventReceiver$monitorOutsideTouches$1$1 != null) {
            clipboardInputEventReceiver$monitorOutsideTouches$1$1.dispose();
        }
        clipboardInputEventReceiver.inputEventReceiver = null;
        ClipboardListener$$ExternalSyntheticLambda0 clipboardListener$$ExternalSyntheticLambda0 = this.mOnSessionCompleteListener;
        if (clipboardListener$$ExternalSyntheticLambda0 != null) {
            clipboardListener$$ExternalSyntheticLambda0.run();
        }
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissCallbacks
    public final void onDismissComplete() {
        hideImmediate();
    }

    public void onInsetsChanged(WindowInsets windowInsets, int i) {
        ClipboardOverlayView clipboardOverlayView = this.mView;
        clipboardOverlayView.setInsets(windowInsets, i);
        if (windowInsets.getInsets(WindowInsets.Type.ime()).bottom <= 0 || this.mIsMinimized) {
            return;
        }
        this.mIsMinimized = true;
        clipboardOverlayView.setMinimized(true);
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissCallbacks
    public final void onInteraction() {
        if (this.mClipboardModel.isRemote) {
            return;
        }
        this.mTimeoutHandler.resetTimeout();
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissCallbacks
    public final void onSwipeDismissInitiated(Animator animator) {
        Animator animator2 = this.mExitAnimator;
        if (animator2 != null && animator2.isRunning()) {
            this.mExitAnimator.cancel();
        }
        this.mExitAnimator = animator;
        this.mClipboardLogger.logSessionComplete(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SWIPE_DISMISSED);
    }

    public final void setExpandedView(Runnable runnable) {
        ClipboardModel clipboardModel = this.mClipboardModel;
        ClipboardOverlayView clipboardOverlayView = this.mView;
        int i = 0;
        clipboardOverlayView.setMinimized(false);
        ClipboardModel.Type type = clipboardModel.type;
        boolean z = clipboardModel.isRemote;
        boolean z2 = clipboardModel.isSensitive;
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            if ((z || DeviceConfig.getBoolean("systemui", "clipboard_overlay_show_actions", false)) && clipboardModel.textLinks != null) {
                Executor executor = this.mBgExecutor;
                ClipboardOverlayController$$ExternalSyntheticLambda12 clipboardOverlayController$$ExternalSyntheticLambda12 = new ClipboardOverlayController$$ExternalSyntheticLambda12(i);
                clipboardOverlayController$$ExternalSyntheticLambda12.f$0 = this;
                clipboardOverlayController$$ExternalSyntheticLambda12.f$1 = clipboardModel;
                VarHandle.storeStoreFence();
                executor.execute(clipboardOverlayController$$ExternalSyntheticLambda12);
            }
            if (z2) {
                clipboardOverlayView.showTextPreview(this.mContext.getString(R.string.clipboard_asterisks), true);
            } else {
                clipboardOverlayView.showTextPreview(clipboardModel.text.toString(), false);
            }
            clipboardOverlayView.setEditAccessibilityAction(true);
            runnable.run();
        } else if (iOrdinal == 1) {
            clipboardOverlayView.setEditAccessibilityAction(true);
            if (z2) {
                clipboardOverlayView.showImagePreview(null);
                runnable.run();
            } else {
                ClipboardImageLoader clipboardImageLoader = this.mClipboardImageLoader;
                Uri uri = clipboardModel.uri;
                ClipboardOverlayController$$ExternalSyntheticLambda10 clipboardOverlayController$$ExternalSyntheticLambda10 = new ClipboardOverlayController$$ExternalSyntheticLambda10();
                clipboardOverlayController$$ExternalSyntheticLambda10.f$0 = this;
                clipboardOverlayController$$ExternalSyntheticLambda10.f$1 = runnable;
                VarHandle.storeStoreFence();
                CoroutineTracingKt.launchTraced$default(clipboardImageLoader.mainScope, null, null, null, new ClipboardImageLoader$loadAsync$1(clipboardOverlayController$$ExternalSyntheticLambda10, clipboardImageLoader, uri, null), 7);
            }
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            clipboardOverlayView.showDefaultTextPreview();
            runnable.run();
        }
        if (!z) {
            if (this.mContext.getPackageManager().resolveActivity(this.mIntentCreator.getRemoteCopyIntent(clipboardModel.clipData, this.mContext), PackageManager.ResolveInfoFlags.of(0L)) != null) {
                clipboardOverlayView.mRemoteCopyChip.setVisibility(0);
                clipboardOverlayView.mActionContainerBackground.setVisibility(0);
            } else {
                clipboardOverlayView.mRemoteCopyChip.setVisibility(8);
            }
        }
        if (clipboardModel.type != ClipboardModel.Type.OTHER) {
            clipboardOverlayView.mShareChip.setVisibility(0);
            clipboardOverlayView.mActionContainerBackground.setVisibility(0);
        }
    }
}
