package com.android.systemui.statusbar.notification.row;

import android.app.Notification;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.SparseArray;
import com.android.internal.widget.MessagingMessage;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.ConversationNotificationProcessor;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.policy.SmartReplyStateInflaterImpl;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Result;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifBindPipeline$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotifBindPipeline f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SparseArray sparseArray;
        NotifBindPipeline notifBindPipeline = this.f$0;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        LogBuffer logBuffer = notifBindPipeline.mLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        int i = 0;
        LogMessage logMessageObtain = logBuffer.obtain("NotifBindPipeline", logLevel, new NotifBindPipelineLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
        if (notifBindPipeline.mStage == null) {
            throw new IllegalStateException("No stage was ever set on the pipeline");
        }
        ExpandableNotificationRow expandableNotificationRow = ((NotifBindPipeline.BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).get(notificationEntry)).row;
        RowContentBindStage rowContentBindStage = notifBindPipeline.mStage;
        NotifBindPipeline$$ExternalSyntheticLambda1 notifBindPipeline$$ExternalSyntheticLambda1 = new NotifBindPipeline$$ExternalSyntheticLambda1();
        notifBindPipeline$$ExternalSyntheticLambda1.f$0 = notifBindPipeline;
        VarHandle.storeStoreFence();
        RowContentBindParams rowContentBindParams = (RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry);
        LogBuffer logBuffer2 = rowContentBindStage.mLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("RowContentBindStage", logLevel, new RowContentBindStageLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl.str2 = rowContentBindParams.toString();
        logBuffer2.commit(logMessageObtain2);
        int i2 = rowContentBindParams.mContentViews;
        int i3 = rowContentBindParams.mDirtyContentViews & i2;
        int i4 = i2 ^ 255;
        NotificationRowContentBinderImpl notificationRowContentBinderImpl = (NotificationRowContentBinderImpl) rowContentBindStage.mBinder;
        NotificationRowContentBinderLogger notificationRowContentBinderLogger = notificationRowContentBinderImpl.logger;
        String str = expandableNotificationRow.mLoggingKey;
        LogBuffer logBuffer3 = notificationRowContentBinderLogger.buffer;
        LogMessage logMessageObtain3 = logBuffer3.obtain("NotificationRowContentBinder", LogLevel.DEBUG, new NotificationRowContentBinderLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain3;
        logMessageImpl2.str1 = str;
        logMessageImpl2.int1 = i4;
        logBuffer3.commit(logMessageObtain3);
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int i7 = 2;
            int i8 = 3;
            if (i4 == 0) {
                break;
            }
            if ((i4 & i6) != 0) {
                if (i6 == 1) {
                    NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
                    NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$1 = new NotificationRowContentBinderImpl$freeNotificationView$1(i);
                    notificationRowContentBinderImpl$freeNotificationView$1.$row = expandableNotificationRow;
                    notificationRowContentBinderImpl$freeNotificationView$1.this$0 = notificationRowContentBinderImpl;
                    notificationRowContentBinderImpl$freeNotificationView$1.$entry = notificationEntry;
                    VarHandle.storeStoreFence();
                    notificationContentView.performWhenContentInactive(0, notificationRowContentBinderImpl$freeNotificationView$1);
                } else if (i6 == 2) {
                    NotificationContentView notificationContentView2 = expandableNotificationRow.mPrivateLayout;
                    NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$12 = new NotificationRowContentBinderImpl$freeNotificationView$1(i5);
                    notificationRowContentBinderImpl$freeNotificationView$12.$row = expandableNotificationRow;
                    notificationRowContentBinderImpl$freeNotificationView$12.this$0 = notificationRowContentBinderImpl;
                    notificationRowContentBinderImpl$freeNotificationView$12.$entry = notificationEntry;
                    VarHandle.storeStoreFence();
                    notificationContentView2.performWhenContentInactive(1, notificationRowContentBinderImpl$freeNotificationView$12);
                } else if (i6 == 4) {
                    NotificationContentView notificationContentView3 = expandableNotificationRow.mPrivateLayout;
                    NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$13 = new NotificationRowContentBinderImpl$freeNotificationView$1(i7);
                    notificationRowContentBinderImpl$freeNotificationView$13.$row = expandableNotificationRow;
                    notificationRowContentBinderImpl$freeNotificationView$13.this$0 = notificationRowContentBinderImpl;
                    notificationRowContentBinderImpl$freeNotificationView$13.$entry = notificationEntry;
                    VarHandle.storeStoreFence();
                    notificationContentView3.performWhenContentInactive(2, notificationRowContentBinderImpl$freeNotificationView$13);
                } else if (i6 == 8) {
                    NotificationContentView notificationContentView4 = expandableNotificationRow.mPublicLayout;
                    NotificationRowContentBinderImpl$freeNotificationView$1 notificationRowContentBinderImpl$freeNotificationView$14 = new NotificationRowContentBinderImpl$freeNotificationView$1(i8);
                    notificationRowContentBinderImpl$freeNotificationView$14.$row = expandableNotificationRow;
                    notificationRowContentBinderImpl$freeNotificationView$14.this$0 = notificationRowContentBinderImpl;
                    notificationRowContentBinderImpl$freeNotificationView$14.$entry = notificationEntry;
                    VarHandle.storeStoreFence();
                    notificationContentView4.performWhenContentInactive(0, notificationRowContentBinderImpl$freeNotificationView$14);
                } else if (i6 == 16) {
                    NotificationContentView notificationContentView5 = expandableNotificationRow.mPrivateLayout;
                    NotificationRowContentBinderImpl$freeNotificationView$5 notificationRowContentBinderImpl$freeNotificationView$5 = new NotificationRowContentBinderImpl$freeNotificationView$5(i);
                    notificationRowContentBinderImpl$freeNotificationView$5.$row = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    notificationContentView5.performWhenContentInactive(3, notificationRowContentBinderImpl$freeNotificationView$5);
                } else if (i6 == 128) {
                    NotificationContentView notificationContentView6 = expandableNotificationRow.mPublicLayout;
                    NotificationRowContentBinderImpl$freeNotificationView$5 notificationRowContentBinderImpl$freeNotificationView$52 = new NotificationRowContentBinderImpl$freeNotificationView$5(i5);
                    notificationRowContentBinderImpl$freeNotificationView$52.$row = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    notificationContentView6.performWhenContentInactive(3, notificationRowContentBinderImpl$freeNotificationView$52);
                }
            }
            i4 &= ~i6;
            i6 <<= 1;
        }
        boolean z = rowContentBindParams.mUseMinimized;
        int i9 = rowContentBindParams.mRedactionType;
        NotificationRowContentBinder.BindParams bindParams = new NotificationRowContentBinder.BindParams();
        bindParams.isMinimized = z;
        bindParams.redactionType = i9;
        VarHandle.storeStoreFence();
        boolean z2 = rowContentBindParams.mViewsNeedReinflation;
        RowContentBindStage.AnonymousClass1 anonymousClass1 = new RowContentBindStage.AnonymousClass1();
        anonymousClass1.this$0 = rowContentBindStage;
        anonymousClass1.val$entry = notificationEntry;
        anonymousClass1.val$callback = notifBindPipeline$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        notificationRowContentBinderImpl.cancelBind(notificationEntry, expandableNotificationRow);
        NotifRemoteViewCache notifRemoteViewCache = notificationRowContentBinderImpl.remoteViewCache;
        NotificationRowContentBinderLogger notificationRowContentBinderLogger2 = notificationRowContentBinderImpl.logger;
        LogBuffer logBuffer4 = notificationRowContentBinderLogger2.buffer;
        if (expandableNotificationRow.mRemoved) {
            String str2 = expandableNotificationRow.mLoggingKey;
            LogMessage logMessageObtain4 = logBuffer4.obtain("NotificationRowContentBinder", LogLevel.INFO, new NotificationRowContentBinderLogger$$ExternalSyntheticLambda0(4), null);
            ((LogMessageImpl) logMessageObtain4).str1 = str2;
            logBuffer4.commit(logMessageObtain4);
            return;
        }
        String str3 = expandableNotificationRow.mLoggingKey;
        LogMessage logMessageObtain5 = logBuffer4.obtain("NotificationRowContentBinder", LogLevel.DEBUG, new NotificationRowContentBinderLogger$$ExternalSyntheticLambda0(3), null);
        LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain5;
        logMessageImpl3.str1 = str3;
        logMessageImpl3.int1 = i3;
        logBuffer4.commit(logMessageObtain5);
        StatusBarNotification statusBarNotification = notificationEntry.mSbn;
        NotificationInlineImageResolver notificationInlineImageResolver = expandableNotificationRow.mImageResolver;
        Notification notification = statusBarNotification.getNotification();
        if (notificationInlineImageResolver.hasCache()) {
            HashSet hashSet = new HashSet();
            Bundle bundle = notification.extras;
            if (bundle != null) {
                Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
                List<Notification.MessagingStyle.Message> messagesFromBundleArray = parcelableArray == null ? null : Notification.MessagingStyle.Message.getMessagesFromBundleArray(parcelableArray);
                if (messagesFromBundleArray != null) {
                    for (Notification.MessagingStyle.Message message : messagesFromBundleArray) {
                        if (MessagingMessage.hasImage(message)) {
                            hashSet.add(message.getDataUri());
                        }
                    }
                }
                Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
                List<Notification.MessagingStyle.Message> messagesFromBundleArray2 = parcelableArray2 == null ? null : Notification.MessagingStyle.Message.getMessagesFromBundleArray(parcelableArray2);
                if (messagesFromBundleArray2 != null) {
                    for (Notification.MessagingStyle.Message message2 : messagesFromBundleArray2) {
                        if (MessagingMessage.hasImage(message2)) {
                            hashSet.add(message2.getDataUri());
                        }
                    }
                }
                notificationInlineImageResolver.mWantedUriSet = hashSet;
            }
            Set set = notificationInlineImageResolver.mWantedUriSet;
            NotificationInlineImageResolver$$ExternalSyntheticLambda0 notificationInlineImageResolver$$ExternalSyntheticLambda0 = new NotificationInlineImageResolver$$ExternalSyntheticLambda0();
            notificationInlineImageResolver$$ExternalSyntheticLambda0.f$0 = notificationInlineImageResolver;
            VarHandle.storeStoreFence();
            set.forEach(notificationInlineImageResolver$$ExternalSyntheticLambda0);
        }
        if (z2 && (sparseArray = (SparseArray) ((ArrayMap) ((NotifRemoteViewCacheImpl) notifRemoteViewCache).mNotifCachedContentViews).get(notificationEntry)) != null) {
            sparseArray.clear();
        }
        if ((i3 & 1) != 0) {
            expandableNotificationRow.mPrivateLayout.removeContentInactiveRunnable(0);
        }
        if ((i3 & 2) != 0) {
            expandableNotificationRow.mPrivateLayout.removeContentInactiveRunnable(1);
        }
        if ((i3 & 4) != 0) {
            expandableNotificationRow.mPrivateLayout.removeContentInactiveRunnable(2);
        }
        if ((i3 & 8) != 0) {
            expandableNotificationRow.mPublicLayout.removeContentInactiveRunnable(0);
        }
        if ((i3 & 16) != 0) {
            expandableNotificationRow.mPrivateLayout.removeContentInactiveRunnable(3);
        }
        if ((i3 & 128) != 0) {
            expandableNotificationRow.mPublicLayout.removeContentInactiveRunnable(3);
        }
        Executor executor = notificationRowContentBinderImpl.inflationExecutor;
        boolean z3 = notificationRowContentBinderImpl.inflateSynchronously;
        ConversationNotificationProcessor conversationNotificationProcessor = notificationRowContentBinderImpl.conversationProcessor;
        NotificationRemoteInputManager.AnonymousClass1 anonymousClass12 = notificationRowContentBinderImpl.remoteInputManager.mInteractionHandler;
        SmartReplyStateInflaterImpl smartReplyStateInflaterImpl = notificationRowContentBinderImpl.smartReplyStateInflater;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass146 anonymousClass146 = notificationRowContentBinderImpl.notifLayoutInflaterFactoryProvider;
        HeadsUpStyleProviderImpl headsUpStyleProviderImpl = notificationRowContentBinderImpl.headsUpStyleProvider;
        PromotedNotificationContentExtractor promotedNotificationContentExtractor = notificationRowContentBinderImpl.promotedNotificationContentExtractor;
        NotificationRowContentBinderImpl.AsyncInflationTask asyncInflationTask = new NotificationRowContentBinderImpl.AsyncInflationTask();
        asyncInflationTask.inflationExecutor = executor;
        asyncInflationTask.inflateSynchronously = z3;
        asyncInflationTask.reInflateFlags = i3;
        asyncInflationTask.remoteViewCache = notifRemoteViewCache;
        asyncInflationTask.entry = notificationEntry;
        asyncInflationTask.conversationProcessor = conversationNotificationProcessor;
        asyncInflationTask.row = expandableNotificationRow;
        asyncInflationTask.bindParams = bindParams;
        asyncInflationTask.callback = anonymousClass1;
        asyncInflationTask.remoteViewClickHandler = anonymousClass12;
        asyncInflationTask.smartRepliesInflater = smartReplyStateInflaterImpl;
        asyncInflationTask.notifLayoutInflaterFactoryProvider = anonymousClass146;
        asyncInflationTask.headsUpStyleProvider = headsUpStyleProviderImpl;
        asyncInflationTask.promotedNotificationContentExtractor = promotedNotificationContentExtractor;
        asyncInflationTask.logger = notificationRowContentBinderLogger2;
        InflationTask inflationTask = notificationEntry.mRunningTask;
        if (inflationTask != null) {
            inflationTask.abort();
            notificationEntry.mRunningTask = null;
        }
        notificationEntry.mRunningTask = asyncInflationTask;
        VarHandle.storeStoreFence();
        if (!notificationRowContentBinderImpl.inflateSynchronously) {
            asyncInflationTask.executeOnExecutor(notificationRowContentBinderImpl.inflationExecutor, new Void[0]);
        } else {
            Void[] voidArr = new Void[0];
            asyncInflationTask.onPostExecute(Result.m2648boximpl(asyncInflationTask.m2579doInBackgroundIoAF18A()));
        }
    }
}
