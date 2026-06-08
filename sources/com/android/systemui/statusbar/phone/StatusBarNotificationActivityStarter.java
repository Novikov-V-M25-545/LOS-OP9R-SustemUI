package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.service.dreams.IDreamManager;
import android.util.EventLog;
import android.view.View;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.util.FrameworkStatsLog;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpUtil;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarNotificationActivityStarter implements NotificationActivityStarter {
    public ActivityIntentHelper mActivityIntentHelper;
    public ActivityStarter mActivityStarter;
    public ActivityTransitionAnimator mActivityTransitionAnimator;
    public Lazy mAssistManagerLazy;
    public Optional mBubblesManagerOptional;
    public NotificationClickNotifier mClickNotifier;
    public CommandQueue mCommandQueue;
    public Context mContext;
    public ShadeDialogContextInteractorImpl mContextInteractor;
    public IDreamManager mDreamManager;
    public HeadsUpManager mHeadsUpManager;
    public boolean mIsCollapsingToShowActivityOverLockscreen;
    public KeyguardManager mKeyguardManager;
    public KeyguardStateController mKeyguardStateController;
    public LockPatternUtils mLockPatternUtils;
    public NotificationLockscreenUserManager mLockscreenUserManager;
    public StatusBarNotificationActivityStarterLogger mLogger;
    public Handler mMainThreadHandler;
    public MetricsLogger mMetricsLogger;
    public NotificationLaunchAnimatorControllerProvider mNotificationAnimationProvider;
    public NotificationShadeWindowController mNotificationShadeWindowController;
    public OnUserInteractionCallbackImpl mOnUserInteractionCallback;
    public PanelExpansionInteractor mPanelExpansionInteractor;
    public PowerInteractor mPowerInteractor;
    public StatusBarNotificationPresenter mPresenter;
    public NotificationRemoteInputManager mRemoteInputManager;
    public ShadeAnimationInteractor mShadeAnimationInteractor;
    public ShadeController mShadeController;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public StatusBarRemoteInputCallback mStatusBarRemoteInputCallback;
    public Executor mUiBgExecutor;
    public UserTracker mUserTracker;
    public NotificationVisibilityProvider mVisibilityProvider;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ OnKeyguardDismissedAction val$action;
        public /* synthetic */ boolean val$animate;
        public /* synthetic */ PendingIntent val$intent;
        public /* synthetic */ boolean val$isActivityIntent;
        public /* synthetic */ boolean val$showOverLockscreen;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            return this.val$action.onDismiss(this.val$intent, this.val$isActivityIntent, this.val$animate, this.val$showOverLockscreen);
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean willRunAnimationOnKeyguard() {
            return this.val$animate;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ StatusBarNotificationActivityStarter this$0;
        public /* synthetic */ boolean val$animate;
        public /* synthetic */ int val$appUid;
        public /* synthetic */ int val$displayId;
        public /* synthetic */ Intent val$intent;
        public /* synthetic */ ExpandableNotificationRow val$row;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            ExpandableNotificationRow expandableNotificationRow = this.val$row;
            int i = this.val$displayId;
            boolean z = this.val$animate;
            Intent intent = this.val$intent;
            int i2 = this.val$appUid;
            StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0 statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0 = new StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0();
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$0 = this;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$2 = i;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$3 = z;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$4 = intent;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$5 = i2;
            VarHandle.storeStoreFence();
            AsyncTask.execute(statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0);
            return true;
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean willRunAnimationOnKeyguard() {
            return this.val$animate;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ StatusBarNotificationActivityStarter this$0;
        public /* synthetic */ boolean val$animate;
        public /* synthetic */ int val$displayId;
        public /* synthetic */ NotificationActivityStarter.SettingsIntent val$intentInfo;
        public /* synthetic */ View val$view;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            NotificationActivityStarter.SettingsIntent settingsIntent = this.val$intentInfo;
            View view = this.val$view;
            int i = this.val$displayId;
            boolean z = this.val$animate;
            StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0 statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0 = new StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0();
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$0 = this;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$1 = settingsIntent;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$2 = view;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$3 = i;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$4 = z;
            VarHandle.storeStoreFence();
            AsyncTask.execute(statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0);
            return true;
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean willRunAnimationOnKeyguard() {
            return this.val$animate;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnKeyguardDismissedAction {
        boolean onDismiss(PendingIntent pendingIntent, boolean z, boolean z2, boolean z3);
    }

    public void launchFullScreenIntent(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.mLogger.buffer;
        int i = 0;
        if (this.mPresenter.mVrMode) {
            LogMessage logMessageObtain = logBuffer.obtain("NotifActivityStarter", LogLevel.DEBUG, new StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0(i), null);
            ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer.commit(logMessageObtain);
            return;
        }
        Executor executor = this.mUiBgExecutor;
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda0 statusBarNotificationActivityStarter$$ExternalSyntheticLambda0 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda0();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(statusBarNotificationActivityStarter$$ExternalSyntheticLambda0);
        PendingIntent pendingIntent = notificationEntry.mSbn.getNotification().fullScreenIntent;
        LogMessage logMessageObtain2 = logBuffer.obtain("NotifActivityStarter", LogLevel.INFO, new StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        Intent intent = pendingIntent.getIntent();
        logMessageImpl.str2 = intent != null ? intent.toString() : null;
        logBuffer.commit(logMessageObtain2);
        try {
            EventLog.writeEvent(36002, notificationEntry.key);
            this.mPowerInteractor.wakeUpForFullScreenIntent();
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            pendingIntent.sendAndReturnResult(null, 0, null, null, null, null, activityOptionsMakeBasic.toBundle());
            notificationEntry.interruption = true;
            notificationEntry.lastFullScreenIntentLaunchTime = SystemClock.elapsedRealtime();
            this.mMetricsLogger.count("note_fullscreen", 1);
            List listQueryIntentComponents = pendingIntent.queryIntentComponents(0);
            FrameworkStatsLog.write(631, pendingIntent.getCreatorUid(), (listQueryIntentComponents.size() <= 0 || listQueryIntentComponents.get(0) == null || ((ResolveInfo) listQueryIntentComponents.get(0)).activityInfo == null || ((ResolveInfo) listQueryIntentComponents.get(0)).activityInfo.name == null) ? "" : ((ResolveInfo) listQueryIntentComponents.get(0)).activityInfo.name);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void performActionAfterKeyguardDismissed(NotificationEntry notificationEntry, OnKeyguardDismissedAction onKeyguardDismissedAction) {
        ActivityStarter activityStarter = this.mActivityStarter;
        NotificationLockscreenUserManager notificationLockscreenUserManager = this.mLockscreenUserManager;
        ActivityIntentHelper activityIntentHelper = this.mActivityIntentHelper;
        LogBuffer logBuffer = this.mLogger.buffer;
        NotificationRemoteInputManager notificationRemoteInputManager = this.mRemoteInputManager;
        RemoteInputController remoteInputController = notificationRemoteInputManager.mRemoteInputController;
        if (remoteInputController != null && remoteInputController.pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null)) {
            notificationRemoteInputManager.closeRemoteInputs();
            LogMessage logMessageObtain = logBuffer.obtain("NotifActivityStarter", LogLevel.DEBUG, new StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0(5), null);
            ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer.commit(logMessageObtain);
            return;
        }
        Notification notification = notificationEntry.mSbn.getNotification();
        PendingIntent pendingIntent = notification.contentIntent;
        if (pendingIntent == null) {
            pendingIntent = notification.fullScreenIntent;
        }
        boolean zIsBubble = notificationEntry.isBubble();
        if (pendingIntent == null && !zIsBubble) {
            LogMessage logMessageObtain2 = logBuffer.obtain("NotifActivityStarter", LogLevel.ERROR, new StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0(3), null);
            ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer.commit(logMessageObtain2);
            return;
        }
        boolean z = false;
        boolean z2 = (pendingIntent == null || !pendingIntent.isActivity() || zIsBubble) ? false : true;
        boolean z3 = z2 && activityIntentHelper.getPendingTargetActivityInfo(pendingIntent, ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mCurrentUserId) == null;
        boolean z4 = !z3 && activityStarter.shouldAnimateLaunch(z2);
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && pendingIntent != null && activityIntentHelper.wouldPendingShowOverLockscreen(pendingIntent, ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mCurrentUserId)) {
            z = true;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$action = onKeyguardDismissedAction;
        anonymousClass1.val$intent = pendingIntent;
        anonymousClass1.val$isActivityIntent = z2;
        anonymousClass1.val$animate = z4;
        anonymousClass1.val$showOverLockscreen = z;
        VarHandle.storeStoreFence();
        if (!z) {
            activityStarter.dismissKeyguardThenExecute(anonymousClass1, null, z3);
        } else {
            this.mIsCollapsingToShowActivityOverLockscreen = true;
            anonymousClass1.onDismiss();
        }
    }

    public final void removeHunAfterClick(ExpandableNotificationRow expandableNotificationRow) {
        String str = expandableNotificationRow.mKey;
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        if (headsUpManager == null || !((HeadsUpManagerImpl) headsUpManager).isHeadsUpEntry(str)) {
            return;
        }
        if (this.mPresenter.mPanelExpansionInteractor.isFullyCollapsed()) {
            HeadsUpUtil.setNeedsHeadsUpDisappearAnimationAfterClick(expandableNotificationRow, true);
        }
        ((HeadsUpManagerImpl) headsUpManager).removeNotification(str, "removeHunAfterClick", true);
    }

    public final void startNotificationGutsIntent(Intent intent, int i, ExpandableNotificationRow expandableNotificationRow) {
        ActivityStarter activityStarter = this.mActivityStarter;
        boolean zShouldAnimateLaunch = activityStarter.shouldAnimateLaunch(true);
        int displayId = this.mContextInteractor.getContext().getDisplayId();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$row = expandableNotificationRow;
        anonymousClass2.val$displayId = displayId;
        anonymousClass2.val$animate = zShouldAnimateLaunch;
        anonymousClass2.val$intent = intent;
        anonymousClass2.val$appUid = i;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass2, null, false);
    }

    public final void startSettingsIntent(View view, NotificationActivityStarter.SettingsIntent settingsIntent) {
        int displayId = this.mContextInteractor.getContext().getDisplayId();
        ActivityStarter activityStarter = this.mActivityStarter;
        boolean zShouldAnimateLaunch = activityStarter.shouldAnimateLaunch(true);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$intentInfo = settingsIntent;
        anonymousClass3.val$view = view;
        anonymousClass3.val$displayId = displayId;
        anonymousClass3.val$animate = zShouldAnimateLaunch;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass3, null, false);
    }
}
