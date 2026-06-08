package com.android.systemui.accessibility.floatingmenu;

import android.animation.ValueAnimator;
import android.app.NotificationManager;
import android.app.StatusBarManager;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.VelocityTracker;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.IUserInitializationCompleteCallback;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.systemui.Prefs;
import com.android.systemui.accessibility.AccessibilityButtonModeObserver;
import com.android.systemui.accessibility.AccessibilityButtonTargetsObserver;
import com.android.systemui.accessibility.floatingmenu.DragToInteractView;
import com.android.systemui.accessibility.floatingmenu.MenuAnimationController;
import com.android.systemui.accessibility.floatingmenu.MenuInfoRepository;
import com.android.systemui.accessibility.floatingmenu.MenuViewLayer;
import com.android.systemui.accessibility.floatingmenu.RadiiAnimator;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.DismissViewUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import com.android.wm.shell.shared.bubbles.DismissView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityFloatingMenuController implements AccessibilityButtonModeObserver.ModeChangedListener, AccessibilityButtonTargetsObserver.TargetsChangedListener {
    public final AccessibilityButtonModeObserver mAccessibilityButtonModeObserver;
    public final AccessibilityButtonTargetsObserver mAccessibilityButtonTargetsObserver;
    public final AccessibilityManager mAccessibilityManager;
    public int mBtnMode;
    public String mBtnTargets;
    public final Context mContext;
    public final DisplayManager mDisplayManager;
    public final DisplayTracker mDisplayTracker;
    IAccessibilityFloatingMenu mFloatingMenu;
    Handler mHandler;
    public final HearingAidDeviceManager mHearingAidDeviceManager;
    public boolean mIsKeyguardVisible;
    public boolean mIsUserInInitialization;
    final KeyguardUpdateMonitorCallback mKeyguardCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final NavigationModeController mNavigationModeController;
    public final SecureSettings mSecureSettings;
    final UserInitializationCompleteCallback mUserInitializationCompleteCallback;
    public final WindowManager mWindowManager;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.floatingmenu.AccessibilityFloatingMenuController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ AccessibilityFloatingMenuController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            AccessibilityFloatingMenuController accessibilityFloatingMenuController = this.this$0;
            accessibilityFloatingMenuController.mIsKeyguardVisible = z;
            accessibilityFloatingMenuController.handleFloatingMenuVisibility(accessibilityFloatingMenuController.mBtnMode, accessibilityFloatingMenuController.mBtnTargets, z);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitching(int i) {
            AccessibilityFloatingMenuController accessibilityFloatingMenuController = this.this$0;
            accessibilityFloatingMenuController.destroyFloatingMenu();
            accessibilityFloatingMenuController.mIsUserInInitialization = true;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            AccessibilityFloatingMenuController accessibilityFloatingMenuController = this.this$0;
            accessibilityFloatingMenuController.handleFloatingMenuVisibility(accessibilityFloatingMenuController.mBtnMode, accessibilityFloatingMenuController.mBtnTargets, accessibilityFloatingMenuController.mIsKeyguardVisible);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserInitializationCompleteCallback extends IUserInitializationCompleteCallback.Stub {
        public UserInitializationCompleteCallback() {
        }

        public final void onUserInitializationComplete(int i) {
            AccessibilityFloatingMenuController accessibilityFloatingMenuController = AccessibilityFloatingMenuController.this;
            int i2 = 0;
            accessibilityFloatingMenuController.mIsUserInInitialization = false;
            try {
                i2 = Integer.parseInt(accessibilityFloatingMenuController.mAccessibilityButtonModeObserver.getSettingsValue());
            } catch (NumberFormatException e) {
                Log.e("A11yButtonModeObserver", "Invalid string for  " + e);
            }
            accessibilityFloatingMenuController.mBtnMode = i2;
            AccessibilityFloatingMenuController accessibilityFloatingMenuController2 = AccessibilityFloatingMenuController.this;
            accessibilityFloatingMenuController2.mBtnTargets = accessibilityFloatingMenuController2.mAccessibilityButtonTargetsObserver.getSettingsValue();
            Handler handler = AccessibilityFloatingMenuController.this.mHandler;
            AccessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0 accessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0 = new AccessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0();
            accessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(accessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0);
        }
    }

    public AccessibilityFloatingMenuController(Context context, WindowManager windowManager, DisplayManager displayManager, AccessibilityManager accessibilityManager, AccessibilityButtonTargetsObserver accessibilityButtonTargetsObserver, AccessibilityButtonModeObserver accessibilityButtonModeObserver, HearingAidDeviceManager hearingAidDeviceManager, KeyguardUpdateMonitor keyguardUpdateMonitor, SecureSettings secureSettings, DisplayTracker displayTracker, NavigationModeController navigationModeController, Handler handler) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardCallback = anonymousClass1;
        this.mUserInitializationCompleteCallback = new UserInitializationCompleteCallback();
        this.mContext = context;
        this.mWindowManager = windowManager;
        this.mDisplayManager = displayManager;
        this.mAccessibilityManager = accessibilityManager;
        this.mAccessibilityButtonTargetsObserver = accessibilityButtonTargetsObserver;
        this.mAccessibilityButtonModeObserver = accessibilityButtonModeObserver;
        this.mHearingAidDeviceManager = hearingAidDeviceManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mSecureSettings = secureSettings;
        this.mDisplayTracker = displayTracker;
        this.mNavigationModeController = navigationModeController;
        this.mHandler = handler;
        this.mIsKeyguardVisible = false;
    }

    public final void destroyFloatingMenu() {
        IAccessibilityFloatingMenu iAccessibilityFloatingMenu = this.mFloatingMenu;
        if (iAccessibilityFloatingMenu == null) {
            return;
        }
        MenuViewLayerController menuViewLayerController = (MenuViewLayerController) iAccessibilityFloatingMenu;
        if (menuViewLayerController.mIsShowing) {
            menuViewLayerController.mIsShowing = false;
            menuViewLayerController.mWindowManager.removeView(menuViewLayerController.mMenuViewLayer);
        }
        this.mFloatingMenu = null;
    }

    public final void handleFloatingMenuVisibility(int i, String str, boolean z) {
        Position position;
        AccessibilityFloatingMenuController accessibilityFloatingMenuController = this;
        if (z || accessibilityFloatingMenuController.mIsUserInInitialization) {
            accessibilityFloatingMenuController.destroyFloatingMenu();
            return;
        }
        final int i2 = 1;
        if (i != 1 || TextUtils.isEmpty(str)) {
            accessibilityFloatingMenuController.destroyFloatingMenu();
            return;
        }
        int i3 = 3;
        final int i4 = 0;
        if (accessibilityFloatingMenuController.mFloatingMenu == null) {
            DisplayManager displayManager = accessibilityFloatingMenuController.mDisplayManager;
            accessibilityFloatingMenuController.mDisplayTracker.getClass();
            Context contextCreateWindowContext = accessibilityFloatingMenuController.mContext.createWindowContext(displayManager.getDisplay(0), 2024, null);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            WindowManager windowManager = accessibilityFloatingMenuController.mWindowManager;
            AccessibilityManager accessibilityManager = accessibilityFloatingMenuController.mAccessibilityManager;
            MenuViewLayerController menuViewLayerController = new MenuViewLayerController();
            menuViewLayerController.mWindowManager = windowManager;
            MenuViewModel menuViewModel = new MenuViewModel();
            MutableLiveData mutableLiveData = new MutableLiveData(Collections.EMPTY_LIST);
            menuViewModel.mTargetFeaturesData = mutableLiveData;
            menuViewModel.mSizeTypeData = new MutableLiveData();
            menuViewModel.mFadeEffectInfoData = new MutableLiveData();
            menuViewModel.mMoveToTuckedData = new MutableLiveData();
            menuViewModel.mDockTooltipData = new MutableLiveData();
            menuViewModel.mMigrationTooltipData = new MutableLiveData();
            menuViewModel.mPercentagePositionData = new MutableLiveData();
            menuViewModel.mHearingDeviceStatusData = new MutableLiveData(-1);
            MenuViewModel$$ExternalSyntheticLambda0 menuViewModel$$ExternalSyntheticLambda0 = new MenuViewModel$$ExternalSyntheticLambda0();
            menuViewModel$$ExternalSyntheticLambda0.f$0 = menuViewModel;
            VarHandle.storeStoreFence();
            menuViewModel.mHearingDeviceTargetIndex = Transformations.map(mutableLiveData, menuViewModel$$ExternalSyntheticLambda0);
            final MenuInfoRepository menuInfoRepository = new MenuInfoRepository();
            MenuInfoRepository$$ExternalSyntheticLambda0 menuInfoRepository$$ExternalSyntheticLambda0 = new MenuInfoRepository$$ExternalSyntheticLambda0();
            menuInfoRepository$$ExternalSyntheticLambda0.f$0 = menuInfoRepository;
            VarHandle.storeStoreFence();
            menuInfoRepository.mA11yServicesStateChangeListener = menuInfoRepository$$ExternalSyntheticLambda0;
            MenuInfoRepository$$ExternalSyntheticLambda1 menuInfoRepository$$ExternalSyntheticLambda1 = new MenuInfoRepository$$ExternalSyntheticLambda1();
            menuInfoRepository$$ExternalSyntheticLambda1.f$0 = menuInfoRepository;
            VarHandle.storeStoreFence();
            menuInfoRepository.mHearingDeviceStatusListener = menuInfoRepository$$ExternalSyntheticLambda1;
            final Handler handler = new Handler(Looper.getMainLooper());
            menuInfoRepository.mMenuTargetFeaturesContentObserver = new ContentObserver(handler) { // from class: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository.1
                public final /* synthetic */ int $r8$classId;
                public final /* synthetic */ MenuInfoRepository this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public /* synthetic */ AnonymousClass1(final MenuInfoRepository menuInfoRepository2, final Handler handler2, final int i42) {
                    super(handler2);
                    i = i42;
                    menuInfoRepository = menuInfoRepository2;
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z2) {
                    switch (i) {
                        case 0:
                            menuInfoRepository.onTargetFeaturesChanged();
                            break;
                        case 1:
                            MenuInfoRepository menuInfoRepository2 = menuInfoRepository;
                            menuInfoRepository2.mSettingsContentsCallback.mSizeTypeData.setValue(Integer.valueOf(menuInfoRepository2.mSecureSettings.getIntForUser(0, "accessibility_floating_menu_size", -2)));
                            break;
                        default:
                            MenuInfoRepository menuInfoRepository3 = menuInfoRepository;
                            MenuViewModel menuViewModel2 = menuInfoRepository3.mSettingsContentsCallback;
                            menuViewModel2.mFadeEffectInfoData.setValue(menuInfoRepository3.getMenuFadeEffectInfo());
                            break;
                    }
                }
            };
            menuInfoRepository2.mMenuSizeContentObserver = new ContentObserver(handler2) { // from class: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository.1
                public final /* synthetic */ int $r8$classId;
                public final /* synthetic */ MenuInfoRepository this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public /* synthetic */ AnonymousClass1(final MenuInfoRepository menuInfoRepository2, final Handler handler2, final int i22) {
                    super(handler2);
                    i = i22;
                    menuInfoRepository = menuInfoRepository2;
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z2) {
                    switch (i) {
                        case 0:
                            menuInfoRepository.onTargetFeaturesChanged();
                            break;
                        case 1:
                            MenuInfoRepository menuInfoRepository2 = menuInfoRepository;
                            menuInfoRepository2.mSettingsContentsCallback.mSizeTypeData.setValue(Integer.valueOf(menuInfoRepository2.mSecureSettings.getIntForUser(0, "accessibility_floating_menu_size", -2)));
                            break;
                        default:
                            MenuInfoRepository menuInfoRepository3 = menuInfoRepository;
                            MenuViewModel menuViewModel2 = menuInfoRepository3.mSettingsContentsCallback;
                            menuViewModel2.mFadeEffectInfoData.setValue(menuInfoRepository3.getMenuFadeEffectInfo());
                            break;
                    }
                }
            };
            final int i5 = 2;
            menuInfoRepository2.mMenuFadeOutContentObserver = new ContentObserver(handler2) { // from class: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository.1
                public final /* synthetic */ int $r8$classId;
                public final /* synthetic */ MenuInfoRepository this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public /* synthetic */ AnonymousClass1(final MenuInfoRepository menuInfoRepository2, final Handler handler2, final int i52) {
                    super(handler2);
                    i = i52;
                    menuInfoRepository = menuInfoRepository2;
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z2) {
                    switch (i) {
                        case 0:
                            menuInfoRepository.onTargetFeaturesChanged();
                            break;
                        case 1:
                            MenuInfoRepository menuInfoRepository2 = menuInfoRepository;
                            menuInfoRepository2.mSettingsContentsCallback.mSizeTypeData.setValue(Integer.valueOf(menuInfoRepository2.mSecureSettings.getIntForUser(0, "accessibility_floating_menu_size", -2)));
                            break;
                        default:
                            MenuInfoRepository menuInfoRepository3 = menuInfoRepository;
                            MenuViewModel menuViewModel2 = menuInfoRepository3.mSettingsContentsCallback;
                            menuViewModel2.mFadeEffectInfoData.setValue(menuInfoRepository3.getMenuFadeEffectInfo());
                            break;
                    }
                }
            };
            MenuInfoRepository.AnonymousClass4 anonymousClass4 = new MenuInfoRepository.AnonymousClass4();
            anonymousClass4.this$0 = menuInfoRepository2;
            VarHandle.storeStoreFence();
            menuInfoRepository2.mComponentCallbacks = anonymousClass4;
            menuInfoRepository2.mContext = contextCreateWindowContext;
            SecureSettings secureSettings = accessibilityFloatingMenuController.mSecureSettings;
            Context contextCreateContextAsUser = contextCreateWindowContext.createContextAsUser(UserHandle.of(secureSettings.getRealUserHandle(-2)), 0);
            menuInfoRepository2.mCurrentUserContext = contextCreateContextAsUser;
            menuInfoRepository2.mAccessibilityManager = accessibilityManager;
            Configuration configuration = new Configuration(contextCreateWindowContext.getResources().getConfiguration());
            menuInfoRepository2.mConfiguration = configuration;
            menuInfoRepository2.mSettingsContentsCallback = menuViewModel;
            menuInfoRepository2.mSecureSettings = secureSettings;
            menuInfoRepository2.mHearingAidDeviceManager = accessibilityFloatingMenuController.mHearingAidDeviceManager;
            String string = Prefs.get(contextCreateContextAsUser).getString("AccessibilityFloatingMenuPosition", null);
            float f = configuration.getLayoutDirection() == 1 ? 0.0f : 1.0f;
            if (TextUtils.isEmpty(string)) {
                position = new Position(f, 0.77f);
            } else {
                TextUtils.SimpleStringSplitter simpleStringSplitter = Position.sStringCommaSplitter;
                simpleStringSplitter.setString(string);
                if (!simpleStringSplitter.hasNext()) {
                    throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Invalid Position string: ", string));
                }
                position = new Position(Float.parseFloat(simpleStringSplitter.next()), Float.parseFloat(simpleStringSplitter.next()));
            }
            menuInfoRepository2.mPercentagePosition = position;
            VarHandle.storeStoreFence();
            menuViewModel.mInfoRepository = menuInfoRepository2;
            VarHandle.storeStoreFence();
            MenuViewAppearance menuViewAppearance = new MenuViewAppearance();
            menuViewAppearance.mPercentagePosition = new Position(0.0f, 0.0f);
            menuViewAppearance.mWindowManager = windowManager;
            menuViewAppearance.mRes = contextCreateWindowContext.getResources();
            menuViewAppearance.update();
            VarHandle.storeStoreFence();
            MenuView menuView = new MenuView(contextCreateWindowContext);
            ArrayList arrayList = new ArrayList();
            menuView.mTargetFeatures = arrayList;
            menuView.mBoundsInParent = new Rect();
            MenuView$$ExternalSyntheticLambda0 menuView$$ExternalSyntheticLambda0 = new MenuView$$ExternalSyntheticLambda0();
            menuView$$ExternalSyntheticLambda0.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mSystemGestureExcludeUpdater = menuView$$ExternalSyntheticLambda0;
            MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda1 = new MenuView$$ExternalSyntheticLambda1(i42);
            menuView$$ExternalSyntheticLambda1.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mFadeEffectInfoObserver = menuView$$ExternalSyntheticLambda1;
            MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda12 = new MenuView$$ExternalSyntheticLambda1(i22);
            menuView$$ExternalSyntheticLambda12.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mMoveToTuckedObserver = menuView$$ExternalSyntheticLambda12;
            MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda13 = new MenuView$$ExternalSyntheticLambda1(i52);
            menuView$$ExternalSyntheticLambda13.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mPercentagePositionObserver = menuView$$ExternalSyntheticLambda13;
            MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda14 = new MenuView$$ExternalSyntheticLambda1(i3);
            menuView$$ExternalSyntheticLambda14.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mSizeTypeObserver = menuView$$ExternalSyntheticLambda14;
            MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda15 = new MenuView$$ExternalSyntheticLambda1(4);
            menuView$$ExternalSyntheticLambda15.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mTargetFeaturesObserver = menuView$$ExternalSyntheticLambda15;
            MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda16 = new MenuView$$ExternalSyntheticLambda1(5);
            menuView$$ExternalSyntheticLambda16.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mHearingDeviceStatusObserver = menuView$$ExternalSyntheticLambda16;
            MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda17 = new MenuView$$ExternalSyntheticLambda1(6);
            menuView$$ExternalSyntheticLambda17.f$0 = menuView;
            VarHandle.storeStoreFence();
            menuView.mHearingDeviceTargetIndexObserver = menuView$$ExternalSyntheticLambda17;
            menuView.mMenuViewModel = menuViewModel;
            menuView.mMenuViewAppearance = menuViewAppearance;
            MenuAnimationController menuAnimationController = new MenuAnimationController();
            menuAnimationController.mAnimationEndPosition = new PointF();
            menuAnimationController.mPositionAnimations = new HashMap();
            menuAnimationController.mMenuView = menuView;
            menuAnimationController.mMenuViewAppearance = menuViewAppearance;
            Looper looperMyLooper = Looper.myLooper();
            Objects.requireNonNull(looperMyLooper, "looper must not be null");
            menuAnimationController.mHandler = new Handler(looperMyLooper);
            ValueAnimator valueAnimator = new ValueAnimator();
            menuAnimationController.mFadeOutAnimator = valueAnimator;
            valueAnimator.setDuration(1000L);
            MenuAnimationController$$ExternalSyntheticLambda0 menuAnimationController$$ExternalSyntheticLambda0 = new MenuAnimationController$$ExternalSyntheticLambda0();
            menuAnimationController$$ExternalSyntheticLambda0.f$0 = menuView;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(menuAnimationController$$ExternalSyntheticLambda0);
            float[] fArrCopyOf = menuViewAppearance.mRadii;
            MenuAnimationController.AnonymousClass1 anonymousClass1 = new MenuAnimationController.AnonymousClass1();
            anonymousClass1.this$0 = menuAnimationController;
            VarHandle.storeStoreFence();
            RadiiAnimator radiiAnimator = new RadiiAnimator();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            radiiAnimator.mAnimationDriver = valueAnimatorOfFloat;
            if (fArrCopyOf.length != 8) {
                fArrCopyOf = Arrays.copyOf(fArrCopyOf, 8);
            }
            radiiAnimator.mStartValues = fArrCopyOf;
            radiiAnimator.mEndValues = fArrCopyOf;
            valueAnimatorOfFloat.setRepeatCount(0);
            RadiiAnimator$$ExternalSyntheticLambda0 radiiAnimator$$ExternalSyntheticLambda0 = new RadiiAnimator$$ExternalSyntheticLambda0();
            radiiAnimator$$ExternalSyntheticLambda0.f$0 = radiiAnimator;
            radiiAnimator$$ExternalSyntheticLambda0.f$1 = anonymousClass1;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(radiiAnimator$$ExternalSyntheticLambda0);
            RadiiAnimator.AnonymousClass1 anonymousClass12 = new RadiiAnimator.AnonymousClass1();
            anonymousClass12.this$0 = radiiAnimator;
            anonymousClass12.val$animationListener = anonymousClass1;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(anonymousClass12);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            VarHandle.storeStoreFence();
            menuAnimationController.mRadiiAnimator = radiiAnimator;
            menuAnimationController.mAnimationEndPosition = menuViewAppearance.getMenuPosition();
            VarHandle.storeStoreFence();
            menuView.mMenuAnimationController = menuAnimationController;
            AccessibilityTargetAdapter accessibilityTargetAdapter = new AccessibilityTargetAdapter();
            accessibilityTargetAdapter.mBadgeOnLeftSide = false;
            accessibilityTargetAdapter.mTargets = arrayList;
            VarHandle.storeStoreFence();
            menuView.mAdapter = accessibilityTargetAdapter;
            final RecyclerView recyclerView = new RecyclerView(contextCreateWindowContext);
            menuView.mTargetFeaturesView = recyclerView;
            recyclerView.setAdapter(accessibilityTargetAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            recyclerView.setClipChildren(false);
            menuView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            menuView.setClipToOutline(true);
            menuView.loadLayoutResources();
            menuView.addView(recyclerView);
            menuView.setClickable(false);
            menuView.setFocusable(false);
            menuView.setImportantForAccessibility(2);
            VarHandle.storeStoreFence();
            final MenuViewLayer menuViewLayer = new MenuViewLayer(contextCreateWindowContext);
            menuViewLayer.mHandler = new Handler(Looper.getMainLooper());
            MenuViewLayer$$ExternalSyntheticLambda4 menuViewLayer$$ExternalSyntheticLambda4 = new MenuViewLayer$$ExternalSyntheticLambda4(0);
            menuViewLayer$$ExternalSyntheticLambda4.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuViewLayer.mDockTooltipObserver = menuViewLayer$$ExternalSyntheticLambda4;
            MenuViewLayer$$ExternalSyntheticLambda4 menuViewLayer$$ExternalSyntheticLambda42 = new MenuViewLayer$$ExternalSyntheticLambda4(1);
            menuViewLayer$$ExternalSyntheticLambda42.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuViewLayer.mMigrationTooltipObserver = menuViewLayer$$ExternalSyntheticLambda42;
            menuViewLayer.mImeInsetsRect = new Rect();
            menuViewLayer.mEduTooltipView = Optional.empty();
            MenuViewLayer.AnonymousClass1 anonymousClass13 = new MenuViewLayer.AnonymousClass1();
            anonymousClass13.this$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuViewLayer.mDismissMenuAction = anonymousClass13;
            MenuViewLayer.AnonymousClass2 anonymousClass2 = new MenuViewLayer.AnonymousClass2();
            anonymousClass2.this$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuViewLayer.mTuckDemoListener = anonymousClass2;
            menuViewLayer.setLayoutDirection(0);
            menuViewLayer.mWindowManager = windowManager;
            menuViewLayer.mAccessibilityManager = accessibilityManager;
            menuViewLayer.mFloatingMenu = menuViewLayerController;
            menuViewLayer.mSecureSettings = secureSettings;
            menuViewLayer.mMenuViewModel = menuViewModel;
            menuViewLayer.mMenuViewAppearance = menuViewAppearance;
            menuViewLayer.mMenuView = menuView;
            RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = new RecyclerViewAccessibilityDelegate(recyclerView) { // from class: com.android.systemui.accessibility.floatingmenu.MenuViewLayer.3
                public AnonymousClass3(final RecyclerView recyclerView2) {
                    super(recyclerView2);
                }

                @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate
                public final AccessibilityDelegateCompat getItemDelegate() {
                    MenuViewLayer menuViewLayer2 = MenuViewLayer.this;
                    MenuAnimationController menuAnimationController2 = menuViewLayer2.mMenuAnimationController;
                    MenuItemAccessibilityDelegate menuItemAccessibilityDelegate = new MenuItemAccessibilityDelegate(this);
                    menuItemAccessibilityDelegate.mAnimationController = menuAnimationController2;
                    menuItemAccessibilityDelegate.mMenuViewLayer = menuViewLayer2;
                    VarHandle.storeStoreFence();
                    return menuItemAccessibilityDelegate;
                }
            };
            recyclerView2.mAccessibilityDelegate = recyclerViewAccessibilityDelegate;
            ViewCompat.setAccessibilityDelegate(recyclerView2, recyclerViewAccessibilityDelegate);
            menuViewLayer.mMenuAnimationController = menuAnimationController;
            MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = new MenuViewLayer$$ExternalSyntheticLambda0(4);
            menuViewLayer$$ExternalSyntheticLambda0.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuAnimationController.mSpringAnimationsEndAction = menuViewLayer$$ExternalSyntheticLambda0;
            DismissView dismissView = new DismissView(contextCreateWindowContext);
            menuViewLayer.mDismissView = dismissView;
            DragToInteractView dragToInteractView = new DragToInteractView(contextCreateWindowContext);
            ArrayMap arrayMap = new ArrayMap();
            dragToInteractView.interactMap = arrayMap;
            dragToInteractView.spring = new PhysicsAnimator.SpringConfig(200.0f, 0.75f);
            dragToInteractView.INTERACT_SCRIM_FADE_MS = 200L;
            dragToInteractView.wm = windowManager;
            dragToInteractView.GRADIENT_ALPHA = new DragToInteractView$GRADIENT_ALPHA$1("alpha");
            dragToInteractView.setClipToPadding(false);
            dragToInteractView.setClipChildren(false);
            dragToInteractView.setVisibility(4);
            DragToInteractView.Config config = new DragToInteractView.Config();
            VarHandle.storeStoreFence();
            dragToInteractView.config = config;
            dragToInteractView.setLayoutParams(new FrameLayout.LayoutParams(-1, dragToInteractView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height), 80));
            dragToInteractView.updatePadding();
            int color = dragToInteractView.getContext().getColor(android.R.color.system_neutral1_900);
            int i6 = (int) 178.5f;
            int iArgb = Color.argb(i6, Color.red(color), Color.green(color), Color.blue(color));
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{iArgb, 0});
            gradientDrawable.setDither(true);
            gradientDrawable.setAlpha(0);
            dragToInteractView.gradientDrawable = gradientDrawable;
            dragToInteractView.setBackground(gradientDrawable);
            LinearLayout linearLayout = new LinearLayout(dragToInteractView.getContext());
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            linearLayout.setWeightSum(0.0f);
            dragToInteractView.addView(linearLayout);
            dragToInteractView.addSpace(linearLayout);
            dragToInteractView.addCircle(config, R.id.action_remove_menu, R.drawable.pip_ic_close_white, linearLayout);
            dragToInteractView.addCircle(config, R.id.action_edit, R.drawable.ic_screenshot_edit, linearLayout);
            dragToInteractView.setClickable(false);
            dragToInteractView.setFocusable(false);
            dragToInteractView.setImportantForAccessibility(2);
            VarHandle.storeStoreFence();
            menuViewLayer.mDragToInteractView = dragToInteractView;
            dismissView.config = DismissViewUtils.defaultConfig;
            dismissView.setLayoutParams(new FrameLayout.LayoutParams(-1, dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height), 80));
            dismissView.updatePadding();
            int color2 = dismissView.getContext().getColor(android.R.color.system_neutral1_900);
            GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{Color.argb(i6, Color.red(color2), Color.green(color2), Color.blue(color2)), 0});
            gradientDrawable2.setDither(true);
            gradientDrawable2.setAlpha(0);
            dismissView.gradientDrawable = gradientDrawable2;
            dismissView.setBackground(gradientDrawable2);
            dismissView.circle.setId(R.id.dismiss_view);
            DismissCircleView dismissCircleView = dismissView.circle;
            dismissCircleView.mBackgroundResId = R.drawable.floating_dismiss_background;
            dismissCircleView.mIconSizeResId = R.dimen.floating_dismiss_icon_size;
            dismissCircleView.setBackground(dismissCircleView.getContext().getDrawable(R.drawable.floating_dismiss_background));
            dismissCircleView.mIconView.setImageDrawable(dismissCircleView.getContext().getDrawable(R.drawable.floating_dismiss_ic_close));
            int dimensionPixelSize = dismissCircleView.getResources().getDimensionPixelSize(dismissCircleView.mIconSizeResId);
            dismissCircleView.mIconView.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 17));
            int dimensionPixelSize2 = dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_background_size);
            dismissView.circle.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2, 81));
            dismissView.circle.setTranslationY(dismissView.getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height));
            dismissView.circle.setId(R.id.action_remove_menu);
            MenuNotificationFactory menuNotificationFactory = new MenuNotificationFactory();
            menuNotificationFactory.mContext = contextCreateWindowContext;
            VarHandle.storeStoreFence();
            menuViewLayer.mNotificationFactory = menuNotificationFactory;
            menuViewLayer.mNotificationManager = (NotificationManager) contextCreateWindowContext.getSystemService(NotificationManager.class);
            menuViewLayer.mStatusBarManager = (StatusBarManager) contextCreateWindowContext.getSystemService(StatusBarManager.class);
            accessibilityFloatingMenuController = this;
            menuViewLayer.mNavigationModeController = accessibilityFloatingMenuController.mNavigationModeController;
            MenuViewLayer$$ExternalSyntheticLambda7 menuViewLayer$$ExternalSyntheticLambda7 = new MenuViewLayer$$ExternalSyntheticLambda7();
            menuViewLayer$$ExternalSyntheticLambda7.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuViewLayer.mNavigationModeChangedListender = menuViewLayer$$ExternalSyntheticLambda7;
            DragToInteractAnimationController dragToInteractAnimationController = new DragToInteractAnimationController();
            dragToInteractAnimationController.mInteractView = dragToInteractView;
            dragToInteractView.setPivotX(dragToInteractView.getWidth() / 2.0f);
            dragToInteractView.setPivotY(dragToInteractView.getHeight() / 2.0f);
            dragToInteractAnimationController.mMenuView = menuView;
            float dimensionPixelSize3 = menuView.getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size);
            float dimensionPixelSize4 = menuView.getResources().getDimensionPixelSize(R.dimen.dismiss_circle_small);
            dragToInteractAnimationController.mMinInteractSize = dimensionPixelSize4;
            dragToInteractAnimationController.mSizePercent = dimensionPixelSize4 / dimensionPixelSize3;
            ArrayMap arrayMap2 = new ArrayMap();
            dragToInteractAnimationController.mInteractMap = arrayMap2;
            DragToInteractAnimationController$$ExternalSyntheticLambda0 dragToInteractAnimationController$$ExternalSyntheticLambda0 = new DragToInteractAnimationController$$ExternalSyntheticLambda0(0);
            dragToInteractAnimationController$$ExternalSyntheticLambda0.f$0 = dragToInteractAnimationController;
            VarHandle.storeStoreFence();
            arrayMap.forEach(dragToInteractAnimationController$$ExternalSyntheticLambda0);
            VarHandle.storeStoreFence();
            menuViewLayer.mDragToInteractAnimationController = dragToInteractAnimationController;
            MenuViewLayer.AnonymousClass4 anonymousClass42 = new MenuViewLayer.AnonymousClass4();
            anonymousClass42.this$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            DragToInteractAnimationController$$ExternalSyntheticLambda0 dragToInteractAnimationController$$ExternalSyntheticLambda02 = new DragToInteractAnimationController$$ExternalSyntheticLambda0(1);
            dragToInteractAnimationController$$ExternalSyntheticLambda02.f$0 = anonymousClass42;
            VarHandle.storeStoreFence();
            arrayMap2.forEach(dragToInteractAnimationController$$ExternalSyntheticLambda02);
            MenuListViewTouchHandler menuListViewTouchHandler = new MenuListViewTouchHandler();
            menuListViewTouchHandler.mVelocityTracker = VelocityTracker.obtain();
            menuListViewTouchHandler.mDown = new PointF();
            menuListViewTouchHandler.mMenuTranslationDown = new PointF();
            menuListViewTouchHandler.mIsDragging = false;
            menuListViewTouchHandler.mOnActionDownEnd = Optional.empty();
            menuListViewTouchHandler.mMenuAnimationController = menuAnimationController;
            menuListViewTouchHandler.mDragToInteractAnimationController = dragToInteractAnimationController;
            VarHandle.storeStoreFence();
            menuViewLayer.mMenuListViewTouchHandler = menuListViewTouchHandler;
            recyclerView2.mOnItemTouchListeners.add(menuListViewTouchHandler);
            menuView.mMoveToTuckedListener = menuViewLayer;
            MenuMessageView menuMessageView = new MenuMessageView(contextCreateWindowContext);
            menuMessageView.setLayoutDirection(3);
            menuMessageView.setVisibility(8);
            TextView textView = new TextView(contextCreateWindowContext);
            menuMessageView.mTextView = textView;
            Button button = new Button(contextCreateWindowContext);
            menuMessageView.mUndoButton = button;
            menuMessageView.addView(textView, 0, new LinearLayout.LayoutParams(0, -2, 1.0f));
            menuMessageView.addView(button, 1, new LinearLayout.LayoutParams(-2, -2));
            menuMessageView.setClickable(false);
            menuMessageView.setFocusable(false);
            menuMessageView.setAccessibilityLiveRegion(1);
            VarHandle.storeStoreFence();
            menuViewLayer.mMessageView = menuMessageView;
            MenuViewLayer$$ExternalSyntheticLambda8 menuViewLayer$$ExternalSyntheticLambda8 = new MenuViewLayer$$ExternalSyntheticLambda8();
            menuViewLayer$$ExternalSyntheticLambda8.f$0 = menuViewLayer;
            VarHandle.storeStoreFence();
            menuView.mFeaturesChangeListener = menuViewLayer$$ExternalSyntheticLambda8;
            menuViewLayer.addView(menuView, 0);
            menuViewLayer.addView(dragToInteractView, 1);
            menuViewLayer.addView(menuMessageView, 2);
            menuViewLayer.setClipChildren(true);
            menuViewLayer.setClickable(false);
            menuViewLayer.setFocusable(false);
            menuViewLayer.setImportantForAccessibility(2);
            VarHandle.storeStoreFence();
            menuViewLayerController.mMenuViewLayer = menuViewLayer;
            VarHandle.storeStoreFence();
            accessibilityFloatingMenuController.mFloatingMenu = menuViewLayerController;
        }
        MenuViewLayerController menuViewLayerController2 = (MenuViewLayerController) accessibilityFloatingMenuController.mFloatingMenu;
        if (menuViewLayerController2.mIsShowing) {
            return;
        }
        menuViewLayerController2.mIsShowing = true;
        WindowManager windowManager2 = menuViewLayerController2.mWindowManager;
        MenuViewLayer menuViewLayer2 = menuViewLayerController2.mMenuViewLayer;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2024, 8, -3);
        layoutParams.setTitle("FloatingMenu");
        layoutParams.receiveInsetsIgnoringZOrder = true;
        layoutParams.privateFlags |= 2097200;
        layoutParams.windowAnimations = android.R.style.Animation.Translucent;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.layoutInDisplayCutoutMode = 3;
        windowManager2.addView(menuViewLayer2, layoutParams);
    }

    public final void init() {
        int i;
        AccessibilityButtonModeObserver accessibilityButtonModeObserver = this.mAccessibilityButtonModeObserver;
        try {
            i = Integer.parseInt(accessibilityButtonModeObserver.getSettingsValue());
        } catch (NumberFormatException e) {
            Log.e("A11yButtonModeObserver", "Invalid string for  " + e);
            i = 0;
        }
        this.mBtnMode = i;
        AccessibilityButtonTargetsObserver accessibilityButtonTargetsObserver = this.mAccessibilityButtonTargetsObserver;
        this.mBtnTargets = accessibilityButtonTargetsObserver.getSettingsValue();
        accessibilityButtonModeObserver.addListener(this);
        accessibilityButtonTargetsObserver.addListener(this);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardCallback);
        this.mAccessibilityManager.registerUserInitializationCompleteCallback(this.mUserInitializationCompleteCallback);
    }

    @Override // com.android.systemui.accessibility.AccessibilityButtonModeObserver.ModeChangedListener
    public final void onAccessibilityButtonModeChanged(int i) {
        this.mBtnMode = i;
        handleFloatingMenuVisibility(i, this.mBtnTargets, this.mIsKeyguardVisible);
    }

    @Override // com.android.systemui.accessibility.AccessibilityButtonTargetsObserver.TargetsChangedListener
    public final void onAccessibilityButtonTargetsChanged(String str) {
        this.mBtnTargets = str;
        handleFloatingMenuVisibility(this.mBtnMode, str, this.mIsKeyguardVisible);
    }
}
