package com.android.systemui.statusbar.notification.row;

import android.os.Message;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.row.NotificationEntryProcessorFactoryLooperImpl;
import com.android.systemui.statusbar.policy.RemoteInputView;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifBindPipeline {
    public Map mBindEntries;
    public AnonymousClass1 mCollectionListener;
    public NotifBindPipelineLogger mLogger;
    public List mScratchCallbacksList;
    public RowContentBindStage mStage;
    public NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor mStartProcessor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotifBindPipeline$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ NotifBindPipeline this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryCleanUp(NotificationEntry notificationEntry) {
            NotifBindPipeline notifBindPipeline = this.this$0;
            ExpandableNotificationRow expandableNotificationRow = ((BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).remove(notificationEntry)).row;
            if (expandableNotificationRow != null) {
                notifBindPipeline.mStage.abortStage(notificationEntry, expandableNotificationRow);
            }
            ((ArrayMap) notifBindPipeline.mStage.mContentParams).remove(notificationEntry);
            NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor handlerProcessor = notifBindPipeline.mStartProcessor;
            handlerProcessor.getClass();
            handlerProcessor.removeMessages(1, notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryInit(NotificationEntry notificationEntry) {
            NotifBindPipeline notifBindPipeline = this.this$0;
            Map map = notifBindPipeline.mBindEntries;
            BindEntry bindEntry = new BindEntry();
            bindEntry.callbacks = new ArraySet();
            VarHandle.storeStoreFence();
            ((ArrayMap) map).put(notificationEntry, bindEntry);
            Map map2 = notifBindPipeline.mStage.mContentParams;
            RowContentBindParams rowContentBindParams = new RowContentBindParams();
            rowContentBindParams.mContentViews = 3;
            rowContentBindParams.mRedactionType = 0;
            rowContentBindParams.mDirtyContentViews = 3;
            ((ArrayMap) map2).put(notificationEntry, rowContentBindParams);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            if (expandableNotificationRow != null) {
                expandableNotificationRow.mRemoved = true;
                expandableNotificationRow.mTranslationWhenRemoved = expandableNotificationRow.getTranslationY();
                expandableNotificationRow.mWasChildInGroupWhenRemoved = expandableNotificationRow.isChildInGroup();
                if (expandableNotificationRow.isChildInGroup()) {
                    expandableNotificationRow.mTranslationWhenRemoved = expandableNotificationRow.mNotificationParent.getTranslationY() + expandableNotificationRow.mTranslationWhenRemoved;
                }
                for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
                    RemoteInputView remoteInputView = notificationContentView.mExpandedRemoteInput;
                    if (remoteInputView != null) {
                        remoteInputView.mRemoved = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface BindCallback {
        void onBindFinished(NotificationEntry notificationEntry);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BindEntry {
        public Set callbacks;
        public boolean invalidated;
        public ExpandableNotificationRow row;
    }

    public final void requestPipelineRun(NotificationEntry notificationEntry) {
        NotifBindPipelineLogger notifBindPipelineLogger = this.mLogger;
        LogBuffer logBuffer = notifBindPipelineLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logBuffer.obtain("NotifBindPipeline", logLevel, new NotifBindPipelineLogger$$ExternalSyntheticLambda0(4), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
        ExpandableNotificationRow expandableNotificationRow = ((BindEntry) ((ArrayMap) this.mBindEntries).get(notificationEntry)).row;
        if (expandableNotificationRow == null) {
            LogBuffer logBuffer2 = notifBindPipelineLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("NotifBindPipeline", logLevel, new NotifBindPipelineLogger$$ExternalSyntheticLambda0(3), null);
            ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer2.commit(logMessageObtain2);
            return;
        }
        this.mStage.abortStage(notificationEntry, expandableNotificationRow);
        NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor handlerProcessor = this.mStartProcessor;
        handlerProcessor.getClass();
        if (handlerProcessor.hasMessages(1, notificationEntry)) {
            return;
        }
        handlerProcessor.sendMessage(Message.obtain(handlerProcessor, 1, notificationEntry));
    }
}
