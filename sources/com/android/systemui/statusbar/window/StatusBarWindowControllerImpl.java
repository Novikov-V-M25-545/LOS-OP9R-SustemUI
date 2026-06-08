package com.android.systemui.statusbar.window;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.IWindowManager;
import android.view.InsetsFrameProvider;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarWindowControllerImpl implements StatusBarWindowController {
    public int mBarHeight;
    public AnonymousClass1 mConfigurationListener;
    public StatusBarContentInsetsProvider mContentInsetsProvider;
    public Context mContext;
    public State mCurrentState;
    public int mDisplayId;
    public IWindowManager mIWindowManager;
    public Binder mInsetsSourceOwner;
    public boolean mIsAttached;
    public ViewGroup mLaunchAnimationContainer;
    public LogBuffer mLogBuffer;
    public WindowManager.LayoutParams mLp;
    public WindowManager.LayoutParams mLpChanged;
    public StatusBarConfigurationController mStatusBarConfigurationController;
    public StatusBarWindowView mStatusBarWindowView;
    public WindowManager mWindowManager;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.window.StatusBarWindowControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ StatusBarWindowControllerImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.refreshStatusBarHeight();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public boolean mForceStatusBarVisible;
        public boolean mIsLaunchAnimationRunning;
        public boolean mOngoingProcessRequiresStatusBarVisible;
    }

    /* JADX INFO: renamed from: -$$Nest$msetLaunchAnimationRunning, reason: not valid java name */
    public static void m2598$$Nest$msetLaunchAnimationRunning(StatusBarWindowControllerImpl statusBarWindowControllerImpl, boolean z, String str) {
        State state = statusBarWindowControllerImpl.mCurrentState;
        if (z == state.mIsLaunchAnimationRunning) {
            return;
        }
        LogBuffer logBuffer = statusBarWindowControllerImpl.mLogBuffer;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logBuffer.obtain(str, LogLevel.DEBUG, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda0(3), null);
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageImpl);
        state.mIsLaunchAnimationRunning = z;
        statusBarWindowControllerImpl.apply(state);
    }

    public final void apply(State state) {
        if (this.mIsAttached) {
            LogBuffer logBuffer = this.mLogBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("StatusBarWindowController", LogLevel.DEBUG, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda0(1), null);
            logMessageObtain.setInt1(this.mDisplayId);
            logMessageObtain.setBool1(state.mForceStatusBarVisible);
            logMessageObtain.setBool2(state.mIsLaunchAnimationRunning);
            logMessageObtain.setBool3(state.mOngoingProcessRequiresStatusBarVisible);
            logBuffer.commit(logMessageObtain);
            if (state.mForceStatusBarVisible || state.mIsLaunchAnimationRunning || state.mOngoingProcessRequiresStatusBarVisible) {
                this.mLpChanged.forciblyShownTypes |= WindowInsets.Type.statusBars();
            } else {
                this.mLpChanged.forciblyShownTypes &= ~WindowInsets.Type.statusBars();
            }
            this.mLpChanged.height = state.mIsLaunchAnimationRunning ? -1 : this.mBarHeight;
            for (int i = 0; i <= 3; i++) {
                int statusBarHeightForRotation = SystemBarUtils.getStatusBarHeightForRotation(this.mContext, i);
                WindowManager.LayoutParams layoutParams = this.mLpChanged.paramsForRotation[i];
                layoutParams.height = state.mIsLaunchAnimationRunning ? -1 : statusBarHeightForRotation;
                InsetsFrameProvider[] insetsFrameProviderArr = layoutParams.providedInsets;
                if (insetsFrameProviderArr != null) {
                    for (InsetsFrameProvider insetsFrameProvider : insetsFrameProviderArr) {
                        insetsFrameProvider.setInsetsSize(Insets.of(0, statusBarHeightForRotation, 0, 0));
                    }
                }
            }
            WindowManager.LayoutParams layoutParams2 = this.mLp;
            if (layoutParams2 == null || layoutParams2.copyFrom(this.mLpChanged) == 0) {
                return;
            }
            this.mWindowManager.updateViewLayout(this.mStatusBarWindowView, this.mLp);
        }
    }

    public final void attach() {
        StatusBarConfigurationController statusBarConfigurationController = this.mStatusBarConfigurationController;
        StatusBarWindowView statusBarWindowView = this.mStatusBarWindowView;
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            statusBarWindowView.mConfigurationController = statusBarConfigurationController;
        }
        Trace.beginSection("StatusBarWindowController.getBarLayoutParams");
        WindowManager.LayoutParams barLayoutParamsForRotation = getBarLayoutParamsForRotation(this.mContext.getDisplay().getRotation());
        barLayoutParamsForRotation.paramsForRotation = new WindowManager.LayoutParams[4];
        for (int i = 0; i <= 3; i++) {
            barLayoutParamsForRotation.paramsForRotation[i] = getBarLayoutParamsForRotation(i);
        }
        this.mLp = barLayoutParamsForRotation;
        Trace.endSection();
        try {
            this.mWindowManager.addView(statusBarWindowView, this.mLp);
        } catch (WindowManager.InvalidDisplayException e) {
            Log.e("StatusBarWindowController", "Unable to add view to WindowManager. Display with id " + this.mContext.getDisplayId() + " doesn't exist anymore.", e);
        }
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            AnonymousClass1 anonymousClass1 = this.mConfigurationListener;
            ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
            configurationControllerImpl.getClass();
            configurationControllerImpl.addCallback((ConfigurationController.ConfigurationListener) anonymousClass1);
            refreshStatusBarHeight();
        }
        this.mLpChanged.copyFrom(this.mLp);
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = this.mContentInsetsProvider;
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda6 statusBarWindowControllerImpl$$ExternalSyntheticLambda6 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda6();
        statusBarWindowControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).addCallback(statusBarWindowControllerImpl$$ExternalSyntheticLambda6);
        calculateStatusBarLocationsForAllRotations();
        this.mIsAttached = true;
        apply(this.mCurrentState);
    }

    public final void calculateStatusBarLocationsForAllRotations() {
        DisplayCutout cutout = this.mContext.getDisplay().getCutout();
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = this.mContentInsetsProvider;
        try {
            this.mIWindowManager.updateStaticPrivacyIndicatorBounds(this.mContext.getDisplayId(), new Rect[]{((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).getBoundingRectForPrivacyChipForRotation(0, cutout), ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).getBoundingRectForPrivacyChipForRotation(1, cutout), ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).getBoundingRectForPrivacyChipForRotation(2, cutout), ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).getBoundingRectForPrivacyChipForRotation(3, cutout)});
        } catch (RemoteException unused) {
        }
    }

    public final WindowManager.LayoutParams getBarLayoutParamsForRotation(int i) {
        int statusBarHeightForRotation = SystemBarUtils.getStatusBarHeightForRotation(this.mContext, i);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, statusBarHeightForRotation, 2000, -2147483640, -3);
        layoutParams.privateFlags |= 16777216;
        layoutParams.token = new Binder();
        layoutParams.gravity = 48;
        layoutParams.setFitInsetsTypes(0);
        int i2 = this.mDisplayId;
        layoutParams.setTitle("StatusBar".concat(i2 == 0 ? "" : ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i2, "(displayId=", ")")));
        layoutParams.packageName = this.mContext.getPackageName();
        layoutParams.layoutInDisplayCutoutMode = 3;
        InsetsFrameProvider insetsFrameProvider = new InsetsFrameProvider(this.mInsetsSourceOwner, 0, WindowInsets.Type.mandatorySystemGestures());
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.floating_toolbar_menu_button_side_padding);
        if (dimensionPixelSize > 0) {
            insetsFrameProvider.setMinimalInsetsSizeInDisplayCutoutSafe(Insets.of(0, dimensionPixelSize, 0, 0));
        }
        layoutParams.providedInsets = new InsetsFrameProvider[]{new InsetsFrameProvider(this.mInsetsSourceOwner, 0, WindowInsets.Type.statusBars()).setInsetsSize(Insets.of(0, statusBarHeightForRotation, 0, 0)), new InsetsFrameProvider(this.mInsetsSourceOwner, 0, WindowInsets.Type.tappableElement()).setInsetsSize(Insets.of(0, statusBarHeightForRotation, 0, 0)), insetsFrameProvider};
        return layoutParams;
    }

    public final void refreshStatusBarHeight() {
        Trace.beginSection("StatusBarWindowController#refreshStatusBarHeight");
        try {
            int statusBarHeight = SystemBarUtils.getStatusBarHeight(this.mContext);
            if (this.mBarHeight != statusBarHeight) {
                this.mBarHeight = statusBarHeight;
                apply(this.mCurrentState);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void setForceStatusBarVisible(String str, boolean z) {
        LogBuffer logBuffer = this.mLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain(str, LogLevel.DEBUG, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        State state = this.mCurrentState;
        state.mForceStatusBarVisible = z;
        apply(state);
    }

    public final Optional wrapAnimationControllerIfInStatusBar(View view, final ActivityTransitionAnimator.Controller controller) {
        if (view != this.mStatusBarWindowView) {
            return Optional.empty();
        }
        controller.setTransitionContainer(this.mLaunchAnimationContainer);
        return Optional.of(new DelegateTransitionAnimatorController(controller) { // from class: com.android.systemui.statusbar.window.StatusBarWindowControllerImpl.2
            @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
            public final void onTransitionAnimationEnd(boolean z) {
                this.delegate.onTransitionAnimationEnd(z);
                StatusBarWindowControllerImpl.m2598$$Nest$msetLaunchAnimationRunning(StatusBarWindowControllerImpl.this, false, controller.toString());
            }

            @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
            public final void onTransitionAnimationStart(boolean z) {
                this.delegate.onTransitionAnimationStart(z);
                StatusBarWindowControllerImpl.m2598$$Nest$msetLaunchAnimationRunning(StatusBarWindowControllerImpl.this, true, controller.toString());
            }
        });
    }
}
