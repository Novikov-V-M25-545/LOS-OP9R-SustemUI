package com.android.systemui.statusbar.notification.collection;

import android.content.Context;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator$mLifetimeExtender$1;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$$ExternalSyntheticLambda10;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleEntryAdapter implements EntryAdapter {
    public BundleEntry entry;
    public HighPriorityProvider highPriorityProvider;
    public OnUserInteractionCallbackImpl onUserInteractionCallback;

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void addOnSensitivityChangedListener(NotificationStackScrollLayout.AnonymousClass7 anonymousClass7) {
        this.entry.mOnSensitivityChangedListeners.addIfAbsent(anonymousClass7);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canDragAndDrop() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canPeek() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void endLifetimeExtension(NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12, GutsCoordinator$mLifetimeExtender$1 gutsCoordinator$mLifetimeExtender$1) {
        Log.wtf("BundleEntryAdapter", "endLifetimeExtension() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getBackingHashCode() {
        return this.entry.hashCode();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getBundleType() {
        return this.entry.bundleRepository.bundleType;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getContrastedColor(int i, Context context, boolean z) {
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final IconPack getIcons() {
        return this.entry.icons;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final String getKey() {
        return this.entry.key;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final PipelineEntry getParent() {
        return GroupEntry.ROOT_ENTRY;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getPeopleNotificationType() {
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final NotificationListenerService.Ranking getRanking() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final RemoteInputEntryAdapter getRemoteInputEntryAdapter() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final ExpandableNotificationRow getRow() {
        return this.entry.row;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final StatusBarNotification getSbn() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getSectionBucket() {
        return this.entry.bucket;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final String getStyle() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final String getSummarization() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final int getTargetSdk() {
        return 10000;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final long getWhen() {
        return 0L;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isAmbient() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBlockable() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBubble() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBundled() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isClearable() {
        return this.entry.isClearable();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isColorized() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isFullScreenCapable() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isGroupRoot() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isHighPriority() {
        return this.highPriorityProvider.isHighPriority(this.entry, true);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isMarkedForUserTriggeredMovement() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isParentDismissed() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isPromotedOngoing() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isSeenInShade() {
        return this.entry.isSeenInShade;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final StateFlowImpl isSensitive() {
        return this.entry.isSensitive;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isTopLevelEntry() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isViewBacked() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void markForReinflation(RowContentBindStage rowContentBindStage) {
        Log.wtf("BundleEntryAdapter", "markForReinflation() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void markForUserTriggeredMovement(boolean z) {
        Log.wtf("BundleEntryAdapter", "markForUserTriggeredMovement() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForApp() {
        Log.wtf("BundleEntryAdapter", "onBundleDisabledForApp() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForEntry() {
        Log.wtf("BundleEntryAdapter", "onBundleDisabledForEntry() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onDragSuccess() {
        Log.wtf("BundleEntryAdapter", "onDragSuccess() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onEntryAnimatingAwayEnded() {
        Log.wtf("BundleEntryAdapter", "onEntryAnimatingAwayEnded() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onImportanceChanged() {
        Log.wtf("BundleEntryAdapter", "onImportanceChanged() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationActionClicked() {
        Log.wtf("BundleEntryAdapter", "onNotificationActionClicked() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationBubbleIconClicked() {
        Log.wtf("BundleEntryAdapter", "onNotificationBubbleIconClicked() called");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x006e  */
    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Runnable registerFutureDismissal() {
        /*
            r10 = this;
            com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl r0 = r10.onUserInteractionCallback
            com.android.systemui.statusbar.notification.collection.BundleEntry r10 = r10.entry
            com.android.systemui.statusbar.notification.collection.NotifCollection r1 = r0.mNotifCollection
            com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 r2 = new com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.getClass()
            com.android.systemui.statusbar.notification.collection.NotifCollection$BundleDismissalRunnable r0 = new com.android.systemui.statusbar.notification.collection.NotifCollection$BundleDismissalRunnable
            r0.<init>(r10, r2)
            com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger r2 = r1.mLogger
            com.android.systemui.log.LogBuffer r2 = r2.buffer
            com.android.systemui.log.core.LogLevel r3 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda0 r4 = new com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda0
            r5 = 0
            r4.<init>(r5)
            java.lang.String r6 = "NotifCollection"
            r7 = 0
            com.android.systemui.log.core.LogMessage r3 = r2.obtain(r6, r3, r4, r7)
            java.lang.String r4 = r0.mLabel
            r6 = r3
            com.android.systemui.log.LogMessageImpl r6 = (com.android.systemui.log.LogMessageImpl) r6
            r6.str1 = r4
            r2.commit(r3)
            com.android.systemui.statusbar.notification.BundleInteractionLogger r1 = r1.mBundleLogger
            r1.getClass()
            com.android.systemui.statusbar.notification.BundleInteractedEvent r1 = com.android.systemui.statusbar.notification.BundleInteractedEvent.NOTIF_BUNDLE_DISMISSED
            int r1 = r1.getId()
            com.android.systemui.statusbar.notification.row.data.repository.BundleRepository r10 = r10.bundleRepository
            int r2 = r10.bundleType
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = r10.lastCollapseTime$delegate
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            r8 = 0
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 > 0) goto L6e
            androidx.compose.runtime.ParcelableSnapshotMutableState r10 = r10.state$delegate
            java.lang.Object r10 = r10.getValue()
            com.android.compose.animation.scene.MutableSceneTransitionLayoutState r10 = (com.android.compose.animation.scene.MutableSceneTransitionLayoutState) r10
            if (r10 == 0) goto L66
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r10 = (com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl) r10
            com.android.compose.animation.scene.SceneKey r7 = r10.getCurrentScene()
        L66:
            com.android.compose.animation.scene.SceneKey r10 = com.android.systemui.notifications.ui.composable.row.BundleHeader$Scenes.Expanded
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r10)
            if (r10 == 0) goto L6f
        L6e:
            r5 = 1
        L6f:
            r10 = 1000(0x3e8, float:1.401E-42)
            com.android.internal.util.FrameworkStatsLog.write(r10, r1, r2, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.BundleEntryAdapter.registerFutureDismissal():java.lang.Runnable");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void removeOnSensitivityChangedListener(NotificationStackScrollLayout.AnonymousClass7 anonymousClass7) {
        this.entry.mOnSensitivityChangedListeners.remove(anonymousClass7);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void requestRebind(RowContentBindStage rowContentBindStage, ExpandableNotificationRow$$ExternalSyntheticLambda10 expandableNotificationRow$$ExternalSyntheticLambda10) {
        Log.wtf("BundleEntryAdapter", "requestRebind() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onEntryClicked(ExpandableNotificationRow expandableNotificationRow) {
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void setInlineControlsShown(boolean z) {
    }
}
