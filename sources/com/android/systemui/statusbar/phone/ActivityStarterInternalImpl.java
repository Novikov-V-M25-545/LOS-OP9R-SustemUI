package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.desktop.DesktopFirstRepository;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.model.SysUiState;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import dagger.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityStarterInternalImpl implements ActivityStarterInternal {
    public final ActivityTransitionAnimator activityTransitionAnimator;
    public final Lazy centralSurfacesOptLazy;
    public final ShadeDialogContextInteractorImpl contextInteractor;
    public final DesktopFirstRepository desktopFirstRepository;
    public final DeviceEntryInteractor deviceEntryInteractor;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final PerDisplayRepository perDisplaySysUiStateRepository;
    public final StatusBarWindowControllerStore statusBarWindowControllerStore;

    public ActivityStarterInternalImpl(Lazy lazy, KeyguardInteractor keyguardInteractor, Lazy lazy2, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, Resources resources, SelectedUserInteractor selectedUserInteractor, DeviceEntryInteractor deviceEntryInteractor, ActivityTransitionAnimator activityTransitionAnimator, DeviceProvisioningInteractor deviceProvisioningInteractor, ActivityIntentHelper activityIntentHelper, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy3, IActivityTaskManager iActivityTaskManager, DelayableExecutor delayableExecutor, CoroutineScope coroutineScope, Lazy lazy4, CommunalSceneInteractor communalSceneInteractor, StatusBarWindowControllerStore statusBarWindowControllerStore, ShadeAnimationInteractor shadeAnimationInteractor, Lazy lazy5, CommandQueue commandQueue, NotificationLockscreenUserManager notificationLockscreenUserManager, PerDisplayRepository perDisplayRepository, DesktopFirstRepository desktopFirstRepository) {
        this.centralSurfacesOptLazy = lazy2;
        this.contextInteractor = shadeDialogContextInteractorImpl;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.perDisplaySysUiStateRepository = perDisplayRepository;
        this.desktopFirstRepository = desktopFirstRepository;
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str) {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
        }
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void executeRunnableDismissingKeyguard(Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
        }
    }

    public final int getCurrentShadeDisplayId() {
        return this.contextInteractor.getContext().getDisplayId();
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void registerTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie, ActivityTransitionAnimator.ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        this.activityTransitionAnimator.registerLongLivedTransitions(transitionCookie, new ActivityStarterInternalImpl$registerTransition$factory$1(controllerFactory, this, controllerFactory.cookie, controllerFactory.component, controllerFactory.launchCujType, controllerFactory.returnCujType), coroutineScope);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final boolean shouldAnimateLaunch(boolean z) {
        long flags;
        if (this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.OCCLUDED) {
            return false;
        }
        SysUiState sysUiState = (SysUiState) this.perDisplaySysUiStateRepository.get(getCurrentShadeDisplayId());
        if (sysUiState == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(getCurrentShadeDisplayId(), "SysUiState is null for display ", "ActivityStarterInternalImpl");
            flags = 0;
        } else {
            flags = sysUiState.getFlags();
        }
        if ((flags & 67108864) != 0) {
            return false;
        }
        if (Intrinsics.areEqual(this.desktopFirstRepository._isDisplayDesktopFirst.get(Integer.valueOf(getCurrentShadeDisplayId())), Boolean.TRUE)) {
            return false;
        }
        if (((Boolean) this.deviceEntryInteractor.isDeviceEntered().getValue()).booleanValue()) {
            return true;
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2, UserHandle userHandle) {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
        }
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void startActivityDismissingKeyguard(ActivityStartOptions activityStartOptions) {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
        }
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, boolean z, Runnable runnable, View view, ActivityTransitionAnimator.Controller controller, boolean z2, boolean z3, Intent intent, Bundle bundle, String str) {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
        }
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void unregisterTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie) {
        this.activityTransitionAnimator.unregister(transitionCookie);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions) {
        startActivityDismissingKeyguard(new ActivityStartOptions(intent, z, z2, callback, i, controller, str, z3, userHandle, activityOptions));
    }
}
