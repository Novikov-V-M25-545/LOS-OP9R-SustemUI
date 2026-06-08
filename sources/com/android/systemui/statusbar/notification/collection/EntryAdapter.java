package com.android.systemui.statusbar.notification.collection;

import android.content.Context;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator$mLifetimeExtender$1;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$$ExternalSyntheticLambda10;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface EntryAdapter {
    void addOnSensitivityChangedListener(NotificationStackScrollLayout.AnonymousClass7 anonymousClass7);

    boolean canDragAndDrop();

    boolean canPeek();

    void endLifetimeExtension(NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12, GutsCoordinator$mLifetimeExtender$1 gutsCoordinator$mLifetimeExtender$1);

    int getBackingHashCode();

    int getBundleType();

    int getContrastedColor(int i, Context context, boolean z);

    IconPack getIcons();

    String getKey();

    PipelineEntry getParent();

    int getPeopleNotificationType();

    NotificationListenerService.Ranking getRanking();

    RemoteInputEntryAdapter getRemoteInputEntryAdapter();

    ExpandableNotificationRow getRow();

    StatusBarNotification getSbn();

    int getSectionBucket();

    String getStyle();

    String getSummarization();

    int getTargetSdk();

    long getWhen();

    boolean isAmbient();

    boolean isBlockable();

    boolean isBubble();

    boolean isBundled();

    boolean isClearable();

    boolean isColorized();

    boolean isFullScreenCapable();

    boolean isGroupRoot();

    boolean isHighPriority();

    boolean isMarkedForUserTriggeredMovement();

    boolean isParentDismissed();

    boolean isPromotedOngoing();

    boolean isSeenInShade();

    StateFlowImpl isSensitive();

    boolean isTopLevelEntry();

    boolean isViewBacked();

    void markForReinflation(RowContentBindStage rowContentBindStage);

    void markForUserTriggeredMovement(boolean z);

    void onBundleDisabledForApp();

    void onBundleDisabledForEntry();

    void onDragSuccess();

    void onEntryAnimatingAwayEnded();

    void onEntryClicked(ExpandableNotificationRow expandableNotificationRow);

    void onImportanceChanged();

    void onNotificationActionClicked();

    void onNotificationBubbleIconClicked();

    Runnable registerFutureDismissal();

    void removeOnSensitivityChangedListener(NotificationStackScrollLayout.AnonymousClass7 anonymousClass7);

    void requestRebind(RowContentBindStage rowContentBindStage, ExpandableNotificationRow$$ExternalSyntheticLambda10 expandableNotificationRow$$ExternalSyntheticLambda10);

    void setInlineControlsShown(boolean z);

    default void prepareForInflation() {
    }
}
