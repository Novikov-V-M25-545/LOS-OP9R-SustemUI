package com.android.wm.shell.pip2.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.util.Property;
import android.util.Size;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.pip.PipFlags;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhonePipMenuController implements PipMenuController, PipTransitionState.PipTransitionStateChangedListener {
    public List mAppActions;
    public RemoteAction mCloseAction;
    public Context mContext;
    public boolean mIsImeVisible;
    public SurfaceControl mLeash;
    public ArrayList mListeners;
    public ShellExecutor mMainExecutor;
    public Handler mMainHandler;
    public AnonymousClass1 mMediaActionListener;
    public List mMediaActions;
    public PipMediaController mMediaController;
    public int mMenuState;
    public PipBoundsState mPipBoundsState;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipMenuView mPipMenuView;
    public PipTransitionState mPipTransitionState;
    public PipUiEventLogger mPipUiEventLogger;
    public SystemWindows mSystemWindows;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PhonePipMenuController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements PipMediaController.ActionListener {
        public /* synthetic */ PhonePipMenuController this$0;

        @Override // com.android.wm.shell.common.pip.PipMediaController.ActionListener
        public final void onMediaActionsChanged(List list) {
            PhonePipMenuController phonePipMenuController = this.this$0;
            phonePipMenuController.mMediaActions = new ArrayList(list);
            phonePipMenuController.updateMenuActions();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PhonePipMenuController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 {
        public /* synthetic */ PhonePipMenuController this$0;
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public final void attach(SurfaceControl surfaceControl) {
        SystemWindows systemWindows = this.mSystemWindows;
        this.mLeash = surfaceControl;
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView != null && pipMenuView != null) {
            ((SurfaceControlViewHost) systemWindows.mViewRoots.remove(pipMenuView)).release();
            this.mPipMenuView = null;
        }
        Context context = pipDisplayLayoutState.mUiContext;
        PipMenuView pipMenuView2 = new PipMenuView(context, this, this.mMainExecutor, this.mMainHandler, this.mPipUiEventLogger);
        this.mPipMenuView = pipMenuView2;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        pipMenuView2.addOnAttachStateChangeListener(anonymousClass4);
        systemWindows.addView(this.mPipMenuView, PipMenuController.getPipMenuLayoutParams(0, 0, context), pipDisplayLayoutState.mDisplayId);
        if (this.mMenuState != 0) {
            systemWindows.setShellRootAccessibilityWindow(this.mPipMenuView);
        } else {
            systemWindows.setShellRootAccessibilityWindow(null);
        }
        updateMenuActions();
    }

    public final boolean checkPipMenuState() {
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView != null && pipMenuView.getViewRootImpl() != null) {
            return true;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7716599426178299392L, 0, "PhonePipMenuController");
        }
        return false;
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public final void detach() {
        hideMenu();
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView != null) {
            ((SurfaceControlViewHost) this.mSystemWindows.mViewRoots.remove(pipMenuView)).release();
            this.mPipMenuView = null;
        }
        this.mLeash = null;
    }

    public final Size getEstimatedMinMenuSize() {
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView == null) {
            return null;
        }
        return new Size(Math.max(2, ((ArrayList) pipMenuView.mActions).size()) * pipMenuView.getResources().getDimensionPixelSize(R.dimen.pip_action_size), pipMenuView.getResources().getDimensionPixelSize(R.dimen.pip_expand_container_edge_margin) + pipMenuView.getResources().getDimensionPixelSize(R.dimen.pip_action_padding) + pipMenuView.getResources().getDimensionPixelSize(R.dimen.pip_expand_action_size));
    }

    public final void hideMenu() {
        if (isMenuVisible()) {
            PipMenuView pipMenuView = this.mPipMenuView;
            pipMenuView.hideMenu(null, true, pipMenuView.mDidLastShowMenuResize, 1);
        }
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public final boolean isMenuVisible() {
        return (this.mPipMenuView == null || this.mMenuState == 0) ? false : true;
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public final void movePipMenu(Rect rect, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        if (rect.isEmpty() || !checkPipMenuState() || surfaceControl == null || transaction == null) {
            return;
        }
        transaction.apply();
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i2 == 4) {
            attach(this.mPipTransitionState.mPinnedTaskLeash);
            return;
        }
        if (i2 == 5) {
            hideMenu();
            return;
        }
        if (i2 == 6) {
            hideMenu();
        } else if (i2 == 7) {
            hideMenu();
        } else {
            if (i2 != 9) {
                return;
            }
            detach();
        }
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public final void resizePipMenu(Rect rect, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        if (rect.isEmpty() || !checkPipMenuState() || surfaceControl == null) {
            return;
        }
        transaction.apply();
    }

    public final void showMenuInternal(final int i, Rect rect, final boolean z, boolean z2, boolean z3) {
        if (checkPipMenuState()) {
            movePipMenu(rect, null, null);
            updateMenuBounds(rect);
            final PipMenuView pipMenuView = this.mPipMenuView;
            pipMenuView.mAllowMenuTimeout = z;
            pipMenuView.mDidLastShowMenuResize = z2;
            int i2 = pipMenuView.mMenuState;
            if (i2 == i) {
                if (z) {
                    pipMenuView.repostDelayedHide(2000);
                    return;
                }
                return;
            }
            int i3 = 1;
            pipMenuView.mAllowTouches = !(z2 && (i2 == 1 || i == 1));
            ((HandlerExecutor) pipMenuView.mMainExecutor).removeCallbacks(pipMenuView.mHideMenuRunnable);
            AnimatorSet animatorSet = pipMenuView.mMenuContainerAnimator;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            pipMenuView.mMenuContainerAnimator = new AnimatorSet();
            View view = pipMenuView.mMenuContainer;
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getAlpha(), 1.0f);
            objectAnimatorOfFloat.addUpdateListener(pipMenuView.mMenuBgUpdateListener);
            View view2 = pipMenuView.mSettingsButton;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, view2.getAlpha(), 1.0f);
            View view3 = pipMenuView.mDismissButton;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, view3.getAlpha(), 1.0f);
            if (i == 1) {
                pipMenuView.mMenuContainerAnimator.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            }
            pipMenuView.mMenuContainerAnimator.setInterpolator(Interpolators.ALPHA_IN);
            pipMenuView.mMenuContainerAnimator.setDuration(125L);
            pipMenuView.mMenuContainerAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.phone.PipMenuView.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    PipMenuView.this.mAllowTouches = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    PipMenuView pipMenuView2 = PipMenuView.this;
                    pipMenuView2.mAllowTouches = true;
                    PipMenuView.m2643$$Nest$mnotifyMenuStateChangeFinish(pipMenuView2, i);
                    if (z) {
                        PipMenuView.this.repostDelayedHide(3500);
                    }
                }
            });
            if (z3) {
                PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(i3);
                pipMenuView$$ExternalSyntheticLambda0.f$0 = pipMenuView;
                VarHandle.storeStoreFence();
                pipMenuView.notifyMenuStateChangeStart(i, z2, pipMenuView$$ExternalSyntheticLambda0);
            } else {
                pipMenuView.notifyMenuStateChangeStart(i, z2, null);
                pipMenuView.setVisibility(0);
                pipMenuView.mMenuContainerAnimator.start();
            }
            pipMenuView.updateActionViews(i, rect);
        }
    }

    public final void updateMenuActions() {
        List list;
        PipMenuView pipMenuView = this.mPipMenuView;
        if (pipMenuView != null) {
            Rect bounds = this.mPipBoundsState.getBounds();
            List list2 = ((!((Boolean) PipFlags.isPipUmoExperienceEnabled$delegate.getValue()).booleanValue() || this.mMediaController.mMediaController == null) && (list = this.mAppActions) != null && list.size() > 0) ? this.mAppActions : this.mMediaActions;
            RemoteAction remoteAction = this.mCloseAction;
            pipMenuView.mActions.clear();
            if (list2 != null && !list2.isEmpty()) {
                pipMenuView.mActions.addAll(list2);
            }
            pipMenuView.mCloseAction = remoteAction;
            int i = pipMenuView.mMenuState;
            if (i == 1) {
                pipMenuView.updateActionViews(i, bounds);
            }
        }
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public final void updateMenuBounds(Rect rect) {
        SystemWindows systemWindows = this.mSystemWindows;
        PipMenuView pipMenuView = this.mPipMenuView;
        WindowManager.LayoutParams pipMenuLayoutParams = PipMenuController.getPipMenuLayoutParams(rect.width(), rect.height(), this.mContext);
        SurfaceControlViewHost surfaceControlViewHost = (SurfaceControlViewHost) systemWindows.mViewRoots.get(pipMenuView);
        if (surfaceControlViewHost != null) {
            pipMenuView.setLayoutParams(pipMenuLayoutParams);
            surfaceControlViewHost.relayout(pipMenuLayoutParams);
        }
    }

    public final void hideMenu(int i) {
        if (isMenuVisible()) {
            this.mPipMenuView.hideMenu(null, true, false, i);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PhonePipMenuController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements View.OnAttachStateChangeListener {
        public /* synthetic */ PhonePipMenuController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ViewRootImpl viewRootImpl = view.getViewRootImpl();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            viewRootImpl.addSurfaceChangedCallback(anonymousClass1);
        }

        /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PhonePipMenuController$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements ViewRootImpl.SurfaceChangedCallback {
            public /* synthetic */ AnonymousClass4 this$1;

            public final void surfaceCreated(SurfaceControl.Transaction transaction) {
                PhonePipMenuController phonePipMenuController = this.this$1.this$0;
                SurfaceControl viewSurface = phonePipMenuController.mSystemWindows.getViewSurface(phonePipMenuController.mPipMenuView);
                if (viewSurface == null || !this.this$1.this$0.mLeash.isValid()) {
                    return;
                }
                transaction.reparent(viewSurface, this.this$1.this$0.mLeash);
                transaction.setLayer(viewSurface, Integer.MAX_VALUE);
            }

            public final void surfaceDestroyed() {
            }

            public final void surfaceReplaced(SurfaceControl.Transaction transaction) {
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
