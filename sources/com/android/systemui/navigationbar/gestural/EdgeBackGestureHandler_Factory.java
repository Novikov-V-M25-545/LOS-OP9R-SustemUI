package com.android.systemui.navigationbar.gestural;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.icu.text.SimpleDateFormat;
import android.os.Handler;
import android.util.ArraySet;
import android.util.Log;
import android.view.IWindowManager;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler.AnonymousClass1;
import com.android.systemui.navigationbar.gestural.domain.GestureInteractor;
import com.android.systemui.navigationbar.gestural.domain.TaskMatcher;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.util.concurrency.UiThreadContext;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.lang.invoke.VarHandle;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EdgeBackGestureHandler_Factory {
    public static EdgeBackGestureHandler newInstance(Context context, LauncherProxyService launcherProxyService, SysUiState sysUiState, UiThreadContext uiThreadContext, Executor executor, Handler handler, UserTracker userTracker, NavigationModeController navigationModeController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass77 anonymousClass77, ViewConfiguration viewConfiguration, WindowManager windowManager, IWindowManager iWindowManager, InputManager inputManager, Optional optional, Optional optional2, FalsingManager falsingManager, Provider provider, Provider provider2, TopUiController topUiController, GestureInteractor gestureInteractor, JavaAdapter javaAdapter, DisplayManager displayManager, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass78 anonymousClass78, DesktopState desktopState) {
        EdgeBackGestureHandler edgeBackGestureHandler = new EdgeBackGestureHandler();
        edgeBackGestureHandler.mGestureExclusionListener = edgeBackGestureHandler.new AnonymousClass1();
        EdgeBackGestureHandler.AnonymousClass2 anonymousClass2 = new EdgeBackGestureHandler.AnonymousClass2();
        anonymousClass2.this$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mQuickSwitchListener = anonymousClass2;
        EdgeBackGestureHandler.AnonymousClass3 anonymousClass3 = new EdgeBackGestureHandler.AnonymousClass3();
        anonymousClass3.this$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mTaskStackListener = anonymousClass3;
        EdgeBackGestureHandler.AnonymousClass4 anonymousClass4 = new EdgeBackGestureHandler.AnonymousClass4();
        anonymousClass4.this$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mOnPropertiesChangedListener = anonymousClass4;
        Configuration configuration = new Configuration();
        edgeBackGestureHandler.mLastReportedConfig = configuration;
        edgeBackGestureHandler.mDisplaySize = new Point();
        edgeBackGestureHandler.mPipExcludedBounds = new Rect();
        edgeBackGestureHandler.mExcludeRegion = new Region();
        edgeBackGestureHandler.mDesktopModeExcludeRegion = new Region();
        edgeBackGestureHandler.mUnrestrictedExcludeRegion = new Region();
        edgeBackGestureHandler.mBlockedActivities = new ArraySet();
        edgeBackGestureHandler.mBlockedActivitiesJob = null;
        edgeBackGestureHandler.mStartingQuickstepRotation = -1;
        edgeBackGestureHandler.mDownPoint = new PointF();
        edgeBackGestureHandler.mEndPoint = new PointF();
        edgeBackGestureHandler.mGestureBlockingActivityRunning = new AtomicBoolean();
        int i = 0;
        edgeBackGestureHandler.mThresholdCrossed = false;
        edgeBackGestureHandler.mAllowGesture = false;
        edgeBackGestureHandler.mLogGesture = false;
        edgeBackGestureHandler.mInRejectedExclusion = false;
        edgeBackGestureHandler.mTrackpadsConnected = new ArraySet();
        edgeBackGestureHandler.mDisplayBackGestureHandlers = new HashMap();
        edgeBackGestureHandler.mPredictionLog = new EdgeBackGestureHandler.LogArray();
        edgeBackGestureHandler.mGestureLogInsideInsets = new EdgeBackGestureHandler.LogArray();
        edgeBackGestureHandler.mGestureLogOutsideInsets = new EdgeBackGestureHandler.LogArray();
        edgeBackGestureHandler.mLogDateFormat = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);
        edgeBackGestureHandler.mTmpLogDate = new Date();
        EdgeBackGestureHandler.AnonymousClass5 anonymousClass5 = new EdgeBackGestureHandler.AnonymousClass5();
        anonymousClass5.this$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mBackCallback = anonymousClass5;
        EdgeBackGestureHandler.AnonymousClass6 anonymousClass6 = new EdgeBackGestureHandler.AnonymousClass6();
        anonymousClass6.this$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mSysUiStateCallback = anonymousClass6;
        EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(i);
        edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mOnIsInPipStateChangedListener = edgeBackGestureHandler$$ExternalSyntheticLambda2;
        EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda22 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(4);
        edgeBackGestureHandler$$ExternalSyntheticLambda22.f$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mDesktopCornersChangedListener = edgeBackGestureHandler$$ExternalSyntheticLambda22;
        EdgeBackGestureHandler.AnonymousClass7 anonymousClass7 = new EdgeBackGestureHandler.AnonymousClass7();
        anonymousClass7.this$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mUserChangedCallback = anonymousClass7;
        EdgeBackGestureHandler.AnonymousClass8 anonymousClass8 = new EdgeBackGestureHandler.AnonymousClass8();
        anonymousClass8.this$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mInputDeviceListener = anonymousClass8;
        edgeBackGestureHandler.mContext = context;
        edgeBackGestureHandler.mMainDisplayId = context.getDisplayId();
        edgeBackGestureHandler.mUiThreadContext = uiThreadContext;
        edgeBackGestureHandler.mBackgroundExecutor = executor;
        edgeBackGestureHandler.mBgHandler = handler;
        edgeBackGestureHandler.mUserTracker = userTracker;
        edgeBackGestureHandler.mLauncherProxyService = launcherProxyService;
        edgeBackGestureHandler.mSysUiState = sysUiState;
        edgeBackGestureHandler.mNavigationModeController = navigationModeController;
        edgeBackGestureHandler.mBackPanelControllerFactory = anonymousClass77;
        edgeBackGestureHandler.mViewConfiguration = viewConfiguration;
        edgeBackGestureHandler.mDefaultWindowManager = windowManager;
        edgeBackGestureHandler.mWindowManagerService = iWindowManager;
        edgeBackGestureHandler.mInputManager = inputManager;
        edgeBackGestureHandler.mPipOptional = optional;
        edgeBackGestureHandler.mDesktopModeOptional = optional2;
        edgeBackGestureHandler.mFalsingManager = falsingManager;
        edgeBackGestureHandler.mBackGestureTfClassifierProviderProvider = provider;
        edgeBackGestureHandler.mLightBarControllerProvider = provider2;
        edgeBackGestureHandler.mGestureInteractor = gestureInteractor;
        edgeBackGestureHandler.mJavaAdapter = javaAdapter;
        configuration.setTo(context.getResources().getConfiguration());
        edgeBackGestureHandler.mDisplayManager = displayManager;
        edgeBackGestureHandler.mDisplayBackGestureHandlerFactory = anonymousClass78;
        edgeBackGestureHandler.mDesktopState = desktopState;
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(context.getString(R.string.config_screenshotAppClipsServiceComponent));
        if (componentNameUnflattenFromString != null) {
            String packageName = componentNameUnflattenFromString.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            try {
                Resources resourcesForApplication = packageManager.getResourcesForApplication(packageManager.getApplicationInfo(packageName, 9728));
                int identifier = resourcesForApplication.getIdentifier("back_gesture_blocking_activities", "array", packageName);
                if (identifier == 0) {
                    Log.e("EdgeBackGestureHandler", "No resource found for gesture-blocking activities");
                } else {
                    String[] stringArray = resourcesForApplication.getStringArray(identifier);
                    int length = stringArray.length;
                    while (i < length) {
                        ComponentName componentNameUnflattenFromString2 = ComponentName.unflattenFromString(stringArray[i]);
                        if (componentNameUnflattenFromString2 != null) {
                            GestureInteractor gestureInteractor2 = edgeBackGestureHandler.mGestureInteractor;
                            TaskMatcher.TopActivityComponent topActivityComponent = new TaskMatcher.TopActivityComponent();
                            topActivityComponent.component = componentNameUnflattenFromString2;
                            VarHandle.storeStoreFence();
                            gestureInteractor2.addGestureBlockedMatcher(topActivityComponent, GestureInteractor.Scope.Local);
                        }
                        i++;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("EdgeBackGestureHandler", "Failed to add gesture blocking activities", e);
            }
        }
        edgeBackGestureHandler.mLongPressTimeout = Math.min(EdgeBackGestureHandler.MAX_LONG_PRESS_TIMEOUT, ViewConfiguration.get(context).getLongPressTimeoutMillis());
        Handler handler2 = edgeBackGestureHandler.mUiThreadContext.handler;
        Context context2 = edgeBackGestureHandler.mContext;
        EdgeBackGestureHandler$$ExternalSyntheticLambda0 edgeBackGestureHandler$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$$ExternalSyntheticLambda0(5);
        edgeBackGestureHandler$$ExternalSyntheticLambda0.f$0 = edgeBackGestureHandler;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mGestureNavigationSettingsObserver = new GestureNavigationSettingsObserver(handler2, handler, context2, edgeBackGestureHandler$$ExternalSyntheticLambda0);
        edgeBackGestureHandler.updateCurrentUserResources();
        edgeBackGestureHandler.mTopUiController = topUiController;
        VarHandle.storeStoreFence();
        return edgeBackGestureHandler;
    }
}
