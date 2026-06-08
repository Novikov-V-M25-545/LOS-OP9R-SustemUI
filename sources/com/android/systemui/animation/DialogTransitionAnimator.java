package com.android.systemui.animation;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.window.WindowAnimationState;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.AnimatedDialog;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.dagger.CentralSurfacesDependenciesModule$1;
import com.android.systemui.util.DialogKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DialogTransitionAnimator {
    public static final TransitionAnimator.Interpolators INTERPOLATORS;
    public static final TransitionAnimator.Timings TIMINGS = ActivityTransitionAnimator.TIMINGS;
    public CentralSurfacesDependenciesModule$1 callback;
    public InteractionJankMonitor interactionJankMonitor;
    public HashSet openedDialogs;
    public TransitionAnimator transitionAnimator;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Controller {
        TransitionAnimator.Controller createExitController();

        TransitionAnimator.Controller createTransitionController();

        DialogCuj getCuj();

        Object getSourceIdentity();

        ViewRootImpl getViewRoot();

        void onExitAnimationCancelled();

        boolean shouldAnimateExit();

        void startDrawingInOverlayOf(ViewGroup viewGroup);

        void stopDrawingInOverlay();
    }

    static {
        TransitionAnimator.Interpolators interpolators = ActivityTransitionAnimator.INTERPOLATORS;
        INTERPOLATORS = TransitionAnimator.Interpolators.copy$default(interpolators, interpolators.positionInterpolator, null, null, 13);
    }

    public static AnonymousClass1 createActivityTransitionController$default(DialogTransitionAnimator dialogTransitionAnimator, View view) {
        Object next;
        View decorView;
        Iterator it = dialogTransitionAnimator.openedDialogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Window window = ((AnimatedDialog) next).dialog.getWindow();
            if (Intrinsics.areEqual((window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewRootImpl(), view.getViewRootImpl())) {
                break;
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog == null) {
            return null;
        }
        return dialogTransitionAnimator.createActivityTransitionController(animatedDialog);
    }

    public final AnonymousClass1 createActivityTransitionController(AnimatedDialog animatedDialog) {
        ViewGroup viewGroup;
        GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorControllerFromView$default;
        CentralSurfacesDependenciesModule$1 centralSurfacesDependenciesModule$1 = this.callback;
        animatedDialog.exitAnimationDisabled = true;
        Dialog dialog = animatedDialog.dialog;
        if (!dialog.isShowing() || (!(centralSurfacesDependenciesModule$1.val$keyguardStateController.isUnlocked() || ((Boolean) ((AlternateBouncerInteractor) centralSurfacesDependenciesModule$1.val$alternateBouncerInteractor.get()).canShowAlternateBouncer.$$delegate_0.getValue()).booleanValue()) || (viewGroup = animatedDialog.dialogContentWithBackground) == null || (ghostedViewTransitionAnimatorControllerFromView$default = ActivityTransitionAnimator.Companion.fromView$default(viewGroup, null, 60)) == null)) {
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$controller = ghostedViewTransitionAnimatorControllerFromView$default;
        anonymousClass1.$dialog = dialog;
        anonymousClass1.$animatedDialog = animatedDialog;
        anonymousClass1.$$delegate_0 = ghostedViewTransitionAnimatorControllerFromView$default;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final void disableAllCurrentDialogsExitAnimations() {
        Iterator it = this.openedDialogs.iterator();
        while (it.hasNext()) {
            ((AnimatedDialog) it.next()).exitAnimationDisabled = true;
        }
    }

    public final void dismissStack(Dialog dialog) {
        Object next;
        Iterator it = this.openedDialogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((AnimatedDialog) next).dialog, dialog)) {
                    break;
                }
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog != null) {
            animatedDialog.prepareForStackDismiss();
        }
        dialog.dismiss();
    }

    public final void show(Dialog dialog, Controller controller, boolean z) {
        ViewGroup viewGroupFindFirstViewGroupWithBackground;
        Object next;
        ColorStateList color;
        ViewGroup viewGroup;
        ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController;
        View decorView;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("showFromView must be called from the main thread and dialog must be created in the main thread");
        }
        Iterator it = this.openedDialogs.iterator();
        while (true) {
            viewGroupFindFirstViewGroupWithBackground = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Window window = ((AnimatedDialog) next).dialog.getWindow();
            if (Intrinsics.areEqual((window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewRootImpl(), controller.getViewRoot())) {
                break;
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog != null && (viewGroup = animatedDialog.dialogContentWithBackground) != null) {
            DialogCuj cuj = controller.getCuj();
            if (!(viewGroup instanceof LaunchableView)) {
                throw new IllegalArgumentException("A DialogTransitionAnimator.Controller was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
            }
            if (viewGroup.getParent() instanceof ViewGroup) {
                viewDialogTransitionAnimatorController = new ViewDialogTransitionAnimatorController();
                viewDialogTransitionAnimatorController.source = viewGroup;
                viewDialogTransitionAnimatorController.cuj = cuj;
                viewDialogTransitionAnimatorController.sourceIdentity = viewGroup;
                VarHandle.storeStoreFence();
            } else {
                Log.e("DialogTransitionAnimator", "Skipping animation as view " + viewGroup + " is not attached to a ViewGroup", new Exception());
                viewDialogTransitionAnimatorController = null;
            }
            if (viewDialogTransitionAnimatorController != null) {
                controller = viewDialogTransitionAnimatorController;
            }
        }
        HashSet hashSet = this.openedDialogs;
        if (hashSet == null || !hashSet.isEmpty()) {
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((AnimatedDialog) it2.next()).controller.getSourceIdentity(), controller.getSourceIdentity())) {
                    Log.e("DialogTransitionAnimator", "Not running dialog launch animation from source as it is already expanded into a dialog");
                    dialog.show();
                    return;
                }
            }
        }
        TransitionAnimator transitionAnimator = this.transitionAnimator;
        CentralSurfacesDependenciesModule$1 centralSurfacesDependenciesModule$1 = this.callback;
        InteractionJankMonitor interactionJankMonitor = this.interactionJankMonitor;
        DialogTransitionAnimator$$ExternalSyntheticLambda0 dialogTransitionAnimator$$ExternalSyntheticLambda0 = new DialogTransitionAnimator$$ExternalSyntheticLambda0();
        dialogTransitionAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AnimatedDialog animatedDialog2 = new AnimatedDialog();
        animatedDialog2.transitionAnimator = transitionAnimator;
        animatedDialog2.callback = centralSurfacesDependenciesModule$1;
        animatedDialog2.interactionJankMonitor = interactionJankMonitor;
        animatedDialog2.controller = controller;
        animatedDialog2.onDialogDismissed = dialogTransitionAnimator$$ExternalSyntheticLambda0;
        animatedDialog2.dialog = dialog;
        animatedDialog2.parentAnimatedDialog = animatedDialog;
        int i = 0;
        AnimatedDialog$$ExternalSyntheticLambda0 animatedDialog$$ExternalSyntheticLambda0 = new AnimatedDialog$$ExternalSyntheticLambda0(i);
        animatedDialog$$ExternalSyntheticLambda0.f$0 = animatedDialog2;
        VarHandle.storeStoreFence();
        animatedDialog2.decorView$delegate = LazyKt__LazyJVMKt.lazy(animatedDialog$$ExternalSyntheticLambda0);
        int defaultColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        animatedDialog2.originalDialogBackgroundColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        animatedDialog2.isLaunching = true;
        animatedDialog2.backgroundLayoutListener = z ? new AnimatedDialog.AnimatedBoundsLayoutListener() : null;
        VarHandle.storeStoreFence();
        this.openedDialogs.add(animatedDialog2);
        dialog.create();
        Window window2 = dialog.getWindow();
        window2.getClass();
        if (window2.getAttributes().width == -1 && window2.getAttributes().height == -1) {
            int childCount = animatedDialog2.getDecorView().getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                viewGroupFindFirstViewGroupWithBackground = AnimatedDialog.findFirstViewGroupWithBackground(animatedDialog2.getDecorView().getChildAt(i2));
                if (viewGroupFindFirstViewGroupWithBackground != null) {
                    break;
                }
            }
            if (viewGroupFindFirstViewGroupWithBackground == null) {
                throw new IllegalStateException("Unable to find ViewGroup with background");
            }
            if (!(viewGroupFindFirstViewGroupWithBackground instanceof LaunchableView)) {
                throw new IllegalStateException("The animated ViewGroup with background must implement LaunchableView");
            }
        } else {
            Triple tripleMaybeForceFullscreen = DialogKt.maybeForceFullscreen(dialog);
            tripleMaybeForceFullscreen.getClass();
            viewGroupFindFirstViewGroupWithBackground = (LaunchableFrameLayout) tripleMaybeForceFullscreen.component1();
            LaunchableFrameLayout launchableFrameLayout = (LaunchableFrameLayout) tripleMaybeForceFullscreen.component2();
            animatedDialog2.decorViewLayoutListener = (View.OnLayoutChangeListener) tripleMaybeForceFullscreen.component3();
            animatedDialog2.dialogTouchInterceptorView = launchableFrameLayout;
        }
        animatedDialog2.dialogContentWithBackground = viewGroupFindFirstViewGroupWithBackground;
        viewGroupFindFirstViewGroupWithBackground.setTag(R.id.tag_dialog_background, Boolean.TRUE);
        Drawable background = viewGroupFindFirstViewGroupWithBackground.getBackground();
        background.getClass();
        GradientDrawable gradientDrawableFindGradientDrawable = GhostedViewTransitionAnimatorController.Companion.findGradientDrawable(background);
        if (gradientDrawableFindGradientDrawable != null && (color = gradientDrawableFindGradientDrawable.getColor()) != null) {
            defaultColor = color.getDefaultColor();
        }
        animatedDialog2.originalDialogBackgroundColor = defaultColor;
        ((LaunchableView) viewGroupFindFirstViewGroupWithBackground).setShouldBlockVisibilityChanges(true);
        viewGroupFindFirstViewGroupWithBackground.setTransitionVisibility(4);
        WindowManager.LayoutParams attributes = window2.getAttributes();
        attributes.windowAnimations = R.style.Animation_LaunchAnimation;
        attributes.layoutInDisplayCutoutMode = 3;
        boolean z2 = (attributes.getFitInsetsTypes() & WindowInsets.Type.navigationBars()) != 0;
        attributes.setFitInsetsTypes(attributes.getFitInsetsTypes() & (~WindowInsets.Type.navigationBars()));
        window2.setAttributes(window2.getAttributes());
        window2.setDecorFitsSystemWindows(false);
        ViewGroup viewGroup2 = (ViewGroup) viewGroupFindFirstViewGroupWithBackground.getParent();
        AnimatedDialog$start$1 animatedDialog$start$1 = new AnimatedDialog$start$1();
        animatedDialog$start$1.$wasFittingNavigationBars = z2;
        VarHandle.storeStoreFence();
        viewGroup2.setOnApplyWindowInsetsListener(animatedDialog$start$1);
        AnimatedDialog$start$2 animatedDialog$start$2 = new AnimatedDialog$start$2();
        animatedDialog$start$2.$dialogContentWithBackground = viewGroupFindFirstViewGroupWithBackground;
        animatedDialog$start$2.this$0 = animatedDialog2;
        VarHandle.storeStoreFence();
        viewGroupFindFirstViewGroupWithBackground.addOnLayoutChangeListener(animatedDialog$start$2);
        window2.clearFlags(2);
        Dialog dialog2 = animatedDialog2.dialog;
        AnimatedDialog$start$3 animatedDialog$start$3 = new AnimatedDialog$start$3(i);
        animatedDialog$start$3.$tmp0 = animatedDialog2;
        VarHandle.storeStoreFence();
        dialog2.setDismissOverride(animatedDialog$start$3);
        DialogKt.registerAnimationOnBackInvoked$default(animatedDialog2.dialog, viewGroupFindFirstViewGroupWithBackground);
        animatedDialog2.dialog.show();
        animatedDialog2.moveSourceDrawingToDialog();
    }

    public final void showFromDialog(Dialog dialog, Dialog dialog2, DialogCuj dialogCuj) {
        ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController;
        Object next;
        Iterator it = this.openedDialogs.iterator();
        while (true) {
            viewDialogTransitionAnimatorController = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((AnimatedDialog) next).dialog, dialog2)) {
                    break;
                }
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        ViewGroup viewGroup = animatedDialog != null ? animatedDialog.dialogContentWithBackground : null;
        if (viewGroup == null) {
            Log.w("DialogTransitionAnimator", "Showing dialog " + dialog + " normally as the dialog it is shown from was not shown using DialogTransitionAnimator");
            dialog.show();
            return;
        }
        if (!(viewGroup instanceof LaunchableView)) {
            throw new IllegalArgumentException("A DialogTransitionAnimator.Controller was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
        }
        if (viewGroup.getParent() instanceof ViewGroup) {
            viewDialogTransitionAnimatorController = new ViewDialogTransitionAnimatorController();
            viewDialogTransitionAnimatorController.source = viewGroup;
            viewDialogTransitionAnimatorController.cuj = dialogCuj;
            viewDialogTransitionAnimatorController.sourceIdentity = viewGroup;
            VarHandle.storeStoreFence();
        } else {
            Log.e("DialogTransitionAnimator", "Skipping animation as view " + viewGroup + " is not attached to a ViewGroup", new Exception());
        }
        if (viewDialogTransitionAnimatorController == null) {
            dialog.show();
        } else {
            show(dialog, viewDialogTransitionAnimatorController, false);
        }
    }

    public static AnonymousClass1 createActivityTransitionController$default(DialogTransitionAnimator dialogTransitionAnimator, Dialog dialog) {
        Object next;
        Iterator it = dialogTransitionAnimator.openedDialogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((AnimatedDialog) next).dialog, dialog)) {
                break;
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog == null) {
            return null;
        }
        return dialogTransitionAnimator.createActivityTransitionController(animatedDialog);
    }

    /* JADX INFO: renamed from: com.android.systemui.animation.DialogTransitionAnimator$createActivityTransitionController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ActivityTransitionAnimator.Controller {
        public /* synthetic */ GhostedViewTransitionAnimatorController $$delegate_0;
        public /* synthetic */ AnimatedDialog $animatedDialog;
        public /* synthetic */ GhostedViewTransitionAnimatorController $controller;
        public /* synthetic */ Dialog $dialog;

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            return this.$$delegate_0.createAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final ComponentName getComponent() {
            return this.$$delegate_0.component;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final View getOpeningWindowSyncView() {
            return null;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final ViewGroup getTransitionContainer() {
            return this.$$delegate_0.getTransitionContainer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return this.$$delegate_0.transitionCookie;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final WindowAnimationState getWindowAnimatorState() {
            return null;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isBelowAnimatingWindow() {
            return false;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDialogLaunch() {
            return true;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.$$delegate_0.isLaunching;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onDispose() {
            this.$$delegate_0.onDispose();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onIntentStarted(boolean z) {
            if (z) {
                return;
            }
            this.$dialog.dismiss();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationCancelled() {
            this.$controller.onTransitionAnimationCancelled();
            Dialog dialog = this.$dialog;
            AnimatedDialog animatedDialog = this.$animatedDialog;
            DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 = new DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1();
            dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1.$tmp0 = animatedDialog;
            VarHandle.storeStoreFence();
            dialog.setDismissOverride(dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1);
            this.$dialog.dismiss();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            this.$controller.onTransitionAnimationEnd(z);
            this.$dialog.hide();
            Dialog dialog = this.$dialog;
            AnimatedDialog animatedDialog = this.$animatedDialog;
            DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 = new DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1();
            dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1.$tmp0 = animatedDialog;
            VarHandle.storeStoreFence();
            dialog.setDismissOverride(dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1);
            this.$dialog.dismiss();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            this.$controller.onTransitionAnimationStart(z);
            this.$dialog.setDismissOverride(DialogTransitionAnimator$createActivityTransitionController$1$disableDialogDismiss$1.INSTANCE);
            this.$animatedDialog.prepareForStackDismiss();
            Window window = this.$dialog.getWindow();
            if (window != null) {
                window.clearFlags(2);
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void setTransitionContainer(ViewGroup viewGroup) {
        }
    }
}
