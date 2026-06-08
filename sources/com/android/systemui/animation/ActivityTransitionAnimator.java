package com.android.systemui.animation;

import android.app.ActivityTaskManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransition;
import android.window.RemoteTransitionStub;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.RemoteAnimationRunnerCompat;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$3$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;
import com.android.wm.shell.startingsurface.StartingWindowController;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator {
    public static final Companion Companion = null;
    public static final boolean DEBUG_TRANSITION_ANIMATION;
    public static final TransitionAnimator.Timings DIALOG_TIMINGS;
    public static final TransitionAnimator.Interpolators INTERPOLATORS;
    public static final TransitionAnimator.Interpolators SPRING_INTERPOLATORS;
    public static final TransitionAnimator.Companion SPRING_TIMINGS;
    public static final TransitionAnimator.Timings TIMINGS = new TransitionAnimator.Timings(500, 0, 150, 150, 183);
    public CentralSurfacesImpl.AnonymousClass4 callback;
    public final TransitionAnimator dialogToAppAnimator;
    public final boolean disableWmTimeout;
    public final ActivityTransitionAnimator$lifecycleListener$1 lifecycleListener;
    public final LinkedHashSet listeners;
    public final HashMap longLivedTransitions;
    public final Executor mainExecutor;
    public final boolean skipReparentTransaction;
    public final TransitionAnimator transitionAnimator;
    public final TransitionRegister transitionRegister;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimatedWindow {
        public final int backgroundColor;
        public final WindowAnimationState endState;
        public final boolean isTranslucent;
        public final SurfaceControl leash;
        public final WindowAnimationState startState;
        public final TaskInfo taskInfo;

        public AnimatedWindow(SurfaceControl surfaceControl, WindowAnimationState windowAnimationState, WindowAnimationState windowAnimationState2, int i, boolean z, TaskInfo taskInfo) {
            this.leash = surfaceControl;
            this.startState = windowAnimationState;
            this.endState = windowAnimationState2;
            this.backgroundColor = i;
            this.isTranslucent = z;
            this.taskInfo = taskInfo;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationDelegateInternal {
        public TransitionAnimator.Animation animation;
        public final CentralSurfacesImpl.AnonymousClass4 callback;
        public boolean cancelled;
        public final Context context;
        public final Controller controller;
        public final Matrix invertMatrix;
        public final DelegatingAnimationCompletionListener listener;
        public final Matrix matrix;
        public final ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1 onLongTimeout;
        public final ActivityTransitionAnimator$Runner$dispose$1 onTimeout;
        public boolean reparent;
        public final boolean skipReparentTransaction;
        public boolean timedOut;
        public final Handler timeoutHandler;
        public final SyncRtSurfaceTransactionApplier transactionApplier;
        public final View transactionApplierView;
        public final TransitionAnimator transitionAnimator;
        public final Rect windowCrop;
        public final RectF windowCropF;

        public AnimationDelegateInternal(Controller controller, CentralSurfacesImpl.AnonymousClass4 anonymousClass4, DelegatingAnimationCompletionListener delegatingAnimationCompletionListener, TransitionAnimator transitionAnimator, boolean z, boolean z2) {
            this.controller = controller;
            this.callback = anonymousClass4;
            this.listener = delegatingAnimationCompletionListener;
            this.transitionAnimator = transitionAnimator;
            this.skipReparentTransaction = z2;
            this.context = controller.getTransitionContainer().getContext();
            View openingWindowSyncView = controller.getOpeningWindowSyncView();
            openingWindowSyncView = openingWindowSyncView == null ? controller.getTransitionContainer() : openingWindowSyncView;
            this.transactionApplierView = openingWindowSyncView;
            this.transactionApplier = new SyncRtSurfaceTransactionApplier(openingWindowSyncView);
            this.timeoutHandler = !z ? new Handler(Looper.getMainLooper()) : null;
            this.matrix = new Matrix();
            this.invertMatrix = new Matrix();
            this.windowCrop = new Rect();
            this.windowCropF = new RectF();
            ActivityTransitionAnimator$Runner$dispose$1 activityTransitionAnimator$Runner$dispose$1 = new ActivityTransitionAnimator$Runner$dispose$1(1);
            activityTransitionAnimator$Runner$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.onTimeout = activityTransitionAnimator$Runner$dispose$1;
            this.onLongTimeout = ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1.INSTANCE;
        }

        public final void applyStateToWindow(AnimatedWindow animatedWindow, TransitionAnimator.State state, float f, boolean z, SurfaceControl.Transaction transaction) {
            long j;
            float progressInternal;
            TransitionAnimator.Interpolators interpolators;
            float f2;
            float f3;
            if (this.transactionApplierView.getViewRootImpl() == null || !animatedWindow.leash.isValid()) {
                return;
            }
            RectF rectF = animatedWindow.endState.bounds;
            float f4 = rectF.left;
            float f5 = rectF.right;
            float f6 = (f4 + f5) / 2.0f;
            float f7 = rectF.top;
            float f8 = rectF.bottom;
            float f9 = (f7 + f8) / 2.0f;
            float f10 = f8 - f7;
            float fMax = Math.max(state.getWidth() / (f5 - f4), state.getHeight() / f10);
            this.matrix.reset();
            this.matrix.setScale(fMax, fMax, f6, f9);
            this.matrix.postTranslate(state.getCenterX() - f6, (((f10 * fMax) - f10) / 2.0f) + (state.top - rectF.top));
            float f11 = state.left - rectF.left;
            float f12 = state.top - rectF.top;
            this.windowCropF.set(f11, f12, state.getWidth() + f11, state.getHeight() + f12);
            this.matrix.invert(this.invertMatrix);
            this.invertMatrix.mapRect(this.windowCropF);
            this.windowCrop.set(MathKt.roundToInt(this.windowCropF.left), MathKt.roundToInt(this.windowCropF.top), MathKt.roundToInt(this.windowCropF.right), MathKt.roundToInt(this.windowCropF.bottom));
            Controller controller = this.controller;
            if (z) {
                if (controller.isLaunching()) {
                    Companion companion = ActivityTransitionAnimator.Companion;
                    f2 = 0.85f;
                    f3 = 0.135f;
                } else {
                    Companion companion2 = ActivityTransitionAnimator.Companion;
                    f2 = 0.0f;
                    f3 = 0.8f;
                }
                interpolators = ActivityTransitionAnimator.SPRING_INTERPOLATORS;
                TransitionAnimator.Companion companion3 = TransitionAnimator.Companion;
                progressInternal = TransitionAnimator.Companion.getProgressInternal(1.0f, f, f2, f3);
            } else {
                long j2 = 150;
                if (controller.isLaunching()) {
                    Companion companion4 = ActivityTransitionAnimator.Companion;
                    j = 183;
                } else {
                    Companion companion5 = ActivityTransitionAnimator.Companion;
                    j = 150;
                    j2 = 0;
                }
                TransitionAnimator.Interpolators interpolators2 = ActivityTransitionAnimator.INTERPOLATORS;
                TransitionAnimator.Companion companion6 = TransitionAnimator.Companion;
                progressInternal = TransitionAnimator.Companion.getProgressInternal(500L, f, j2, j);
                interpolators = interpolators2;
            }
            SyncRtSurfaceTransactionApplier.SurfaceParams.Builder builderWithVisibility = new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(animatedWindow.leash).withAlpha((this.reparent || controller.isBelowAnimatingWindow()) ? controller.isLaunching() ? interpolators.contentAfterFadeInInterpolator.getInterpolation(progressInternal) : 1 - interpolators.contentBeforeFadeOutInterpolator.getInterpolation(progressInternal) : 1.0f).withMatrix(this.matrix).withWindowCrop(this.windowCrop).withCornerRadius(Math.max(state.topCornerRadius, state.bottomCornerRadius) / fMax).withVisibility(true);
            if (transaction != null) {
                builderWithVisibility.withMergeTransaction(transaction);
            }
            this.transactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{builderWithVisibility.build()});
        }

        public final void onAnimationCancelled() {
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                handler.removeCallbacks(this.onLongTimeout);
            }
            if (this.timedOut) {
                return;
            }
            Log.i("ActivityTransitionAnimator", "Remote animation was cancelled");
            this.cancelled = true;
            TransitionAnimator.Animation animation = this.animation;
            if (animation != null) {
                animation.cancel();
            }
            if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [remote animation cancelled]");
            }
            this.controller.onTransitionAnimationCancelled();
            this.listener.onTransitionAnimationCancelled();
        }

        public final AnimatedWindow setUpAnimation(Function0 function0, Function0 function02) {
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                handler.removeCallbacks(this.onLongTimeout);
            }
            if (this.timedOut) {
                function02.invoke();
                return null;
            }
            if (this.cancelled) {
                return null;
            }
            AnimatedWindow animatedWindow = (AnimatedWindow) function0.invoke();
            if (animatedWindow != null) {
                return animatedWindow;
            }
            Log.i("ActivityTransitionAnimator", "Aborting the animation as no window is opening");
            function02.invoke();
            if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [no window opening]");
            }
            this.controller.onTransitionAnimationCancelled();
            this.listener.onTransitionAnimationCancelled();
            return null;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void startAnimation(AnimatedWindow animatedWindow, boolean z, SurfaceControl.Transaction transaction, Function0 function0) {
            TransitionAnimator.State stateCreateAnimatorState;
            int backgroundColor;
            PointF pointF;
            RectF rectF = animatedWindow.endState.bounds;
            Controller controller = this.controller;
            boolean zIsLaunching = controller.isLaunching();
            TransitionAnimator transitionAnimator = this.transitionAnimator;
            if (zIsLaunching) {
                WindowAnimationState windowAnimatorState = controller.getWindowAnimatorState();
                if (windowAnimatorState != null) {
                    TransitionAnimator.Companion companion = TransitionAnimator.Companion;
                    stateCreateAnimatorState = new TransitionAnimator.State(0, 0, 0, 0, 0.0f, 0.0f, 63);
                    RectF rectF2 = windowAnimatorState.bounds;
                    if (rectF2 != null) {
                        stateCreateAnimatorState.top = MathKt.roundToInt(rectF2.top);
                        stateCreateAnimatorState.left = MathKt.roundToInt(rectF2.left);
                        stateCreateAnimatorState.bottom = MathKt.roundToInt(rectF2.bottom);
                        stateCreateAnimatorState.right = MathKt.roundToInt(rectF2.right);
                    }
                    float f = 2;
                    stateCreateAnimatorState.bottomCornerRadius = (windowAnimatorState.bottomLeftRadius + windowAnimatorState.bottomRightRadius) / f;
                    stateCreateAnimatorState.topCornerRadius = (windowAnimatorState.topLeftRadius + windowAnimatorState.topRightRadius) / f;
                } else {
                    TransitionAnimator.State state = new TransitionAnimator.State(MathKt.roundToInt(rectF.top), MathKt.roundToInt(rectF.bottom), MathKt.roundToInt(rectF.left), MathKt.roundToInt(rectF.right), 0.0f, 0.0f, 48);
                    float windowCornerRadius = transitionAnimator.isExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(controller.getTransitionContainer(), state) ? ScreenDecorationsUtils.getWindowCornerRadius(this.context) : 0.0f;
                    state.topCornerRadius = windowCornerRadius;
                    state.bottomCornerRadius = windowCornerRadius;
                    stateCreateAnimatorState = state;
                }
            } else {
                stateCreateAnimatorState = controller.createAnimatorState();
            }
            int i = 0;
            if (animatedWindow.isTranslucent) {
                backgroundColor = 0;
            } else {
                TaskInfo taskInfo = animatedWindow.taskInfo;
                if (taskInfo != null) {
                    CentralSurfacesImpl centralSurfacesImpl = this.callback.this$0;
                    if (centralSurfacesImpl.mStartingSurfaceOptional.isPresent()) {
                        backgroundColor = ((StartingWindowController.StartingSurfaceImpl) centralSurfacesImpl.mStartingSurfaceOptional.get()).getBackgroundColor(taskInfo);
                    } else {
                        Log.w("CentralSurfaces", "No starting surface, defaulting to SystemBGColor");
                        backgroundColor = SplashscreenContentDrawer.getSystemBGColor();
                    }
                } else {
                    backgroundColor = animatedWindow.backgroundColor;
                }
            }
            boolean zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib = transitionAnimator.isExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(controller.getTransitionContainer(), stateCreateAnimatorState);
            WindowAnimationState windowAnimatorState2 = animatedWindow.startState;
            if (windowAnimatorState2 == null) {
                windowAnimatorState2 = controller.getWindowAnimatorState();
            }
            ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 = new ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1();
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$delegate = controller;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$windowState = windowAnimatorState2;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$windowBounds = rectF;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.this$0 = this;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$isExpandingFullyAbove = zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$window = animatedWindow;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$startTransaction = transaction;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$useSpring = z;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$onAnimationFinished = function0;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$$delegate_0 = controller;
            VarHandle.storeStoreFence();
            if ((windowAnimatorState2 != null ? windowAnimatorState2.velocityPxPerMs : null) != null) {
                PointF pointF2 = windowAnimatorState2.velocityPxPerMs;
                float f2 = 1000;
                pointF = new PointF(pointF2.x * f2, pointF2.y * f2);
            } else {
                pointF = z ? new PointF(0.0f, 0.0f) : null;
            }
            ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0(1);
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$0 = this;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$1 = activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1(i);
            activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1.f$0 = stateCreateAnimatorState;
            VarHandle.storeStoreFence();
            boolean z2 = !controller.isBelowAnimatingWindow();
            long j = windowAnimatorState2 != null ? windowAnimatorState2.timestamp : -1L;
            transitionAnimator.getClass();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(backgroundColor);
            gradientDrawable.setAlpha(0);
            TransitionAnimator.Animation animationCreateAnimation = transitionAnimator.createAnimation(activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1, activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.createAnimatorState(), activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1, gradientDrawable, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0, z2, pointF, j);
            animationCreateAnimation.start();
            this.animation = animationCreateAnimation;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = null;

        public static GhostedViewTransitionAnimatorController fromView$default(View view, Integer num, int i) {
            Integer num2 = (i & 2) != 0 ? null : num;
            if (!(view instanceof LaunchableView)) {
                throw new IllegalArgumentException("An ActivityTransitionAnimator.Controller was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
            }
            if (view.getParent() instanceof ViewGroup) {
                return new GhostedViewTransitionAnimatorController(view, num2, null, null, true, 192);
            }
            Log.e("ActivityTransitionAnimator", "Skipping animation as view " + view + " is not attached to a ViewGroup", new Exception());
            return null;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ControllerFactory {
        public final ComponentName component;
        public final TransitionCookie cookie;
        public final Integer launchCujType;
        public final Integer returnCujType;

        public ControllerFactory(TransitionCookie transitionCookie, ComponentName componentName, Integer num, Integer num2) {
            this.cookie = transitionCookie;
            this.component = componentName;
            this.launchCujType = num;
            this.returnCujType = num2;
        }

        public abstract Object createController(boolean z, ContinuationImpl continuationImpl);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DelegatingAnimationCompletionListener implements Listener {
        public boolean cancelled;
        public final Listener delegate;
        public final FunctionReferenceImpl onAnimationComplete;

        /* JADX WARN: Multi-variable type inference failed */
        public DelegatingAnimationCompletionListener(Listener listener, Function0 function0) {
            this.delegate = listener;
            this.onAnimationComplete = (FunctionReferenceImpl) function0;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.FunctionReferenceImpl] */
        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationCancelled() {
            this.cancelled = true;
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationCancelled();
            }
            this.onAnimationComplete.invoke();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.FunctionReferenceImpl] */
        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationEnd() {
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationEnd();
            }
            if (this.cancelled) {
                return;
            }
            this.onAnimationComplete.invoke();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationProgress(float f) {
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationProgress(f);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationStart() {
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationStart();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LegacyAnimationDelegate {
        public Controller controller;
        public AnimationDelegateInternal impl;

        /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.android.systemui.animation.ActivityTransitionAnimator.AnimatedWindow resolveAnimatedWindow(android.view.RemoteAnimationTarget[] r13, android.window.WindowAnimationState[] r14) {
            /*
                r12 = this;
                com.android.systemui.animation.ActivityTransitionAnimator$Controller r12 = r12.controller
                r0 = 0
                if (r13 != 0) goto L7
                goto Lc1
            L7:
                boolean r1 = r12.isLaunching()
                r2 = 1
                r1 = r1 ^ r2
                if (r14 == 0) goto L14
                int r3 = r14.length
                int r4 = r13.length
                if (r3 != r4) goto L14
                goto L15
            L14:
                r14 = r0
            L15:
                kotlin.jvm.internal.ArrayIterator r13 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r13)
                r3 = 0
                r4 = r0
                r7 = r4
            L1c:
                boolean r5 = r13.hasNext()
                if (r5 == 0) goto La3
                kotlin.collections.IndexedValue r5 = new kotlin.collections.IndexedValue
                int r6 = r3 + 1
                if (r3 < 0) goto L9f
                java.lang.Object r8 = r13.next()
                r5.<init>(r3, r8)
                java.lang.Object r3 = r5.value
                android.view.RemoteAnimationTarget r3 = (android.view.RemoteAnimationTarget) r3
                int r8 = r3.mode
                if (r8 != r1) goto L98
                com.android.systemui.animation.ActivityTransitionAnimator$TransitionCookie r8 = r12.getTransitionCookie()
                if (r8 == 0) goto L69
                android.app.ActivityManager$RunningTaskInfo r8 = r3.taskInfo
                if (r8 == 0) goto L50
                java.util.ArrayList r8 = r8.launchCookies
                if (r8 == 0) goto L50
                com.android.systemui.animation.ActivityTransitionAnimator$TransitionCookie r9 = r12.getTransitionCookie()
                boolean r8 = r8.contains(r9)
                if (r8 != r2) goto L50
                goto L69
            L50:
                android.content.ComponentName r8 = r12.getComponent()
                if (r8 == 0) goto L98
                android.app.ActivityManager$RunningTaskInfo r8 = r3.taskInfo
                if (r8 == 0) goto L5d
                android.content.ComponentName r8 = r8.topActivity
                goto L5e
            L5d:
                r8 = r0
            L5e:
                android.content.ComponentName r9 = r12.getComponent()
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
                if (r8 != 0) goto L69
                goto L98
            L69:
                int r5 = r5.index
                if (r4 == 0) goto L9a
                boolean r8 = r3.hasAnimatingParent
                if (r8 != 0) goto L76
                boolean r9 = r4.hasAnimatingParent
                if (r9 == 0) goto L76
                goto L9a
            L76:
                if (r8 != 0) goto L98
                android.graphics.Rect r8 = r3.screenSpaceBounds
                android.graphics.Rect r9 = r4.screenSpaceBounds
                int r10 = r8.width()
                int r8 = r8.height()
                int r8 = r8 * r10
                int r10 = r9.width()
                int r9 = r9.height()
                int r9 = r9 * r10
                if (r8 <= r9) goto L98
                if (r14 == 0) goto L96
                r4 = r14[r5]
            L94:
                r7 = r4
                goto L97
            L96:
                r7 = r0
            L97:
                r4 = r3
            L98:
                r3 = r6
                goto L1c
            L9a:
                if (r14 == 0) goto L96
                r4 = r14[r5]
                goto L94
            L9f:
                kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow()
                throw r0
            La3:
                if (r4 == 0) goto Lc1
                android.view.SurfaceControl r6 = r4.leash
                android.window.WindowAnimationState r8 = new android.window.WindowAnimationState
                r8.<init>()
                android.graphics.RectF r12 = new android.graphics.RectF
                android.graphics.Rect r13 = r4.screenSpaceBounds
                r12.<init>(r13)
                r8.bounds = r12
                int r9 = r4.backgroundColor
                boolean r10 = r4.isTranslucent
                android.app.ActivityManager$RunningTaskInfo r11 = r4.taskInfo
                com.android.systemui.animation.ActivityTransitionAnimator$AnimatedWindow r5 = new com.android.systemui.animation.ActivityTransitionAnimator$AnimatedWindow
                r5.<init>(r6, r7, r8, r9, r10, r11)
                return r5
            Lc1:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.LegacyAnimationDelegate.resolveAnimatedWindow(android.view.RemoteAnimationTarget[], android.window.WindowAnimationState[]):com.android.systemui.animation.ActivityTransitionAnimator$AnimatedWindow");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OriginTransition extends RemoteTransitionStub {
        public final CentralSurfacesImpl.AnonymousClass4 callback;
        public boolean cancelled;
        public final Function0 cleanUp;
        public final Function1 createController;
        public TransitionAnimationDelegate delegate;
        public final Listener listener;
        public final ActivityTransitionAnimator$OriginTransition$onLongTimeout$1 onLongTimeout;
        public final ActivityTransitionAnimator$OriginTransition$dispose$1 onTimeout;
        public final CoroutineScope scope;
        public final Handler timeoutHandler;
        public final TransitionAnimator transitionAnimator;
        public final DefaultTransitionHelper transitionHelper;

        public OriginTransition(Function1 function1, CoroutineScope coroutineScope, CentralSurfacesImpl.AnonymousClass4 anonymousClass4, TransitionAnimator transitionAnimator, Listener listener, Function0 function0, DefaultTransitionHelper defaultTransitionHelper) {
            this.createController = function1;
            this.scope = coroutineScope;
            this.callback = anonymousClass4;
            this.transitionAnimator = transitionAnimator;
            this.listener = listener;
            this.cleanUp = function0;
            this.transitionHelper = defaultTransitionHelper;
            this.timeoutHandler = ActivityTransitionAnimator.this.disableWmTimeout ? null : new Handler(Looper.getMainLooper());
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(1);
            activityTransitionAnimator$OriginTransition$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.onTimeout = activityTransitionAnimator$OriginTransition$dispose$1;
            this.onLongTimeout = ActivityTransitionAnimator$OriginTransition$onLongTimeout$1.INSTANCE;
        }

        public final void dispose() {
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(0);
            activityTransitionAnimator$OriginTransition$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$OriginTransition$dispose$1);
        }

        public final void invoke(IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, IBinder iBinder, TransitionInfo transitionInfo) {
            if (transitionInfo != null) {
                transitionInfo.releaseAllSurfaces();
            }
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            if (iBinder != null) {
                DefaultTransitionHelper defaultTransitionHelper = this.transitionHelper;
                CounterRotator counterRotator = (CounterRotator) defaultTransitionHelper.launcherRotators.remove(iBinder);
                if (counterRotator != null) {
                    counterRotator.cleanUp(transaction);
                }
                CounterRotator counterRotator2 = (CounterRotator) defaultTransitionHelper.wallpaperRotators.remove(iBinder);
                if (counterRotator2 != null) {
                    counterRotator2.cleanUp(transaction);
                }
                transaction.apply();
            }
            try {
                try {
                    iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
                } catch (RemoteException e) {
                    Log.e("ActivityTransitionAnimator", "Failed to call animation finished callback", e);
                }
                dispose();
            } finally {
                transaction.close();
            }
        }

        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                handler.removeCallbacks(this.onLongTimeout);
            }
            if (transaction != null) {
                transaction.close();
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(2);
            activityTransitionAnimator$OriginTransition$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$OriginTransition$dispose$1);
            if (iRemoteTransitionFinishedCallback != null) {
                invoke(iRemoteTransitionFinishedCallback, iBinder, transitionInfo);
            }
        }

        public final void onTransitionConsumed(IBinder iBinder, boolean z) {
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                handler.removeCallbacks(this.onLongTimeout);
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(3);
            activityTransitionAnimator$OriginTransition$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$OriginTransition$dispose$1);
        }

        public final boolean performAnimation(TransitionAnimationDelegate transitionAnimationDelegate, Function1 function1) {
            if (transitionAnimationDelegate == null) {
                Log.i("ActivityTransitionAnimator", "performAnimation called after completion");
                return false;
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$Runner$startAnimation$1 activityTransitionAnimator$Runner$startAnimation$1 = new ActivityTransitionAnimator$Runner$startAnimation$1(1);
            activityTransitionAnimator$Runner$startAnimation$1.$performAnimation = function1;
            activityTransitionAnimator$Runner$startAnimation$1.$delegate = transitionAnimationDelegate;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$startAnimation$1);
            return true;
        }

        public final void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            if (iBinder == null || transitionInfo == null || transaction == null) {
                Log.e("ActivityTransitionAnimator", "Skipping the animation because the required data is missing: token=" + iBinder + ", info=" + transitionInfo + ", startTransaction=" + transaction);
                if (iRemoteTransitionFinishedCallback != null) {
                    invoke(iRemoteTransitionFinishedCallback, iBinder, transitionInfo);
                    return;
                }
                return;
            }
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0(0);
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$0 = iRemoteTransitionFinishedCallback;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$1 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$2 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$3 = transitionInfo;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1();
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$0 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$1 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$2 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$3 = transaction;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$4 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                handler.removeCallbacks(this.onLongTimeout);
            }
            BuildersKt.launch$default(this.scope, null, null, new ActivityTransitionAnimator$OriginTransition$initAndRun$1(activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0, this, ActivityTransitionAnimator.this, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1, null), 3);
        }

        public final void takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, WindowAnimationState[] windowAnimationStateArr) {
            if (iBinder == null || transitionInfo == null || transaction == null) {
                Log.e("ActivityTransitionAnimator", "Skipping the animation takeover because the required data is missing: token=" + iBinder + ", info=" + transitionInfo + ", startTransaction=" + transaction);
                if (iRemoteTransitionFinishedCallback != null) {
                    invoke(iRemoteTransitionFinishedCallback, iBinder, transitionInfo);
                    return;
                }
                return;
            }
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0(1);
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$0 = iRemoteTransitionFinishedCallback;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$1 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$2 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$3 = transitionInfo;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3();
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3.f$0 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3.f$1 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3.f$2 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3.f$3 = transaction;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3.f$4 = iRemoteTransitionFinishedCallback;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3.f$5 = windowAnimationStateArr;
            VarHandle.storeStoreFence();
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                handler.removeCallbacks(this.onLongTimeout);
            }
            BuildersKt.launch$default(this.scope, null, null, new ActivityTransitionAnimator$OriginTransition$initAndRun$1(activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0, this, ActivityTransitionAnimator.this, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3, null), 3);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionAnimationDelegate {
        public Controller controller;
        public AnimationDelegateInternal impl;

        /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.android.systemui.animation.ActivityTransitionAnimator.AnimatedWindow resolveAnimatedWindow(android.window.TransitionInfo r18, android.window.WindowAnimationState[] r19) {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.TransitionAnimationDelegate.resolveAnimatedWindow(android.window.TransitionInfo, android.window.WindowAnimationState[]):com.android.systemui.animation.ActivityTransitionAnimator$AnimatedWindow");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionCookie extends Binder {
        public String cookie;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TransitionCookie) && Intrinsics.areEqual(this.cookie, ((TransitionCookie) obj).cookie);
        }

        public final int hashCode() {
            return this.cookie.hashCode();
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("TransitionCookie(cookie=", this.cookie, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionRegister {
        public ShellTransitions shellTransitions;

        public final void register$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(TransitionFilter transitionFilter, RemoteTransition remoteTransition, boolean z) {
            ShellTransitions shellTransitions = this.shellTransitions;
            if (shellTransitions != null) {
                shellTransitions.registerRemote(transitionFilter, remoteTransition);
            }
            if (!z || shellTransitions == null) {
                return;
            }
            shellTransitions.registerRemoteForTakeover(transitionFilter, remoteTransition);
        }

        public final void unregister$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(RemoteTransition remoteTransition) {
            ShellTransitions shellTransitions = this.shellTransitions;
            if (shellTransitions != null) {
                shellTransitions.unregisterRemote(remoteTransition);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.animation.ActivityTransitionAnimator$callOnIntentStartedOnMainThread$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Controller $this_callOnIntentStartedOnMainThread;
        public /* synthetic */ boolean $willAnimate;
        public /* synthetic */ ActivityTransitionAnimator this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityTransitionAnimator activityTransitionAnimator = this.this$0;
            Controller controller = this.$this_callOnIntentStartedOnMainThread;
            boolean z = this.$willAnimate;
            Companion companion = ActivityTransitionAnimator.Companion;
            activityTransitionAnimator.callOnIntentStartedOnMainThread(controller, z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.animation.ActivityTransitionAnimator$createLongLivedRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ ControllerFactory $controllerFactory;
        final /* synthetic */ boolean $forLaunch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ControllerFactory controllerFactory, boolean z, Continuation continuation) {
            super(1, continuation);
            this.$controllerFactory = controllerFactory;
            this.$forLaunch = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.$controllerFactory, this.$forLaunch, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ControllerFactory controllerFactory = this.$controllerFactory;
            boolean z = this.$forLaunch;
            this.label = 1;
            Object objCreateController = controllerFactory.createController(z, this);
            return objCreateController == coroutineSingletons ? coroutineSingletons : objCreateController;
        }
    }

    static {
        TransitionAnimator.Companion companion = new TransitionAnimator.Companion();
        VarHandle.storeStoreFence();
        SPRING_TIMINGS = companion;
        DIALOG_TIMINGS = new TransitionAnimator.Timings(500L, 0L, 200L, 200L, 183L);
        TransitionAnimator.Interpolators interpolators = new TransitionAnimator.Interpolators(Interpolators.EMPHASIZED, Interpolators.EMPHASIZED_COMPLEMENT, Interpolators.LINEAR_OUT_SLOW_IN, new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f));
        INTERPOLATORS = interpolators;
        SPRING_INTERPOLATORS = TransitionAnimator.Interpolators.copy$default(interpolators, null, Interpolators.DECELERATE_1_5, Interpolators.SLOW_OUT_LINEAR_IN, 3);
        DEBUG_TRANSITION_ANIMATION = Build.IS_DEBUGGABLE;
        new PathInterpolator(0.2f, 0.0f, 1.0f, 1.0f);
    }

    public ActivityTransitionAnimator(Executor executor, TransitionRegister transitionRegister, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2, boolean z, boolean z2) {
        this.mainExecutor = executor;
        this.transitionRegister = transitionRegister;
        this.transitionAnimator = transitionAnimator;
        this.dialogToAppAnimator = transitionAnimator2;
        this.disableWmTimeout = z;
        this.skipReparentTransaction = z2;
        this.listeners = new LinkedHashSet();
        ActivityTransitionAnimator$lifecycleListener$1 activityTransitionAnimator$lifecycleListener$1 = new ActivityTransitionAnimator$lifecycleListener$1();
        activityTransitionAnimator$lifecycleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.lifecycleListener = activityTransitionAnimator$lifecycleListener$1;
        this.longLivedTransitions = new HashMap();
    }

    public static void startIntentWithAnimation$default(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, boolean z, String str, Function1 function1) {
        CentralSurfacesImpl.AnonymousClass4 anonymousClass4;
        Runner runner;
        activityTransitionAnimator.getClass();
        if (controller == null || !z) {
            Log.i("ActivityTransitionAnimator", "Starting intent with no animation");
            function1.invoke(null);
            if (controller != null) {
                activityTransitionAnimator.callOnIntentStartedOnMainThread(controller, false);
                return;
            }
            return;
        }
        CentralSurfacesImpl.AnonymousClass4 anonymousClass42 = activityTransitionAnimator.callback;
        if (anonymousClass42 == null) {
            throw new IllegalStateException("ActivityTransitionAnimator.callback must be set before using this animator");
        }
        CentralSurfacesImpl centralSurfacesImpl = anonymousClass42.this$0;
        boolean z2 = ((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mShowing;
        Runner runnerCreateEphemeralRunner = activityTransitionAnimator.createEphemeralRunner(controller);
        runnerCreateEphemeralRunner.getClass();
        RemoteAnimationAdapter remoteAnimationAdapter = !z2 ? new RemoteAnimationAdapter(runnerCreateEphemeralRunner, 500L, 500 - ((long) 150)) : null;
        if (str != null && remoteAnimationAdapter != null) {
            try {
                ActivityTaskManager.getService().registerRemoteAnimationForNextActivityStart(str, remoteAnimationAdapter, (IBinder) null);
            } catch (RemoteException e) {
                Log.w("ActivityTransitionAnimator", "Unable to register the remote animation", e);
            }
        }
        int i = 2;
        if (remoteAnimationAdapter == null || controller.getTransitionCookie() == null) {
            anonymousClass4 = anonymousClass42;
            runner = runnerCreateEphemeralRunner;
        } else {
            TransitionRegister transitionRegister = activityTransitionAnimator.transitionRegister;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Runner runnerCreateEphemeralRunner2 = activityTransitionAnimator.createEphemeralRunner(new ActivityTransitionAnimator$registerEphemeralReturnAnimation$returnRunner$1(controller, ref$ObjectRef));
            TransitionFilter transitionFilter = new TransitionFilter();
            runner = runnerCreateEphemeralRunner;
            transitionFilter.mTypeSet = new int[]{2, 4};
            TransitionFilter.Requirement requirement = new TransitionFilter.Requirement();
            anonymousClass4 = anonymousClass42;
            requirement.mLaunchCookie = controller.getTransitionCookie();
            requirement.mModes = new int[]{2, 4};
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement};
            int i2 = RemoteAnimationRunnerCompat.$r8$clinit;
            RemoteTransition remoteTransition = new RemoteTransition(new RemoteAnimationRunnerCompat.AnonymousClass1(runnerCreateEphemeralRunner2), controller.getTransitionCookie() + "_returnTransition");
            if (transitionRegister != null) {
                transitionRegister.register$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(transitionFilter, remoteTransition, false);
            }
            ActivityTransitionAnimator$Runner$startAnimation$1 activityTransitionAnimator$Runner$startAnimation$1 = new ActivityTransitionAnimator$Runner$startAnimation$1(2);
            activityTransitionAnimator$Runner$startAnimation$1.$performAnimation = transitionRegister;
            activityTransitionAnimator$Runner$startAnimation$1.$delegate = remoteTransition;
            VarHandle.storeStoreFence();
            ref$ObjectRef.element = activityTransitionAnimator$Runner$startAnimation$1;
        }
        int iIntValue = ((Number) function1.invoke(remoteAnimationAdapter)).intValue();
        boolean z3 = iIntValue == 2 || iIntValue == 0 || (iIntValue == 3 && z2);
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("launchResult=", iIntValue, " willAnimate=", z3, " hideKeyguardWithAnimation=");
        sbM.append(z2);
        Log.i("ActivityTransitionAnimator", sbM.toString());
        activityTransitionAnimator.callOnIntentStartedOnMainThread(controller, z3);
        if (!z3) {
            Runner runner2 = runner;
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$Runner$dispose$1 activityTransitionAnimator$Runner$dispose$1 = new ActivityTransitionAnimator$Runner$dispose$1(0);
            activityTransitionAnimator$Runner$dispose$1.this$0 = runner2;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$dispose$1);
            return;
        }
        runner.postTimeouts();
        if (z2) {
            DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
            CentralSurfacesImpl$3$$ExternalSyntheticLambda0 centralSurfacesImpl$3$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$3$$ExternalSyntheticLambda0(i);
            centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$0 = anonymousClass4;
            centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$1 = runner;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$3$$ExternalSyntheticLambda0);
        }
    }

    public final void callOnIntentStartedOnMainThread(Controller controller, boolean z) {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Executor executor = this.mainExecutor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            anonymousClass2.$this_callOnIntentStartedOnMainThread = controller;
            anonymousClass2.$willAnimate = z;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass2);
            return;
        }
        if (DEBUG_TRANSITION_ANIMATION) {
            Log.d("ActivityTransitionAnimator", "Calling controller.onIntentStarted(willAnimate=" + z + ") [controller=" + controller + "]");
        }
        controller.onIntentStarted(z);
    }

    @Deprecated
    public final Runner createEphemeralRunner(Controller controller) {
        TransitionAnimator transitionAnimator = controller.isDialogLaunch() ? this.dialogToAppAnimator : this.transitionAnimator;
        CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = this.callback;
        anonymousClass4.getClass();
        return new Runner(controller, null, null, anonymousClass4, transitionAnimator, this.lifecycleListener);
    }

    public final Runner createLongLivedRunner(ControllerFactory controllerFactory, CoroutineScope coroutineScope, boolean z) {
        CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = this.callback;
        anonymousClass4.getClass();
        return new Runner(null, new AnonymousClass1(controllerFactory, z, null), coroutineScope, anonymousClass4, this.transitionAnimator, this.lifecycleListener);
    }

    public final void registerLongLivedTransitions(TransitionCookie transitionCookie, ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        TransitionCookie transitionCookie2 = controllerFactory.cookie;
        if (!Intrinsics.areEqual(transitionCookie, transitionCookie2)) {
            throw new IllegalStateException(("Cookie (" + transitionCookie + ") does not match the factory's cookie (" + transitionCookie2).toString());
        }
        if (controllerFactory.component == null) {
            throw new IllegalStateException("A component must be defined in order to use long-lived animations");
        }
        unregister(transitionCookie);
        this.longLivedTransitions.put(transitionCookie, new Pair(registerTransition(controllerFactory, coroutineScope, true, true, false, transitionCookie + "_launchTransition", null), registerTransition(controllerFactory, coroutineScope, true, false, false, transitionCookie + "_returnTransition", null)));
    }

    public final RemoteTransition registerTransition(ControllerFactory controllerFactory, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, String str, ActivityTransitionAnimator$$ExternalSyntheticLambda0 activityTransitionAnimator$$ExternalSyntheticLambda0) {
        TransitionCookie transitionCookie = controllerFactory.cookie;
        ComponentName componentName = controllerFactory.component;
        int[] iArr = {1, 3};
        int[] iArr2 = {2, 4};
        TransitionFilter transitionFilter = new TransitionFilter();
        if (!z) {
            if (!z2) {
                iArr = iArr2;
            }
            transitionFilter.mTypeSet = iArr;
            TransitionFilter.Requirement requirement = new TransitionFilter.Requirement();
            requirement.mLaunchCookie = transitionCookie;
            requirement.mModes = iArr;
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement};
        } else if (z2) {
            TransitionFilter.Requirement requirement2 = new TransitionFilter.Requirement();
            requirement2.mActivityType = 1;
            requirement2.mLaunchCookie = transitionCookie;
            requirement2.mModes = iArr;
            requirement2.mTopActivity = componentName;
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement2};
        } else {
            TransitionFilter.Requirement requirement3 = new TransitionFilter.Requirement();
            requirement3.mActivityType = 1;
            requirement3.mModes = iArr2;
            requirement3.mTopActivity = componentName;
            TransitionFilter.Requirement requirement4 = new TransitionFilter.Requirement();
            requirement4.mActivityType = 2;
            requirement4.mModes = iArr;
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement3, requirement4};
        }
        ActivityTransitionAnimator$registerTransition$remoteTransition$1 activityTransitionAnimator$registerTransition$remoteTransition$1 = new ActivityTransitionAnimator$registerTransition$remoteTransition$1(controllerFactory, z2, null);
        DefaultTransitionHelper defaultTransitionHelper = new DefaultTransitionHelper();
        defaultTransitionHelper.launcherRotators = new LinkedHashMap();
        defaultTransitionHelper.wallpaperRotators = new LinkedHashMap();
        VarHandle.storeStoreFence();
        TransitionAnimator transitionAnimator = z3 ? this.dialogToAppAnimator : this.transitionAnimator;
        CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = this.callback;
        if (anonymousClass4 == null) {
            throw new IllegalStateException("ActivityTransitionAnimator.callback must be set before using this animator");
        }
        RemoteTransition remoteTransition = new RemoteTransition(new OriginTransition(activityTransitionAnimator$registerTransition$remoteTransition$1, coroutineScope, anonymousClass4, transitionAnimator, this.lifecycleListener, activityTransitionAnimator$$ExternalSyntheticLambda0, defaultTransitionHelper), str);
        this.transitionRegister.register$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(transitionFilter, remoteTransition, z);
        return remoteTransition;
    }

    public final void unregister(TransitionCookie transitionCookie) {
        Pair pair = (Pair) this.longLivedTransitions.get(transitionCookie);
        if (pair == null) {
            return;
        }
        RemoteTransition remoteTransition = (RemoteTransition) pair.getFirst();
        TransitionRegister transitionRegister = this.transitionRegister;
        transitionRegister.unregister$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(remoteTransition);
        transitionRegister.unregister$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib((RemoteTransition) pair.getSecond());
        this.longLivedTransitions.remove(transitionCookie);
    }

    public ActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions) {
        TransitionAnimator.Interpolators interpolators = SPRING_INTERPOLATORS;
        TransitionAnimator.Timings timings = TIMINGS;
        TransitionAnimator.Interpolators interpolators2 = INTERPOLATORS;
        TransitionAnimator transitionAnimator = new TransitionAnimator(executor, timings, interpolators2, interpolators, 32);
        TransitionAnimator transitionAnimator2 = new TransitionAnimator(executor, DIALOG_TIMINGS, interpolators2, null, 56);
        TransitionRegister transitionRegister = new TransitionRegister();
        transitionRegister.shellTransitions = shellTransitions;
        VarHandle.storeStoreFence();
        this(executor, transitionRegister, transitionAnimator, transitionAnimator2, false, false);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Controller extends TransitionAnimator.Controller {
        default ComponentName getComponent() {
            return null;
        }

        default TransitionCookie getTransitionCookie() {
            return null;
        }

        default boolean isBelowAnimatingWindow() {
            return false;
        }

        default boolean isDialogLaunch() {
            return false;
        }

        default void onDispose() {
        }

        default void onIntentStarted(boolean z) {
        }

        default void onTransitionAnimationCancelled() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Listener {
        void onTransitionAnimationEnd();

        void onTransitionAnimationProgress(float f);

        void onTransitionAnimationStart();

        default void onTransitionAnimationCancelled() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Runner extends IRemoteAnimationRunner.Stub {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final CentralSurfacesImpl.AnonymousClass4 callback;
        public Controller controller;
        public final Function1 controllerFactory;
        public LegacyAnimationDelegate delegate = null;
        public final Listener listener;
        public final CoroutineScope scope;
        public final TransitionAnimator transitionAnimator;

        public Runner(Controller controller, Function1 function1, CoroutineScope coroutineScope, CentralSurfacesImpl.AnonymousClass4 anonymousClass4, TransitionAnimator transitionAnimator, Listener listener) {
            this.controller = controller;
            this.controllerFactory = function1;
            this.scope = coroutineScope;
            this.callback = anonymousClass4;
            this.transitionAnimator = transitionAnimator;
            this.listener = listener;
            if (controller != null) {
                createDelegate(controller);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final java.lang.Object access$setUp(com.android.systemui.animation.ActivityTransitionAnimator.Runner r4, kotlin.jvm.functions.Function1 r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
            /*
                r4.getClass()
                boolean r0 = r6 instanceof com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1
                if (r0 == 0) goto L16
                r0 = r6
                com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1 r0 = (com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L16
                int r1 = r1 - r2
                r0.label = r1
                goto L1b
            L16:
                com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1 r0 = new com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1
                r0.<init>(r4, r6)
            L1b:
                java.lang.Object r6 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L36
                if (r2 != r3) goto L2e
                java.lang.Object r5 = r0.L$0
                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                kotlin.ResultKt.throwOnFailure(r6)
                goto L45
            L2e:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L36:
                kotlin.ResultKt.throwOnFailure(r6)
                r6 = 0
                r0.L$0 = r6
                r0.label = r3
                java.lang.Object r6 = r5.invoke(r0)
                if (r6 != r1) goto L45
                return r1
            L45:
                com.android.systemui.animation.ActivityTransitionAnimator$Controller r6 = (com.android.systemui.animation.ActivityTransitionAnimator.Controller) r6
                r4.createDelegate(r6)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.Runner.access$setUp(com.android.systemui.animation.ActivityTransitionAnimator$Runner, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
        }

        public final void createDelegate(Controller controller) {
            CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = this.callback;
            DelegatingAnimationCompletionListener delegatingAnimationCompletionListener = new DelegatingAnimationCompletionListener(this.listener, new ActivityTransitionAnimator$Runner$createDelegate$1(0, this, Runner.class, "dispose", "dispose()V", 0));
            TransitionAnimator transitionAnimator = this.transitionAnimator;
            ActivityTransitionAnimator activityTransitionAnimator = ActivityTransitionAnimator.this;
            boolean z = activityTransitionAnimator.disableWmTimeout;
            boolean z2 = activityTransitionAnimator.skipReparentTransaction;
            LegacyAnimationDelegate legacyAnimationDelegate = new LegacyAnimationDelegate();
            legacyAnimationDelegate.controller = controller;
            legacyAnimationDelegate.impl = new AnimationDelegateInternal(controller, anonymousClass4, delegatingAnimationCompletionListener, transitionAnimator, z, z2);
            VarHandle.storeStoreFence();
            this.delegate = legacyAnimationDelegate;
        }

        public final void initAndRun(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, Function1 function1) {
            Controller controller = this.controller;
            Function1 function12 = this.controllerFactory;
            if (controller != null) {
                if (this.delegate == null) {
                    createDelegate(controller);
                }
                if (startAnimation(function1) || iRemoteAnimationFinishedCallback == null) {
                    return;
                }
                iRemoteAnimationFinishedCallback.onAnimationFinished();
                return;
            }
            if (function12 == null) {
                if (iRemoteAnimationFinishedCallback != null) {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                }
            } else {
                CoroutineScope coroutineScope = this.scope;
                if (coroutineScope != null) {
                    BuildersKt.launch$default(coroutineScope, null, null, new ActivityTransitionAnimator$Runner$initAndRun$1(iRemoteAnimationFinishedCallback, this, function12, function1, null), 3);
                }
            }
        }

        public final void onAnimationCancelled() {
            LegacyAnimationDelegate legacyAnimationDelegate = this.delegate;
            if (legacyAnimationDelegate == null) {
                Log.wtf("ActivityTransitionAnimator", "onAnimationCancelled called after completion");
                return;
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$Runner$dispose$1 activityTransitionAnimator$Runner$dispose$1 = new ActivityTransitionAnimator$Runner$dispose$1(2);
            activityTransitionAnimator$Runner$dispose$1.this$0 = legacyAnimationDelegate;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$dispose$1);
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda0 activityTransitionAnimator$Runner$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda0();
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$1 = remoteAnimationTargetArr;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$4 = iRemoteAnimationFinishedCallback;
            VarHandle.storeStoreFence();
            initAndRun(iRemoteAnimationFinishedCallback, activityTransitionAnimator$Runner$$ExternalSyntheticLambda0);
        }

        public final void postTimeouts() {
            AnimationDelegateInternal animationDelegateInternal;
            Handler handler;
            Controller controller = this.controller;
            if (controller != null && this.delegate == null) {
                createDelegate(controller);
            }
            LegacyAnimationDelegate legacyAnimationDelegate = this.delegate;
            if (legacyAnimationDelegate == null || (handler = (animationDelegateInternal = legacyAnimationDelegate.impl).timeoutHandler) == null) {
                return;
            }
            handler.postDelayed(animationDelegateInternal.onTimeout, 1000L);
            handler.postDelayed(animationDelegateInternal.onLongTimeout, 5000L);
        }

        public final boolean startAnimation(Function1 function1) {
            LegacyAnimationDelegate legacyAnimationDelegate = this.delegate;
            if (legacyAnimationDelegate == null) {
                Log.i("ActivityTransitionAnimator", "startAnimation called after completion");
                return false;
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$Runner$startAnimation$1 activityTransitionAnimator$Runner$startAnimation$1 = new ActivityTransitionAnimator$Runner$startAnimation$1(0);
            activityTransitionAnimator$Runner$startAnimation$1.$performAnimation = function1;
            activityTransitionAnimator$Runner$startAnimation$1.$delegate = legacyAnimationDelegate;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$startAnimation$1);
            return true;
        }

        public final void takeOverAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr, SurfaceControl.Transaction transaction, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1 activityTransitionAnimator$Runner$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1();
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$0 = remoteAnimationTargetArr;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$1 = windowAnimationStateArr;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$2 = transaction;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$3 = iRemoteAnimationFinishedCallback;
            VarHandle.storeStoreFence();
            initAndRun(iRemoteAnimationFinishedCallback, activityTransitionAnimator$Runner$$ExternalSyntheticLambda1);
        }

        public static /* synthetic */ void getDelegate$annotations() {
        }
    }
}
