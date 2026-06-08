package com.android.systemui.wmshell;

import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.service.dreams.IDreamManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.model.SysUiState;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.NotifPipelineFlags;
import com.android.systemui.statusbar.notification.NotificationChannelHelper;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.topui.TopUiController;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$$ExternalSyntheticLambda17;
import com.android.wm.shell.bubbles.BubbleController$$ExternalSyntheticLambda18;
import com.android.wm.shell.bubbles.BubbleController$6$$ExternalSyntheticLambda0;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda1;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda10;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda16;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda7;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda9;
import com.android.wm.shell.bubbles.BubbleEntry;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BubblesManager {
    public final IStatusBarService mBarService;
    public final Bubbles mBubbles;
    public final List mCallbacks = new ArrayList();
    public final CommonNotifCollection mCommonNotifCollection;
    public final Context mContext;
    public final IDreamManager mDreamManager;
    public boolean mDreamingOrInPreview;
    public boolean mKeyguardShowing;
    public final KeyguardStateController mKeyguardStateController;
    public final NotificationLockscreenUserManager mNotifUserManager;
    public final INotificationManager mNotificationManager;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public boolean mPanelExpanded;
    public final SensitiveNotificationProtectionController mSensitiveNotifProtectionController;
    public final AnonymousClass4 mSensitiveStateChangedListener;
    public final ShadeController mShadeController;
    public final StatusBarWindowCallback mStatusBarWindowCallback;
    public final Executor mSysuiMainExecutor;
    public final Executor mSysuiUiBgExecutor;
    public final TopUiController mTopUiController;
    public final NotificationVisibilityProvider mVisibilityProvider;
    public final VisualInterruptionDecisionProvider mVisualInterruptionDecisionProvider;

    /* JADX INFO: renamed from: com.android.systemui.wmshell.BubblesManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            BubblesManager bubblesManager = this.this$0;
            Executor executor = bubblesManager.mSysuiUiBgExecutor;
            BubblesManager$$ExternalSyntheticLambda1 bubblesManager$$ExternalSyntheticLambda1 = new BubblesManager$$ExternalSyntheticLambda1();
            bubblesManager$$ExternalSyntheticLambda1.f$0 = bubblesManager;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.BubblesManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ZenModeController.Callback {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onConfigChanged() {
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.this$0.mBubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$6$$ExternalSyntheticLambda0 bubbleController$6$$ExternalSyntheticLambda0 = new BubbleController$6$$ExternalSyntheticLambda0(2);
            bubbleController$6$$ExternalSyntheticLambda0.f$0 = bubblesImpl;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$6$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onZenChanged() {
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.this$0.mBubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$6$$ExternalSyntheticLambda0 bubbleController$6$$ExternalSyntheticLambda0 = new BubbleController$6$$ExternalSyntheticLambda0(2);
            bubbleController$6$$ExternalSyntheticLambda0.f$0 = bubblesImpl;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$6$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.BubblesManager$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onCurrentProfilesChanged(SparseArray sparseArray) {
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.this$0.mBubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda18 bubbleController$$ExternalSyntheticLambda18 = new BubbleController$$ExternalSyntheticLambda18(3);
            bubbleController$$ExternalSyntheticLambda18.f$0 = bubblesImpl;
            bubbleController$$ExternalSyntheticLambda18.f$1 = sparseArray;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda18);
        }

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserChanged(int i) {
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.this$0.mBubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda16 bubbleController$BubblesImpl$$ExternalSyntheticLambda16 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda16(1);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda16.f$0 = bubblesImpl;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda16.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda16);
        }

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserRemoved(int i) {
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.this$0.mBubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda16 bubbleController$BubblesImpl$$ExternalSyntheticLambda16 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda16(0);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda16.f$0 = bubblesImpl;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda16.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda16);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.BubblesManager$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ BubblesManager this$0;
        public /* synthetic */ Bubbles val$bubbles;

        @Override // java.lang.Runnable
        public final void run() {
            Bubbles bubbles = this.val$bubbles;
            boolean zIsSensitiveStateActive = ((SensitiveNotificationProtectionControllerImpl) this.this$0.mSensitiveNotifProtectionController).isSensitiveStateActive();
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda1 bubbleController$BubblesImpl$$ExternalSyntheticLambda1 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda1(2);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$0 = bubblesImpl;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$1 = zIsSensitiveStateActive;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.BubblesManager$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 {
        public /* synthetic */ BubblesManager this$0;
        public /* synthetic */ SysUiState val$sysUiState;
        public /* synthetic */ Executor val$sysuiMainExecutor;

        public final void onStackExpandChanged(boolean z) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, "Updating bubbles_expanded sys flag to %b", new Object[]{Boolean.valueOf(z)});
            Executor executor = this.val$sysuiMainExecutor;
            SysUiState sysUiState = this.val$sysUiState;
            BubblesManager$5$$ExternalSyntheticLambda6 bubblesManager$5$$ExternalSyntheticLambda6 = new BubblesManager$5$$ExternalSyntheticLambda6(0);
            bubblesManager$5$$ExternalSyntheticLambda6.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda6.f$1 = sysUiState;
            bubblesManager$5$$ExternalSyntheticLambda6.f$2 = z;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda6);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.BubblesManager$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements NotifCollectionListener {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryAdded(NotificationEntry notificationEntry) {
            BubblesManager bubblesManager = this.this$0;
            VisualInterruptionDecisionProviderImpl visualInterruptionDecisionProviderImpl = (VisualInterruptionDecisionProviderImpl) bubblesManager.mVisualInterruptionDecisionProvider;
            visualInterruptionDecisionProviderImpl.getClass();
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#makeAndLogBubbleDecision");
            }
            try {
                if (!visualInterruptionDecisionProviderImpl.started) {
                    throw new IllegalStateException("Check failed.");
                }
                VisualInterruptionType visualInterruptionType = VisualInterruptionType.BUBBLE;
                VisualInterruptionDecisionProviderImpl.LoggableDecision loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkConditions(visualInterruptionType);
                if (loggableDecisionCheckConditions == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkFilters(visualInterruptionType, notificationEntry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressInterruptions(notificationEntry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressAwakeInterruptions()) == null) {
                    loggableDecisionCheckConditions = VisualInterruptionDecisionProviderImpl.LoggableDecision.unsuppressed;
                }
                visualInterruptionDecisionProviderImpl.logDecision(visualInterruptionType, notificationEntry, loggableDecisionCheckConditions);
                if (loggableDecisionCheckConditions.decision.shouldInterrupt && notificationEntry.isBubble()) {
                    Bubbles bubbles = bubblesManager.mBubbles;
                    BubbleEntry bubbleEntryNotifToBubbleEntry = bubblesManager.notifToBubbleEntry(notificationEntry);
                    BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
                    ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
                    BubbleController$BubblesImpl$$ExternalSyntheticLambda9 bubbleController$BubblesImpl$$ExternalSyntheticLambda9 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda9(1);
                    bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$0 = bubblesImpl;
                    bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$1 = bubbleEntryNotifToBubbleEntry;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda9);
                }
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            if (i == 8 || i == 9 || i == 7 || i == 5) {
                BubblesManager bubblesManager = this.this$0;
                Bubbles bubbles = bubblesManager.mBubbles;
                BubbleEntry bubbleEntryNotifToBubbleEntry = bubblesManager.notifToBubbleEntry(notificationEntry);
                BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
                ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
                BubbleController$BubblesImpl$$ExternalSyntheticLambda9 bubbleController$BubblesImpl$$ExternalSyntheticLambda9 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda9(2);
                bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$0 = bubblesImpl;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$1 = bubbleEntryNotifToBubbleEntry;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda9);
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry, UpdateSource updateSource) {
            BubblesManager bubblesManager = this.this$0;
            boolean z = updateSource != UpdateSource.SystemUi;
            Bubbles bubbles = bubblesManager.mBubbles;
            BubbleEntry bubbleEntryNotifToBubbleEntry = bubblesManager.notifToBubbleEntry(notificationEntry);
            VisualInterruptionDecisionProviderImpl visualInterruptionDecisionProviderImpl = (VisualInterruptionDecisionProviderImpl) bubblesManager.mVisualInterruptionDecisionProvider;
            visualInterruptionDecisionProviderImpl.getClass();
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#makeAndLogBubbleDecision");
            }
            try {
                if (!visualInterruptionDecisionProviderImpl.started) {
                    throw new IllegalStateException("Check failed.");
                }
                VisualInterruptionType visualInterruptionType = VisualInterruptionType.BUBBLE;
                VisualInterruptionDecisionProviderImpl.LoggableDecision loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkConditions(visualInterruptionType);
                if (loggableDecisionCheckConditions == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkFilters(visualInterruptionType, notificationEntry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressInterruptions(notificationEntry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressAwakeInterruptions()) == null) {
                    loggableDecisionCheckConditions = VisualInterruptionDecisionProviderImpl.LoggableDecision.unsuppressed;
                }
                visualInterruptionDecisionProviderImpl.logDecision(visualInterruptionType, notificationEntry, loggableDecisionCheckConditions);
                boolean z2 = loggableDecisionCheckConditions.decision.shouldInterrupt;
                BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
                ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
                BubbleController$BubblesImpl$$ExternalSyntheticLambda10 bubbleController$BubblesImpl$$ExternalSyntheticLambda10 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda10();
                bubbleController$BubblesImpl$$ExternalSyntheticLambda10.f$0 = bubblesImpl;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda10.f$1 = bubbleEntryNotifToBubbleEntry;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda10.f$2 = z2;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda10.f$3 = z;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda10);
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.this$0.mBubbles;
            bubblesImpl.getClass();
            if (i == 2 || i == 3) {
                ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
                BubbleController$BubblesImpl$$ExternalSyntheticLambda7 bubbleController$BubblesImpl$$ExternalSyntheticLambda7 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda7();
                bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$0 = bubblesImpl;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$1 = str;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$2 = userHandle;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$3 = notificationChannel;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$4 = i;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda7);
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            boolean z;
            BubblesManager bubblesManager = this.this$0;
            String[] orderedKeys = rankingMap.getOrderedKeys();
            HashMap map = new HashMap();
            for (String str : orderedKeys) {
                NotificationEntry entry = ((NotifPipeline) bubblesManager.mCommonNotifCollection).mNotifCollection.getEntry(str);
                BubbleEntry bubbleEntryNotifToBubbleEntry = entry != null ? bubblesManager.notifToBubbleEntry(entry) : null;
                if (entry != null) {
                    VisualInterruptionDecisionProviderImpl visualInterruptionDecisionProviderImpl = (VisualInterruptionDecisionProviderImpl) bubblesManager.mVisualInterruptionDecisionProvider;
                    visualInterruptionDecisionProviderImpl.getClass();
                    boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                    if (zIsTagEnabled) {
                        Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#makeAndLogBubbleDecision");
                    }
                    try {
                        if (!visualInterruptionDecisionProviderImpl.started) {
                            throw new IllegalStateException("Check failed.");
                        }
                        VisualInterruptionType visualInterruptionType = VisualInterruptionType.BUBBLE;
                        VisualInterruptionDecisionProviderImpl.LoggableDecision loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkConditions(visualInterruptionType);
                        if (loggableDecisionCheckConditions == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkFilters(visualInterruptionType, entry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressInterruptions(entry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressAwakeInterruptions()) == null) {
                            loggableDecisionCheckConditions = VisualInterruptionDecisionProviderImpl.LoggableDecision.unsuppressed;
                        }
                        visualInterruptionDecisionProviderImpl.logDecision(visualInterruptionType, entry, loggableDecisionCheckConditions);
                        z = loggableDecisionCheckConditions.decision.shouldInterrupt;
                    } finally {
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    }
                } else {
                    z = false;
                }
                map.put(str, new Pair(bubbleEntryNotifToBubbleEntry, Boolean.valueOf(z)));
            }
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubblesManager.mBubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda17 bubbleController$$ExternalSyntheticLambda17 = new BubbleController$$ExternalSyntheticLambda17(1);
            bubbleController$$ExternalSyntheticLambda17.f$0 = bubblesImpl;
            bubbleController$$ExternalSyntheticLambda17.f$1 = rankingMap;
            bubbleController$$ExternalSyntheticLambda17.f$2 = map;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda17);
        }
    }

    public BubblesManager(Context context, Bubbles bubbles, NotificationShadeWindowController notificationShadeWindowController, TopUiController topUiController, KeyguardStateController keyguardStateController, ShadeController shadeController, IStatusBarService iStatusBarService, INotificationManager iNotificationManager, IDreamManager iDreamManager, NotificationVisibilityProvider notificationVisibilityProvider, VisualInterruptionDecisionProvider visualInterruptionDecisionProvider, ZenModeController zenModeController, NotificationLockscreenUserManager notificationLockscreenUserManager, SensitiveNotificationProtectionController sensitiveNotificationProtectionController, CommonNotifCollection commonNotifCollection, NotifPipeline notifPipeline, SysUiState sysUiState, FeatureFlags featureFlags, NotifPipelineFlags notifPipelineFlags, Executor executor, Executor executor2) {
        this.mContext = context;
        this.mBubbles = bubbles;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mTopUiController = topUiController;
        this.mKeyguardStateController = keyguardStateController;
        this.mShadeController = shadeController;
        this.mNotificationManager = iNotificationManager;
        this.mDreamManager = iDreamManager;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mVisualInterruptionDecisionProvider = visualInterruptionDecisionProvider;
        this.mNotifUserManager = notificationLockscreenUserManager;
        this.mSensitiveNotifProtectionController = sensitiveNotificationProtectionController;
        this.mCommonNotifCollection = commonNotifCollection;
        this.mSysuiMainExecutor = executor;
        this.mSysuiUiBgExecutor = executor2;
        this.mBarService = iStatusBarService == null ? IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar")) : iStatusBarService;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addCollectionListener(anonymousClass6);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        ((ZenModeControllerImpl) zenModeController).addCallback(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mListeners.add(anonymousClass3);
        BubblesManager$$ExternalSyntheticLambda0 bubblesManager$$ExternalSyntheticLambda0 = new BubblesManager$$ExternalSyntheticLambda0();
        bubblesManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarWindowCallback = bubblesManager$$ExternalSyntheticLambda0;
        ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).registerCallback(bubblesManager$$ExternalSyntheticLambda0);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$bubbles = bubbles;
        VarHandle.storeStoreFence();
        this.mSensitiveStateChangedListener = anonymousClass4;
        ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionController).mListeners.addIfAbsent(anonymousClass4);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        anonymousClass5.val$sysuiMainExecutor = executor;
        anonymousClass5.val$sysUiState = sysUiState;
        VarHandle.storeStoreFence();
        BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
        ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
        BubbleController$$ExternalSyntheticLambda18 bubbleController$$ExternalSyntheticLambda18 = new BubbleController$$ExternalSyntheticLambda18(4);
        bubbleController$$ExternalSyntheticLambda18.f$0 = bubblesImpl;
        bubbleController$$ExternalSyntheticLambda18.f$1 = anonymousClass5;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda18);
    }

    public static boolean areBubblesEnabled(Context context, UserHandle userHandle) {
        return userHandle.getIdentifier() < 0 ? Settings.Secure.getInt(context.getContentResolver(), "notification_bubbles", 0) == 1 : Settings.Secure.getIntForUser(context.getContentResolver(), "notification_bubbles", 0, userHandle.getIdentifier()) == 1;
    }

    public final void expandStackAndSelectBubble(NotificationEntry notificationEntry) {
        BubbleEntry bubbleEntryNotifToBubbleEntry = notifToBubbleEntry(notificationEntry);
        BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.mBubbles;
        ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda9 bubbleController$BubblesImpl$$ExternalSyntheticLambda9 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda9(0);
        bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$0 = bubblesImpl;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$1 = bubbleEntryNotifToBubbleEntry;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda9);
    }

    public BubbleEntry notifToBubbleEntry(NotificationEntry notificationEntry) {
        boolean z;
        StatusBarNotification statusBarNotification = notificationEntry.mSbn;
        NotificationListenerService.Ranking ranking = notificationEntry.mRanking;
        if (statusBarNotification.isNonDismissable()) {
            z = false;
        } else {
            notificationEntry.mSbn.isOngoing();
            z = true;
        }
        boolean zShouldSuppressVisualEffect = notificationEntry.shouldSuppressVisualEffect(64);
        boolean zShouldSuppressVisualEffect2 = notificationEntry.shouldSuppressVisualEffect(LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
        boolean zShouldSuppressVisualEffect3 = notificationEntry.shouldSuppressVisualEffect(16);
        BubbleEntry bubbleEntry = new BubbleEntry();
        bubbleEntry.mSbn = statusBarNotification;
        bubbleEntry.mRanking = ranking;
        bubbleEntry.mIsDismissable = z;
        bubbleEntry.mShouldSuppressNotificationDot = zShouldSuppressVisualEffect;
        bubbleEntry.mShouldSuppressNotificationList = zShouldSuppressVisualEffect2;
        bubbleEntry.mShouldSuppressPeek = zShouldSuppressVisualEffect3;
        return bubbleEntry;
    }

    public final void onUserChangedBubble(NotificationEntry notificationEntry, boolean z) {
        NotificationChannel channel = notificationEntry.mRanking.getChannel();
        String packageName = notificationEntry.mSbn.getPackageName();
        int uid = notificationEntry.mSbn.getUid();
        if (channel == null || packageName == null) {
            return;
        }
        notificationEntry.isBubble();
        if (!z) {
            notificationEntry.mSbn.getNotification().flags &= -4097;
        } else if (notificationEntry.mBubbleMetadata != null && notificationEntry.mRanking.canBubble()) {
            notificationEntry.mSbn.getNotification().flags |= LineageHardwareManager.FEATURE_AUTO_CONTRAST;
        }
        notificationEntry.isBubble();
        try {
            this.mBarService.onNotificationBubbleChanged(notificationEntry.key, z, 3);
        } catch (RemoteException unused) {
        }
        NotificationChannel notificationChannelCreateConversationChannelIfNeeded = NotificationChannelHelper.createConversationChannelIfNeeded(this.mContext, this.mNotificationManager, notificationEntry.mRanking, notificationEntry.mSbn, channel);
        notificationChannelCreateConversationChannelIfNeeded.setAllowBubbles(z);
        try {
            int bubblePreferenceForPackage = this.mNotificationManager.getBubblePreferenceForPackage(packageName, uid);
            if (z && bubblePreferenceForPackage == 0) {
                this.mNotificationManager.setBubblesAllowed(packageName, uid, 2);
            }
            this.mNotificationManager.updateNotificationChannelForPackage(packageName, uid, notificationChannelCreateConversationChannelIfNeeded);
        } catch (RemoteException e) {
            Log.e("Bubbles", e.getMessage());
        }
        if (z) {
            this.mShadeController.collapseShade(true);
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            if (expandableNotificationRow != null) {
                expandableNotificationRow.updateBubbleButton();
            }
        }
    }
}
