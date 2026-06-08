package com.android.systemui.accessibility.floatingmenu;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.StatusBarManager;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.provider.SettingsStringUtil;
import android.util.ArraySet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.lifecycle.MutableLiveData;
import com.android.internal.accessibility.dialog.AccessibilityTargetHelper;
import com.android.modules.expresslog.Counter;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.Prefs;
import com.android.systemui.accessibility.floatingmenu.DragToInteractView;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuViewLayer extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, View.OnClickListener, ComponentCallbacks {
    public AccessibilityManager mAccessibilityManager;
    Runnable mDismissMenuAction;
    public DismissView mDismissView;
    public MenuViewLayer$$ExternalSyntheticLambda4 mDockTooltipObserver;
    public DragToInteractAnimationController mDragToInteractAnimationController;
    public DragToInteractView mDragToInteractView;
    public Optional mEduTooltipView;
    public MenuViewLayerController mFloatingMenu;
    public Handler mHandler;
    public Rect mImeInsetsRect;
    public boolean mIsDockDemoDocked;
    public boolean mIsNotificationShown;
    public MenuAnimationController mMenuAnimationController;
    public MenuListViewTouchHandler mMenuListViewTouchHandler;
    public MenuView mMenuView;
    public MenuViewAppearance mMenuViewAppearance;
    public MenuViewModel mMenuViewModel;
    public MenuMessageView mMessageView;
    public MenuViewLayer$$ExternalSyntheticLambda4 mMigrationTooltipObserver;
    public MenuViewLayer$$ExternalSyntheticLambda7 mNavigationModeChangedListender;
    public NavigationModeController mNavigationModeController;
    public MenuNotificationActionReceiver mNotificationActionReceiver;
    public MenuNotificationFactory mNotificationFactory;
    public NotificationManager mNotificationManager;
    public SecureSettings mSecureSettings;
    public boolean mShouldLoopDockDemo;
    public boolean mShouldShowDockTooltip;
    public StatusBarManager mStatusBarManager;
    public AnonymousClass2 mTuckDemoListener;
    public WindowManager mWindowManager;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.floatingmenu.MenuViewLayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MenuViewLayer this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mAccessibilityManager.enableShortcutsForTargets(false, 1, new ArraySet(this.this$0.mAccessibilityManager.getAccessibilityShortcutTargets(1)), this.this$0.mSecureSettings.getRealUserHandle(-2));
            MenuViewLayerController menuViewLayerController = this.this$0.mFloatingMenu;
            if (menuViewLayerController.mIsShowing) {
                menuViewLayerController.mIsShowing = false;
                menuViewLayerController.mWindowManager.removeView(menuViewLayerController.mMenuViewLayer);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.floatingmenu.MenuViewLayer$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Animation.AnimationListener {
        public /* synthetic */ MenuViewLayer this$0;

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            Optional optional = this.this$0.mEduTooltipView;
            MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda9 = new MenuViewLayer$$ExternalSyntheticLambda9(3);
            menuViewLayer$$ExternalSyntheticLambda9.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda9);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            MenuViewLayer menuViewLayer = this.this$0;
            boolean z = menuViewLayer.mIsDockDemoDocked;
            menuViewLayer.mIsDockDemoDocked = !z;
            if (menuViewLayer.mShouldLoopDockDemo || !z) {
                return;
            }
            menuViewLayer.mMenuView.clearAnimation();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            this.this$0.mIsDockDemoDocked = false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.floatingmenu.MenuViewLayer$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements MagnetizedObject.MagnetListener {
        public /* synthetic */ MenuViewLayer this$0;

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public final void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            this.this$0.dispatchAccessibilityAction(magneticTarget.targetView.getId());
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public final void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject) {
            this.this$0.mDragToInteractAnimationController.animateInteractMenu(magneticTarget.targetView.getId(), true);
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public final void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject magnetizedObject, float f, float f2, boolean z) {
            this.this$0.mDragToInteractAnimationController.animateInteractMenu(magneticTarget.targetView.getId(), false);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MenuNotificationActionReceiver extends BroadcastReceiver {
        public MenuNotificationActionReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("com.android.systemui.accessibility.floatingmenu.action.UNDO".equals(action)) {
                MenuViewLayer.this.dismissNotification();
                MenuViewLayer.this.undo();
            } else if ("com.android.systemui.accessibility.floatingmenu.action.DELETE".equals(action)) {
                MenuViewLayer.this.dismissNotification();
                MenuViewLayer.this.mDismissMenuAction.run();
            }
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$_8a3GjMs-PEVxDMzbacNAbGLn-A, reason: not valid java name */
    public static void m932$r8$lambda$_8a3GjMsPEVxDMzbacNAbGLnA(MenuViewLayer menuViewLayer, boolean z) {
        if (z) {
            Optional optionalOf = Optional.of(new MenuEduTooltipView(((FrameLayout) menuViewLayer).mContext, menuViewLayer.mMenuViewAppearance));
            menuViewLayer.mEduTooltipView = optionalOf;
            MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda9 = new MenuViewLayer$$ExternalSyntheticLambda9(2);
            menuViewLayer$$ExternalSyntheticLambda9.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            optionalOf.ifPresent(menuViewLayer$$ExternalSyntheticLambda9);
        }
    }

    public static void $r8$lambda$hJVOPKG3uKij0Zkewl6JRXHaXWw(MenuViewLayer menuViewLayer) {
        if (menuViewLayer.mShouldShowDockTooltip) {
            Optional optional = menuViewLayer.mEduTooltipView;
            MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda9 = new MenuViewLayer$$ExternalSyntheticLambda9(0);
            menuViewLayer$$ExternalSyntheticLambda9.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda9);
            Optional optionalOf = Optional.of(new MenuEduTooltipView(((FrameLayout) menuViewLayer).mContext, menuViewLayer.mMenuViewAppearance));
            menuViewLayer.mEduTooltipView = optionalOf;
            int i = 1;
            MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda92 = new MenuViewLayer$$ExternalSyntheticLambda9(1);
            menuViewLayer$$ExternalSyntheticLambda92.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            optionalOf.ifPresent(menuViewLayer$$ExternalSyntheticLambda92);
            menuViewLayer.mShouldLoopDockDemo = true;
            MenuAnimationController menuAnimationController = menuViewLayer.mMenuAnimationController;
            menuAnimationController.fadeInNowIfEnabled();
            MenuView menuView = menuAnimationController.mMenuView;
            menuView.clearAnimation();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, menuAnimationController.isOnLeftSide() ? -0.5f : 0.5f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(600L);
            translateAnimation.setRepeatMode(2);
            translateAnimation.setInterpolator(new OvershootInterpolator());
            translateAnimation.setStartOffset(600L);
            menuView.startAnimation(translateAnimation);
            translateAnimation.setAnimationListener(menuViewLayer.mTuckDemoListener);
            Handler handler = menuViewLayer.mHandler;
            MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(i);
            menuViewLayer$$ExternalSyntheticLambda0.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            handler.postDelayed(menuViewLayer$$ExternalSyntheticLambda0, menuViewLayer.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 2));
        }
        if (!menuViewLayer.mMenuView.mIsMoveToTucked) {
            menuViewLayer.setClipBounds(null);
        }
        MenuView menuView2 = menuViewLayer.mMenuView;
        PointF menuPosition = menuView2.mMenuViewAppearance.getMenuPosition();
        menuView2.mBoundsInParent.offsetTo((int) menuPosition.x, (int) menuPosition.y);
    }

    public final void addTooltipView(MenuEduTooltipView menuEduTooltipView, CharSequence charSequence, CharSequence charSequence2) {
        addView(menuEduTooltipView, 3);
        menuEduTooltipView.mMessageView.setText(charSequence);
        menuEduTooltipView.updateLocationAndVisibility();
        menuEduTooltipView.setTag(charSequence2);
        MenuListViewTouchHandler menuListViewTouchHandler = this.mMenuListViewTouchHandler;
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(2);
        menuViewLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuListViewTouchHandler.getClass();
        menuListViewTouchHandler.mOnActionDownEnd = Optional.ofNullable(menuViewLayer$$ExternalSyntheticLambda0);
        setOnClickListener(this);
    }

    public final void dismissNotification() {
        if (this.mNotificationActionReceiver != null) {
            getContext().unregisterReceiver(this.mNotificationActionReceiver);
            this.mNotificationActionReceiver = null;
        }
        if (this.mIsNotificationShown) {
            this.mNotificationManager.cancel(1009);
            this.mIsNotificationShown = false;
        }
    }

    public final void dispatchAccessibilityAction(int i) {
        if (i == R.id.action_remove_menu) {
            hideMenuAndShowMessage();
            this.mMenuView.getClass();
            Counter.logIncrement("accessibility.value_fab_shortcut_dismiss");
        } else if (i == R.id.action_edit) {
            this.mMenuAnimationController.flingMenuThenSpringToEdge(100.0f, 0.0f, this.mMenuView.mMenuViewAppearance.getMenuPosition());
            List list = new SettingsStringUtil.ColonDelimitedSet.OfStrings(((SecureSettingsImpl) this.mSecureSettings).getStringForUser(-2, "accessibility_button_targets")).stream().toList();
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SHORTCUT_SETTINGS");
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            bundle2.putStringArray("targets", (String[]) list.toArray(new String[0]));
            bundle.putBundle(":settings:show_fragment_args", bundle2);
            intent.replaceExtras(bundle);
            intent.setFlags(335544320);
            if (!getContext().getPackageManager().queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)).isEmpty()) {
                ((FrameLayout) this).mContext.startActivityAsUser(intent, UserHandle.CURRENT);
                this.mStatusBarManager.collapsePanels();
            }
            this.mMenuView.getClass();
            Counter.logIncrement("accessibility.value_fab_shortcut_edit");
        }
        this.mDismissView.hide();
        this.mDragToInteractView.hide();
        this.mDragToInteractAnimationController.animateInteractMenu(i, false);
    }

    public DragToInteractAnimationController getDragToInteractAnimationController() {
        return this.mDragToInteractAnimationController;
    }

    public void hideMenuAndShowMessage() {
        this.mHandler.postDelayed(this.mDismissMenuAction, this.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 6));
        this.mMessageView.setVisibility(0);
        MenuAnimationController menuAnimationController = this.mMenuAnimationController;
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(3);
        menuViewLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuAnimationController.startShrinkAnimation(menuViewLayer$$ExternalSyntheticLambda0);
    }

    public void hideMenuAndShowNotification() {
        MenuAnimationController menuAnimationController = this.mMenuAnimationController;
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(0);
        menuViewLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuAnimationController.startShrinkAnimation(menuViewLayer$$ExternalSyntheticLambda0);
        if (this.mNotificationActionReceiver == null) {
            this.mNotificationActionReceiver = new MenuNotificationActionReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.android.systemui.accessibility.floatingmenu.action.UNDO");
            intentFilter.addAction("com.android.systemui.accessibility.floatingmenu.action.DELETE");
            getContext().registerReceiver(this.mNotificationActionReceiver, intentFilter, 2);
        }
        if (this.mIsNotificationShown) {
            return;
        }
        NotificationManager notificationManager = this.mNotificationManager;
        MenuNotificationFactory menuNotificationFactory = this.mNotificationFactory;
        CharSequence text = menuNotificationFactory.mContext.getText(R.string.accessibility_floating_button_hidden_notification_title);
        notificationManager.notify(1009, new Notification.Builder(menuNotificationFactory.mContext, "ALR").setContentTitle(text).setContentText(menuNotificationFactory.mContext.getText(R.string.accessibility_floating_button_hidden_notification_text)).setSmallIcon(R.drawable.ic_settings_24dp).setContentIntent(PendingIntent.getBroadcast(menuNotificationFactory.mContext, 0, new Intent("com.android.systemui.accessibility.floatingmenu.action.UNDO"), 67108864)).setDeleteIntent(PendingIntent.getBroadcastAsUser(menuNotificationFactory.mContext, 0, new Intent("com.android.systemui.accessibility.floatingmenu.action.DELETE"), 1409286144, UserHandle.CURRENT)).setColor(menuNotificationFactory.mContext.getResources().getColor(android.R.color.system_notification_accent_color)).setLocalOnly(true).setCategory("sys").build());
        this.mIsNotificationShown = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MenuView menuView = this.mMenuView;
        MenuViewModel menuViewModel = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository = menuViewModel.mInfoRepository;
        MutableLiveData mutableLiveData = menuViewModel.mPercentagePositionData;
        Objects.requireNonNull(mutableLiveData);
        mutableLiveData.setValue(menuInfoRepository.mPercentagePosition);
        mutableLiveData.observeForever(menuView.mPercentagePositionObserver);
        MenuViewModel menuViewModel2 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository2 = menuViewModel2.mInfoRepository;
        MutableLiveData mutableLiveData2 = menuViewModel2.mFadeEffectInfoData;
        Objects.requireNonNull(mutableLiveData2);
        mutableLiveData2.setValue(menuInfoRepository2.getMenuFadeEffectInfo());
        mutableLiveData2.observeForever(menuView.mFadeEffectInfoObserver);
        MenuViewModel menuViewModel3 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository3 = menuViewModel3.mInfoRepository;
        MutableLiveData mutableLiveData3 = menuViewModel3.mTargetFeaturesData;
        Objects.requireNonNull(mutableLiveData3);
        mutableLiveData3.setValue(AccessibilityTargetHelper.getTargets(menuInfoRepository3.mContext, 1));
        mutableLiveData3.observeForever(menuView.mTargetFeaturesObserver);
        MenuViewModel menuViewModel4 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository4 = menuViewModel4.mInfoRepository;
        MutableLiveData mutableLiveData4 = menuViewModel4.mSizeTypeData;
        Objects.requireNonNull(mutableLiveData4);
        mutableLiveData4.setValue(Integer.valueOf(menuInfoRepository4.mSecureSettings.getIntForUser(0, "accessibility_floating_menu_size", -2)));
        mutableLiveData4.observeForever(menuView.mSizeTypeObserver);
        MenuViewModel menuViewModel5 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository5 = menuViewModel5.mInfoRepository;
        MutableLiveData mutableLiveData5 = menuViewModel5.mMoveToTuckedData;
        Objects.requireNonNull(mutableLiveData5);
        mutableLiveData5.setValue(Boolean.valueOf(Prefs.getBoolean(menuInfoRepository5.mCurrentUserContext, "HasAccessibilityFloatingMenuTucked")));
        mutableLiveData5.observeForever(menuView.mMoveToTuckedObserver);
        MenuViewModel menuViewModel6 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository6 = menuViewModel6.mInfoRepository;
        MutableLiveData mutableLiveData6 = menuViewModel6.mHearingDeviceStatusData;
        Objects.requireNonNull(mutableLiveData6);
        HearingAidDeviceManager hearingAidDeviceManager = menuInfoRepository6.mHearingAidDeviceManager;
        if (hearingAidDeviceManager != null) {
            if (!hearingAidDeviceManager.mInitialDevicesConnectionStatusUpdate) {
                hearingAidDeviceManager.updateDevicesConnectionStatus();
            }
            mutableLiveData6.setValue(Integer.valueOf(hearingAidDeviceManager.mDevicesConnectionStatus));
        } else {
            mutableLiveData6.setValue(-1);
        }
        mutableLiveData6.observeForever(menuView.mHearingDeviceStatusObserver);
        menuView.mMenuViewModel.mHearingDeviceTargetIndex.observeForever(menuView.mHearingDeviceTargetIndexObserver);
        menuView.setVisibility(0);
        MenuInfoRepository menuInfoRepository7 = menuView.mMenuViewModel.mInfoRepository;
        SecureSettings secureSettings = menuInfoRepository7.mSecureSettings;
        ((SecureSettingsImpl) secureSettings).getClass();
        secureSettings.registerContentObserverForUserSync(Settings.Secure.getUriFor("accessibility_button_targets"), false, menuInfoRepository7.mMenuTargetFeaturesContentObserver, -2);
        secureSettings.registerContentObserverForUserSync(Settings.Secure.getUriFor("enabled_accessibility_services"), false, menuInfoRepository7.mMenuTargetFeaturesContentObserver, -2);
        secureSettings.registerContentObserverForUserSync(Settings.Secure.getUriFor("accessibility_floating_menu_size"), false, menuInfoRepository7.mMenuSizeContentObserver, -2);
        secureSettings.registerContentObserverForUserSync(Settings.Secure.getUriFor("accessibility_floating_menu_fade_enabled"), false, menuInfoRepository7.mMenuFadeOutContentObserver, -2);
        secureSettings.registerContentObserverForUserSync(Settings.Secure.getUriFor("accessibility_floating_menu_opacity"), false, menuInfoRepository7.mMenuFadeOutContentObserver, -2);
        menuInfoRepository7.mContext.registerComponentCallbacks(menuInfoRepository7.mComponentCallbacks);
        menuInfoRepository7.mAccessibilityManager.addAccessibilityServicesStateChangeListener(menuInfoRepository7.mA11yServicesStateChangeListener);
        if (menuInfoRepository7.mHearingAidDeviceManager != null) {
            HearingAidDeviceManager.mConnectionStatusListeners.put(menuInfoRepository7.mHearingDeviceStatusListener, ThreadUtils.getBackgroundExecutor());
        }
        menuView.getViewTreeObserver().addOnComputeInternalInsetsListener(menuView);
        menuView.getViewTreeObserver().addOnDrawListener(menuView.mSystemGestureExcludeUpdater);
        MenuViewLayer$$ExternalSyntheticLambda1 menuViewLayer$$ExternalSyntheticLambda1 = new MenuViewLayer$$ExternalSyntheticLambda1();
        menuViewLayer$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnApplyWindowInsetsListener(menuViewLayer$$ExternalSyntheticLambda1);
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
        MenuViewModel menuViewModel7 = this.mMenuViewModel;
        MenuInfoRepository menuInfoRepository8 = menuViewModel7.mInfoRepository;
        MutableLiveData mutableLiveData7 = menuViewModel7.mDockTooltipData;
        Objects.requireNonNull(mutableLiveData7);
        mutableLiveData7.setValue(Boolean.valueOf(Prefs.getBoolean(menuInfoRepository8.mCurrentUserContext, "HasSeenAccessibilityFloatingMenuDockTooltip")));
        mutableLiveData7.observeForever(this.mDockTooltipObserver);
        this.mMenuViewModel.getMigrationTooltipVisibilityData().observeForever(this.mMigrationTooltipObserver);
        MenuMessageView menuMessageView = this.mMessageView;
        MenuViewLayer$$ExternalSyntheticLambda2 menuViewLayer$$ExternalSyntheticLambda2 = new MenuViewLayer$$ExternalSyntheticLambda2();
        menuViewLayer$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        menuMessageView.mUndoButton.setOnClickListener(menuViewLayer$$ExternalSyntheticLambda2);
        getContext().registerComponentCallbacks(this);
        this.mNavigationModeController.addListener(this.mNavigationModeChangedListender);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Optional optional = this.mEduTooltipView;
        MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda9 = new MenuViewLayer$$ExternalSyntheticLambda9(0);
        menuViewLayer$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda9);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        if (this.mEduTooltipView.isPresent()) {
            int x = (int) getX();
            int y = (int) getY();
            internalInsetsInfo.touchableRegion.union(new Rect(x, y, getWidth() + x, getHeight() + y));
        }
    }

    @Override // android.view.View, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        DragToInteractView dragToInteractView = this.mDragToInteractView;
        DragToInteractView.Config config = dragToInteractView.config;
        if (config == null) {
            Log.e(DragToInteractView.TAG, "The view isn't ready. Should be called after `setup`");
        }
        if (config != null) {
            dragToInteractView.updatePadding();
            dragToInteractView.getLayoutParams().height = dragToInteractView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height);
            int dimensionPixelSize = dragToInteractView.getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size);
            Iterator it = dragToInteractView.interactMap.entrySet().iterator();
            while (it.hasNext()) {
                DismissCircleView dismissCircleView = (DismissCircleView) ((Pair) ((Map.Entry) it.next()).getValue()).getFirst();
                dismissCircleView.getLayoutParams().width = dimensionPixelSize;
                dismissCircleView.getLayoutParams().height = dimensionPixelSize;
                dismissCircleView.requestLayout();
            }
        }
        this.mDismissView.updateResources();
        DragToInteractAnimationController dragToInteractAnimationController = this.mDragToInteractAnimationController;
        MenuView menuView = dragToInteractAnimationController.mMenuView;
        float dimensionPixelSize2 = menuView.getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size);
        float dimensionPixelSize3 = menuView.getResources().getDimensionPixelSize(R.dimen.dismiss_circle_small);
        dragToInteractAnimationController.mMinInteractSize = dimensionPixelSize3;
        dragToInteractAnimationController.mSizePercent = dimensionPixelSize3 / dimensionPixelSize2;
        MenuAnimationController menuAnimationController = this.mMenuAnimationController;
        menuAnimationController.cancelAnimation(DynamicAnimation.TRANSLATION_X);
        menuAnimationController.cancelAnimation(DynamicAnimation.TRANSLATION_Y);
        PointF pointF = menuAnimationController.mAnimationEndPosition;
        MenuView menuView2 = menuAnimationController.mMenuView;
        float f = pointF.x;
        menuView2.setTranslationX(f);
        menuAnimationController.mAnimationEndPosition.x = f;
        float f2 = pointF.y;
        menuView2.setTranslationY(f2);
        menuAnimationController.mAnimationEndPosition.y = f2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MenuView menuView = this.mMenuView;
        menuView.setVisibility(8);
        menuView.mBoundsInParent.setEmpty();
        MenuViewModel menuViewModel = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository = menuViewModel.mInfoRepository;
        MutableLiveData mutableLiveData = menuViewModel.mPercentagePositionData;
        Objects.requireNonNull(mutableLiveData);
        mutableLiveData.setValue(menuInfoRepository.mPercentagePosition);
        mutableLiveData.removeObserver(menuView.mPercentagePositionObserver);
        MenuViewModel menuViewModel2 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository2 = menuViewModel2.mInfoRepository;
        MutableLiveData mutableLiveData2 = menuViewModel2.mFadeEffectInfoData;
        Objects.requireNonNull(mutableLiveData2);
        mutableLiveData2.setValue(menuInfoRepository2.getMenuFadeEffectInfo());
        mutableLiveData2.removeObserver(menuView.mFadeEffectInfoObserver);
        MenuViewModel menuViewModel3 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository3 = menuViewModel3.mInfoRepository;
        MutableLiveData mutableLiveData3 = menuViewModel3.mTargetFeaturesData;
        Objects.requireNonNull(mutableLiveData3);
        mutableLiveData3.setValue(AccessibilityTargetHelper.getTargets(menuInfoRepository3.mContext, 1));
        mutableLiveData3.removeObserver(menuView.mTargetFeaturesObserver);
        MenuViewModel menuViewModel4 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository4 = menuViewModel4.mInfoRepository;
        MutableLiveData mutableLiveData4 = menuViewModel4.mSizeTypeData;
        Objects.requireNonNull(mutableLiveData4);
        mutableLiveData4.setValue(Integer.valueOf(menuInfoRepository4.mSecureSettings.getIntForUser(0, "accessibility_floating_menu_size", -2)));
        mutableLiveData4.removeObserver(menuView.mSizeTypeObserver);
        MenuViewModel menuViewModel5 = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository5 = menuViewModel5.mInfoRepository;
        MutableLiveData mutableLiveData5 = menuViewModel5.mMoveToTuckedData;
        Objects.requireNonNull(mutableLiveData5);
        mutableLiveData5.setValue(Boolean.valueOf(Prefs.getBoolean(menuInfoRepository5.mCurrentUserContext, "HasAccessibilityFloatingMenuTucked")));
        mutableLiveData5.removeObserver(menuView.mMoveToTuckedObserver);
        menuView.mMenuViewModel.mHearingDeviceStatusData.removeObserver(menuView.mHearingDeviceStatusObserver);
        menuView.mMenuViewModel.mHearingDeviceTargetIndex.removeObserver(menuView.mHearingDeviceTargetIndexObserver);
        MenuInfoRepository menuInfoRepository6 = menuView.mMenuViewModel.mInfoRepository;
        menuInfoRepository6.mContext.getContentResolver().unregisterContentObserver(menuInfoRepository6.mMenuTargetFeaturesContentObserver);
        menuInfoRepository6.mContext.getContentResolver().unregisterContentObserver(menuInfoRepository6.mMenuSizeContentObserver);
        menuInfoRepository6.mContext.getContentResolver().unregisterContentObserver(menuInfoRepository6.mMenuFadeOutContentObserver);
        menuInfoRepository6.mContext.unregisterComponentCallbacks(menuInfoRepository6.mComponentCallbacks);
        menuInfoRepository6.mAccessibilityManager.removeAccessibilityServicesStateChangeListener(menuInfoRepository6.mA11yServicesStateChangeListener);
        if (menuInfoRepository6.mHearingAidDeviceManager != null) {
            HearingAidDeviceManager.mConnectionStatusListeners.remove(menuInfoRepository6.mHearingDeviceStatusListener);
        }
        menuView.getViewTreeObserver().removeOnComputeInternalInsetsListener(menuView);
        menuView.getViewTreeObserver().removeOnDrawListener(menuView.mSystemGestureExcludeUpdater);
        setOnClickListener(null);
        setOnApplyWindowInsetsListener(null);
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        MenuViewModel menuViewModel6 = this.mMenuViewModel;
        MenuInfoRepository menuInfoRepository7 = menuViewModel6.mInfoRepository;
        MutableLiveData mutableLiveData6 = menuViewModel6.mDockTooltipData;
        Objects.requireNonNull(mutableLiveData6);
        mutableLiveData6.setValue(Boolean.valueOf(Prefs.getBoolean(menuInfoRepository7.mCurrentUserContext, "HasSeenAccessibilityFloatingMenuDockTooltip")));
        mutableLiveData6.removeObserver(this.mDockTooltipObserver);
        this.mMenuViewModel.getMigrationTooltipVisibilityData().removeObserver(this.mMigrationTooltipObserver);
        this.mHandler.removeCallbacksAndMessages(null);
        getContext().unregisterComponentCallbacks(this);
        this.mNavigationModeController.removeListener(this.mNavigationModeChangedListender);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MenuView menuView = this.mMenuView;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!menuView.mIsMoveToTucked || !menuView.mBoundsInParent.contains(x, y)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        menuView.mMenuAnimationController.fadeInNowIfEnabled();
        menuView.mMenuAnimationController.moveOutEdgeAndShow();
        menuView.mMenuAnimationController.fadeOutIfEnabled();
        return true;
    }

    public final void removeTooltip(MenuEduTooltipView menuEduTooltipView) {
        if (menuEduTooltipView.getTag().equals("migration")) {
            this.mMenuViewModel.mInfoRepository.mSecureSettings.putIntForUser(0, "accessibility_floating_menu_migration_tooltip_prompt", -2);
        }
        if (menuEduTooltipView.getTag().equals("dock")) {
            Prefs.putBoolean(this.mMenuViewModel.mInfoRepository.mCurrentUserContext, "HasSeenAccessibilityFloatingMenuDockTooltip", true);
            this.mMenuView.clearAnimation();
            this.mShouldShowDockTooltip = false;
        }
        removeView(menuEduTooltipView);
        MenuListViewTouchHandler menuListViewTouchHandler = this.mMenuListViewTouchHandler;
        menuListViewTouchHandler.getClass();
        menuListViewTouchHandler.mOnActionDownEnd = Optional.ofNullable(null);
        this.mEduTooltipView = Optional.empty();
        setClickable(false);
    }

    public final void undo() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mMessageView.setVisibility(8);
        this.mMenuView.onEdgeChanged();
        this.mMenuView.onPositionChanged(false);
        this.mMenuView.setVisibility(0);
        MenuView menuView = this.mMenuAnimationController.mMenuView;
        menuView.animate().cancel();
        menuView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(menuView.getTranslationY()).start();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
