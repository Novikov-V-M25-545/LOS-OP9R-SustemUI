package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityStarterImpl implements ActivityStarter {
    public final ActivityStarterInternal activityStarterInternal;
    public final DelayableExecutor mainExecutor;
    public final StatusBarStateControllerImpl statusBarStateController;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postQSRunnableDismissingKeyguard$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Runnable $runnable;
        public /* synthetic */ ActivityStarterImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ActivityStarterImpl activityStarterImpl = this.this$0;
                    activityStarterImpl.statusBarStateController.mLeaveOpenOnKeyguardHide = true;
                    ActivityStarterInternal activityStarterInternal = activityStarterImpl.activityStarterInternal;
                    Runnable runnable = this.$runnable;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
                    anonymousClass1.$runnable = runnable;
                    anonymousClass1.this$0 = activityStarterImpl;
                    VarHandle.storeStoreFence();
                    ActivityStarterInternal.executeRunnableDismissingKeyguard$default(activityStarterInternal, anonymousClass1, null, false, false, false, false, null, 126);
                    break;
                default:
                    Runnable runnable2 = this.$runnable;
                    if (runnable2 != null) {
                        this.this$0.mainExecutor.executeDelayed(runnable2, 0);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07931 implements Runnable {
        public /* synthetic */ Object $intent;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ActivityStarterImpl this$0;

        public /* synthetic */ RunnableC07931(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.activityStarterInternal.startPendingIntentDismissingKeyguard((PendingIntent) this.$intent, true, (1020 & 4) != 0 ? null : null, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
                    break;
                default:
                    ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.activityStarterInternal, (Intent) this.$intent, true, true, null, 0, null, null, false, null, null, 1016);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ActivityTransitionAnimator.Controller $animationController;
        public /* synthetic */ Object $intent;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ActivityStarterImpl this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.activityStarterInternal.startPendingIntentDismissingKeyguard((PendingIntent) this.$intent, true, (1020 & 4) != 0 ? null : null, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : this.$animationController, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
                    break;
                default:
                    ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.activityStarterInternal, (Intent) this.$intent, true, true, null, 0, this.$animationController, null, false, null, null, 984);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ ActivityTransitionAnimator.Controller $animationController;
        public /* synthetic */ String $customMessage;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ ActivityStarterImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.activityStarterInternal, this.$intent, true, true, null, 0, this.$animationController, this.$customMessage, false, null, null, 920);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ ActivityTransitionAnimator.Controller $animationController;
        public /* synthetic */ String $customMessage;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ UserHandle $userHandle;
        public /* synthetic */ ActivityStarterImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.activityStarterInternal, this.$intent, true, true, null, 0, this.$animationController, this.$customMessage, false, this.$userHandle, null, 664);
        }
    }

    public ActivityStarterImpl(StatusBarStateControllerImpl statusBarStateControllerImpl, DelayableExecutor delayableExecutor, Lazy lazy) {
        this.statusBarStateController = statusBarStateControllerImpl;
        this.mainExecutor = delayableExecutor;
        Object obj = lazy.get();
        obj.getClass();
        this.activityStarterInternal = (ActivityStarterInternal) obj;
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z) {
        this.activityStarterInternal.dismissKeyguardThenExecute(onDismissAction, runnable, z, null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void executeRunnableDismissingKeyguard(Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3) {
        ActivityStarterInternal.executeRunnableDismissingKeyguard$default(this.activityStarterInternal, runnable, runnable2, z, z2, z3, false, null, 96);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void postQSRunnableDismissingKeyguard(Runnable runnable) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$runnable = runnable;
        VarHandle.storeStoreFence();
        this.mainExecutor.executeDelayed(anonymousClass1, 0);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void postStartActivityDismissingKeyguard(PendingIntent pendingIntent) {
        RunnableC07931 runnableC07931 = new RunnableC07931(0);
        runnableC07931.this$0 = this;
        runnableC07931.$intent = pendingIntent;
        VarHandle.storeStoreFence();
        this.mainExecutor.executeDelayed(runnableC07931, 0);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void registerTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie, ActivityTransitionAnimator.ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        this.activityStarterInternal.registerTransition(transitionCookie, controllerFactory, coroutineScope);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final boolean shouldAnimateLaunch(boolean z) {
        return this.activityStarterInternal.shouldAnimateLaunch(z);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivity(Intent intent, boolean z) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z, false, null, 0, null, null, false, null, null, 1020);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivityDismissingKeyguard(ActivityStartOptions activityStartOptions) {
        this.activityStarterInternal.startActivityDismissingKeyguard(activityStartOptions);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent) {
        this.activityStarterInternal.startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : null, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startPendingIntentMaybeDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable, ActivityTransitionAnimator.Controller controller) {
        this.activityStarterInternal.startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startPendingIntentWithoutDismissing(PendingIntent pendingIntent, boolean z, Runnable runnable, ActivityTransitionAnimator.Controller controller, Intent intent, Bundle bundle) {
        this.activityStarterInternal.startPendingIntentDismissingKeyguard(pendingIntent, z, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : intent, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : bundle, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void unregisterTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie) {
        this.activityStarterInternal.unregisterTransition(transitionCookie);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivity(Intent intent, boolean z, boolean z2) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z2, z, null, 0, null, null, false, null, null, 1016);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, String str) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z2, z, null, 0, null, str, false, null, null, 952);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable) {
        this.activityStarterInternal.startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startPendingIntentMaybeDismissingKeyguard(PendingIntent pendingIntent, boolean z, Runnable runnable, ActivityTransitionAnimator.Controller controller, Intent intent, Bundle bundle, String str) {
        this.activityStarterInternal.startPendingIntentDismissingKeyguard(pendingIntent, z, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : intent, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : bundle, (1020 & 512) != 0 ? null : str);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str) {
        this.activityStarterInternal.dismissKeyguardThenExecute(onDismissAction, runnable, z, str);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivity(Intent intent, boolean z, ActivityStarter.Callback callback) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z, false, callback, 0, null, null, false, null, null, 1012);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, String str, ActivityStarter.Callback callback) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z2, z, callback, 0, null, str, false, null, null, 944);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable, View view) {
        this.activityStarterInternal.startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : view, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivity(Intent intent, boolean z, boolean z2, int i) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z2, z, null, i, null, null, false, null, null, 1000);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, String str, ActivityOptions activityOptions, ActivityStarter.Callback callback) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z2, z, callback, 0, null, str, false, null, activityOptions, 432);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable, ActivityTransitionAnimator.Controller controller) {
        this.activityStarterInternal.startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void postStartActivityDismissingKeyguard(PendingIntent pendingIntent, ActivityTransitionAnimator.Controller controller) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        anonymousClass2.$intent = pendingIntent;
        anonymousClass2.$animationController = controller;
        VarHandle.storeStoreFence();
        this.mainExecutor.executeDelayed(anonymousClass2, 0);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2) {
        this.activityStarterInternal.startActivity(intent, z, controller, z2, null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, boolean z3, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, UserHandle userHandle) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(this.activityStarterInternal, intent, z2, z, callback, i, controller, null, z3, userHandle, null, 576);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2, UserHandle userHandle) {
        this.activityStarterInternal.startActivity(intent, z, controller, z2, userHandle);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void postStartActivityDismissingKeyguard(Intent intent, int i) {
        RunnableC07931 runnableC07931 = new RunnableC07931(1);
        runnableC07931.this$0 = this;
        runnableC07931.$intent = intent;
        VarHandle.storeStoreFence();
        this.mainExecutor.executeDelayed(runnableC07931, i);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void postStartActivityDismissingKeyguard(Intent intent, int i, ActivityTransitionAnimator.Controller controller) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        anonymousClass2.$intent = intent;
        anonymousClass2.$animationController = controller;
        VarHandle.storeStoreFence();
        this.mainExecutor.executeDelayed(anonymousClass2, i);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void postStartActivityDismissingKeyguard(Intent intent, int i, ActivityTransitionAnimator.Controller controller, String str) {
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        anonymousClass5.$intent = intent;
        anonymousClass5.$animationController = controller;
        anonymousClass5.$customMessage = str;
        VarHandle.storeStoreFence();
        this.mainExecutor.executeDelayed(anonymousClass5, i);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final void postStartActivityDismissingKeyguard(Intent intent, int i, ActivityTransitionAnimator.Controller controller, String str, UserHandle userHandle) {
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        anonymousClass6.$intent = intent;
        anonymousClass6.$animationController = controller;
        anonymousClass6.$customMessage = str;
        anonymousClass6.$userHandle = userHandle;
        VarHandle.storeStoreFence();
        this.mainExecutor.executeDelayed(anonymousClass6, i);
    }
}
