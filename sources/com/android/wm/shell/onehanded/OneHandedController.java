package com.android.wm.shell.onehanded;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.onehanded.OneHandedAnimationController;
import com.android.wm.shell.onehanded.OneHandedDisplayAreaOrganizer;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class OneHandedController implements RemoteCallable, DisplayChangeController.OnDisplayChangingListener, ConfigurationChangeListener, KeyguardChangeListener, UserChangeListener {
    public final AccessibilityManager mAccessibilityManager;
    public final AnonymousClass2 mAccessibilityStateChangeListener;
    public final AnonymousClass5 mActivatedObserver;
    public final Context mContext;
    public final OneHandedDisplayAreaOrganizer mDisplayAreaOrganizer;
    public final DisplayController mDisplayController;
    public final AnonymousClass1 mDisplaysChangedListener;
    public final AnonymousClass5 mEnabledObserver;
    public WMShell.AnonymousClass10 mEventCallback;
    public final OneHandedImpl mImpl;
    public boolean mIsOneHandedEnabled;
    public boolean mIsShortcutEnabled;
    public boolean mIsSwipeToNotificationEnabled;
    public boolean mKeyguardShowing;
    public boolean mLockedDisabled;
    public final ShellExecutor mMainExecutor;
    public final Handler mMainHandler;
    public final float mOffSetFraction;
    public final OneHandedAccessibilityUtil mOneHandedAccessibilityUtil;
    public final OneHandedSettingsUtil mOneHandedSettingsUtil;
    public final OneHandedUiEventLogger mOneHandedUiEventLogger;
    public final ShellCommandHandler mShellCommandHandler;
    public final ShellController mShellController;
    public final AnonymousClass5 mShortcutEnabledObserver;
    public final OneHandedState mState;
    public final AnonymousClass5 mSwipeToNotificationEnabledObserver;
    public boolean mTaskChangeToExit;
    public final TaskStackListenerImpl mTaskStackListener;
    public final AnonymousClass4 mTaskStackListenerCallback;
    public final OneHandedTimeoutHandler mTimeoutHandler;
    public final OneHandedTouchHandler mTouchHandler;
    public final AnonymousClass3 mTransitionCallBack;
    public final OneHandedTutorialHandler mTutorialHandler;
    public int mUserId;

    /* JADX INFO: renamed from: com.android.wm.shell.onehanded.OneHandedController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayController.OnDisplaysChangedListener {
        public /* synthetic */ OneHandedController this$0;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayAdded(int i) {
            OneHandedController oneHandedController = this.this$0;
            if (i == 0 && oneHandedController.isInitialized()) {
                oneHandedController.updateDisplayLayout(i);
            }
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            OneHandedController oneHandedController = this.this$0;
            if (i == 0 && oneHandedController.isInitialized()) {
                oneHandedController.updateDisplayLayout(i);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.onehanded.OneHandedController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements AccessibilityManager.AccessibilityStateChangeListener {
        public /* synthetic */ OneHandedController this$0;

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public final void onAccessibilityStateChanged(boolean z) {
            if (this.this$0.isInitialized()) {
                if (!z) {
                    OneHandedController oneHandedController = this.this$0;
                    OneHandedTimeoutHandler oneHandedTimeoutHandler = oneHandedController.mTimeoutHandler;
                    OneHandedSettingsUtil oneHandedSettingsUtil = oneHandedController.mOneHandedSettingsUtil;
                    ContentResolver contentResolver = oneHandedController.mContext.getContentResolver();
                    int i = this.this$0.mUserId;
                    oneHandedSettingsUtil.getClass();
                    int intForUser = Settings.Secure.getIntForUser(contentResolver, "one_handed_mode_timeout", 8, i);
                    oneHandedTimeoutHandler.mTimeout = intForUser;
                    oneHandedTimeoutHandler.mTimeoutMs = TimeUnit.SECONDS.toMillis(intForUser);
                    oneHandedTimeoutHandler.resetTimer();
                    return;
                }
                OneHandedController oneHandedController2 = this.this$0;
                OneHandedSettingsUtil oneHandedSettingsUtil2 = oneHandedController2.mOneHandedSettingsUtil;
                ContentResolver contentResolver2 = oneHandedController2.mContext.getContentResolver();
                int i2 = this.this$0.mUserId;
                oneHandedSettingsUtil2.getClass();
                int recommendedTimeoutMillis = this.this$0.mAccessibilityManager.getRecommendedTimeoutMillis(Settings.Secure.getIntForUser(contentResolver2, "one_handed_mode_timeout", 8, i2) * 1000, 4);
                OneHandedTimeoutHandler oneHandedTimeoutHandler2 = this.this$0.mTimeoutHandler;
                int i3 = recommendedTimeoutMillis / 1000;
                oneHandedTimeoutHandler2.mTimeout = i3;
                oneHandedTimeoutHandler2.mTimeoutMs = TimeUnit.SECONDS.toMillis(i3);
                oneHandedTimeoutHandler2.resetTimer();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.onehanded.OneHandedController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements OneHandedTransitionCallback {
        public /* synthetic */ OneHandedController this$0;

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStartFinished(Rect rect) {
            OneHandedController oneHandedController = this.this$0;
            oneHandedController.mState.setState(2);
            oneHandedController.notifyShortcutStateChanged(2);
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStopFinished(Rect rect) {
            OneHandedController oneHandedController = this.this$0;
            oneHandedController.mState.setState(0);
            oneHandedController.notifyShortcutStateChanged(0);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.onehanded.OneHandedController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements TaskStackListenerCallback {
        public /* synthetic */ OneHandedController this$0;

        @Override // com.android.wm.shell.common.TaskStackListenerCallback
        public final void onTaskCreated() {
            this.this$0.stopOneHanded(5);
        }

        @Override // com.android.wm.shell.common.TaskStackListenerCallback
        public final void onTaskMovedToFront() {
            this.this$0.stopOneHanded(5);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OneHandedImpl implements OneHanded {
        public /* synthetic */ OneHandedController this$0;
    }

    /* JADX WARN: Type inference failed for: r5v15, types: [com.android.wm.shell.onehanded.OneHandedController$5] */
    /* JADX WARN: Type inference failed for: r5v17, types: [com.android.wm.shell.onehanded.OneHandedController$5] */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.android.wm.shell.onehanded.OneHandedController$5] */
    /* JADX WARN: Type inference failed for: r5v21, types: [com.android.wm.shell.onehanded.OneHandedController$5] */
    public OneHandedController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer, OneHandedTouchHandler oneHandedTouchHandler, OneHandedTutorialHandler oneHandedTutorialHandler, OneHandedSettingsUtil oneHandedSettingsUtil, OneHandedAccessibilityUtil oneHandedAccessibilityUtil, OneHandedTimeoutHandler oneHandedTimeoutHandler, OneHandedState oneHandedState, OneHandedUiEventLogger oneHandedUiEventLogger, TaskStackListenerImpl taskStackListenerImpl, ShellExecutor shellExecutor, Handler handler) {
        OneHandedImpl oneHandedImpl = new OneHandedImpl();
        oneHandedImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mImpl = oneHandedImpl;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplaysChangedListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAccessibilityStateChangeListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTransitionCallBack = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListenerCallback = anonymousClass4;
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mOneHandedSettingsUtil = oneHandedSettingsUtil;
        this.mOneHandedAccessibilityUtil = oneHandedAccessibilityUtil;
        this.mDisplayAreaOrganizer = oneHandedDisplayAreaOrganizer;
        this.mDisplayController = displayController;
        this.mTouchHandler = oneHandedTouchHandler;
        this.mState = oneHandedState;
        this.mTutorialHandler = oneHandedTutorialHandler;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mOneHandedUiEventLogger = oneHandedUiEventLogger;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mAccessibilityManager = AccessibilityManager.getInstance(context);
        int i = SystemProperties.getInt("persist.debug.one_handed_offset_percentage", Math.round(context.getResources().getFraction(R.fraction.config_one_handed_offset, 1, 1) * 100.0f));
        this.mUserId = UserHandle.myUserId();
        this.mOffSetFraction = i / 100.0f;
        ContentResolver contentResolver = context.getContentResolver();
        int i2 = this.mUserId;
        oneHandedSettingsUtil.getClass();
        this.mIsOneHandedEnabled = OneHandedSettingsUtil.getSettingsOneHandedModeEnabled(contentResolver, i2);
        this.mIsSwipeToNotificationEnabled = OneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(context.getContentResolver(), this.mUserId);
        this.mTimeoutHandler = oneHandedTimeoutHandler;
        final OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda7 = new OneHandedController$$ExternalSyntheticLambda7(4);
        oneHandedController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mActivatedObserver = new ContentObserver(handler) { // from class: com.android.wm.shell.onehanded.OneHandedController.5
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                oneHandedController$$ExternalSyntheticLambda7.run();
            }
        };
        final OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda72 = new OneHandedController$$ExternalSyntheticLambda7(5);
        oneHandedController$$ExternalSyntheticLambda72.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEnabledObserver = new ContentObserver(handler) { // from class: com.android.wm.shell.onehanded.OneHandedController.5
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                oneHandedController$$ExternalSyntheticLambda72.run();
            }
        };
        final OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda73 = new OneHandedController$$ExternalSyntheticLambda7(6);
        oneHandedController$$ExternalSyntheticLambda73.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSwipeToNotificationEnabledObserver = new ContentObserver(handler) { // from class: com.android.wm.shell.onehanded.OneHandedController.5
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                oneHandedController$$ExternalSyntheticLambda73.run();
            }
        };
        final OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda74 = new OneHandedController$$ExternalSyntheticLambda7(7);
        oneHandedController$$ExternalSyntheticLambda74.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShortcutEnabledObserver = new ContentObserver(handler) { // from class: com.android.wm.shell.onehanded.OneHandedController.5
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                oneHandedController$$ExternalSyntheticLambda74.run();
            }
        };
        OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda75 = new OneHandedController$$ExternalSyntheticLambda7(0);
        oneHandedController$$ExternalSyntheticLambda75.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(oneHandedController$$ExternalSyntheticLambda75, this);
    }

    public static OneHandedController create(Context context, Handler handler, WindowManager windowManager, InteractionJankMonitor interactionJankMonitor, UiEventLogger uiEventLogger, DisplayController displayController, DisplayLayout displayLayout, ShellExecutor shellExecutor, TaskStackListenerImpl taskStackListenerImpl, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellInit shellInit) {
        OneHandedSettingsUtil oneHandedSettingsUtil = new OneHandedSettingsUtil();
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil = new OneHandedAccessibilityUtil();
        oneHandedAccessibilityUtil.mAccessibilityManager = AccessibilityManager.getInstance(context);
        oneHandedAccessibilityUtil.mPackageName = context.getPackageName();
        oneHandedAccessibilityUtil.mStartOneHandedDescription = context.getResources().getString(R.string.accessibility_action_start_one_handed);
        oneHandedAccessibilityUtil.mStopOneHandedDescription = context.getResources().getString(R.string.accessibility_action_stop_one_handed);
        VarHandle.storeStoreFence();
        OneHandedTimeoutHandler oneHandedTimeoutHandler = new OneHandedTimeoutHandler();
        oneHandedTimeoutHandler.mTimeout = 8;
        oneHandedTimeoutHandler.mTimeoutMs = TimeUnit.SECONDS.toMillis(8);
        OneHandedTimeoutHandler$$ExternalSyntheticLambda0 oneHandedTimeoutHandler$$ExternalSyntheticLambda0 = new OneHandedTimeoutHandler$$ExternalSyntheticLambda0();
        oneHandedTimeoutHandler$$ExternalSyntheticLambda0.f$0 = oneHandedTimeoutHandler;
        VarHandle.storeStoreFence();
        oneHandedTimeoutHandler.mTimeoutRunnable = oneHandedTimeoutHandler$$ExternalSyntheticLambda0;
        oneHandedTimeoutHandler.mListeners = new ArrayList();
        oneHandedTimeoutHandler.mMainExecutor = shellExecutor;
        VarHandle.storeStoreFence();
        OneHandedState oneHandedState = new OneHandedState();
        oneHandedState.mStateChangeListeners = new ArrayList();
        OneHandedState.sCurrentState = 0;
        BackgroundWindowManager backgroundWindowManager = new BackgroundWindowManager(context.getResources().getConfiguration(), null, null);
        backgroundWindowManager.mContext = context;
        backgroundWindowManager.mTransactionFactory = new MarqueeSpacing$Companion$$ExternalSyntheticLambda0();
        VarHandle.storeStoreFence();
        OneHandedTutorialHandler oneHandedTutorialHandler = new OneHandedTutorialHandler();
        oneHandedTutorialHandler.mContext = context;
        oneHandedTutorialHandler.mWindowManager = windowManager;
        oneHandedTutorialHandler.mBackgroundWindowManager = backgroundWindowManager;
        oneHandedTutorialHandler.mTutorialHeightRatio = context.getResources().getFraction(R.fraction.config_one_handed_offset, 1, 1);
        oneHandedTutorialHandler.mAlphaAnimationDurationMs = context.getResources().getInteger(R.integer.config_one_handed_translate_animation_duration);
        VarHandle.storeStoreFence();
        OneHandedAnimationController oneHandedAnimationController = new OneHandedAnimationController();
        oneHandedAnimationController.mAnimatorMap = new HashMap();
        OneHandedSurfaceTransactionHelper oneHandedSurfaceTransactionHelper = new OneHandedSurfaceTransactionHelper();
        Resources resources = context.getResources();
        float dimension = resources.getDimension(android.R.dimen.seekbar_track_background_height_material);
        oneHandedSurfaceTransactionHelper.mCornerRadiusAdjustment = dimension;
        oneHandedSurfaceTransactionHelper.mCornerRadius = resources.getDimension(android.R.dimen.seekbar_thumb_exclusion_max_size) - dimension;
        oneHandedSurfaceTransactionHelper.mEnableCornerRadius = resources.getBoolean(R.bool.config_one_handed_enable_round_corner);
        VarHandle.storeStoreFence();
        oneHandedAnimationController.mSurfaceTransactionHelper = oneHandedSurfaceTransactionHelper;
        oneHandedAnimationController.mInterpolator = new OneHandedAnimationController.OneHandedInterpolator();
        VarHandle.storeStoreFence();
        OneHandedTouchHandler oneHandedTouchHandler = new OneHandedTouchHandler();
        oneHandedTouchHandler.mLastUpdatedBounds = new Rect();
        oneHandedTouchHandler.mTimeoutHandler = oneHandedTimeoutHandler;
        oneHandedTouchHandler.mMainExecutor = shellExecutor;
        oneHandedTouchHandler.updateIsEnabled();
        VarHandle.storeStoreFence();
        OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = new OneHandedDisplayAreaOrganizer(shellExecutor);
        oneHandedDisplayAreaOrganizer.mDisplayLayout = new DisplayLayout();
        oneHandedDisplayAreaOrganizer.mLastVisualDisplayBounds = new Rect();
        oneHandedDisplayAreaOrganizer.mDefaultDisplayBounds = new Rect();
        oneHandedDisplayAreaOrganizer.mLastVisualOffset = 0.0f;
        oneHandedDisplayAreaOrganizer.mDisplayAreaTokenMap = new ArrayMap();
        oneHandedDisplayAreaOrganizer.mTransitionCallbacks = new ArrayList();
        OneHandedDisplayAreaOrganizer.AnonymousClass1 anonymousClass1 = new OneHandedDisplayAreaOrganizer.AnonymousClass1();
        anonymousClass1.this$0 = oneHandedDisplayAreaOrganizer;
        VarHandle.storeStoreFence();
        oneHandedDisplayAreaOrganizer.mOneHandedAnimationCallback = anonymousClass1;
        oneHandedDisplayAreaOrganizer.mContext = context;
        oneHandedDisplayAreaOrganizer.mHandler = handler;
        oneHandedDisplayAreaOrganizer.setDisplayLayout(displayLayout);
        oneHandedDisplayAreaOrganizer.mAnimationController = oneHandedAnimationController;
        oneHandedDisplayAreaOrganizer.mJankMonitor = interactionJankMonitor;
        oneHandedDisplayAreaOrganizer.mEnterExitAnimationDurationMs = SystemProperties.getInt("persist.debug.one_handed_translate_animation_duration", context.getResources().getInteger(R.integer.config_one_handed_translate_animation_duration));
        oneHandedDisplayAreaOrganizer.mSurfaceControlTransactionFactory = new MarqueeSpacing$Companion$$ExternalSyntheticLambda0();
        oneHandedDisplayAreaOrganizer.mTutorialHandler = oneHandedTutorialHandler;
        VarHandle.storeStoreFence();
        OneHandedUiEventLogger oneHandedUiEventLogger = new OneHandedUiEventLogger();
        oneHandedUiEventLogger.mUiEventLogger = uiEventLogger;
        VarHandle.storeStoreFence();
        return new OneHandedController(context, shellInit, shellCommandHandler, shellController, displayController, oneHandedDisplayAreaOrganizer, oneHandedTouchHandler, oneHandedTutorialHandler, oneHandedSettingsUtil, oneHandedAccessibilityUtil, oneHandedTimeoutHandler, oneHandedState, oneHandedUiEventLogger, taskStackListenerImpl, shellExecutor, handler);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public final boolean isInitialized() {
        if (this.mDisplayAreaOrganizer != null && this.mDisplayController != null && this.mOneHandedSettingsUtil != null) {
            return true;
        }
        Slog.w("OneHandedController", "Components may not initialized yet!");
        return false;
    }

    public boolean isLockedDisabled() {
        return this.mLockedDisabled;
    }

    public boolean isOneHandedEnabled() {
        return this.mIsOneHandedEnabled;
    }

    public boolean isShortcutEnabled() {
        return this.mIsShortcutEnabled;
    }

    public boolean isSwipeToNotificationEnabled() {
        return this.mIsSwipeToNotificationEnabled;
    }

    public void notifyExpandNotification() {
        if (this.mEventCallback != null) {
            OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda7 = new OneHandedController$$ExternalSyntheticLambda7(3);
            oneHandedController$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) this.mMainExecutor).execute(oneHandedController$$ExternalSyntheticLambda7);
        }
    }

    public void notifyShortcutStateChanged(int i) {
        if (isShortcutEnabled()) {
            ContentResolver contentResolver = this.mContext.getContentResolver();
            int i2 = i == 2 ? 1 : 0;
            int i3 = this.mUserId;
            this.mOneHandedSettingsUtil.getClass();
            Settings.Secure.putIntForUser(contentResolver, "one_handed_mode_activated", i2, i3);
        }
    }

    public void onActivatedActionChanged() {
        if (!isShortcutEnabled()) {
            Slog.w("OneHandedController", "Shortcut not enabled, skip onActivatedActionChanged()");
            return;
        }
        boolean zIsOneHandedEnabled = isOneHandedEnabled();
        OneHandedSettingsUtil oneHandedSettingsUtil = this.mOneHandedSettingsUtil;
        if (!zIsOneHandedEnabled) {
            ContentResolver contentResolver = this.mContext.getContentResolver();
            int i = this.mUserId;
            oneHandedSettingsUtil.getClass();
            Slog.d("OneHandedController", "Auto enabled One-handed mode by shortcut trigger, success=" + Settings.Secure.putIntForUser(contentResolver, "one_handed_mode_enabled", 1, i));
        }
        if (isSwipeToNotificationEnabled()) {
            notifyExpandNotification();
            return;
        }
        this.mState.getClass();
        boolean z = OneHandedState.sCurrentState == 2;
        ContentResolver contentResolver2 = this.mContext.getContentResolver();
        int i2 = this.mUserId;
        oneHandedSettingsUtil.getClass();
        boolean z2 = Settings.Secure.getIntForUser(contentResolver2, "one_handed_mode_activated", 0, i2) == 1;
        if (z ^ z2) {
            if (z2) {
                startOneHanded();
            } else {
                stopOneHanded();
            }
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onConfigurationChanged(Configuration configuration) {
        OneHandedTutorialHandler oneHandedTutorialHandler = this.mTutorialHandler;
        if (oneHandedTutorialHandler == null) {
            return;
        }
        BackgroundWindowManager backgroundWindowManager = oneHandedTutorialHandler.mBackgroundWindowManager;
        if (!this.mIsOneHandedEnabled || configuration.orientation == 2) {
            return;
        }
        int i = backgroundWindowManager.mCurrentState;
        if (i == 1 || i == 2) {
            backgroundWindowManager.updateThemeOnly();
        }
        oneHandedTutorialHandler.removeTutorialFromWindowManager();
        int i2 = oneHandedTutorialHandler.mCurrentState;
        if (i2 == 1 || i2 == 2) {
            oneHandedTutorialHandler.createViewAndAttachToWindow(oneHandedTutorialHandler.mContext);
            ViewGroup viewGroup = oneHandedTutorialHandler.mTargetViewContainer;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(backgroundWindowManager.getThemeColorForBackground());
            }
            oneHandedTutorialHandler.updateThemeColor();
            oneHandedTutorialHandler.checkTransitionEnd();
        }
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (isInitialized()) {
            ContentResolver contentResolver = this.mContext.getContentResolver();
            int i4 = this.mUserId;
            this.mOneHandedSettingsUtil.getClass();
            if (!OneHandedSettingsUtil.getSettingsOneHandedModeEnabled(contentResolver, i4) || OneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(this.mContext.getContentResolver(), this.mUserId)) {
                return;
            }
            this.mState.getClass();
            if (OneHandedState.sCurrentState == 2) {
                this.mOneHandedUiEventLogger.writeEvent(4);
            }
            Context context = this.mContext;
            OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.mDisplayAreaOrganizer;
            DisplayLayout displayLayout = oneHandedDisplayAreaOrganizer.mDisplayLayout;
            if (displayLayout.mRotation == i3) {
                return;
            }
            displayLayout.rotateTo(i3, context.getResources());
            oneHandedDisplayAreaOrganizer.updateDisplayBounds();
            oneHandedDisplayAreaOrganizer.finishOffset(0, 2);
        }
    }

    public void onEnabledSettingChanged() {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        int i = this.mUserId;
        this.mOneHandedSettingsUtil.getClass();
        boolean settingsOneHandedModeEnabled = OneHandedSettingsUtil.getSettingsOneHandedModeEnabled(contentResolver, i);
        this.mOneHandedUiEventLogger.writeEvent(settingsOneHandedModeEnabled ? 8 : 9);
        this.mIsOneHandedEnabled = settingsOneHandedModeEnabled;
        updateOneHandedEnabled();
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        this.mKeyguardShowing = z;
        stopOneHanded();
    }

    public final void onShortcutEnabledChanged() {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        int i = this.mUserId;
        this.mOneHandedSettingsUtil.getClass();
        String str = OneHandedSettingsUtil.ONE_HANDED_MODE_TARGET_NAME;
        String stringForUser = Settings.Secure.getStringForUser(contentResolver, "accessibility_button_targets", i);
        boolean z = true;
        if (TextUtils.isEmpty(stringForUser) || !stringForUser.contains(str)) {
            String stringForUser2 = Settings.Secure.getStringForUser(contentResolver, "accessibility_shortcut_target_service", i);
            if (TextUtils.isEmpty(stringForUser2) || !stringForUser2.contains(str)) {
                z = false;
            }
        }
        this.mIsShortcutEnabled = z;
        this.mOneHandedUiEventLogger.writeEvent(z ? 20 : 21);
    }

    public void onSwipeToNotificationEnabledChanged() {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        int i = this.mUserId;
        this.mOneHandedSettingsUtil.getClass();
        boolean settingsSwipeToNotificationEnabled = OneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(contentResolver, i);
        this.mIsSwipeToNotificationEnabled = settingsSwipeToNotificationEnabled;
        this.mState.getClass();
        notifyShortcutStateChanged(OneHandedState.sCurrentState);
        this.mOneHandedUiEventLogger.writeEvent(settingsSwipeToNotificationEnabled ? 18 : 19);
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        this.mOneHandedSettingsUtil.getClass();
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.mEnabledObserver);
        }
        ContentResolver contentResolver2 = this.mContext.getContentResolver();
        if (contentResolver2 != null) {
            contentResolver2.unregisterContentObserver(this.mSwipeToNotificationEnabledObserver);
        }
        ContentResolver contentResolver3 = this.mContext.getContentResolver();
        if (contentResolver3 != null) {
            contentResolver3.unregisterContentObserver(this.mShortcutEnabledObserver);
        }
        this.mUserId = i;
        registerSettingObservers(i);
        updateSettings();
        updateOneHandedEnabled();
    }

    public final void registerSettingObservers(int i) {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        this.mOneHandedSettingsUtil.getClass();
        OneHandedSettingsUtil.registerSettingsKeyObserver("one_handed_mode_activated", contentResolver, this.mActivatedObserver, i);
        OneHandedSettingsUtil.registerSettingsKeyObserver("one_handed_mode_enabled", this.mContext.getContentResolver(), this.mEnabledObserver, i);
        OneHandedSettingsUtil.registerSettingsKeyObserver("swipe_bottom_to_notification_enabled", this.mContext.getContentResolver(), this.mSwipeToNotificationEnabledObserver, i);
        ContentResolver contentResolver2 = this.mContext.getContentResolver();
        AnonymousClass5 anonymousClass5 = this.mShortcutEnabledObserver;
        OneHandedSettingsUtil.registerSettingsKeyObserver("accessibility_button_targets", contentResolver2, anonymousClass5, i);
        OneHandedSettingsUtil.registerSettingsKeyObserver("accessibility_shortcut_target_service", this.mContext.getContentResolver(), anonymousClass5, i);
    }

    public void setLockedDisabled(boolean z, boolean z2) {
        if (z2 == (this.mIsOneHandedEnabled || this.mIsSwipeToNotificationEnabled)) {
            return;
        }
        this.mLockedDisabled = z && !z2;
    }

    public void startOneHanded() {
        if (isLockedDisabled() || this.mKeyguardShowing) {
            Slog.d("OneHandedController", "Temporary lock disabled");
            return;
        }
        OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.mDisplayAreaOrganizer;
        int i = 1;
        if (!oneHandedDisplayAreaOrganizer.mIsReady) {
            OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda7 = new OneHandedController$$ExternalSyntheticLambda7(i);
            oneHandedController$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) this.mMainExecutor).executeDelayed(oneHandedController$$ExternalSyntheticLambda7, 10L);
            return;
        }
        OneHandedState oneHandedState = this.mState;
        oneHandedState.getClass();
        int i2 = OneHandedState.sCurrentState;
        if (i2 == 1 || i2 == 3 || i2 == 2) {
            return;
        }
        DisplayLayout displayLayout = oneHandedDisplayAreaOrganizer.mDisplayLayout;
        if (displayLayout.mWidth > displayLayout.mHeight) {
            Slog.w("OneHandedController", "One handed mode only support portrait mode");
            return;
        }
        oneHandedState.setState(1);
        int iRound = Math.round(oneHandedDisplayAreaOrganizer.mDisplayLayout.mHeight * this.mOffSetFraction);
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil = this.mOneHandedAccessibilityUtil;
        oneHandedAccessibilityUtil.announcementForScreenReader(oneHandedAccessibilityUtil.mStartOneHandedDescription);
        oneHandedDisplayAreaOrganizer.scheduleOffset(iRound);
        this.mTimeoutHandler.resetTimer();
        this.mOneHandedUiEventLogger.writeEvent(0);
    }

    public void stopOneHanded() {
        stopOneHanded(1);
    }

    public void updateDisplayLayout(int i) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        if (displayLayout == null) {
            Slog.w("OneHandedController", "Failed to get new DisplayLayout.");
            return;
        }
        this.mDisplayAreaOrganizer.setDisplayLayout(displayLayout);
        OneHandedTutorialHandler oneHandedTutorialHandler = this.mTutorialHandler;
        oneHandedTutorialHandler.getClass();
        oneHandedTutorialHandler.mDisplayBounds = new Rect(0, 0, displayLayout.mWidth, displayLayout.mHeight);
        int iRound = Math.round(r0.height() * oneHandedTutorialHandler.mTutorialHeightRatio);
        oneHandedTutorialHandler.mTutorialAreaHeight = iRound;
        oneHandedTutorialHandler.mAlphaTransitionStart = iRound * 0.6f;
        BackgroundWindowManager backgroundWindowManager = oneHandedTutorialHandler.mBackgroundWindowManager;
        backgroundWindowManager.getClass();
        backgroundWindowManager.mDisplayBounds = new Rect(0, 0, displayLayout.mWidth, displayLayout.mHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateOneHandedEnabled() {
        /*
            r4 = this;
            com.android.wm.shell.onehanded.OneHandedState r0 = r4.mState
            r0.getClass()
            int r1 = com.android.wm.shell.onehanded.OneHandedState.sCurrentState
            r2 = 1
            r3 = 2
            if (r1 == r2) goto L12
            r0.getClass()
            int r1 = com.android.wm.shell.onehanded.OneHandedState.sCurrentState
            if (r1 != r3) goto L23
        L12:
            com.android.wm.shell.onehanded.OneHandedController$$ExternalSyntheticLambda7 r1 = new com.android.wm.shell.onehanded.OneHandedController$$ExternalSyntheticLambda7
            r1.<init>(r3)
            r1.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.wm.shell.common.ShellExecutor r2 = r4.mMainExecutor
            com.android.wm.shell.common.HandlerExecutor r2 = (com.android.wm.shell.common.HandlerExecutor) r2
            r2.execute(r1)
        L23:
            boolean r1 = r4.isOneHandedEnabled()
            if (r1 == 0) goto L37
            boolean r1 = r4.isSwipeToNotificationEnabled()
            if (r1 != 0) goto L37
            r0.getClass()
            int r0 = com.android.wm.shell.onehanded.OneHandedState.sCurrentState
            r4.notifyShortcutStateChanged(r0)
        L37:
            boolean r0 = r4.mIsOneHandedEnabled
            com.android.wm.shell.onehanded.OneHandedTouchHandler r1 = r4.mTouchHandler
            r1.mIsEnabled = r0
            r1.updateIsEnabled()
            boolean r0 = r4.mIsOneHandedEnabled
            com.android.wm.shell.onehanded.OneHandedDisplayAreaOrganizer r4 = r4.mDisplayAreaOrganizer
            if (r0 != 0) goto L4a
            r4.unregisterOrganizer()
            return
        L4a:
            android.util.ArrayMap r0 = r4.getDisplayAreaTokenMap()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L58
            r0 = 3
            r4.registerOrganizer(r0)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.onehanded.OneHandedController.updateOneHandedEnabled():void");
    }

    public final void updateSettings() {
        boolean zIsEmpty;
        boolean zIsEmpty2;
        OneHandedSettingsUtil oneHandedSettingsUtil = this.mOneHandedSettingsUtil;
        ContentResolver contentResolver = this.mContext.getContentResolver();
        int i = this.mUserId;
        oneHandedSettingsUtil.getClass();
        this.mIsOneHandedEnabled = OneHandedSettingsUtil.getSettingsOneHandedModeEnabled(contentResolver, i);
        updateOneHandedEnabled();
        OneHandedTimeoutHandler oneHandedTimeoutHandler = this.mTimeoutHandler;
        OneHandedSettingsUtil oneHandedSettingsUtil2 = this.mOneHandedSettingsUtil;
        ContentResolver contentResolver2 = this.mContext.getContentResolver();
        int i2 = this.mUserId;
        oneHandedSettingsUtil2.getClass();
        int intForUser = Settings.Secure.getIntForUser(contentResolver2, "one_handed_mode_timeout", 8, i2);
        oneHandedTimeoutHandler.mTimeout = intForUser;
        oneHandedTimeoutHandler.mTimeoutMs = TimeUnit.SECONDS.toMillis(intForUser);
        oneHandedTimeoutHandler.resetTimer();
        OneHandedSettingsUtil oneHandedSettingsUtil3 = this.mOneHandedSettingsUtil;
        ContentResolver contentResolver3 = this.mContext.getContentResolver();
        int i3 = this.mUserId;
        oneHandedSettingsUtil3.getClass();
        boolean z = Settings.Secure.getIntForUser(contentResolver3, "taps_app_to_exit", 1, i3) == 1;
        if (z) {
            this.mTaskStackListener.addListener(this.mTaskStackListenerCallback);
        } else {
            TaskStackListenerImpl taskStackListenerImpl = this.mTaskStackListener;
            AnonymousClass4 anonymousClass4 = this.mTaskStackListenerCallback;
            synchronized (taskStackListenerImpl.mTaskStackListeners) {
                zIsEmpty = taskStackListenerImpl.mTaskStackListeners.isEmpty();
                taskStackListenerImpl.mTaskStackListeners.remove(anonymousClass4);
                zIsEmpty2 = taskStackListenerImpl.mTaskStackListeners.isEmpty();
            }
            if (!zIsEmpty && zIsEmpty2) {
                try {
                    taskStackListenerImpl.mActivityTaskManager.unregisterTaskStackListener(taskStackListenerImpl);
                } catch (Exception e) {
                    Log.w("TaskStackListenerImpl", "Failed to call unregisterTaskStackListener", e);
                }
            }
        }
        this.mTaskChangeToExit = z;
        OneHandedSettingsUtil oneHandedSettingsUtil4 = this.mOneHandedSettingsUtil;
        ContentResolver contentResolver4 = this.mContext.getContentResolver();
        int i4 = this.mUserId;
        oneHandedSettingsUtil4.getClass();
        this.mIsSwipeToNotificationEnabled = OneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(contentResolver4, i4);
        onShortcutEnabledChanged();
    }

    public final void stopOneHanded(int i) {
        OneHandedState oneHandedState = this.mState;
        oneHandedState.getClass();
        int i2 = OneHandedState.sCurrentState;
        if (i2 == 1 || i2 == 3 || i2 == 0) {
            return;
        }
        oneHandedState.setState(3);
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil = this.mOneHandedAccessibilityUtil;
        oneHandedAccessibilityUtil.announcementForScreenReader(oneHandedAccessibilityUtil.mStopOneHandedDescription);
        this.mDisplayAreaOrganizer.scheduleOffset(0);
        OneHandedTimeoutHandler oneHandedTimeoutHandler = this.mTimeoutHandler;
        ((HandlerExecutor) oneHandedTimeoutHandler.mMainExecutor).removeCallbacks(oneHandedTimeoutHandler.mTimeoutRunnable);
        this.mOneHandedUiEventLogger.writeEvent(i);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IOneHandedImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public OneHandedController mController;

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.onehanded.IOneHanded");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.onehanded.IOneHanded");
                return true;
            }
            if (i == 2) {
                final int i3 = 0;
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(this.mController, "startOneHanded", new Consumer() { // from class: com.android.wm.shell.onehanded.OneHandedController$IOneHandedImpl$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        OneHandedController oneHandedController = (OneHandedController) obj;
                        switch (i3) {
                            case 0:
                                oneHandedController.startOneHanded();
                                break;
                            default:
                                oneHandedController.stopOneHanded();
                                break;
                        }
                    }
                }, false);
                return true;
            }
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            final int i4 = 1;
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(this.mController, "stopOneHanded", new Consumer() { // from class: com.android.wm.shell.onehanded.OneHandedController$IOneHandedImpl$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    OneHandedController oneHandedController = (OneHandedController) obj;
                    switch (i4) {
                        case 0:
                            oneHandedController.startOneHanded();
                            break;
                        default:
                            oneHandedController.stopOneHanded();
                            break;
                    }
                }
            }, false);
            return true;
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
