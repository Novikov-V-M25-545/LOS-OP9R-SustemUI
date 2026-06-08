package com.android.wm.shell.pip.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.RemoteAction;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Pair;
import android.util.Property;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipMenuView extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AccessibilityManager mAccessibilityManager;
    public final List mActions;
    public final LinearLayout mActionsGroup;
    public boolean mAllowMenuTimeout;
    public boolean mAllowTouches;
    public final Drawable mBackgroundDrawable;
    public final int mBetweenActionPaddingLand;
    public RemoteAction mCloseAction;
    public final Context mContextForUser;
    public final PhonePipMenuController mController;
    public boolean mDidLastShowMenuResize;
    public final View mDismissButton;
    public final int mDismissFadeOutDurationMs;
    public final PipMenuView$$ExternalSyntheticLambda0 mHideMenuRunnable;
    public final ShellExecutor mMainExecutor;
    public final Handler mMainHandler;
    public final AnonymousClass1 mMenuBgUpdateListener;
    public final View mMenuContainer;
    public AnimatorSet mMenuContainerAnimator;
    public int mMenuState;
    public final int mPipForceCloseDelay;
    public final PipMenuIconsAlgorithm mPipMenuIconsAlgorithm;
    public final PipUiEventLogger mPipUiEventLogger;
    public final View mSettingsButton;

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipMenuView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ PipMenuView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.mBackgroundDrawable.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.54f * 255.0f));
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$kh7O-2Rmd0Daiu_MbPcAw5t76mc, reason: not valid java name */
    public static void m2638$r8$lambda$kh7O2Rmd0Daiu_MbPcAw5t76mc(PipMenuView pipMenuView, View view) {
        if (view.getAlpha() != 0.0f) {
            Pair topPipActivity = PipUtils.getTopPipActivity(((FrameLayout) pipMenuView).mContext);
            if (topPipActivity.first != null) {
                Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS", Uri.fromParts("package", ((ComponentName) topPipActivity.first).getPackageName(), null));
                intent.setFlags(268468224);
                ((FrameLayout) pipMenuView).mContext.startActivityAsUser(intent, UserHandle.of(((Integer) topPipActivity.second).intValue()));
                pipMenuView.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_SHOW_SETTINGS);
            }
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mnotifyMenuStateChangeFinish, reason: not valid java name */
    public static void m2639$$Nest$mnotifyMenuStateChangeFinish(PipMenuView pipMenuView, int i) {
        pipMenuView.mMenuState = i;
        PhonePipMenuController phonePipMenuController = pipMenuView.mController;
        if (i != phonePipMenuController.mMenuState) {
            ArrayList arrayList = phonePipMenuController.mListeners;
            PhonePipMenuController$$ExternalSyntheticLambda1 phonePipMenuController$$ExternalSyntheticLambda1 = new PhonePipMenuController$$ExternalSyntheticLambda1();
            phonePipMenuController$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            arrayList.forEach(phonePipMenuController$$ExternalSyntheticLambda1);
        }
        phonePipMenuController.mMenuState = i;
        SystemWindows systemWindows = phonePipMenuController.mSystemWindows;
        if (i != 0) {
            systemWindows.setShellRootAccessibilityWindow(phonePipMenuController.mPipMenuView);
        } else {
            systemWindows.setShellRootAccessibilityWindow(null);
        }
    }

    public PipMenuView(Context context, PhonePipMenuController phonePipMenuController, ShellExecutor shellExecutor, Handler handler, PipUiEventLogger pipUiEventLogger) {
        super(context, null, 0);
        this.mAllowMenuTimeout = true;
        this.mAllowTouches = true;
        this.mActions = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMenuBgUpdateListener = anonymousClass1;
        PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(0);
        pipMenuView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideMenuRunnable = pipMenuView$$ExternalSyntheticLambda0;
        ((FrameLayout) this).mContext = context;
        this.mController = phonePipMenuController;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        FrameLayout.inflate(context, R.layout.pip_menu, this);
        this.mPipForceCloseDelay = context.getResources().getInteger(R.integer.config_pipForceCloseDelay);
        Drawable drawable = ((FrameLayout) this).mContext.getDrawable(R.drawable.pip_menu_background);
        this.mBackgroundDrawable = drawable;
        drawable.setAlpha(0);
        View viewFindViewById = findViewById(R.id.background);
        viewFindViewById.setBackground(drawable);
        View viewFindViewById2 = findViewById(R.id.menu_container);
        this.mMenuContainer = viewFindViewById2;
        viewFindViewById2.setAlpha(0.0f);
        View viewFindViewById3 = findViewById(R.id.top_end_container);
        View viewFindViewById4 = findViewById(R.id.settings);
        this.mSettingsButton = viewFindViewById4;
        viewFindViewById4.setAlpha(0.0f);
        PipMenuView$$ExternalSyntheticLambda1 pipMenuView$$ExternalSyntheticLambda1 = new PipMenuView$$ExternalSyntheticLambda1(0);
        pipMenuView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById4.setOnClickListener(pipMenuView$$ExternalSyntheticLambda1);
        View viewFindViewById5 = findViewById(R.id.dismiss);
        this.mDismissButton = viewFindViewById5;
        viewFindViewById5.setAlpha(0.0f);
        PipMenuView$$ExternalSyntheticLambda1 pipMenuView$$ExternalSyntheticLambda12 = new PipMenuView$$ExternalSyntheticLambda1(1);
        pipMenuView$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById5.setOnClickListener(pipMenuView$$ExternalSyntheticLambda12);
        View viewFindViewById6 = findViewById(R.id.expand_button);
        PipMenuView$$ExternalSyntheticLambda1 pipMenuView$$ExternalSyntheticLambda13 = new PipMenuView$$ExternalSyntheticLambda1(2);
        pipMenuView$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById6.setOnClickListener(pipMenuView$$ExternalSyntheticLambda13);
        findViewById(R.id.resize_handle).setAlpha(0.0f);
        this.mActionsGroup = (LinearLayout) findViewById(R.id.actions_group);
        this.mBetweenActionPaddingLand = getResources().getDimensionPixelSize(R.dimen.pip_between_action_padding_land);
        this.mPipMenuIconsAlgorithm = new PipMenuIconsAlgorithm();
        findViewById(R.id.resize_handle);
        this.mDismissFadeOutDurationMs = context.getResources().getInteger(R.integer.config_pipExitAnimationDuration);
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.pip.phone.PipMenuView.2
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, PipMenuView.this.getResources().getString(R.string.pip_menu_title)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == 16) {
                    PipMenuView pipMenuView = PipMenuView.this;
                    if (pipMenuView.mMenuState != 1) {
                        pipMenuView.mController.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda2(1));
                    }
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        int currentUser = ActivityManager.getCurrentUser();
        if (((FrameLayout) this).mContext.getUserId() == currentUser) {
            this.mContextForUser = ((FrameLayout) this).mContext;
            return;
        }
        try {
            Context context2 = ((FrameLayout) this).mContext;
            this.mContextForUser = context2.createPackageContextAsUser(context2.getPackageName(), 4, new UserHandle(currentUser));
        } catch (PackageManager.NameNotFoundException e) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6852099901306191849L, 20, "PipMenuView", Long.valueOf(((FrameLayout) this).mContext.getUserId()), Long.valueOf(currentUser), String.valueOf(e));
            }
            this.mContextForUser = ((FrameLayout) this).mContext;
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (this.mAllowMenuTimeout) {
            repostDelayedHide(2000);
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.mAllowTouches) {
            return false;
        }
        if (this.mAllowMenuTimeout) {
            repostDelayedHide(2000);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void hideMenu(final PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0, final boolean z, boolean z2, int i) {
        long j;
        if (this.mMenuState != 0) {
            ((HandlerExecutor) this.mMainExecutor).removeCallbacks(this.mHideMenuRunnable);
            if (z) {
                notifyMenuStateChangeStart(0, z2, null);
            }
            this.mMenuContainerAnimator = new AnimatorSet();
            View view = this.mMenuContainer;
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getAlpha(), 0.0f);
            objectAnimatorOfFloat.addUpdateListener(this.mMenuBgUpdateListener);
            View view2 = this.mSettingsButton;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, view2.getAlpha(), 0.0f);
            View view3 = this.mDismissButton;
            this.mMenuContainerAnimator.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, view3.getAlpha(), 0.0f));
            this.mMenuContainerAnimator.setInterpolator(Interpolators.ALPHA_OUT);
            AnimatorSet animatorSet = this.mMenuContainerAnimator;
            if (i == 0) {
                j = 0;
            } else if (i == 1) {
                j = 125;
            } else {
                if (i != 2) {
                    throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid animation type "));
                }
                j = this.mDismissFadeOutDurationMs;
            }
            animatorSet.setDuration(j);
            this.mMenuContainerAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.phone.PipMenuView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    PipMenuView.this.setVisibility(8);
                    if (z) {
                        PipMenuView.m2639$$Nest$mnotifyMenuStateChangeFinish(PipMenuView.this, 0);
                    }
                    Runnable runnable = pipMenuView$$ExternalSyntheticLambda0;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            });
            this.mMenuContainerAnimator.start();
        }
    }

    public final void hideMenu$1() {
        hideMenu(null, true, this.mDidLastShowMenuResize, 1);
    }

    public final void notifyMenuStateChangeStart(int i, boolean z, PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0) {
        PhonePipMenuController phonePipMenuController = this.mController;
        PhonePipMenuController.AnonymousClass1 anonymousClass1 = phonePipMenuController.mMediaActionListener;
        PipMediaController pipMediaController = phonePipMenuController.mMediaController;
        if (i != phonePipMenuController.mMenuState) {
            ArrayList arrayList = phonePipMenuController.mListeners;
            PhonePipMenuController$$ExternalSyntheticLambda0 phonePipMenuController$$ExternalSyntheticLambda0 = new PhonePipMenuController$$ExternalSyntheticLambda0();
            phonePipMenuController$$ExternalSyntheticLambda0.f$0 = i;
            phonePipMenuController$$ExternalSyntheticLambda0.f$1 = z;
            phonePipMenuController$$ExternalSyntheticLambda0.f$2 = pipMenuView$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            arrayList.forEach(phonePipMenuController$$ExternalSyntheticLambda0);
            if (i != 1) {
                pipMediaController.getClass();
                anonymousClass1.onMediaActionsChanged(EmptyList.INSTANCE);
                pipMediaController.mActionListeners.remove(anonymousClass1);
            } else if (!pipMediaController.mActionListeners.contains(anonymousClass1)) {
                pipMediaController.mActionListeners.add(anonymousClass1);
                anonymousClass1.onMediaActionsChanged(pipMediaController.getMediaActions());
            }
            if (phonePipMenuController.mSystemWindows.requestInputFocus(phonePipMenuController.mPipMenuView, (phonePipMenuController.mIsImeVisible || i == 0) ? false : true) || !ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                return;
            }
            ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1045690845973497430L, 0, "PhonePipMenuController");
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        hideMenu$1();
        return true;
    }

    public final void repostDelayedHide(int i) {
        int recommendedTimeoutMillis = this.mAccessibilityManager.getRecommendedTimeoutMillis(i, 5);
        ((HandlerExecutor) this.mMainExecutor).removeCallbacks(this.mHideMenuRunnable);
        ((HandlerExecutor) this.mMainExecutor).executeDelayed(this.mHideMenuRunnable, recommendedTimeoutMillis);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void updateActionViews(int i, Rect rect) {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.expand_container);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.actions_container);
        viewGroup2.setOnTouchListener(new PipMenuView$$ExternalSyntheticLambda4());
        viewGroup.setVisibility(i == 1 ? 0 : 4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        if (this.mActions.isEmpty() || i == 0) {
            viewGroup2.setVisibility(4);
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            viewGroup2.setVisibility(0);
            if (this.mActionsGroup != null) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(((FrameLayout) this).mContext);
                while (this.mActionsGroup.getChildCount() < ((ArrayList) this.mActions).size()) {
                    this.mActionsGroup.addView((PipMenuActionView) layoutInflaterFrom.inflate(R.layout.pip_menu_action, (ViewGroup) this.mActionsGroup, false));
                }
                int i2 = 0;
                while (true) {
                    int i3 = 8;
                    if (i2 >= this.mActionsGroup.getChildCount()) {
                        break;
                    }
                    View childAt = this.mActionsGroup.getChildAt(i2);
                    if (i2 < ((ArrayList) this.mActions).size()) {
                        i3 = 0;
                    }
                    childAt.setVisibility(i3);
                    i2++;
                }
                boolean z = rect.width() > rect.height();
                int i4 = 0;
                while (i4 < ((ArrayList) this.mActions).size()) {
                    RemoteAction remoteAction = (RemoteAction) ((ArrayList) this.mActions).get(i4);
                    PipMenuActionView pipMenuActionView = (PipMenuActionView) this.mActionsGroup.getChildAt(i4);
                    RemoteAction remoteAction2 = this.mCloseAction;
                    boolean z2 = remoteAction2 != null && Objects.equals(remoteAction2.getActionIntent(), remoteAction.getActionIntent());
                    int type = remoteAction.getIcon().getType();
                    if (type == 4 || type == 6) {
                        pipMenuActionView.mImageView.setImageDrawable(null);
                    } else {
                        Icon icon = remoteAction.getIcon();
                        Context context = this.mContextForUser;
                        PipMenuView$$ExternalSyntheticLambda5 pipMenuView$$ExternalSyntheticLambda5 = new PipMenuView$$ExternalSyntheticLambda5();
                        pipMenuView$$ExternalSyntheticLambda5.f$0 = pipMenuActionView;
                        VarHandle.storeStoreFence();
                        icon.loadDrawableAsync(context, pipMenuView$$ExternalSyntheticLambda5, this.mMainHandler);
                    }
                    pipMenuActionView.mCustomCloseBackground.setVisibility(z2 ? 0 : 8);
                    pipMenuActionView.setContentDescription(remoteAction.getContentDescription());
                    if (remoteAction.isEnabled()) {
                        PipMenuView$$ExternalSyntheticLambda6 pipMenuView$$ExternalSyntheticLambda6 = new PipMenuView$$ExternalSyntheticLambda6();
                        pipMenuView$$ExternalSyntheticLambda6.f$0 = this;
                        pipMenuView$$ExternalSyntheticLambda6.f$1 = remoteAction;
                        pipMenuView$$ExternalSyntheticLambda6.f$2 = z2;
                        VarHandle.storeStoreFence();
                        pipMenuActionView.setOnClickListener(pipMenuView$$ExternalSyntheticLambda6);
                    }
                    pipMenuActionView.setEnabled(remoteAction.isEnabled());
                    pipMenuActionView.setAlpha(remoteAction.isEnabled() ? 1.0f : 0.54f);
                    ((LinearLayout.LayoutParams) pipMenuActionView.getLayoutParams()).leftMargin = (!z || i4 <= 0) ? 0 : this.mBetweenActionPaddingLand;
                    i4++;
                }
            }
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.pip_action_padding);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.pip_expand_container_edge_margin);
        }
        viewGroup.requestLayout();
    }
}
