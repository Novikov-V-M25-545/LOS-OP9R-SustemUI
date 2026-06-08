package com.android.wm.shell.back;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.RemoteException;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.window.BackMotionEvent;
import android.window.BackProgressAnimator;
import android.window.DesktopExperienceFlags;
import android.window.IOnBackInvokedCallback;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CrossActivityBackAnimation extends ShellBackAnimation {
    public final BackAnimationRunner backAnimationRunner;
    public final BackAnimationBackground background;
    public RemoteAnimationTarget closingTarget;
    public final Context context;
    public float cornerRadius;
    public int customizedBackgroundColor;
    public final float displayBoundsMargin;
    public boolean enteringHasSameLetterbox;
    public RemoteAnimationTarget enteringTarget;
    public IRemoteAnimationFinishedCallback finishCallback;
    public float gestureProgress;
    public boolean isLetterboxed;
    public SurfaceControl leftLetterboxLayer;
    public int letterboxColor;
    public float maxScrimAlpha;
    public SurfaceControl rightLetterboxLayer;
    public final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public SurfaceControl scrimLayer;
    public int statusbarHeight;
    public int swipeEdge;
    public final SurfaceControl.Transaction transaction;
    public boolean triggerBack;
    public final RectF startClosingRect = new RectF();
    public final RectF targetClosingRect = new RectF();
    public final RectF currentClosingRect = new RectF();
    public final RectF startEnteringRect = new RectF();
    public final RectF targetEnteringRect = new RectF();
    public final RectF currentEnteringRect = new RectF();
    public final Rect backAnimRect = new Rect();
    public final Rect cropRect = new Rect();
    public final RectF tempRectF = new RectF();
    public final PointF initialTouchPos = new PointF();
    public final Matrix transformMatrix = new Matrix();
    public final float[] tmpFloat9 = new float[9];
    public final BackProgressAnimator progressAnimator = new BackProgressAnimator();
    public final Interpolator gestureInterpolator = Interpolators.BACK_GESTURE;
    public final Interpolator verticalMoveInterpolator = new DecelerateInterpolator();
    public final FloatValueHolder postCommitFlingScale = new FloatValueHolder(100.0f);
    public float lastPostCommitFlingScale = 100.0f;
    public final SpringForce postCommitFlingSpring = new SpringForce(100.0f).setStiffness(200.0f).setDampingRatio(0.75f);
    public final ProgressVelocityTracker velocityTracker = new ProgressVelocityTracker();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback extends IOnBackInvokedCallback.Default {
        public Callback() {
        }

        public final void onBackCancelled() {
            CrossActivityBackAnimation crossActivityBackAnimation = CrossActivityBackAnimation.this;
            crossActivityBackAnimation.triggerBack = false;
            BackProgressAnimator backProgressAnimator = crossActivityBackAnimation.progressAnimator;
            CrossActivityBackAnimation$Callback$onBackCancelled$1 crossActivityBackAnimation$Callback$onBackCancelled$1 = new CrossActivityBackAnimation$Callback$onBackCancelled$1();
            crossActivityBackAnimation$Callback$onBackCancelled$1.this$0 = crossActivityBackAnimation;
            VarHandle.storeStoreFence();
            backProgressAnimator.onBackCancelled(crossActivityBackAnimation$Callback$onBackCancelled$1);
        }

        public final void onBackInvoked() {
            CrossActivityBackAnimation crossActivityBackAnimation = CrossActivityBackAnimation.this;
            crossActivityBackAnimation.triggerBack = true;
            crossActivityBackAnimation.progressAnimator.reset();
            CrossActivityBackAnimation crossActivityBackAnimation2 = CrossActivityBackAnimation.this;
            ProgressVelocityTracker progressVelocityTracker = crossActivityBackAnimation2.velocityTracker;
            progressVelocityTracker.velocityTracker.computeCurrentVelocity(1000);
            crossActivityBackAnimation2.onGestureCommitted(progressVelocityTracker.velocityTracker.getXVelocity());
        }

        public final void onBackProgressed(BackMotionEvent backMotionEvent) {
            CrossActivityBackAnimation.this.triggerBack = backMotionEvent.getTriggerBack();
            CrossActivityBackAnimation.this.progressAnimator.onBackProgressed(backMotionEvent);
        }

        public final void onBackStarted(BackMotionEvent backMotionEvent) {
            CrossActivityBackAnimation.this.progressAnimator.removeOnBackCancelledFinishCallback();
            CrossActivityBackAnimation.this.startBackAnimation(backMotionEvent);
            CrossActivityBackAnimation crossActivityBackAnimation = CrossActivityBackAnimation.this;
            BackProgressAnimator backProgressAnimator = crossActivityBackAnimation.progressAnimator;
            CrossActivityBackAnimation$Callback$onBackStarted$1 crossActivityBackAnimation$Callback$onBackStarted$1 = new CrossActivityBackAnimation$Callback$onBackStarted$1();
            crossActivityBackAnimation$Callback$onBackStarted$1.this$0 = crossActivityBackAnimation;
            VarHandle.storeStoreFence();
            backProgressAnimator.onBackStarted(backMotionEvent, crossActivityBackAnimation$Callback$onBackStarted$1);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FlingMode {
        public static final /* synthetic */ FlingMode[] $VALUES;
        public static final FlingMode FLING_BOUNCE;
        public static final FlingMode FLING_SHRINK;
        public static final FlingMode NO_FLING;

        static {
            FlingMode flingMode = new FlingMode("NO_FLING", 0);
            NO_FLING = flingMode;
            FlingMode flingMode2 = new FlingMode("FLING_SHRINK", 1);
            FLING_SHRINK = flingMode2;
            FlingMode flingMode3 = new FlingMode("FLING_BOUNCE", 2);
            FLING_BOUNCE = flingMode3;
            FlingMode[] flingModeArr = {flingMode, flingMode2, flingMode3};
            $VALUES = flingModeArr;
            EnumEntriesKt.enumEntries(flingModeArr);
        }

        public static FlingMode valueOf(String str) {
            return (FlingMode) Enum.valueOf(FlingMode.class, str);
        }

        public static FlingMode[] values() {
            return (FlingMode[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Runner extends IRemoteAnimationRunner.Default {
        public Runner() {
        }

        public final void onAnimationCancelled() {
            CrossActivityBackAnimation.this.finishAnimation();
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, "Start back to activity animation.", new Object[0]);
            for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                int i2 = remoteAnimationTarget.mode;
                if (i2 == 0) {
                    CrossActivityBackAnimation.this.enteringTarget = remoteAnimationTarget;
                } else if (i2 == 1) {
                    CrossActivityBackAnimation.this.closingTarget = remoteAnimationTarget;
                }
            }
            CrossActivityBackAnimation.this.finishCallback = iRemoteAnimationFinishedCallback;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.back.CrossActivityBackAnimation$onGestureCommitted$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ CrossActivityBackAnimation this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            this.this$0.onPostCommitProgress(animatedFraction);
            if (animatedFraction > 0.8f) {
                this.this$0.background.mCustomizer.customizeStatusBarAppearance(null);
            }
        }
    }

    public CrossActivityBackAnimation(Context context, BackAnimationBackground backAnimationBackground, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SurfaceControl.Transaction transaction, Handler handler) {
        this.context = context;
        this.background = backAnimationBackground;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.transaction = transaction;
        this.cornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        this.statusbarHeight = SystemBarUtils.getStatusBarHeight(context);
        this.backAnimationRunner = new BackAnimationRunner(new Callback(), new Runner(), context, 84, handler);
        this.displayBoundsMargin = context.getResources().getDimension(R.dimen.cross_task_back_vertical_margin);
    }

    public static /* synthetic */ void applyTransform$default(CrossActivityBackAnimation crossActivityBackAnimation, SurfaceControl surfaceControl, RectF rectF, float f, Transformation transformation, int i) {
        FlingMode flingMode = FlingMode.FLING_BOUNCE;
        if ((i & 8) != 0) {
            transformation = null;
        }
        Transformation transformation2 = transformation;
        if ((i & 16) != 0) {
            flingMode = FlingMode.NO_FLING;
        }
        crossActivityBackAnimation.applyTransform(surfaceControl, rectF, f, transformation2, flingMode);
    }

    public final void applyTransaction() {
        this.transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        this.transaction.apply();
    }

    public final void applyTransform(SurfaceControl surfaceControl, RectF rectF, float f, Transformation transformation, FlingMode flingMode) {
        Matrix matrix;
        float f2;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.tempRectF.set(rectF);
        if (flingMode != FlingMode.NO_FLING) {
            float fMin = Math.min(this.postCommitFlingScale.getValue() / 100.0f, flingMode == FlingMode.FLING_BOUNCE ? 1.0f : this.lastPostCommitFlingScale);
            this.lastPostCommitFlingScale = fMin;
            CrossActivityBackAnimationKt.scaleCentered$default(this.tempRectF, fMin);
        }
        float fWidth = this.tempRectF.width() / this.backAnimRect.width();
        if (transformation == null || (matrix = transformation.getMatrix()) == null) {
            matrix = this.transformMatrix;
            matrix.reset();
        }
        if (this.isLetterboxed && this.enteringHasSameLetterbox) {
            RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
            remoteAnimationTarget.getClass();
            f2 = remoteAnimationTarget.localBounds.left;
        } else {
            f2 = 0.0f;
        }
        matrix.postScale(fWidth, fWidth, f2, 0.0f);
        RectF rectF2 = this.tempRectF;
        matrix.postTranslate(rectF2.left, rectF2.top);
        this.transaction.setAlpha(surfaceControl, f).setMatrix(surfaceControl, matrix, this.tmpFloat9).setCrop(surfaceControl, this.cropRect).setCornerRadius(surfaceControl, this.cornerRadius);
    }

    public final SurfaceControl ensureLetterbox(Rect rect) {
        SurfaceControl.Builder hidden = new SurfaceControl.Builder().setName("Cross-Activity back animation letterbox").setCallsite("CrossActivityBackAnimation").setColorLayer().setOpaque(true).setHidden(false);
        boolean zIsTrue = DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue();
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        if (zIsTrue) {
            RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
            remoteAnimationTarget.getClass();
            rootTaskDisplayAreaOrganizer.attachToDisplayArea(remoteAnimationTarget.taskInfo.getDisplayId(), hidden);
        } else {
            rootTaskDisplayAreaOrganizer.attachToDisplayArea(0, hidden);
        }
        SurfaceControl surfaceControlBuild = hidden.build();
        SurfaceControl.Transaction crop = this.transaction.setColor(surfaceControlBuild, new float[]{Color.red(this.letterboxColor) / 255.0f, Color.green(this.letterboxColor) / 255.0f, Color.blue(this.letterboxColor) / 255.0f}).setCrop(surfaceControlBuild, rect);
        RemoteAnimationTarget remoteAnimationTarget2 = this.closingTarget;
        remoteAnimationTarget2.getClass();
        crop.setRelativeLayer(surfaceControlBuild, remoteAnimationTarget2.leash, 1).show(surfaceControlBuild);
        return surfaceControlBuild;
    }

    public void finishAnimation() {
        SurfaceControl surfaceControl;
        RemoteAnimationTarget remoteAnimationTarget = this.enteringTarget;
        if (remoteAnimationTarget != null) {
            SurfaceControl surfaceControl2 = remoteAnimationTarget.leash;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                this.transaction.setCornerRadius(remoteAnimationTarget.leash, 0.0f);
                if (!this.triggerBack) {
                    this.transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                }
                remoteAnimationTarget.leash.release();
            }
            this.enteringTarget = null;
        }
        RemoteAnimationTarget remoteAnimationTarget2 = this.closingTarget;
        if (remoteAnimationTarget2 != null && (surfaceControl = remoteAnimationTarget2.leash) != null) {
            surfaceControl.release();
        }
        this.closingTarget = null;
        SurfaceControl.Transaction transaction = this.transaction;
        BackAnimationBackground backAnimationBackground = this.background;
        SurfaceControl surfaceControl3 = backAnimationBackground.mBackgroundSurface;
        if (surfaceControl3 != null) {
            if (surfaceControl3.isValid()) {
                transaction.remove(backAnimationBackground.mBackgroundSurface);
            }
            backAnimationBackground.mBackgroundSurface = null;
            backAnimationBackground.mIsRequestingStatusBarAppearance = false;
        }
        applyTransaction();
        this.transformMatrix.reset();
        this.initialTouchPos.set(0.0f, 0.0f);
        try {
            IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.finishCallback;
            if (iRemoteAnimationFinishedCallback != null) {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        this.finishCallback = null;
        SurfaceControl surfaceControl4 = this.scrimLayer;
        if (surfaceControl4 != null && surfaceControl4.isValid()) {
            this.transaction.remove(surfaceControl4);
            applyTransaction();
        }
        this.scrimLayer = null;
        SurfaceControl surfaceControl5 = this.leftLetterboxLayer;
        if ((surfaceControl5 != null && surfaceControl5.isValid()) || ((surfaceControl5 = this.rightLetterboxLayer) != null && surfaceControl5.isValid())) {
            this.transaction.remove(surfaceControl5);
            applyTransaction();
        }
        this.leftLetterboxLayer = null;
        this.rightLetterboxLayer = null;
        this.isLetterboxed = false;
        this.enteringHasSameLetterbox = false;
        this.lastPostCommitFlingScale = 100.0f;
        this.gestureProgress = 0.0f;
        this.triggerBack = false;
        ProgressVelocityTracker progressVelocityTracker = this.velocityTracker;
        progressVelocityTracker.velocityTracker.clear();
        progressVelocityTracker.downTime = -1L;
    }

    public abstract boolean getAllowEnteringYShift();

    public abstract long getPostCommitAnimationDuration();

    public Transformation getPreCommitEnteringBaseTransformation(float f) {
        return null;
    }

    public final void onConfigurationChanged() {
        this.cornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(this.context);
        this.statusbarHeight = SystemBarUtils.getStatusBarHeight(this.context);
    }

    public void onGestureCommitted(float f) {
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        if ((remoteAnimationTarget != null ? remoteAnimationTarget.leash : null) != null) {
            RemoteAnimationTarget remoteAnimationTarget2 = this.enteringTarget;
            if ((remoteAnimationTarget2 != null ? remoteAnimationTarget2.leash : null) != null) {
                remoteAnimationTarget2.getClass();
                if (remoteAnimationTarget2.leash.isValid()) {
                    RemoteAnimationTarget remoteAnimationTarget3 = this.closingTarget;
                    remoteAnimationTarget3.getClass();
                    if (remoteAnimationTarget3.leash.isValid()) {
                        int i = this.swipeEdge;
                        float f2 = f * 100.0f * 0.100000024f * ((i == 0 || i == 1) ? 2.0f : 1.0f);
                        if (this.gestureProgress < 0.1f && f2 < 120.0f) {
                            f2 = 120.0f;
                        }
                        SpringAnimation spring = new SpringAnimation(this.postCommitFlingScale, 100.0f).setStartVelocity(-RangesKt.coerceIn(f2, 0.0f, 1000.0f)).setStartValue(100.0f).setSpring(this.postCommitFlingSpring);
                        spring.start();
                        spring.doAnimationFrame(Choreographer.getInstance().getLastFrameTimeNanos() / 1000000);
                        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(getPostCommitAnimationDuration());
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.this$0 = this;
                        VarHandle.storeStoreFence();
                        duration.addUpdateListener(anonymousClass1);
                        duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.back.CrossActivityBackAnimation.onGestureCommitted.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                CrossActivityBackAnimation.this.background.mCustomizer.customizeStatusBarAppearance(null);
                                CrossActivityBackAnimation.this.finishAnimation();
                            }
                        });
                        duration.start();
                        return;
                    }
                }
            }
        }
        finishAnimation();
    }

    public abstract void onPostCommitProgress(float f);

    public abstract void preparePreCommitClosingRectMovement(int i);

    public abstract void preparePreCommitEnteringRectMovement();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void startBackAnimation(android.window.BackMotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.back.CrossActivityBackAnimation.startBackAnimation(android.window.BackMotionEvent):void");
    }
}
