package com.android.systemui.statusbar.phone;

import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.RemoteAnimationAdapter;
import android.window.RemoteTransition;
import android.window.TransitionFilter;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.ActivityTransitionAnimator$Runner$dispose$1;
import com.android.systemui.animation.ActivityTransitionAnimator$Runner$startAnimation$1;
import com.android.systemui.animation.ActivityTransitionAnimator$registerEphemeralReturnAnimation$returnRunner$1;
import com.android.systemui.animation.RemoteAnimationRunnerCompat;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 implements Runnable {
    public /* synthetic */ boolean $actuallyShowOverLockscreen;
    public /* synthetic */ boolean $animate;
    public /* synthetic */ boolean $collapse;
    public /* synthetic */ ActivityTransitionAnimator.Controller $controller;
    public /* synthetic */ Bundle $extraOptions;
    public /* synthetic */ Intent $fillInIntent;
    public /* synthetic */ PendingIntent $intent;
    public /* synthetic */ Runnable $intentSentUiThreadCallback;
    public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1;
        ActivityTransitionAnimator.Runner runner;
        RemoteAnimationAdapter remoteAnimationAdapter;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl;
        ActivityTransitionAnimator.Runner runner2;
        ActivityTransitionAnimator activityTransitionAnimator;
        CentralSurfacesImpl centralSurfacesImpl;
        ActivityTransitionAnimator.Controller controller;
        CentralSurfacesImpl.AnonymousClass4 anonymousClass4;
        Bundle bundle = this.$extraOptions;
        PendingIntent pendingIntent = this.$intent;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl2 = this.this$0;
        Intent intent = this.$fillInIntent;
        LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 = new LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0();
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$0 = bundle;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$1 = pendingIntent;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$2 = legacyActivityStarterInternalImpl2;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$3 = intent;
        VarHandle.storeStoreFence();
        try {
            ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
            ActivityTransitionAnimator activityTransitionAnimator2 = legacyActivityStarterInternalImpl2.activityTransitionAnimator;
            ActivityTransitionAnimator.Controller controller2 = this.$controller;
            boolean z = this.$animate;
            String creatorPackage = pendingIntent.getCreatorPackage();
            boolean z2 = this.$actuallyShowOverLockscreen;
            LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl3 = this.this$0;
            activityTransitionAnimator2.getClass();
            if (controller2 == null || !z) {
                Log.i("ActivityTransitionAnimator", "Starting intent with no animation");
                ((Number) legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.invoke(CentralSurfaces.getActivityOptions(legacyActivityStarterInternalImpl3.getCurrentShadeDisplayId$1(), null))).intValue();
                if (controller2 != null) {
                    activityTransitionAnimator2.callOnIntentStartedOnMainThread(controller2, false);
                }
            } else {
                CentralSurfacesImpl.AnonymousClass4 anonymousClass42 = activityTransitionAnimator2.callback;
                if (anonymousClass42 == null) {
                    throw new IllegalStateException("ActivityTransitionAnimator.callback must be set before using this animator");
                }
                CentralSurfacesImpl centralSurfacesImpl2 = anonymousClass42.this$0;
                boolean z3 = ((KeyguardStateControllerImpl) centralSurfacesImpl2.mKeyguardStateController).mShowing && !z2;
                ActivityTransitionAnimator.Runner runnerCreateEphemeralRunner = activityTransitionAnimator2.createEphemeralRunner(controller2);
                runnerCreateEphemeralRunner.getClass();
                if (z3) {
                    runner = runnerCreateEphemeralRunner;
                    remoteAnimationAdapter = null;
                } else {
                    runner = runnerCreateEphemeralRunner;
                    remoteAnimationAdapter = new RemoteAnimationAdapter(runnerCreateEphemeralRunner, 500L, 500 - ((long) 150));
                }
                if (creatorPackage == null || remoteAnimationAdapter == null) {
                    legacyActivityStarterInternalImpl = legacyActivityStarterInternalImpl3;
                } else {
                    try {
                        legacyActivityStarterInternalImpl = legacyActivityStarterInternalImpl3;
                    } catch (RemoteException e) {
                        e = e;
                        legacyActivityStarterInternalImpl = legacyActivityStarterInternalImpl3;
                    }
                    try {
                        ActivityTaskManager.getService().registerRemoteAnimationForNextActivityStart(creatorPackage, remoteAnimationAdapter, (IBinder) null);
                    } catch (RemoteException e2) {
                        e = e2;
                        Log.w("ActivityTransitionAnimator", "Unable to register the remote animation", e);
                    }
                }
                if (remoteAnimationAdapter == null || controller2.getTransitionCookie() == null) {
                    runner2 = runner;
                    activityTransitionAnimator = activityTransitionAnimator2;
                    centralSurfacesImpl = centralSurfacesImpl2;
                    controller = controller2;
                    anonymousClass4 = anonymousClass42;
                } else {
                    ActivityTransitionAnimator.TransitionRegister transitionRegister = activityTransitionAnimator2.transitionRegister;
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ActivityTransitionAnimator.Runner runnerCreateEphemeralRunner2 = activityTransitionAnimator2.createEphemeralRunner(new ActivityTransitionAnimator$registerEphemeralReturnAnimation$returnRunner$1(controller2, ref$ObjectRef));
                    runner2 = runner;
                    TransitionFilter transitionFilter = new TransitionFilter();
                    anonymousClass4 = anonymousClass42;
                    activityTransitionAnimator = activityTransitionAnimator2;
                    centralSurfacesImpl = centralSurfacesImpl2;
                    transitionFilter.mTypeSet = new int[]{2, 4};
                    TransitionFilter.Requirement requirement = new TransitionFilter.Requirement();
                    requirement.mLaunchCookie = controller2.getTransitionCookie();
                    controller = controller2;
                    requirement.mModes = new int[]{2, 4};
                    transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement};
                    int i = RemoteAnimationRunnerCompat.$r8$clinit;
                    RemoteTransition remoteTransition = new RemoteTransition(new RemoteAnimationRunnerCompat.AnonymousClass1(runnerCreateEphemeralRunner2), controller.getTransitionCookie() + "_returnTransition");
                    if (transitionRegister != null) {
                        transitionRegister.register$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(transitionFilter, remoteTransition, false);
                    }
                    ActivityTransitionAnimator$Runner$startAnimation$1 activityTransitionAnimator$Runner$startAnimation$1 = new ActivityTransitionAnimator$Runner$startAnimation$1(2);
                    activityTransitionAnimator$Runner$startAnimation$1.$performAnimation = transitionRegister;
                    activityTransitionAnimator$Runner$startAnimation$1.$delegate = remoteTransition;
                    VarHandle.storeStoreFence();
                    ref$ObjectRef.element = activityTransitionAnimator$Runner$startAnimation$1;
                }
                int iIntValue = ((Number) legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.invoke(CentralSurfaces.getActivityOptions(legacyActivityStarterInternalImpl.getCurrentShadeDisplayId$1(), remoteAnimationAdapter))).intValue();
                boolean z4 = iIntValue == 2 || iIntValue == 0 || (iIntValue == 3 && z3);
                Log.i("ActivityTransitionAnimator", "launchResult=" + iIntValue + " willAnimate=" + z4 + " hideKeyguardWithAnimation=" + z3);
                activityTransitionAnimator.callOnIntentStartedOnMainThread(controller, z4);
                if (z4) {
                    runner2.postTimeouts();
                    if (z3) {
                        DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
                        CentralSurfacesImpl$3$$ExternalSyntheticLambda0 centralSurfacesImpl$3$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$3$$ExternalSyntheticLambda0(2);
                        centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$0 = anonymousClass4;
                        centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$1 = runner2;
                        VarHandle.storeStoreFence();
                        ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$3$$ExternalSyntheticLambda0);
                    }
                } else {
                    ActivityTransitionAnimator.Runner runner3 = runner2;
                    Executor executor = ActivityTransitionAnimator.this.mainExecutor;
                    ActivityTransitionAnimator$Runner$dispose$1 activityTransitionAnimator$Runner$dispose$1 = new ActivityTransitionAnimator$Runner$dispose$1(0);
                    activityTransitionAnimator$Runner$dispose$1.this$0 = runner3;
                    VarHandle.storeStoreFence();
                    executor.execute(activityTransitionAnimator$Runner$dispose$1);
                }
            }
            legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 = this;
        } catch (PendingIntent.CanceledException e3) {
            Log.w("LegacyActivityStarterInternalImpl", "Sending intent failed: " + e3);
            legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 = this;
            if (!legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$collapse) {
                ((ShadeController) legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.this$0.shadeControllerLazy.get()).collapseOnMainThread();
            }
        }
        if (legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$intent.isActivity()) {
            ((AssistManager) legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.this$0.assistManagerLazy.get()).hideAssist();
        }
        Runnable runnable = legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.$intentSentUiThreadCallback;
        if (runnable != null) {
            legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1.this$0.mainExecutor.executeDelayed(runnable, 0);
        }
    }
}
