package com.android.systemui.accessibility;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Size;
import android.util.SparseArray;
import android.view.Display;
import android.view.IWindowManager;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import com.android.internal.accessibility.util.AccessibilityUtils;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.CoreStartable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.accessibility.MagnificationSettingsController;
import com.android.systemui.accessibility.WindowMagnificationController;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MagnificationImpl implements CommandQueue.Callbacks, CoreStartable {
    public final AccessibilityLogger mA11yLogger;
    public final AccessibilityManager mAccessibilityManager;
    public final CommandQueue mCommandQueue;
    public final DisplayTracker mDisplayTracker;
    DisplayIdIndexSupplier mFullscreenMagnificationControllerSupplier;
    public final AnonymousClass1 mHandler;
    public final LauncherProxyService mLauncherProxyService;
    public MagnificationConnectionImpl mMagnificationConnectionImpl;
    final MagnificationSettingsController.Callback mMagnificationSettingsControllerCallback;
    DisplayIdIndexSupplier mMagnificationSettingsSupplier;
    public final ModeSwitchesController mModeSwitchesController;
    public final SysUiState mSysUiState;
    SparseArray mUsersScales;
    DisplayIdIndexSupplier mWindowMagnificationControllerSupplier;
    final WindowMagnifierCallback mWindowMagnifierCallback;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.MagnificationImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ MagnificationImpl this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onConnectionChanged(boolean z) {
            if (z) {
                MagnificationImpl magnificationImpl = this.this$0;
                DisplayIdIndexSupplier displayIdIndexSupplier = magnificationImpl.mWindowMagnificationControllerSupplier;
                magnificationImpl.mDisplayTracker.getClass();
                WindowMagnificationController windowMagnificationController = (WindowMagnificationController) displayIdIndexSupplier.mSparseArray.get(0);
                if (windowMagnificationController != null) {
                    windowMagnificationController.updateSysUIState(true);
                } else {
                    ((SysUiStateImpl) magnificationImpl.mSysUiState.setFlag(524288L, false)).commitUpdate();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.MagnificationImpl$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements WindowMagnifierCallback, MagnificationSettingsController.Callback {
        public /* synthetic */ MagnificationImpl this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FullscreenMagnificationControllerSupplier extends DisplayIdIndexSupplier {
        public Context mContext;
        public DisplayManager mDisplayManager;
        public Executor mExecutor;
        public AnonymousClass1 mHandler;
        public IWindowManager mIWindowManager;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2032, null);
            MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 = new MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0(1);
            magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            AnonymousClass1 anonymousClass1 = this.mHandler;
            Executor executor = this.mExecutor;
            DisplayManager displayManager = this.mDisplayManager;
            AccessibilityManager accessibilityManager = (AccessibilityManager) contextCreateWindowContext.getSystemService(AccessibilityManager.class);
            ((WindowManagerProviderImpl) this.mWindowManagerProvider).getClass();
            return new FullscreenMagnificationController(contextCreateWindowContext, anonymousClass1, executor, displayManager, accessibilityManager, WindowManagerUtils.getWindowManager(contextCreateWindowContext), this.mIWindowManager, magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0, new SurfaceControl.Transaction());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsSupplier extends DisplayIdIndexSupplier {
        public Context mContext;
        public SecureSettings mSecureSettings;
        public AnonymousClass3 mSettingsControllerCallback;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2032, null);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            return new MagnificationSettingsController(contextCreateWindowContext, new SfVsyncFrameCallbackProvider(), this.mSettingsControllerCallback, this.mSecureSettings, this.mWindowManagerProvider, null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WindowMagnificationControllerSupplier extends DisplayIdIndexSupplier {
        public Context mContext;
        public AnonymousClass1 mHandler;
        public InputManager mInputManager;
        public SecureSettings mSecureSettings;
        public SysUiState mSysUiState;
        public AnonymousClass3 mWindowMagnifierCallback;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2032, null);
            ((WindowManagerProviderImpl) this.mWindowManagerProvider).getClass();
            WindowManager windowManager = WindowManagerUtils.getWindowManager(contextCreateWindowContext);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            int i = 0;
            MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 = new MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0(0);
            magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            AnonymousClass1 anonymousClass1 = this.mHandler;
            Resources resources = contextCreateWindowContext.getResources();
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(resources.getInteger(android.R.integer.config_longAnimTime));
            valueAnimator.setInterpolator(new AccelerateInterpolator(2.5f));
            int i2 = 2;
            valueAnimator.setFloatValues(0.0f, 1.0f);
            WindowMagnificationAnimationController windowMagnificationAnimationController = new WindowMagnificationAnimationController(contextCreateWindowContext, valueAnimator);
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            AnonymousClass3 anonymousClass3 = this.mWindowMagnifierCallback;
            SysUiState sysUiState = this.mSysUiState;
            SecureSettings secureSettings = this.mSecureSettings;
            InputManager inputManager = this.mInputManager;
            WindowMagnificationController windowMagnificationController = new WindowMagnificationController();
            SparseArray sparseArray = new SparseArray();
            windowMagnificationController.mMagnificationSizeScaleOptions = sparseArray;
            windowMagnificationController.mSettingsButtonIndex = 2;
            windowMagnificationController.mMagnificationFrame = new Rect();
            windowMagnificationController.mTmpRect = new Rect();
            windowMagnificationController.mMirrorViewBounds = new Rect();
            windowMagnificationController.mSourceBounds = new Rect();
            windowMagnificationController.mMagnificationFrameOffsetX = 0;
            windowMagnificationController.mMagnificationFrameOffsetY = 0;
            windowMagnificationController.mMagnificationFrameBoundary = new Rect();
            windowMagnificationController.mSystemGestureTop = -1;
            windowMagnificationController.mAllowDiagonalScrolling = false;
            windowMagnificationController.mAllowMagnifyTyping = false;
            windowMagnificationController.mAllowMagnifyKeyboard = false;
            windowMagnificationController.mEditSizeEnable = false;
            windowMagnificationController.mSettingsPanelVisibility = false;
            windowMagnificationController.mIsMouseOrKeyboardConnected = false;
            WindowMagnificationController.AnonymousClass1 anonymousClass12 = new WindowMagnificationController.AnonymousClass1();
            anonymousClass12.this$0 = windowMagnificationController;
            VarHandle.storeStoreFence();
            windowMagnificationController.mInputDeviceListener = anonymousClass12;
            windowMagnificationController.mContext = contextCreateWindowContext;
            windowMagnificationController.mHandler = anonymousClass1;
            windowMagnificationController.mAnimationController = windowMagnificationAnimationController;
            WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda0 = new WindowMagnificationController$$ExternalSyntheticLambda0(i);
            windowMagnificationController$$ExternalSyntheticLambda0.f$0 = windowMagnificationController;
            VarHandle.storeStoreFence();
            windowMagnificationAnimationController.mOnAnimationEndRunnable = windowMagnificationController$$ExternalSyntheticLambda0;
            windowMagnificationAnimationController.mController = windowMagnificationController;
            windowMagnificationController.mWindowMagnifierCallback = anonymousClass3;
            windowMagnificationController.mSysUiState = sysUiState;
            windowMagnificationController.mScvhSupplier = magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0;
            windowMagnificationController.mConfiguration = new Configuration(contextCreateWindowContext.getResources().getConfiguration());
            WindowMagnificationFrameSizePrefs windowMagnificationFrameSizePrefs = new WindowMagnificationFrameSizePrefs();
            windowMagnificationFrameSizePrefs.mContext = contextCreateWindowContext;
            windowMagnificationFrameSizePrefs.mWindowMagnificationSizePreferences = contextCreateWindowContext.getSharedPreferences("window_magnification_preferences", 0);
            windowMagnificationController.mWindowMagnificationFrameSizePrefs = windowMagnificationFrameSizePrefs;
            windowMagnificationController.mInputManager = inputManager;
            Display display2 = contextCreateWindowContext.getDisplay();
            windowMagnificationController.mDisplayId = contextCreateWindowContext.getDisplayId();
            windowMagnificationController.mRotation = display2.getRotation();
            windowMagnificationController.mWm = windowManager;
            Rect rect = new Rect(windowManager.getCurrentWindowMetrics().getBounds());
            windowMagnificationController.mWindowBounds = rect;
            Resources resources2 = contextCreateWindowContext.getResources();
            windowMagnificationController.mResources = resources2;
            float integer = resources2.getInteger(R.integer.magnification_default_scale);
            SecureSettingsImpl secureSettingsImpl = (SecureSettingsImpl) secureSettings;
            String stringForUser = secureSettingsImpl.getStringForUser(-2, "accessibility_display_magnification_scale");
            if (stringForUser != null) {
                try {
                    integer = Float.parseFloat(stringForUser);
                } catch (NumberFormatException unused) {
                }
            }
            windowMagnificationController.mScale = integer;
            int i3 = 1;
            windowMagnificationController.mAllowDiagonalScrolling = secureSettingsImpl.getIntForUser(1, "accessibility_allow_diagonal_scrolling", -2) == 1;
            windowMagnificationController.mAllowMagnifyTyping = secureSettingsImpl.getIntForUser(1, "accessibility_magnification_follow_typing_enabled", -2) == 1;
            windowMagnificationController.mAllowMagnifyKeyboard = secureSettingsImpl.getIntForUser(AccessibilityUtils.getMagnificationMagnifyKeyboardDefaultValue(contextCreateWindowContext), "accessibility_magnification_magnify_nav_and_ime", -2) == 1;
            sparseArray.clear();
            sparseArray.put(1, Float.valueOf(1.4f));
            sparseArray.put(2, Float.valueOf(1.8f));
            sparseArray.put(3, Float.valueOf(2.5f));
            windowMagnificationController.mBounceEffectDuration = resources2.getInteger(android.R.integer.config_shortAnimTime);
            windowMagnificationController.updateDimensions();
            Size sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible = windowMagnificationController.restoreMagnificationWindowFrameIndexAndSizeIfPossible();
            windowMagnificationController.setMagnificationFrame(sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible.getWidth(), sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible.getHeight(), rect.width() / 2, rect.height() / 2);
            windowMagnificationController.computeBounceAnimationScale();
            windowMagnificationController.mTransaction = transaction;
            windowMagnificationController.mGestureDetector = new MagnificationGestureDetector(contextCreateWindowContext, anonymousClass1, windowMagnificationController);
            WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda02 = new WindowMagnificationController$$ExternalSyntheticLambda0(i3);
            windowMagnificationController$$ExternalSyntheticLambda02.f$0 = windowMagnificationController;
            VarHandle.storeStoreFence();
            windowMagnificationController.mWindowInsetChangeRunnable = windowMagnificationController$$ExternalSyntheticLambda02;
            windowMagnificationController$$ExternalSyntheticLambda02.run();
            WindowMagnificationController.AnonymousClass2 anonymousClass2 = new WindowMagnificationController.AnonymousClass2();
            anonymousClass2.this$0 = windowMagnificationController;
            anonymousClass2.mPreviousBounds = new Rect();
            VarHandle.storeStoreFence();
            windowMagnificationController.mMirrorViewRunnable = anonymousClass2;
            WindowMagnificationController$$ExternalSyntheticLambda2 windowMagnificationController$$ExternalSyntheticLambda2 = new WindowMagnificationController$$ExternalSyntheticLambda2(i);
            windowMagnificationController$$ExternalSyntheticLambda2.f$0 = windowMagnificationController;
            VarHandle.storeStoreFence();
            windowMagnificationController.mMirrorSurfaceViewLayoutChangeListener = windowMagnificationController$$ExternalSyntheticLambda2;
            WindowMagnificationController$$ExternalSyntheticLambda2 windowMagnificationController$$ExternalSyntheticLambda22 = new WindowMagnificationController$$ExternalSyntheticLambda2(i3);
            windowMagnificationController$$ExternalSyntheticLambda22.f$0 = windowMagnificationController;
            VarHandle.storeStoreFence();
            windowMagnificationController.mMirrorViewLayoutChangeListener = windowMagnificationController$$ExternalSyntheticLambda22;
            WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda03 = new WindowMagnificationController$$ExternalSyntheticLambda0(i2);
            windowMagnificationController$$ExternalSyntheticLambda03.f$0 = windowMagnificationController;
            VarHandle.storeStoreFence();
            windowMagnificationController.mUpdateStateDescriptionRunnable = windowMagnificationController$$ExternalSyntheticLambda03;
            VarHandle.storeStoreFence();
            return windowMagnificationController;
        }
    }

    public MagnificationImpl(Context context, Handler handler, Executor executor, CommandQueue commandQueue, ModeSwitchesController modeSwitchesController, SysUiState sysUiState, LauncherProxyService launcherProxyService, SecureSettings secureSettings, DisplayTracker displayTracker, DisplayManager displayManager, AccessibilityLogger accessibilityLogger, IWindowManager iWindowManager, AccessibilityManager accessibilityManager, WindowManagerProvider windowManagerProvider, InputManager inputManager) {
        this(context, handler.getLooper(), executor, commandQueue, modeSwitchesController, sysUiState, launcherProxyService, secureSettings, displayTracker, displayManager, accessibilityLogger, iWindowManager, accessibilityManager, windowManagerProvider, inputManager);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Magnification");
        DisplayIdIndexSupplier displayIdIndexSupplier = this.mWindowMagnificationControllerSupplier;
        MagnificationImpl$$ExternalSyntheticLambda2 magnificationImpl$$ExternalSyntheticLambda2 = new MagnificationImpl$$ExternalSyntheticLambda2();
        magnificationImpl$$ExternalSyntheticLambda2.f$0 = printWriter;
        VarHandle.storeStoreFence();
        for (int i = 0; i < displayIdIndexSupplier.mSparseArray.size(); i++) {
            magnificationImpl$$ExternalSyntheticLambda2.accept(displayIdIndexSupplier.mSparseArray.valueAt(i));
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void requestMagnificationConnection(boolean z) {
        if (!z) {
            this.mAccessibilityManager.setMagnificationConnection(null);
            return;
        }
        if (this.mMagnificationConnectionImpl == null) {
            MagnificationConnectionImpl magnificationConnectionImpl = new MagnificationConnectionImpl();
            magnificationConnectionImpl.mMagnification = this;
            magnificationConnectionImpl.mHandler = this.mHandler;
            VarHandle.storeStoreFence();
            this.mMagnificationConnectionImpl = magnificationConnectionImpl;
        }
        this.mAccessibilityManager.setMagnificationConnection(this.mMagnificationConnectionImpl);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) anonymousClass2);
    }

    public final void toggleSettingsPanelVisibility(int i) {
        MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) this.mMagnificationSettingsSupplier.get(i);
        if (magnificationSettingsController != null) {
            if (!magnificationSettingsController.mWindowMagnificationSettings.mIsVisible) {
                magnificationSettingsController.onConfigurationChanged(magnificationSettingsController.mContext.getResources().getConfiguration());
                magnificationSettingsController.mContext.registerComponentCallbacks(magnificationSettingsController);
            }
            WindowMagnificationSettings windowMagnificationSettings = magnificationSettingsController.mWindowMagnificationSettings;
            if (windowMagnificationSettings.mIsVisible) {
                windowMagnificationSettings.hideSettingPanel(true);
            } else {
                windowMagnificationSettings.showSettingPanel(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.android.systemui.accessibility.MagnificationImpl$1] */
    public MagnificationImpl(Context context, Looper looper, Executor executor, CommandQueue commandQueue, ModeSwitchesController modeSwitchesController, SysUiState sysUiState, LauncherProxyService launcherProxyService, SecureSettings secureSettings, DisplayTracker displayTracker, DisplayManager displayManager, AccessibilityLogger accessibilityLogger, IWindowManager iWindowManager, AccessibilityManager accessibilityManager, WindowManagerProvider windowManagerProvider, InputManager inputManager) {
        this.mUsersScales = new SparseArray();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowMagnifierCallback = anonymousClass3;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMagnificationSettingsControllerCallback = anonymousClass32;
        ?? r4 = new Handler(looper) { // from class: com.android.systemui.accessibility.MagnificationImpl.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                MagnificationModeSwitch magnificationModeSwitch;
                if (message.what == 1) {
                    int i = message.arg1;
                    int i2 = message.arg2;
                    MagnificationImpl magnificationImpl = MagnificationImpl.this;
                    MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) magnificationImpl.mMagnificationSettingsSupplier.get(i);
                    if ((magnificationSettingsController != null ? magnificationSettingsController.mWindowMagnificationSettings.mIsVisible : false) || (magnificationModeSwitch = (MagnificationModeSwitch) magnificationImpl.mModeSwitchesController.mSwitchSupplier.get(i)) == null) {
                        return;
                    }
                    magnificationModeSwitch.showButton(i2, true);
                }
            }
        };
        this.mHandler = r4;
        this.mAccessibilityManager = accessibilityManager;
        this.mCommandQueue = commandQueue;
        this.mModeSwitchesController = modeSwitchesController;
        this.mSysUiState = sysUiState;
        this.mLauncherProxyService = launcherProxyService;
        this.mDisplayTracker = displayTracker;
        this.mA11yLogger = accessibilityLogger;
        WindowMagnificationControllerSupplier windowMagnificationControllerSupplier = new WindowMagnificationControllerSupplier(displayManager);
        windowMagnificationControllerSupplier.mContext = context;
        windowMagnificationControllerSupplier.mHandler = r4;
        windowMagnificationControllerSupplier.mWindowMagnifierCallback = anonymousClass3;
        windowMagnificationControllerSupplier.mSysUiState = sysUiState;
        windowMagnificationControllerSupplier.mSecureSettings = secureSettings;
        windowMagnificationControllerSupplier.mWindowManagerProvider = windowManagerProvider;
        windowMagnificationControllerSupplier.mInputManager = inputManager;
        VarHandle.storeStoreFence();
        this.mWindowMagnificationControllerSupplier = windowMagnificationControllerSupplier;
        FullscreenMagnificationControllerSupplier fullscreenMagnificationControllerSupplier = new FullscreenMagnificationControllerSupplier(displayManager);
        fullscreenMagnificationControllerSupplier.mContext = context;
        fullscreenMagnificationControllerSupplier.mHandler = r4;
        fullscreenMagnificationControllerSupplier.mExecutor = executor;
        fullscreenMagnificationControllerSupplier.mDisplayManager = displayManager;
        fullscreenMagnificationControllerSupplier.mIWindowManager = iWindowManager;
        fullscreenMagnificationControllerSupplier.mWindowManagerProvider = windowManagerProvider;
        VarHandle.storeStoreFence();
        this.mFullscreenMagnificationControllerSupplier = fullscreenMagnificationControllerSupplier;
        SettingsSupplier settingsSupplier = new SettingsSupplier(displayManager);
        settingsSupplier.mContext = context;
        settingsSupplier.mSettingsControllerCallback = anonymousClass32;
        settingsSupplier.mSecureSettings = secureSettings;
        settingsSupplier.mWindowManagerProvider = windowManagerProvider;
        VarHandle.storeStoreFence();
        this.mMagnificationSettingsSupplier = settingsSupplier;
        MagnificationImpl$$ExternalSyntheticLambda1 magnificationImpl$$ExternalSyntheticLambda1 = new MagnificationImpl$$ExternalSyntheticLambda1();
        magnificationImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        modeSwitchesController.mClickListenerDelegate = magnificationImpl$$ExternalSyntheticLambda1;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoved(int i) {
    }
}
