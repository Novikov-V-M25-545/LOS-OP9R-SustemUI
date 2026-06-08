package com.android.systemui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.Window;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.statusbar.dagger.CentralSurfacesDependenciesModule$1;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedDialog {
    public AnimatedBoundsLayoutListener backgroundLayoutListener;
    public CentralSurfacesDependenciesModule$1 callback;
    public DialogTransitionAnimator.Controller controller;
    public Lazy decorView$delegate;
    public View.OnLayoutChangeListener decorViewLayoutListener;
    public Dialog dialog;
    public ViewGroup dialogContentWithBackground;
    public LaunchableFrameLayout dialogTouchInterceptorView;
    public boolean dismissRequested;
    public boolean exitAnimationDisabled;
    public boolean hasInstrumentedJank;
    public InteractionJankMonitor interactionJankMonitor;
    public boolean isDismissing;
    public boolean isLaunching;
    public boolean isOriginalDialogViewLaidOut;
    public boolean isSourceDrawnInDialog;
    public DialogTransitionAnimator$$ExternalSyntheticLambda0 onDialogDismissed;
    public int originalDialogBackgroundColor;
    public AnimatedDialog parentAnimatedDialog;
    public TransitionAnimator transitionAnimator;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimatedBoundsLayoutListener implements View.OnLayoutChangeListener {
        public ValueAnimator currentAnimator;
        public Rect lastBounds;
        public Rect lastParentBounds;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Rect rect = this.lastParentBounds;
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            this.lastParentBounds = new Rect(viewGroup.getLeft(), viewGroup.getTop(), viewGroup.getRight(), viewGroup.getBottom());
            if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                Rect rect2 = this.lastBounds;
                if (rect2 != null) {
                    view.setLeft(rect2.left);
                    view.setTop(rect2.top);
                    view.setRight(rect2.right);
                    view.setBottom(rect2.bottom);
                    return;
                }
                return;
            }
            if (this.lastBounds == null) {
                this.lastBounds = new Rect(i5, i6, i7, i8);
            }
            Rect rect3 = this.lastBounds;
            rect3.getClass();
            int i9 = rect3.left;
            int i10 = rect3.top;
            int i11 = rect3.right;
            int i12 = rect3.bottom;
            ValueAnimator valueAnimator = this.currentAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            ValueAnimator valueAnimator2 = this.currentAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.currentAnimator = null;
            if (!Intrinsics.areEqual(this.lastParentBounds, rect) && rect != null) {
                Rect rect4 = this.lastBounds;
                if (rect4 != null) {
                    rect4.set(i, i2, i3, i4);
                    return;
                }
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.AnimatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.this$0.currentAnimator = null;
                }
            });
            AnimatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2 animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2 = new AnimatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2();
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$bounds = rect3;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startLeft = i9;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$left = i;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startTop = i10;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$top = i2;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startRight = i11;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$right = i3;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startBottom = i12;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$bottom = i4;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$view = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2);
            this.currentAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    public static ViewGroup findFirstViewGroupWithBackground(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getBackground() != null) {
            return viewGroup;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewGroup viewGroupFindFirstViewGroupWithBackground = findFirstViewGroupWithBackground(viewGroup.getChildAt(i));
            if (viewGroupFindFirstViewGroupWithBackground != null) {
                return viewGroupFindFirstViewGroupWithBackground;
            }
        }
        return null;
    }

    public final ViewGroup getDecorView() {
        return (ViewGroup) this.decorView$delegate.getValue();
    }

    public final void maybeStartLaunchAnimation() {
        if (this.isSourceDrawnInDialog && this.isOriginalDialogViewLaidOut) {
            DialogCuj cuj = this.controller.getCuj();
            if (cuj != null) {
                InteractionJankMonitor.Configuration.Builder builderWithView = InteractionJankMonitor.Configuration.Builder.withView(cuj.cujType, getDecorView());
                String str = cuj.tag;
                if (str != null) {
                    builderWithView.setTag(str);
                }
                this.interactionJankMonitor.begin(builderWithView);
                this.hasInstrumentedJank = true;
            }
            Window window = this.dialog.getWindow();
            int i = 2;
            if (window != null) {
                window.addFlags(2);
            }
            AnimatedDialog$$ExternalSyntheticLambda0 animatedDialog$$ExternalSyntheticLambda0 = new AnimatedDialog$$ExternalSyntheticLambda0(i);
            animatedDialog$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            startAnimation(true, new AnimatedDialog$$ExternalSyntheticLambda4(), animatedDialog$$ExternalSyntheticLambda0);
        }
    }

    public final void moveSourceDrawingToDialog() {
        int i = 1;
        if (getDecorView().getViewRootImpl() == null) {
            ViewGroup decorView = getDecorView();
            AnimatedDialog$start$3 animatedDialog$start$3 = new AnimatedDialog$start$3(1);
            animatedDialog$start$3.$tmp0 = this;
            VarHandle.storeStoreFence();
            decorView.post(animatedDialog$start$3);
            return;
        }
        this.controller.startDrawingInOverlayOf(getDecorView());
        AnimatedDialog$$ExternalSyntheticLambda0 animatedDialog$$ExternalSyntheticLambda0 = new AnimatedDialog$$ExternalSyntheticLambda0(i);
        animatedDialog$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        synchronizeNextDraw(animatedDialog$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDialogDismissed() {
        /*
            r6 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L27
            android.app.Dialog r0 = r6.dialog
            android.content.Context r0 = r0.getContext()
            java.util.concurrent.Executor r0 = r0.getMainExecutor()
            com.android.systemui.animation.AnimatedDialog$start$3 r1 = new com.android.systemui.animation.AnimatedDialog$start$3
            r2 = 2
            r1.<init>(r2)
            r1.$tmp0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.execute(r1)
            return
        L27:
            boolean r0 = r6.isLaunching
            r1 = 1
            if (r0 == 0) goto L2f
            r6.dismissRequested = r1
            return
        L2f:
            boolean r0 = r6.isDismissing
            if (r0 == 0) goto L35
            goto La9
        L35:
            r6.isDismissing = r1
            com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda3 r0 = new com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda3
            r0.<init>()
            r0.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.animation.DialogTransitionAnimator$Controller r1 = r6.controller
            android.view.View$OnLayoutChangeListener r2 = r6.decorViewLayoutListener
            if (r2 == 0) goto L50
            android.view.ViewGroup r2 = r6.getDecorView()
            android.view.View$OnLayoutChangeListener r3 = r6.decorViewLayoutListener
            r2.removeOnLayoutChangeListener(r3)
        L50:
            boolean r2 = r6.exitAnimationDisabled
            r3 = 0
            if (r2 != 0) goto L72
            android.app.Dialog r2 = r6.dialog
            boolean r2 = r2.isShowing()
            if (r2 != 0) goto L5e
            goto L72
        L5e:
            com.android.systemui.statusbar.dagger.CentralSurfacesDependenciesModule$1 r2 = r6.callback
            android.service.dreams.IDreamManager r2 = r2.val$dreamManager     // Catch: android.os.RemoteException -> L67
            boolean r2 = r2.isDreaming()     // Catch: android.os.RemoteException -> L67
            goto L70
        L67:
            r2 = move-exception
            java.lang.String r4 = "DialogTransitionAnimator.Callback"
            java.lang.String r5 = "dreamManager.isDreaming failed"
            android.util.Log.e(r4, r5, r2)
            r2 = r3
        L70:
            if (r2 == 0) goto L74
        L72:
            r2 = r3
            goto L78
        L74:
            boolean r2 = r1.shouldAnimateExit()
        L78:
            if (r2 != 0) goto L8f
            java.lang.String r2 = "DialogTransitionAnimator"
            java.lang.String r3 = "Skipping animation of dialog into the source"
            android.util.Log.i(r2, r3)
            r1.onExitAnimationCancelled()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.invoke(r1)
            com.android.systemui.animation.DialogTransitionAnimator$$ExternalSyntheticLambda0 r0 = r6.onDialogDismissed
            r0.invoke(r6)
            goto La9
        L8f:
            com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda0 r1 = new com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda0
            r2 = 3
            r1.<init>(r2)
            r1.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda6 r2 = new com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda6
            r2.<init>(r3)
            r2.f$0 = r6
            r2.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.startAnimation(r3, r1, r2)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.AnimatedDialog.onDialogDismissed():void");
    }

    public final void prepareForStackDismiss() {
        AnimatedDialog animatedDialog = this.parentAnimatedDialog;
        if (animatedDialog == null) {
            return;
        }
        animatedDialog.exitAnimationDisabled = true;
        animatedDialog.dialog.hide();
        animatedDialog.prepareForStackDismiss();
        animatedDialog.dialog.dismiss();
    }

    public final void startAnimation(boolean z, Function0 function0, Function0 function02) {
        TransitionAnimator.Controller ghostedViewTransitionAnimatorController;
        TransitionAnimator.Controller controllerCreateExitController;
        DialogTransitionAnimator.Controller controller = this.controller;
        if (z) {
            ghostedViewTransitionAnimatorController = controller.createTransitionController();
        } else {
            ViewGroup viewGroup = this.dialogContentWithBackground;
            viewGroup.getClass();
            ghostedViewTransitionAnimatorController = new GhostedViewTransitionAnimatorController(viewGroup, null, null, null, false, 254);
        }
        if (z) {
            ViewGroup viewGroup2 = this.dialogContentWithBackground;
            viewGroup2.getClass();
            controllerCreateExitController = new GhostedViewTransitionAnimatorController(viewGroup2, null, null, null, false, 254);
        } else {
            controllerCreateExitController = controller.createExitController();
        }
        ghostedViewTransitionAnimatorController.setTransitionContainer(getDecorView());
        controllerCreateExitController.setTransitionContainer(getDecorView());
        TransitionAnimator.State stateCreateAnimatorState = controllerCreateExitController.createAnimatorState();
        AnimatedDialog$startAnimation$controller$1 animatedDialog$startAnimation$controller$1 = new AnimatedDialog$startAnimation$controller$1();
        animatedDialog$startAnimation$controller$1.$startController = ghostedViewTransitionAnimatorController;
        animatedDialog$startAnimation$controller$1.$endController = controllerCreateExitController;
        animatedDialog$startAnimation$controller$1.$onLaunchAnimationStart = function0;
        animatedDialog$startAnimation$controller$1.this$0 = this;
        animatedDialog$startAnimation$controller$1.$onLaunchAnimationEnd = function02;
        animatedDialog$startAnimation$controller$1.$endState = stateCreateAnimatorState;
        VarHandle.storeStoreFence();
        TransitionAnimator transitionAnimator = this.transitionAnimator;
        AnimatedDialog$$ExternalSyntheticLambda0 animatedDialog$$ExternalSyntheticLambda0 = new AnimatedDialog$$ExternalSyntheticLambda0(4);
        animatedDialog$$ExternalSyntheticLambda0.f$0 = controllerCreateExitController;
        VarHandle.storeStoreFence();
        int i = this.originalDialogBackgroundColor;
        TransitionAnimator.Companion companion = TransitionAnimator.Companion;
        TransitionAnimator$$ExternalSyntheticLambda4 transitionAnimator$$ExternalSyntheticLambda4 = new TransitionAnimator$$ExternalSyntheticLambda4(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setAlpha(0);
        transitionAnimator.createAnimation(animatedDialog$startAnimation$controller$1, animatedDialog$startAnimation$controller$1.createAnimatorState(), animatedDialog$$ExternalSyntheticLambda0, gradientDrawable, transitionAnimator$$ExternalSyntheticLambda4, false, null, -1L).start();
    }

    public final void synchronizeNextDraw(Function0 function0) {
        ViewRootImpl viewRoot = this.controller.getViewRoot();
        View view = viewRoot != null ? viewRoot.getView() : null;
        if (view == null) {
            function0.invoke();
            return;
        }
        ViewRootSync.synchronizeNextDraw(view, getDecorView(), function0);
        getDecorView().invalidate();
        view.invalidate();
    }
}
