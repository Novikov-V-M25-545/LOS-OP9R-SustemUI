package com.android.systemui.navigationbar.gestural;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.icu.text.SimpleDateFormat;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.util.ArraySet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.util.TypedValue;
import android.view.Display;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.window.DesktopExperienceFlags;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.accessibility.MagnificationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.gestural.domain.GestureInteractor;
import com.android.systemui.navigationbar.views.NavigationBar$$ExternalSyntheticLambda0;
import com.android.systemui.navigationbar.views.NavigationBar$$ExternalSyntheticLambda1;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.NavigationEdgeBackPlugin;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.util.concurrency.UiThreadContext;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.back.BackAnimationController$1$$ExternalSyntheticLambda0;
import com.android.wm.shell.back.BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3;
import com.android.wm.shell.back.BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import javax.inject.Provider;
import kotlinx.coroutines.Job;
import lineageos.hardware.LineageHardwareManager;
import lineageos.providers.LineageSettings;
import org.lineageos.internal.util.DeviceKeysConstants$Action;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EdgeBackGestureHandler {
    public static final int MAX_LONG_PRESS_TIMEOUT = SystemProperties.getInt("gestures.back_timeout", 250);
    public boolean mAllowGesture;
    public BackAnimationController.BackAnimationImpl mBackAnimation;
    public AnonymousClass5 mBackCallback;
    public BackGestureTfClassifierProvider mBackGestureTfClassifierProvider;
    public Provider mBackGestureTfClassifierProviderProvider;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass77 mBackPanelControllerFactory;
    public float mBackSwipeLinearThreshold;
    public Executor mBackgroundExecutor;
    public Handler mBgHandler;
    public ArraySet mBlockedActivities;
    public Job mBlockedActivitiesJob;
    public float mBottomGestureHeight;
    public NavigationBar$$ExternalSyntheticLambda1 mButtonForcedVisibleCallback;
    public Context mContext;
    public WindowManager mDefaultWindowManager;
    public boolean mDeferSetIsOnLeftEdge;
    public EdgeBackGestureHandler$$ExternalSyntheticLambda2 mDesktopCornersChangedListener;
    public Region mDesktopModeExcludeRegion;
    public Optional mDesktopModeOptional;
    public DesktopState mDesktopState;
    public boolean mDisabledForQuickstep;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass78 mDisplayBackGestureHandlerFactory;
    public Map mDisplayBackGestureHandlers;
    public DisplayManager mDisplayManager;
    public Point mDisplaySize;
    public PointF mDownPoint;
    public BackPanelController mEdgeBackPlugin;
    public int mEdgeWidthLeft;
    public int mEdgeWidthRight;
    public PointF mEndPoint;
    public Region mExcludeRegion;
    public FalsingManager mFalsingManager;
    public AtomicBoolean mGestureBlockingActivityRunning;
    public AnonymousClass1 mGestureExclusionListener;
    public GestureInteractor mGestureInteractor;
    public LogArray mGestureLogInsideInsets;
    public LogArray mGestureLogOutsideInsets;
    public GestureNavigationSettingsObserver mGestureNavigationSettingsObserver;
    public boolean mInGestureNavMode;
    public boolean mInRejectedExclusion;
    public AnonymousClass8 mInputDeviceListener;
    public InputChannelCompat$InputEventReceiver mInputEventReceiver;
    public InputManager mInputManager;
    public InputMonitorCompat mInputMonitor;
    public boolean mIsAttached;
    public boolean mIsBackGestureAllowed;
    public boolean mIsButtonForcedVisible;
    public boolean mIsEnabled;
    public boolean mIsGestureHandlingEnabled;
    public boolean mIsInPip;
    public boolean mIsLongSwipeEnabled;
    public boolean mIsNavBarShownTransiently;
    public boolean mIsOnLeftEdge;
    public boolean mIsTrackpadThreeFingerSwipe;
    public JavaAdapter mJavaAdapter;
    public int mLastDownEventDisplayId;
    public Configuration mLastReportedConfig;
    public LauncherProxyService mLauncherProxyService;
    public int mLeftInset;
    public Provider mLightBarControllerProvider;
    public SimpleDateFormat mLogDateFormat;
    public boolean mLogGesture;
    public int mLongPressTimeout;
    public int mMLEnableWidth;
    public boolean mMLModelIsLoading;
    public float mMLModelThreshold;
    public float mMLResults;
    public int mMainDisplayId;
    public NavigationModeController mNavigationModeController;
    public float mNonLinearFactor;
    public EdgeBackGestureHandler$$ExternalSyntheticLambda2 mOnIsInPipStateChangedListener;
    public AnonymousClass4 mOnPropertiesChangedListener;
    public String mPackageName;
    public Rect mPipExcludedBounds;
    public Optional mPipOptional;
    public LogArray mPredictionLog;
    public AnonymousClass2 mQuickSwitchListener;
    public int mRightInset;
    public int mStartingQuickstepRotation;
    public NavigationBar$$ExternalSyntheticLambda0 mStateChangeCallback;
    public long mSysUiFlags;
    public SysUiState mSysUiState;
    public AnonymousClass6 mSysUiStateCallback;
    public AnonymousClass3 mTaskStackListener;
    public boolean mThresholdCrossed;
    public Date mTmpLogDate;
    public TopUiController mTopUiController;
    public float mTouchSlop;
    public Set mTrackpadsConnected;
    public UiThreadContext mUiThreadContext;
    public Region mUnrestrictedExcludeRegion;
    public boolean mUseMLModel;
    public UserTracker.Callback mUserChangedCallback;
    public UserTracker mUserTracker;
    public boolean mUsingThreeButtonNav;
    public ViewConfiguration mViewConfiguration;
    public Map mVocab;
    public IWindowManager mWindowManagerService;

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends ISystemGestureExclusionListener.Stub {
        public AnonymousClass1() {
        }

        public final void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
            EdgeBackGestureHandler edgeBackGestureHandler = EdgeBackGestureHandler.this;
            if (i == edgeBackGestureHandler.mMainDisplayId) {
                Executor executor = edgeBackGestureHandler.mUiThreadContext.executor;
                EdgeBackGestureHandler$1$$ExternalSyntheticLambda0 edgeBackGestureHandler$1$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$1$$ExternalSyntheticLambda0();
                edgeBackGestureHandler$1$$ExternalSyntheticLambda0.f$0 = this;
                edgeBackGestureHandler$1$$ExternalSyntheticLambda0.f$1 = region;
                edgeBackGestureHandler$1$$ExternalSyntheticLambda0.f$2 = region2;
                VarHandle.storeStoreFence();
                executor.execute(edgeBackGestureHandler$1$$ExternalSyntheticLambda0);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onPrioritizedRotation(int i) {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            edgeBackGestureHandler.mStartingQuickstepRotation = i;
            int rotation = edgeBackGestureHandler.mLastReportedConfig.windowConfiguration.getRotation();
            int i2 = edgeBackGestureHandler.mStartingQuickstepRotation;
            edgeBackGestureHandler.mDisabledForQuickstep = i2 > -1 && i2 != rotation;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements TaskStackChangeListener {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskCreated(ComponentName componentName) {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            if (componentName != null) {
                edgeBackGestureHandler.mPackageName = componentName.getPackageName();
            } else {
                edgeBackGestureHandler.mPackageName = "_UNKNOWN";
            }
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskStackChanged() {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            Executor executor = edgeBackGestureHandler.mBackgroundExecutor;
            EdgeBackGestureHandler$$ExternalSyntheticLambda0 edgeBackGestureHandler$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$$ExternalSyntheticLambda0(4);
            edgeBackGestureHandler$$ExternalSyntheticLambda0.f$0 = edgeBackGestureHandler;
            VarHandle.storeStoreFence();
            executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if ("systemui".equals(properties.getNamespace())) {
                if (properties.getKeyset().contains("back_gesture_ml_model_threshold") || properties.getKeyset().contains("use_back_gesture_ml_model") || properties.getKeyset().contains("back_gesture_ml_model_name")) {
                    this.this$0.updateMLModelState();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements NavigationEdgeBackPlugin.BackCallback {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void cancelBack() {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            BackAnimationController.BackAnimationImpl backAnimationImpl = edgeBackGestureHandler.mBackAnimation;
            if (backAnimationImpl != null) {
                backAnimationImpl.setTriggerBack(false);
            }
            edgeBackGestureHandler.logGesture(4);
        }

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void setTriggerBack(boolean z) {
            BackAnimationController.BackAnimationImpl backAnimationImpl = this.this$0.mBackAnimation;
            if (backAnimationImpl != null) {
                backAnimationImpl.setTriggerBack(z);
            }
        }

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void setTriggerLongSwipe(boolean z) {
            BackAnimationController.BackAnimationImpl backAnimationImpl = this.this$0.mBackAnimation;
            if (backAnimationImpl != null) {
                ShellExecutor shellExecutor = backAnimationImpl.this$0.mShellExecutor;
                BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4(1);
                backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$0 = backAnimationImpl;
                backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$1 = z;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4);
            }
        }

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void triggerBack(boolean z) {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            edgeBackGestureHandler.mFalsingManager.isFalseTouch(16);
            BackAnimationController.BackAnimationImpl backAnimationImpl = edgeBackGestureHandler.mBackAnimation;
            if (backAnimationImpl == null) {
                int i = LineageHardwareManager.FEATURE_TOUCH_HOVERING;
                EdgeBackGestureHandler.m2338$$Nest$msendEvent(edgeBackGestureHandler, 0, z ? 2048 : 0);
                if (!z) {
                    i = 0;
                }
                EdgeBackGestureHandler.m2338$$Nest$msendEvent(edgeBackGestureHandler, 1, i);
            } else {
                backAnimationImpl.setTriggerBack(true);
            }
            edgeBackGestureHandler.logGesture(edgeBackGestureHandler.mInRejectedExclusion ? 2 : 1);
            if (edgeBackGestureHandler.mInRejectedExclusion) {
                return;
            }
            LauncherProxyService launcherProxyService = edgeBackGestureHandler.mLauncherProxyService;
            boolean z2 = edgeBackGestureHandler.mIsTrackpadThreeFingerSwipe;
            GestureType gestureType = GestureType.BACK;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).updateContextualEduStats(z2, gestureType);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements SysUiState.SysUiStateCallback {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.model.SysUiState.SysUiStateCallback
        public final void onSystemUiStateChanged(int i, long j) {
            this.this$0.mSysUiFlags = j;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements UserTracker.Callback {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            edgeBackGestureHandler.updateIsEnabled();
            edgeBackGestureHandler.updateCurrentUserResources();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class LogArray extends ArrayDeque {
        private final int mLength = 10;

        public final void log(String str) {
            if (size() >= this.mLength) {
                removeFirst();
            }
            addLast(str);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$msendEvent, reason: not valid java name */
    public static void m2338$$Nest$msendEvent(EdgeBackGestureHandler edgeBackGestureHandler, int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, i2 | 72, 257);
        keyEvent.setDisplayId(edgeBackGestureHandler.mContext.getDisplay().getDisplayId());
        ((InputManager) edgeBackGestureHandler.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0);
    }

    public final void cancelGesture(MotionEvent motionEvent) {
        this.mAllowGesture = false;
        this.mLogGesture = false;
        this.mInRejectedExclusion = false;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
            ((DisplayBackGestureHandlerImpl) this.mDisplayBackGestureHandlers.get(Integer.valueOf(motionEvent.getDisplayId()))).edgeBackPlugin.onMotionEvent(motionEventObtain);
        } else {
            this.mEdgeBackPlugin.onMotionEvent(motionEventObtain);
        }
        dispatchToBackAnimation(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final DisplayBackGestureHandlerImpl createDisplayBackGestureHandler(Display display) {
        Context contextCreateWindowContext = this.mContext;
        WindowManager windowManager = this.mDefaultWindowManager;
        if (display.getDisplayId() != this.mMainDisplayId) {
            contextCreateWindowContext = this.mContext.createWindowContext(display, 2024, null);
            windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
            if (windowManager == null) {
                windowManager = this.mDefaultWindowManager;
            }
        }
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass78 anonymousClass78 = this.mDisplayBackGestureHandlerFactory;
        AnonymousClass5 anonymousClass5 = this.mBackCallback;
        EdgeBackGestureHandler$$ExternalSyntheticLambda22 edgeBackGestureHandler$$ExternalSyntheticLambda22 = new EdgeBackGestureHandler$$ExternalSyntheticLambda22();
        edgeBackGestureHandler$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass78.create(contextCreateWindowContext, windowManager, anonymousClass5, edgeBackGestureHandler$$ExternalSyntheticLambda22);
    }

    public final WindowManager.LayoutParams createLayoutParams() {
        Resources resources = this.mContext.getResources();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(resources.getDimensionPixelSize(R.dimen.navigation_edge_panel_width), resources.getDimensionPixelSize(R.dimen.navigation_edge_panel_height), 2024, 280, -3);
        layoutParams.accessibilityTitle = this.mContext.getString(R.string.nav_bar_edge_panel);
        layoutParams.windowAnimations = 0;
        layoutParams.privateFlags |= 2097168;
        layoutParams.setTitle("EdgeBackGestureHandler" + this.mContext.getDisplayId());
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTrustedOverlay();
        return layoutParams;
    }

    public final void dispatchToBackAnimation(MotionEvent motionEvent) {
        BackAnimationController.BackAnimationImpl backAnimationImpl = this.mBackAnimation;
        if (backAnimationImpl != null) {
            backAnimationImpl.onBackMotion(motionEvent.getX(), motionEvent.getY(), motionEvent.getActionMasked(), !this.mIsOnLeftEdge ? 1 : 0, motionEvent.getDisplayId());
        }
    }

    public final void dump(PrintWriter printWriter) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "EdgeBackGestureHandler:", "  mIsEnabled="), this.mIsEnabled, printWriter, "  mIsAttached="), this.mIsAttached, printWriter, "  mIsBackGestureAllowed="), this.mIsBackGestureAllowed, printWriter, "  mIsGestureHandlingEnabled="), this.mIsGestureHandlingEnabled, printWriter, "  mIsNavBarShownTransiently="), this.mIsNavBarShownTransiently, printWriter, "  mGestureBlockingActivityRunning=");
        sbM.append(this.mGestureBlockingActivityRunning.get());
        printWriter.println(sbM.toString());
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mAllowGesture="), this.mAllowGesture, printWriter, "  mUseMLModel="), this.mUseMLModel, printWriter, "  mDisabledForQuickstep="), this.mDisabledForQuickstep, printWriter, "  mStartingQuickstepRotation="), this.mStartingQuickstepRotation, printWriter, "  mInRejectedExclusion="), this.mInRejectedExclusion, printWriter, "  mExcludeRegion=");
        sbM2.append(this.mExcludeRegion);
        printWriter.println(sbM2.toString());
        printWriter.println("  mUnrestrictedExcludeRegion=" + this.mUnrestrictedExcludeRegion);
        StringBuilder sbM3 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mIsInPip="), this.mIsInPip, printWriter, "  mPipExcludedBounds=");
        sbM3.append(this.mPipExcludedBounds);
        printWriter.println(sbM3.toString());
        printWriter.println("  mDesktopModeExclusionRegion=" + this.mDesktopModeExcludeRegion);
        StringBuilder sbM4 = MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mEdgeWidthLeft="), this.mEdgeWidthLeft, printWriter, "  mEdgeWidthRight="), this.mEdgeWidthRight, printWriter, "  mLeftInset="), this.mLeftInset, printWriter, "  mRightInset="), this.mRightInset, printWriter, "  mMLEnableWidth="), this.mMLEnableWidth, printWriter, "  mMLModelThreshold="), this.mMLModelThreshold, printWriter, "  mTouchSlop="), this.mTouchSlop, printWriter, "  mBottomGestureHeight="), this.mBottomGestureHeight, printWriter, "  mPredictionLog=");
        sbM4.append(String.join("\n", this.mPredictionLog));
        printWriter.println(sbM4.toString());
        printWriter.println("  mGestureLogInsideInsets=" + String.join("\n", this.mGestureLogInsideInsets));
        printWriter.println("  mGestureLogOutsideInsets=" + String.join("\n", this.mGestureLogOutsideInsets));
        printWriter.println("  mTrackpadsConnected=" + ((String) this.mTrackpadsConnected.stream().map(new EdgeBackGestureHandler$$ExternalSyntheticLambda15()).collect(Collectors.joining())));
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mUsingThreeButtonNav="), this.mUsingThreeButtonNav, printWriter);
        if (!DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
            printWriter.println("  mEdgeBackPlugin=" + this.mEdgeBackPlugin);
            BackPanelController backPanelController = this.mEdgeBackPlugin;
            if (backPanelController != null) {
                backPanelController.dump("\t", printWriter);
                return;
            }
            return;
        }
        printWriter.println("  mDisplayBackGestureHandlers:");
        Iterator it = ((HashMap) this.mDisplayBackGestureHandlers).entrySet().iterator();
        while (it.hasNext()) {
            DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl = (DisplayBackGestureHandlerImpl) ((Map.Entry) it.next()).getValue();
            printWriter.println("\tDisplayBackGestureHandler (displayId=" + displayBackGestureHandlerImpl.displayId + ")");
            printWriter.println("\t  displaySize=" + displayBackGestureHandlerImpl.displaySize);
            BackPanelController backPanelController2 = displayBackGestureHandlerImpl.edgeBackPlugin;
            printWriter.println("\t  edgeBackPlugin=" + backPanelController2);
            printWriter.println("\t  excludeRegion=" + displayBackGestureHandlerImpl.excludeRegion);
            backPanelController2.dump("\t  ", printWriter);
        }
    }

    public final boolean isHandlingGestures() {
        return this.mIsEnabled && this.mIsBackGestureAllowed;
    }

    public final void logGesture(int i) {
        if (this.mLogGesture) {
            this.mLogGesture = false;
            Map map = this.mVocab;
            String str = (!this.mUseMLModel || map == null || !map.containsKey(this.mPackageName) || ((Integer) map.get(this.mPackageName)).intValue() >= 100) ? "" : this.mPackageName;
            PointF pointF = this.mDownPoint;
            int i2 = (int) pointF.y;
            int i3 = this.mIsOnLeftEdge ? 1 : 2;
            int i4 = (int) pointF.x;
            PointF pointF2 = this.mEndPoint;
            int i5 = (int) pointF2.x;
            int i6 = (int) pointF2.y;
            int i7 = this.mEdgeWidthLeft + this.mLeftInset;
            int i8 = this.mDisplaySize.x - (this.mEdgeWidthRight + this.mRightInset);
            float f = this.mUseMLModel ? this.mMLResults : -2.0f;
            int i9 = this.mIsTrackpadThreeFingerSwipe ? 2 : 1;
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(224);
            builderNewBuilder.writeInt(i);
            builderNewBuilder.writeInt(i2);
            builderNewBuilder.writeInt(i3);
            builderNewBuilder.writeInt(i4);
            builderNewBuilder.writeInt(i2);
            builderNewBuilder.writeInt(i5);
            builderNewBuilder.writeInt(i6);
            builderNewBuilder.writeInt(i7);
            builderNewBuilder.writeInt(i8);
            builderNewBuilder.writeFloat(f);
            builderNewBuilder.writeString(str);
            builderNewBuilder.writeInt(i9);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onInputEvent(android.view.InputEvent r26) {
        /*
            Method dump skipped, instruction units count: 1099
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler.onInputEvent(android.view.InputEvent):void");
    }

    public final void onNavigationModeChanged(int i) {
        Trace.beginSection("EdgeBackGestureHandler#onNavigationModeChanged");
        try {
            this.mUsingThreeButtonNav = i == 0;
            this.mInGestureNavMode = QuickStepContract.isGesturalMode(i);
            updateIsEnabled();
            updateCurrentUserResources();
        } finally {
            Trace.endSection();
        }
    }

    public final void pilferPointers(int i) {
        FalsingManager falsingManager = this.mFalsingManager;
        if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
            DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl = (DisplayBackGestureHandlerImpl) this.mDisplayBackGestureHandlers.get(Integer.valueOf(i));
            if (displayBackGestureHandlerImpl != null) {
                displayBackGestureHandlerImpl.inputMonitorCompat.mInputMonitor.pilferPointers();
                falsingManager.isFalseTouch(16);
                displayBackGestureHandlerImpl.inputEventReceiver.mReceiver.setBatchingEnabled(true);
                return;
            }
            return;
        }
        InputMonitorCompat inputMonitorCompat = this.mInputMonitor;
        if (inputMonitorCompat != null) {
            inputMonitorCompat.mInputMonitor.pilferPointers();
            falsingManager.isFalseTouch(16);
            this.mInputEventReceiver.mReceiver.setBatchingEnabled(true);
        }
    }

    public final void resetEdgeBackPlugin() {
        BackPanelController backPanelControllerCreate = this.mBackPanelControllerFactory.create(this.mContext, this.mDefaultWindowManager, this.mUiThreadContext.handler);
        backPanelControllerCreate.init();
        try {
            Trace.beginSection("setEdgeBackPlugin");
            this.mEdgeBackPlugin = backPanelControllerCreate;
            backPanelControllerCreate.backCallback = this.mBackCallback;
            backPanelControllerCreate.setLayoutParams(createLayoutParams());
            updateDisplaySize();
        } finally {
            Trace.endSection();
        }
    }

    public final void setBackAnimation(BackAnimationController.BackAnimationImpl backAnimationImpl) {
        this.mBackAnimation = backAnimationImpl;
        if (backAnimationImpl != null) {
            ShellExecutor shellExecutor = backAnimationImpl.this$0.mShellExecutor;
            Executor executor = this.mUiThreadContext.executor;
            EdgeBackGestureHandler$$ExternalSyntheticLambda16 edgeBackGestureHandler$$ExternalSyntheticLambda16 = new EdgeBackGestureHandler$$ExternalSyntheticLambda16(0);
            edgeBackGestureHandler$$ExternalSyntheticLambda16.f$0 = this;
            edgeBackGestureHandler$$ExternalSyntheticLambda16.f$1 = executor;
            VarHandle.storeStoreFence();
            BackAnimationController$1$$ExternalSyntheticLambda0 backAnimationController$1$$ExternalSyntheticLambda0 = new BackAnimationController$1$$ExternalSyntheticLambda0(1);
            backAnimationController$1$$ExternalSyntheticLambda0.f$0 = backAnimationImpl;
            backAnimationController$1$$ExternalSyntheticLambda0.f$1 = edgeBackGestureHandler$$ExternalSyntheticLambda16;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(backAnimationController$1$$ExternalSyntheticLambda0);
            EdgeBackGestureHandler$$ExternalSyntheticLambda17 edgeBackGestureHandler$$ExternalSyntheticLambda17 = new EdgeBackGestureHandler$$ExternalSyntheticLambda17();
            edgeBackGestureHandler$$ExternalSyntheticLambda17.f$0 = this;
            edgeBackGestureHandler$$ExternalSyntheticLambda17.f$1 = executor;
            VarHandle.storeStoreFence();
            BackAnimationController$1$$ExternalSyntheticLambda0 backAnimationController$1$$ExternalSyntheticLambda02 = new BackAnimationController$1$$ExternalSyntheticLambda0(2);
            backAnimationController$1$$ExternalSyntheticLambda02.f$0 = backAnimationImpl;
            backAnimationController$1$$ExternalSyntheticLambda02.f$1 = edgeBackGestureHandler$$ExternalSyntheticLambda17;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(backAnimationController$1$$ExternalSyntheticLambda02);
            updateBackAnimationThresholds();
            if (this.mLightBarControllerProvider.get() != null) {
                BackAnimationController.BackAnimationImpl backAnimationImpl2 = this.mBackAnimation;
                EdgeBackGestureHandler$$ExternalSyntheticLambda17 edgeBackGestureHandler$$ExternalSyntheticLambda172 = new EdgeBackGestureHandler$$ExternalSyntheticLambda17();
                edgeBackGestureHandler$$ExternalSyntheticLambda172.f$0 = this;
                edgeBackGestureHandler$$ExternalSyntheticLambda172.f$1 = executor;
                VarHandle.storeStoreFence();
                BackAnimationController backAnimationController = backAnimationImpl2.this$0;
                backAnimationController.mCustomizer = edgeBackGestureHandler$$ExternalSyntheticLambda172;
                backAnimationController.mAnimationBackground.mCustomizer = edgeBackGestureHandler$$ExternalSyntheticLambda172;
            }
        }
    }

    public final void updateBackAnimationThresholds() {
        if (this.mBackAnimation == null) {
            return;
        }
        float f = this.mDisplaySize.x;
        float fMin = Math.min(f, this.mBackSwipeLinearThreshold);
        BackAnimationController.BackAnimationImpl backAnimationImpl = this.mBackAnimation;
        float f2 = this.mNonLinearFactor;
        ShellExecutor shellExecutor = backAnimationImpl.this$0.mShellExecutor;
        BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3();
        backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$0 = backAnimationImpl;
        backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$1 = fMin;
        backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$2 = f;
        backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$3 = f2;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3);
    }

    public final void updateCurrentUserResources() {
        NavigationBar$$ExternalSyntheticLambda1 navigationBar$$ExternalSyntheticLambda1;
        Resources resources = this.mNavigationModeController.getCurrentUserContext().getResources();
        this.mEdgeWidthLeft = this.mGestureNavigationSettingsObserver.getLeftSensitivity(resources);
        this.mEdgeWidthRight = this.mGestureNavigationSettingsObserver.getRightSensitivity(resources);
        boolean z = this.mIsButtonForcedVisible;
        boolean zAreNavigationButtonForcedVisible = this.mGestureNavigationSettingsObserver.areNavigationButtonForcedVisible();
        this.mIsButtonForcedVisible = zAreNavigationButtonForcedVisible;
        this.mIsBackGestureAllowed = !zAreNavigationButtonForcedVisible;
        if (z != zAreNavigationButtonForcedVisible && (navigationBar$$ExternalSyntheticLambda1 = this.mButtonForcedVisibleCallback) != null) {
            navigationBar$$ExternalSyntheticLambda1.accept(Boolean.valueOf(zAreNavigationButtonForcedVisible));
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        this.mBottomGestureHeight = TypedValue.applyDimension(1, DeviceConfig.getFloat("systemui", "back_gesture_bottom_height", resources.getDimension(android.R.dimen.notification_2025_badge_size) / displayMetrics.density), displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, displayMetrics);
        this.mMLEnableWidth = iApplyDimension;
        int i = this.mEdgeWidthRight;
        if (iApplyDimension > i) {
            this.mMLEnableWidth = i;
        }
        int i2 = this.mMLEnableWidth;
        int i3 = this.mEdgeWidthLeft;
        if (i2 > i3) {
            this.mMLEnableWidth = i3;
        }
        ContentResolver contentResolver = this.mContext.getContentResolver();
        Uri uri = LineageSettings.System.CONTENT_URI;
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "key_edge_long_swipe_action"), false, new ContentObserver(this.mUiThreadContext.handler) { // from class: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler.9
            @Override // android.database.ContentObserver
            public final void onChange(boolean z2) throws Throwable {
                EdgeBackGestureHandler edgeBackGestureHandler = EdgeBackGestureHandler.this;
                ContentResolver contentResolver2 = edgeBackGestureHandler.mContext.getContentResolver();
                Uri uri2 = LineageSettings.System.CONTENT_URI;
                int intForUser = LineageSettings.System.getIntForUser(contentResolver2, "key_edge_long_swipe_action", 0, contentResolver2.getUserId());
                DeviceKeysConstants$Action deviceKeysConstants$Action = DeviceKeysConstants$Action.NOTHING;
                edgeBackGestureHandler.mIsLongSwipeEnabled = ((intForUser < 0 || intForUser > DeviceKeysConstants$Action.values().length) ? deviceKeysConstants$Action : DeviceKeysConstants$Action.values()[intForUser]) != deviceKeysConstants$Action;
                EdgeBackGestureHandler.this.updateLongSwipeWidth();
            }
        });
        this.mContext.getContentResolver().notifyChange(Settings.NameValueTable.getUriFor(uri, "key_edge_long_swipe_action"), null);
        this.mTouchSlop = this.mViewConfiguration.getScaledTouchSlop() * DeviceConfig.getFloat("systemui", "back_gesture_slop_multiplier", 0.75f);
        this.mBackSwipeLinearThreshold = resources.getDimension(android.R.dimen.notification_2025_expand_button_pill_height);
        TypedValue typedValue = new TypedValue();
        resources.getValue(android.R.dimen.button_padding_horizontal_material, typedValue, true);
        this.mNonLinearFactor = typedValue.getFloat();
        updateBackAnimationThresholds();
        Executor executor = this.mBackgroundExecutor;
        EdgeBackGestureHandler$$ExternalSyntheticLambda0 edgeBackGestureHandler$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$$ExternalSyntheticLambda0(0);
        edgeBackGestureHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda0);
    }

    public final void updateDisplaySize() {
        BackPanelController backPanelController;
        Rect maxBounds = this.mLastReportedConfig.windowConfiguration.getMaxBounds();
        this.mDisplaySize.set(maxBounds.width(), maxBounds.height());
        if (!DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue() && (backPanelController = this.mEdgeBackPlugin) != null) {
            backPanelController.setDisplaySize(this.mDisplaySize);
        }
        updateBackAnimationThresholds();
        updateLongSwipeWidth();
    }

    public final void updateIsEnabled() {
        UiThreadContext uiThreadContext = this.mUiThreadContext;
        EdgeBackGestureHandler$$ExternalSyntheticLambda0 edgeBackGestureHandler$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$$ExternalSyntheticLambda0(2);
        edgeBackGestureHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        uiThreadContext.handler.runWithScissors(edgeBackGestureHandler$$ExternalSyntheticLambda0, 150L);
    }

    public final void updateLongSwipeWidth() {
        if (this.mIsEnabled) {
            if (!DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
                BackPanelController backPanelController = this.mEdgeBackPlugin;
                if (backPanelController != null) {
                    backPanelController.setLongSwipeEnabled(this.mIsLongSwipeEnabled);
                    return;
                }
                return;
            }
            for (DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl : this.mDisplayBackGestureHandlers.values()) {
                displayBackGestureHandlerImpl.edgeBackPlugin.setLongSwipeEnabled(this.mIsLongSwipeEnabled);
            }
        }
    }

    public final void updateMLModelState() {
        int i = 1;
        boolean z = false;
        if (this.mIsGestureHandlingEnabled && this.mContext.getResources().getBoolean(R.bool.config_useBackGestureML) && DeviceConfig.getBoolean("systemui", "use_back_gesture_ml_model", false)) {
            z = true;
        }
        if (z == this.mUseMLModel) {
            return;
        }
        this.mUseMLModel = z;
        if (!z) {
            if (this.mBackGestureTfClassifierProvider != null) {
                this.mBackGestureTfClassifierProvider = null;
                this.mVocab = null;
                return;
            }
            return;
        }
        this.mUiThreadContext.isCurrentThread();
        if (this.mMLModelIsLoading) {
            Log.d("EdgeBackGestureHandler", "Model tried to load while already loading.");
            return;
        }
        this.mMLModelIsLoading = true;
        Executor executor = this.mBackgroundExecutor;
        EdgeBackGestureHandler$$ExternalSyntheticLambda0 edgeBackGestureHandler$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$$ExternalSyntheticLambda0(i);
        edgeBackGestureHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements InputManager.InputDeviceListener {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceAdded(int i) {
            InputDevice inputDevice = this.this$0.mInputManager.getInputDevice(i);
            if (inputDevice != null && inputDevice.getSources() == 1056778) {
                Handler handler = this.this$0.mUiThreadContext.handler;
                EdgeBackGestureHandler$8$$ExternalSyntheticLambda0 edgeBackGestureHandler$8$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$8$$ExternalSyntheticLambda0(1);
                edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$0 = this;
                edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                handler.post(edgeBackGestureHandler$8$$ExternalSyntheticLambda0);
            }
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceRemoved(int i) {
            Handler handler = this.this$0.mUiThreadContext.handler;
            EdgeBackGestureHandler$8$$ExternalSyntheticLambda0 edgeBackGestureHandler$8$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$8$$ExternalSyntheticLambda0(0);
            edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$0 = this;
            edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(edgeBackGestureHandler$8$$ExternalSyntheticLambda0);
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceChanged(int i) {
        }
    }
}
