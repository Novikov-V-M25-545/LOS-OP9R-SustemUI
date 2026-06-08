package com.android.systemui.statusbar.notification.collection;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator$mLifetimeExtender$1;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$$ExternalSyntheticLambda10;
import com.android.systemui.statusbar.notification.row.NotificationActionClickManager;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarterLogger;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ExecutorImpl.ExecutionToken;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationEntryAdapter implements EntryAdapter {
    public NotificationEntry entry;
    public HeadsUpManager headsUpManager;
    public HighPriorityProvider highPriorityProvider;
    public NotifPipeline notifPipeline;
    public NotificationActionClickManager notificationActionClickManager;
    public NotificationActivityStarter notificationActivityStarter;
    public OnUserInteractionCallbackImpl onUserInteractionCallback;
    public PeopleNotificationIdentifierImpl peopleNotificationIdentifier;
    public VisualStabilityCoordinator visualStabilityCoordinator;

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void addOnSensitivityChangedListener(NotificationStackScrollLayout.AnonymousClass7 anonymousClass7) {
        this.entry.mOnSensitivityChangedListeners.addIfAbsent(anonymousClass7);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canDragAndDrop() {
        NotificationEntry notificationEntry = this.entry;
        boolean zCanBubble = notificationEntry.mRanking.canBubble();
        Notification notification = notificationEntry.mSbn.getNotification();
        PendingIntent pendingIntent = notification.contentIntent;
        if (pendingIntent == null) {
            pendingIntent = notification.fullScreenIntent;
        }
        return (pendingIntent == null || !pendingIntent.isActivity() || zCanBubble) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canPeek() {
        return this.entry.isStickyAndNotDemoted();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void endLifetimeExtension(NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12, GutsCoordinator$mLifetimeExtender$1 gutsCoordinator$mLifetimeExtender$1) {
        if (notifCollection$$ExternalSyntheticLambda12 != null) {
            notifCollection$$ExternalSyntheticLambda12.onEndLifetimeExtension(gutsCoordinator$mLifetimeExtender$1, this.entry);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getBackingHashCode() {
        return this.entry.hashCode();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getBundleType() {
        Log.wtf("NotifEntryAdapter", "getBundleType() called on non-bundle entry");
        return -1;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getContrastedColor(int i, Context context, boolean z) {
        int i2;
        NotificationEntry notificationEntry = this.entry;
        int i3 = z ? 0 : notificationEntry.mSbn.getNotification().color;
        if (notificationEntry.mCachedContrastColorIsFor == i3 && (i2 = notificationEntry.mCachedContrastColor) != 1) {
            return i2;
        }
        int iResolveContrastColor = ContrastColorUtil.resolveContrastColor(context, i3, i);
        notificationEntry.mCachedContrastColorIsFor = i3;
        notificationEntry.mCachedContrastColor = iResolveContrastColor;
        return iResolveContrastColor;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final IconPack getIcons() {
        return this.entry.mIcons;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final String getKey() {
        return this.entry.key;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final PipelineEntry getParent() {
        return this.entry.attachState.parent;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getPeopleNotificationType() {
        return this.peopleNotificationIdentifier.getPeopleNotificationType(this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final NotificationListenerService.Ranking getRanking() {
        return this.entry.mRanking;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final RemoteInputEntryAdapter getRemoteInputEntryAdapter() {
        return this.entry.mRemoteInputEntryAdapter;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final ExpandableNotificationRow getRow() {
        return this.entry.row;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final StatusBarNotification getSbn() {
        return this.entry.mSbn;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getSectionBucket() {
        return this.entry.bucket;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final String getStyle() {
        return this.entry.getNotificationStyle();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final String getSummarization() {
        NotificationListenerService.Ranking ranking = this.entry.mRanking;
        if (ranking != null) {
            return ranking.getSummarization();
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getTargetSdk() {
        return this.entry.targetSdk;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final long getWhen() {
        return this.entry.mSbn.getNotification().getWhen();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isAmbient() {
        return this.entry.mRanking.isAmbient();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBlockable() {
        return this.entry.mBlockable;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBubble() {
        return this.entry.isBubble();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBundled() {
        NotificationEntry notificationEntry = this.entry;
        return notificationEntry.isBundled() || NotificationEntryAdapterKt.access$isDebugBundled(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isClearable() {
        return this.entry.isClearable();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isColorized() {
        Notification notification;
        StatusBarNotification statusBarNotification = this.entry.mSbn;
        if (statusBarNotification == null || (notification = statusBarNotification.getNotification()) == null) {
            return false;
        }
        return notification.isColorized();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isFullScreenCapable() {
        return this.entry.mSbn.getNotification().fullScreenIntent != null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isGroupRoot() {
        if (isTopLevelEntry() || getParent() == null) {
            return false;
        }
        NotificationEntry notificationEntry = this.entry;
        PipelineEntry pipelineEntry = notificationEntry.attachState.parent;
        GroupEntry groupEntry = pipelineEntry instanceof GroupEntry ? (GroupEntry) pipelineEntry : null;
        return Intrinsics.areEqual(groupEntry != null ? groupEntry.mSummary : null, notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isHighPriority() {
        return this.highPriorityProvider.isHighPriority(this.entry, true);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isMarkedForUserTriggeredMovement() {
        return this.entry.mIsMarkedForUserTriggeredMovement;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isParentDismissed() {
        return this.entry.mDismissState == NotificationEntry.DismissState.PARENT_DISMISSED;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isPromotedOngoing() {
        return this.entry.mSbn.getNotification().isPromotedOngoing();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isSeenInShade() {
        return this.entry.isSeenInShade;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final StateFlowImpl isSensitive() {
        return this.entry.mSensitive;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isTopLevelEntry() {
        if (getParent() != null) {
            return getParent() == GroupEntry.ROOT_ENTRY || (getParent() instanceof BundleEntry);
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isViewBacked() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void markForReinflation(RowContentBindStage rowContentBindStage) {
        RowContentBindParams rowContentBindParams = (RowContentBindParams) rowContentBindStage.getStageParams(this.entry);
        rowContentBindParams.mViewsNeedReinflation = true;
        rowContentBindParams.mDirtyContentViews = rowContentBindParams.mContentViews | rowContentBindParams.mDirtyContentViews;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void markForUserTriggeredMovement(boolean z) {
        this.entry.mIsMarkedForUserTriggeredMovement = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForApp() {
        NotificationEntry notificationEntry = this.entry;
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (NotificationEntry notificationEntry2 : this.notifPipeline.getAllNotifs()) {
            if (Intrinsics.areEqual(notificationEntry2.mSbn.getPackageName(), notificationEntry.mSbn.getPackageName()) && Intrinsics.areEqual(notificationEntry2.mSbn.getUser(), notificationEntry.mSbn.getUser()) && (notificationEntry2.isBundled() || NotificationEntryAdapterKt.access$isDebugBundled(notificationEntry2))) {
                this.visualStabilityCoordinator.temporarilyAllowFreeMovement(notificationEntry2, jUptimeMillis);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForEntry() {
        List attachedChildren;
        VisualStabilityCoordinator visualStabilityCoordinator = this.visualStabilityCoordinator;
        NotificationEntry notificationEntry = this.entry;
        visualStabilityCoordinator.temporarilyAllowFreeMovement(notificationEntry, SystemClock.uptimeMillis());
        if (!isGroupRoot() || (attachedChildren = notificationEntry.row.getAttachedChildren()) == null) {
            return;
        }
        Iterator it = attachedChildren.iterator();
        while (it.hasNext()) {
            ((ExpandableNotificationRow) it.next()).mEntryAdapter.onBundleDisabledForEntry();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onDragSuccess() {
        NotificationActivityStarter notificationActivityStarter = this.notificationActivityStarter;
        NotificationEntry notificationEntry = this.entry;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = (StatusBarNotificationActivityStarter) notificationActivityStarter;
        NotificationVisibility notificationVisibilityObtain = ((NotificationVisibilityProviderImpl) statusBarNotificationActivityStarter.mVisibilityProvider).obtain(notificationEntry);
        String str = notificationEntry.key;
        int i = 0;
        if ((notificationEntry.mSbn.getNotification().flags & 16) != 16) {
            statusBarNotificationActivityStarter.mRemoteInputManager.getClass();
        } else {
            NotifCollection.FutureDismissal futureDismissalRegisterFutureDismissal = statusBarNotificationActivityStarter.mOnUserInteractionCallback.registerFutureDismissal(notificationEntry, 1);
            Handler handler = statusBarNotificationActivityStarter.mMainThreadHandler;
            StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6 statusBarNotificationActivityStarter$$ExternalSyntheticLambda6 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6(i);
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda6.f$0 = statusBarNotificationActivityStarter;
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda6.f$1 = futureDismissalRegisterFutureDismissal;
            VarHandle.storeStoreFence();
            handler.post(statusBarNotificationActivityStarter$$ExternalSyntheticLambda6);
        }
        statusBarNotificationActivityStarter.mClickNotifier.onNotificationClick(str, notificationVisibilityObtain);
        statusBarNotificationActivityStarter.mIsCollapsingToShowActivityOverLockscreen = false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onEntryAnimatingAwayEnded() {
        HeadsUpManager headsUpManager = this.headsUpManager;
        NotificationEntry notificationEntry = this.entry;
        Iterator it = ((HeadsUpManagerImpl) headsUpManager).mListeners.listeners.iterator();
        while (it.hasNext()) {
            ((OnHeadsUpChangedListener) it.next()).onHeadsUpAnimatingAwayEnded(notificationEntry);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onEntryClicked(ExpandableNotificationRow expandableNotificationRow) {
        NotificationActivityStarter notificationActivityStarter = this.notificationActivityStarter;
        NotificationEntry notificationEntry = this.entry;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = (StatusBarNotificationActivityStarter) notificationActivityStarter;
        StatusBarNotificationActivityStarterLogger statusBarNotificationActivityStarterLogger = statusBarNotificationActivityStarter.mLogger;
        boolean zIsHeadsUpState = expandableNotificationRow.isHeadsUpState();
        KeyguardStateController keyguardStateController = statusBarNotificationActivityStarter.mKeyguardStateController;
        keyguardStateController.getClass();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        boolean z = keyguardStateControllerImpl.mShowing && !keyguardStateControllerImpl.mOccluded;
        boolean z2 = ((NotificationShadeWindowControllerImpl) statusBarNotificationActivityStarter.mNotificationShadeWindowController).mCurrentState.shadeOrQsExpanded;
        LogBuffer logBuffer = statusBarNotificationActivityStarterLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifActivityStarter", LogLevel.DEBUG, new StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl.bool1 = zIsHeadsUpState;
        logMessageImpl.bool2 = z;
        logMessageImpl.bool3 = z2;
        logBuffer.commit(logMessageObtain);
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5 statusBarNotificationActivityStarter$$ExternalSyntheticLambda5 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda5.f$0 = statusBarNotificationActivityStarter;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda5.f$1 = notificationEntry;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda5.f$2 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        statusBarNotificationActivityStarter.performActionAfterKeyguardDismissed(notificationEntry, statusBarNotificationActivityStarter$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onImportanceChanged() {
        VisualStabilityCoordinator visualStabilityCoordinator = this.visualStabilityCoordinator;
        NotificationEntry notificationEntry = this.entry;
        long jUptimeMillis = SystemClock.uptimeMillis();
        visualStabilityCoordinator.getClass();
        String str = notificationEntry.key;
        VisualStabilityCoordinator.AnonymousClass2 anonymousClass2 = visualStabilityCoordinator.mNotifStabilityManager;
        boolean zIsSectionChangeAllowed = anonymousClass2.isSectionChangeAllowed(notificationEntry);
        if (visualStabilityCoordinator.mEntriesThatCanChangeSection.containsKey(str)) {
            ((Runnable) visualStabilityCoordinator.mEntriesThatCanChangeSection.get(str)).run();
        }
        Map map = visualStabilityCoordinator.mEntriesThatCanChangeSection;
        DelayableExecutor delayableExecutor = visualStabilityCoordinator.mDelayableExecutor;
        VisualStabilityCoordinator$$ExternalSyntheticLambda1 visualStabilityCoordinator$$ExternalSyntheticLambda1 = new VisualStabilityCoordinator$$ExternalSyntheticLambda1(0);
        visualStabilityCoordinator$$ExternalSyntheticLambda1.f$0 = visualStabilityCoordinator;
        visualStabilityCoordinator$$ExternalSyntheticLambda1.f$1 = str;
        VarHandle.storeStoreFence();
        delayableExecutor.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ExecutorImpl executorImpl = (ExecutorImpl) delayableExecutor;
        ExecutorImpl.ExecutionToken executionToken = executorImpl.new ExecutionToken(visualStabilityCoordinator$$ExternalSyntheticLambda1);
        executorImpl.mHandler.sendMessageAtTime(executorImpl.mHandler.obtainMessage(0, executionToken), timeUnit.toMillis(jUptimeMillis + 500));
        map.put(str, executionToken);
        if (zIsSectionChangeAllowed) {
            return;
        }
        anonymousClass2.invalidateList("temporarilyAllowSectionChanges");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationActionClicked() {
        NotificationActionClickManager notificationActionClickManager = this.notificationActionClickManager;
        NotificationEntry notificationEntry = this.entry;
        Iterator it = notificationActionClickManager.actionClickListeners.listeners.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(notificationEntry);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationBubbleIconClicked() {
        NotificationActivityStarter notificationActivityStarter = this.notificationActivityStarter;
        NotificationEntry notificationEntry = this.entry;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = (StatusBarNotificationActivityStarter) notificationActivityStarter;
        statusBarNotificationActivityStarter.getClass();
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda2 statusBarNotificationActivityStarter$$ExternalSyntheticLambda2 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda2(0);
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda2.f$0 = statusBarNotificationActivityStarter;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda2.f$1 = notificationEntry;
        VarHandle.storeStoreFence();
        if (notificationEntry.isBubble()) {
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda2.run();
            return;
        }
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda3 statusBarNotificationActivityStarter$$ExternalSyntheticLambda3 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda3();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda3.f$0 = statusBarNotificationActivityStarter$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        statusBarNotificationActivityStarter.performActionAfterKeyguardDismissed(notificationEntry, statusBarNotificationActivityStarter$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void prepareForInflation() {
        this.entry.mSbn.clearPackageContext();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final Runnable registerFutureDismissal() {
        return this.onUserInteractionCallback.registerFutureDismissal(this.entry, 2);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void removeOnSensitivityChangedListener(NotificationStackScrollLayout.AnonymousClass7 anonymousClass7) {
        this.entry.mOnSensitivityChangedListeners.remove(anonymousClass7);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void requestRebind(RowContentBindStage rowContentBindStage, ExpandableNotificationRow$$ExternalSyntheticLambda10 expandableNotificationRow$$ExternalSyntheticLambda10) {
        rowContentBindStage.requestRebind(this.entry, expandableNotificationRow$$ExternalSyntheticLambda10);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void setInlineControlsShown(boolean z) {
        HeadsUpManager headsUpManager = this.headsUpManager;
        NotificationEntry notificationEntry = this.entry;
        HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) headsUpManager;
        headsUpManagerImpl.getClass();
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = headsUpManagerImpl.getHeadsUpEntry(notificationEntry.key);
        if (headsUpEntry == null) {
            return;
        }
        if ((notificationEntry.isRowPinned() || !z) && headsUpEntry.mGutsShownPinned != z) {
            headsUpEntry.mGutsShownPinned = z;
            if (z) {
                headsUpEntry.cancelAutoRemovalCallbacks("setGutsShownPinned(true)");
            } else {
                headsUpEntry.updateEntry("setGutsShownPinned(false)", false);
            }
        }
    }
}
