package com.android.systemui.statusbar.notification.collection.inflation;

import android.app.Notification;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.NotificationClicker;
import com.android.systemui.statusbar.notification.NotificationClicker$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.row.RowInflaterTask;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowBinderImpl {
    public final Context mContext;
    public final DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentBuilder mExpandableNotificationRowComponentBuilder;
    public final FeatureFlags mFeatureFlags;
    public final IconManager mIconManager;
    public NotificationListContainer mListContainer;
    public final NotificationRowBinderLogger mLogger;
    public final NotifBindPipeline mNotifBindPipeline;
    public NotificationClicker mNotificationClicker;
    public final NotificationRemoteInputManager mNotificationRemoteInputManager;
    public StatusBarNotificationPresenter mPresenter;
    public final RowContentBindStage mRowContentBindStage;
    public final Provider mRowInflaterTaskProvider;

    public NotificationRowBinderImpl(Context context, NotificationRemoteInputManager notificationRemoteInputManager, NotifBindPipeline notifBindPipeline, RowContentBindStage rowContentBindStage, dagger.internal.Provider provider, DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentBuilder expandableNotificationRowComponentBuilder, IconManager iconManager, NotificationRowBinderLogger notificationRowBinderLogger, FeatureFlags featureFlags) {
        this.mContext = context;
        this.mNotifBindPipeline = notifBindPipeline;
        this.mRowContentBindStage = rowContentBindStage;
        this.mNotificationRemoteInputManager = notificationRemoteInputManager;
        this.mRowInflaterTaskProvider = provider;
        this.mExpandableNotificationRowComponentBuilder = expandableNotificationRowComponentBuilder;
        this.mIconManager = iconManager;
        this.mLogger = notificationRowBinderLogger;
        this.mFeatureFlags = featureFlags;
    }

    public final void inflateContentViews(NotificationEntry notificationEntry, NotifInflater.Params params, ExpandableNotificationRow expandableNotificationRow, NotifInflaterImpl.AnonymousClass1 anonymousClass1) {
        boolean z = params.isMinimized;
        boolean z2 = params.isChildInGroup;
        expandableNotificationRow.mShowSnooze = params.showSnooze;
        RowContentBindStage rowContentBindStage = this.mRowContentBindStage;
        RowContentBindParams rowContentBindParams = (RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry);
        rowContentBindParams.requireContentViews(1);
        rowContentBindParams.requireContentViews(2);
        if (rowContentBindParams.mUseMinimized != z) {
            rowContentBindParams.mDirtyContentViews |= 3;
        }
        rowContentBindParams.mUseMinimized = z;
        int i = params.redactionType;
        rowContentBindParams.mRedactionType = i;
        if (i != 0) {
            rowContentBindParams.requireContentViews(8);
        } else {
            rowContentBindParams.markContentViewsFreeable(8);
        }
        if (z2) {
            rowContentBindParams.requireContentViews(16);
        } else {
            rowContentBindParams.markContentViewsFreeable(16);
        }
        if (!z2 || i == 0) {
            rowContentBindParams.markContentViewsFreeable(128);
        } else {
            rowContentBindParams.requireContentViews(128);
        }
        if (params.isGroupSummary) {
            rowContentBindParams.requireContentViews(32);
            if (z) {
                rowContentBindParams.requireContentViews(64);
            }
        } else {
            rowContentBindParams.markContentViewsFreeable(32);
            rowContentBindParams.markContentViewsFreeable(64);
        }
        rowContentBindParams.mDirtyContentViews = rowContentBindParams.mContentViews;
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotificationRowBinder", LogLevel.DEBUG, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = notificationEntry.key;
        logMessageImpl.str2 = params.reason;
        logBuffer.commit(logMessageObtain);
        NotificationRowBinderImpl$$ExternalSyntheticLambda1 notificationRowBinderImpl$$ExternalSyntheticLambda1 = new NotificationRowBinderImpl$$ExternalSyntheticLambda1();
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$0 = this;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$1 = notificationEntry;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$2 = expandableNotificationRow;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$3 = z;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$4 = i;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$5 = anonymousClass1;
        VarHandle.storeStoreFence();
        rowContentBindStage.requestRebind(notificationEntry, notificationRowBinderImpl$$ExternalSyntheticLambda1);
    }

    public final void inflateViews(NotificationEntry notificationEntry, NotifInflater.Params params, NotifInflaterImpl.AnonymousClass1 anonymousClass1) {
        String str = params.reason;
        IconManager iconManager = this.mIconManager;
        LogBuffer logBuffer = this.mLogger.buffer;
        NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.mListContainer).this$0.mView;
        notificationStackScrollLayout.getClass();
        if (notificationEntry.rowExists()) {
            LogMessage logMessageObtain = logBuffer.obtain("NotificationRowBinder", LogLevel.DEBUG, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(5), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl.str2 = str;
            logBuffer.commit(logMessageObtain);
            iconManager.updateIcons(notificationEntry, false);
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            expandableNotificationRow.reset$1();
            updateRow(notificationEntry, expandableNotificationRow);
            inflateContentViews(notificationEntry, params, expandableNotificationRow, anonymousClass1);
            return;
        }
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain2 = logBuffer.obtain("NotificationRowBinder", logLevel, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl2.str2 = str;
        logBuffer.commit(logMessageObtain2);
        iconManager.createIcons(notificationEntry);
        LogMessage logMessageObtain3 = logBuffer.obtain("NotificationRowBinder", logLevel, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(4), null);
        ((LogMessageImpl) logMessageObtain3).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain3);
        RowInflaterTask rowInflaterTask = (RowInflaterTask) this.mRowInflaterTaskProvider.get();
        Context context = this.mContext;
        NotificationRowBinderImpl$$ExternalSyntheticLambda0 notificationRowBinderImpl$$ExternalSyntheticLambda0 = new NotificationRowBinderImpl$$ExternalSyntheticLambda0();
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$0 = this;
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$1 = notificationEntry;
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$2 = params;
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$3 = anonymousClass1;
        VarHandle.storeStoreFence();
        rowInflaterTask.inflate(context, notificationStackScrollLayout, notificationEntry, null, notificationRowBinderImpl$$ExternalSyntheticLambda0);
    }

    public final void updateRow(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        int i = notificationEntry.targetSdk;
        boolean z = i >= 9 && i < 21;
        for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
            notificationContentView.mLegacy = z;
            notificationContentView.updateLegacy();
        }
        NotificationClicker notificationClicker = this.mNotificationClicker;
        Objects.requireNonNull(notificationClicker);
        StatusBarNotification statusBarNotification = notificationEntry.mSbn;
        boolean zIsBubble = expandableNotificationRow.mEntryAdapter.isBubble();
        Notification notification = statusBarNotification.getNotification();
        if (notification.contentIntent == null && notification.fullScreenIntent == null && !zIsBubble) {
            expandableNotificationRow.setOnClickListener(null);
            expandableNotificationRow.mOnDragSuccessListener = null;
            expandableNotificationRow.mBubbleClickListener = null;
            NotificationContentView notificationContentView2 = expandableNotificationRow.mPrivateLayout;
            notificationContentView2.applyBubbleAction(notificationContentView2.mExpandedChild);
            NotificationContentView notificationContentView3 = expandableNotificationRow.mPublicLayout;
            notificationContentView3.applyBubbleAction(notificationContentView3.mExpandedChild);
            return;
        }
        NotificationClicker$$ExternalSyntheticLambda1 notificationClicker$$ExternalSyntheticLambda1 = new NotificationClicker$$ExternalSyntheticLambda1();
        notificationClicker$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        expandableNotificationRow.mBubbleClickListener = notificationClicker$$ExternalSyntheticLambda1;
        NotificationContentView notificationContentView4 = expandableNotificationRow.mPrivateLayout;
        notificationContentView4.applyBubbleAction(notificationContentView4.mExpandedChild);
        NotificationContentView notificationContentView5 = expandableNotificationRow.mPublicLayout;
        notificationContentView5.applyBubbleAction(notificationContentView5.mExpandedChild);
        expandableNotificationRow.setOnClickListener(notificationClicker);
        expandableNotificationRow.mOnDragSuccessListener = notificationClicker.mOnDragSuccessListener;
    }
}
