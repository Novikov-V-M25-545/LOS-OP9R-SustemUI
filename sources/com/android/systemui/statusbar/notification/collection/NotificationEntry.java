package com.android.systemui.statusbar.notification.collection;

import android.app.Notification;
import android.app.NotificationChannel;
import android.net.Uri;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Pair;
import android.util.Slog;
import android.view.ContentInfo;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationEntry extends ListEntry {
    public EditedSuggestionInfo editedSuggestionInfo;
    public boolean hasSentReply;
    public boolean interruption;
    public long lastFullScreenIntentLaunchTime;
    public long lastRemoteInputSent;
    public boolean mBlockable;
    public Notification.BubbleMetadata mBubbleMetadata;
    public int mCachedContrastColor;
    public int mCachedContrastColorIsFor;
    public int mCancellationReason;
    public List mDismissInterceptors;
    public DismissState mDismissState;
    public boolean mHasEverBeenGroupChild;
    public boolean mHasEverBeenGroupSummary;
    public StateFlowImpl mHeadsUpStatusBarText;
    public StateFlowImpl mHeadsUpStatusBarTextPublic;
    public IconPack mIcons;
    public boolean mIsDemoted;
    public boolean mIsMarkedForUserTriggeredMovement;
    public List mLifetimeExtenders;
    public PromotedNotificationContentModels mPromotedNotificationContentModels;
    public NotificationListenerService.Ranking mRanking;
    public boolean mRemoteEditImeAnimatingAway;
    public boolean mRemoteEditImeVisible;
    public RemoteInputEntryAdapter mRemoteInputEntryAdapter;
    public ExpandableNotificationRowController mRowController;
    public InflationTask mRunningTask;
    public StatusBarNotification mSbn;
    public StateFlowImpl mSensitive;
    public ContentInfo remoteInputAttachment;
    public String remoteInputMimeType;
    public CharSequence remoteInputText;
    public CharSequence remoteInputTextWhenReset;
    public Uri remoteInputUri;
    public List remoteInputs;
    public ExpandableNotificationRow row;
    public int targetSdk;
    public Pair timeAddedToBundle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DismissState {
        public static final /* synthetic */ DismissState[] $VALUES;
        public static final DismissState DISMISSED;
        public static final DismissState NOT_DISMISSED;
        public static final DismissState PARENT_DISMISSED;

        static {
            DismissState dismissState = new DismissState("NOT_DISMISSED", 0);
            NOT_DISMISSED = dismissState;
            DismissState dismissState2 = new DismissState("DISMISSED", 1);
            DISMISSED = dismissState2;
            DismissState dismissState3 = new DismissState("PARENT_DISMISSED", 2);
            PARENT_DISMISSED = dismissState3;
            $VALUES = new DismissState[]{dismissState, dismissState2, dismissState3};
        }

        public static DismissState valueOf(String str) {
            return (DismissState) Enum.valueOf(DismissState.class, str);
        }

        public static DismissState[] values() {
            return (DismissState[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EditedSuggestionInfo {
        public int index;
        public CharSequence originalText;
    }

    public final List getAttachedNotifChildren() {
        GroupEntry groupEntry;
        PipelineEntry pipelineEntry = this.attachState.parent;
        if (pipelineEntry != null && (pipelineEntry instanceof GroupEntry) && ((GroupEntry) pipelineEntry).mSummary == this && (groupEntry = (GroupEntry) pipelineEntry) != null) {
            return new ArrayList(groupEntry.mUnmodifiableChildren);
        }
        return null;
    }

    public final String getNotificationStyle() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null && expandableNotificationRow.mIsSummaryWithChildren) {
            return "summary";
        }
        Class notificationStyle = this.mSbn.getNotification().getNotificationStyle();
        return notificationStyle == null ? "nostyle" : notificationStyle.getSimpleName();
    }

    public InflationTask getRunningTask() {
        return this.mRunningTask;
    }

    public final boolean isBubble() {
        return (this.mSbn.getNotification().flags & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0;
    }

    public final boolean isBundled() {
        NotificationListenerService.Ranking ranking = this.mRanking;
        if (ranking != null && ranking.getChannel() != null) {
            return NotificationChannel.SYSTEM_RESERVED_IDS.contains(this.mRanking.getChannel().getId());
        }
        Slog.wtfQuiet("NotificationEntry", "getRanking() or getRanking().getChannel() is null " + this.key);
        return false;
    }

    public final boolean isCanceled() {
        return this.mCancellationReason != -1;
    }

    public final boolean isClearable() {
        if (!this.mSbn.isClearable()) {
            return false;
        }
        List attachedNotifChildren = getAttachedNotifChildren();
        if (attachedNotifChildren == null) {
            return true;
        }
        ArrayList arrayList = (ArrayList) attachedNotifChildren;
        if (arrayList.size() <= 0) {
            return true;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (!((NotificationEntry) arrayList.get(i)).mSbn.isClearable()) {
                return false;
            }
        }
        return true;
    }

    public boolean isDemoted() {
        return this.mIsDemoted;
    }

    public boolean isExemptFromDndVisualSuppression() {
        Notification notification = this.mSbn.getNotification();
        if (Objects.equals(notification.category, "call") || Objects.equals(notification.category, "msg") || Objects.equals(notification.category, "alarm") || Objects.equals(notification.category, "event") || Objects.equals(notification.category, "reminder")) {
            return false;
        }
        return this.mSbn.getNotification().isFgsOrUij() || this.mSbn.getNotification().isMediaNotification() || !this.mBlockable;
    }

    public final boolean isRowPinned() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        return (expandableNotificationRow != null ? expandableNotificationRow.mPinnedStatus : PinnedStatus.NotPinned).isPinned();
    }

    public final boolean isStickyAndNotDemoted() {
        boolean z = (this.mSbn.getNotification().flags & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0;
        if (!z && !this.mIsDemoted) {
            this.mIsDemoted = true;
        }
        return z && !this.mIsDemoted;
    }

    public final boolean rowExists() {
        return this.row != null;
    }

    public void setDismissState(DismissState dismissState) {
        Objects.requireNonNull(dismissState);
        this.mDismissState = dismissState;
    }

    public final void setHeadsUp(boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            boolean zIsAboveShelf = expandableNotificationRow.isAboveShelf();
            int intrinsicHeight = expandableNotificationRow.getIntrinsicHeight();
            expandableNotificationRow.mIsHeadsUp = z;
            NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
            notificationContentView.mIsHeadsUp = z;
            notificationContentView.selectLayout(false, true);
            notificationContentView.updateExpandButtonsDuringLayout(notificationContentView.mExpandable, false);
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                expandableNotificationRow.mChildrenContainer.updateGroupOverflow();
            }
            if (intrinsicHeight != expandableNotificationRow.getIntrinsicHeight()) {
                expandableNotificationRow.notifyHeightChanged(false);
            }
            if (z) {
                expandableNotificationRow.mMustStayOnScreen = true;
                expandableNotificationRow.setAboveShelf(true);
            } else if (expandableNotificationRow.isAboveShelf() != zIsAboveShelf) {
                expandableNotificationRow.mAboveShelfChangedListener.onAboveShelfStateChanged(!zIsAboveShelf);
            }
            expandableNotificationRow.updateBackgroundTint();
        }
    }

    public final void setRanking(NotificationListenerService.Ranking ranking) {
        Objects.requireNonNull(ranking.getKey());
        String key = ranking.getKey();
        String str = this.key;
        if (!key.equals(str)) {
            throw new IllegalArgumentException("New key " + ranking.getKey() + " doesn't match existing key " + str);
        }
        NotificationListenerService.Ranking rankingWithAudiblyAlertedInfo = ranking.withAudiblyAlertedInfo(this.mRanking);
        this.mRanking = rankingWithAudiblyAlertedInfo;
        if (rankingWithAudiblyAlertedInfo.getChannel() == null) {
            this.mBlockable = false;
        } else if (!this.mRanking.getChannel().isImportanceLockedByCriticalDeviceFunction() || this.mRanking.getChannel().isBlockable()) {
            this.mBlockable = true;
        } else {
            this.mBlockable = false;
        }
    }

    public final void setSbn(StatusBarNotification statusBarNotification) {
        Objects.requireNonNull(statusBarNotification);
        Objects.requireNonNull(statusBarNotification.getKey());
        String key = statusBarNotification.getKey();
        String str = this.key;
        if (key.equals(str)) {
            this.mSbn = statusBarNotification;
            this.mBubbleMetadata = statusBarNotification.getNotification().getBubbleMetadata();
        } else {
            throw new IllegalArgumentException("New key " + statusBarNotification.getKey() + " doesn't match existing key " + str);
        }
    }

    public final boolean shouldSuppressVisualEffect(int i) {
        return (isExemptFromDndVisualSuppression() || (this.mRanking.getSuppressedVisualEffects() & i) == 0) ? false : true;
    }

    public final void updateBundle(String str, long j) {
        if (str != null) {
            Pair pair = this.timeAddedToBundle;
            String str2 = (String) pair.first;
            if (((Long) pair.second).longValue() == 0 || !(str2 == null || str2.equals(str))) {
                this.timeAddedToBundle = new Pair(str, Long.valueOf(j));
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.ListEntry
    public final NotificationEntry getRepresentativeEntry() {
        return this;
    }
}
