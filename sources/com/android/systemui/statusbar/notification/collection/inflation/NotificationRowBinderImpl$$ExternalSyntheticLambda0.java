package com.android.systemui.statusbar.notification.collection.inflation;

import android.util.ArrayMap;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotifBindPipelineLogger;
import com.android.systemui.statusbar.notification.row.NotifBindPipelineLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$$ExternalSyntheticLambda5;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowBinderImpl$$ExternalSyntheticLambda0 implements RowInflaterTask.RowInflationFinishedListener {
    public /* synthetic */ NotificationRowBinderImpl f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ NotifInflater.Params f$2;
    public /* synthetic */ NotifInflaterImpl.AnonymousClass1 f$3;

    @Override // com.android.systemui.statusbar.notification.row.RowInflaterTask.RowInflationFinishedListener
    public final void onInflationFinished(ExpandableNotificationRow expandableNotificationRow) {
        NotificationRowBinderImpl notificationRowBinderImpl = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        NotifInflater.Params params = this.f$2;
        NotifInflaterImpl.AnonymousClass1 anonymousClass1 = this.f$3;
        LogBuffer logBuffer = notificationRowBinderImpl.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotificationRowBinder", LogLevel.DEBUG, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(7), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
        DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentBuilder expandableNotificationRowComponentBuilder = notificationRowBinderImpl.mExpandableNotificationRowComponentBuilder;
        expandableNotificationRowComponentBuilder.expandableNotificationRow = expandableNotificationRow;
        notificationEntry.getClass();
        expandableNotificationRowComponentBuilder.pipelineEntry = notificationEntry;
        StatusBarNotificationPresenter statusBarNotificationPresenter = notificationRowBinderImpl.mPresenter;
        statusBarNotificationPresenter.getClass();
        expandableNotificationRowComponentBuilder.onExpandClickListener = statusBarNotificationPresenter;
        DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentImpl expandableNotificationRowComponentImpl = (DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentImpl) expandableNotificationRowComponentBuilder.build();
        ExpandableNotificationRowController expandableNotificationRowController = expandableNotificationRowComponentImpl.getExpandableNotificationRowController();
        expandableNotificationRowController.init(notificationEntry);
        notificationEntry.mRowController = expandableNotificationRowController;
        if (((FeatureFlagsClassicDebug) notificationRowBinderImpl.mFeatureFlags).isEnabledInternal(Flags.BIGPICTURE_NOTIFICATION_LAZY_LOADING)) {
            expandableNotificationRow.mBigPictureIconManager = expandableNotificationRowComponentImpl.getBigPictureIconManager();
        }
        NotificationStackScrollLayoutController.NotificationListContainerImpl notificationListContainerImpl = (NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationRowBinderImpl.mListContainer;
        notificationListContainerImpl.getClass();
        NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 = new NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0();
        notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0.f$0 = notificationListContainerImpl;
        notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        expandableNotificationRow.mHeadsUpAnimatingAwayListener = notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0;
        expandableNotificationRow.mPrivateLayout.mRemoteInputController = notificationRowBinderImpl.mNotificationRemoteInputManager.mRemoteInputController;
        notificationEntry.row = expandableNotificationRow;
        NotifBindPipeline notifBindPipeline = notificationRowBinderImpl.mNotifBindPipeline;
        NotifBindPipelineLogger notifBindPipelineLogger = notifBindPipeline.mLogger;
        LogBuffer logBuffer2 = notifBindPipelineLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain2 = logBuffer2.obtain("NotifBindPipeline", logLevel, new NotifBindPipelineLogger$$ExternalSyntheticLambda0(5), null);
        ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer2.commit(logMessageObtain2);
        LogBuffer logBuffer3 = notifBindPipelineLogger.buffer;
        LogMessage logMessageObtain3 = logBuffer3.obtain("NotifBindPipeline", logLevel, new NotifBindPipelineLogger$$ExternalSyntheticLambda0(5), null);
        ((LogMessageImpl) logMessageObtain3).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer3.commit(logMessageObtain3);
        NotifBindPipeline.BindEntry bindEntry = (NotifBindPipeline.BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).get(notificationEntry);
        if (bindEntry != null) {
            bindEntry.row = expandableNotificationRow;
            if (bindEntry.invalidated) {
                notifBindPipeline.requestPipelineRun(notificationEntry);
            }
        }
        StatusBarNotificationPresenter statusBarNotificationPresenter2 = notificationRowBinderImpl.mPresenter;
        expandableNotificationRow.mAboveShelfChangedListener = statusBarNotificationPresenter2.mAboveShelfObserver;
        KeyguardStateController keyguardStateController = statusBarNotificationPresenter2.mKeyguardStateController;
        Objects.requireNonNull(keyguardStateController);
        StatusBarNotificationPresenter$$ExternalSyntheticLambda5 statusBarNotificationPresenter$$ExternalSyntheticLambda5 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda5();
        statusBarNotificationPresenter$$ExternalSyntheticLambda5.f$0 = keyguardStateController;
        VarHandle.storeStoreFence();
        expandableNotificationRow.mSecureStateProvider = statusBarNotificationPresenter$$ExternalSyntheticLambda5;
        notificationRowBinderImpl.updateRow(notificationEntry, expandableNotificationRow);
        notificationRowBinderImpl.inflateContentViews(notificationEntry, params, expandableNotificationRow, anonymousClass1);
    }
}
