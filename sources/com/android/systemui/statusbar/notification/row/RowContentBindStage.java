package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import androidx.core.os.CancellationSignal;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RowContentBindStage {
    public NotifBindPipeline$$ExternalSyntheticLambda1 mBindRequestListener;
    public NotificationRowContentBinder mBinder;
    public Map mContentParams;
    public RowContentBindStageLogger mLogger;
    public NotifInflationErrorManager mNotifInflationErrorManager;

    public final void abortStage(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        if (((NotificationRowContentBinderImpl) this.mBinder).cancelBind(notificationEntry, expandableNotificationRow)) {
            LogBuffer logBuffer = this.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("RowContentBindStage", LogLevel.INFO, new RowContentBindStageLogger$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer.commit(logMessageObtain);
        }
    }

    public final Object getStageParams(NotificationEntry notificationEntry) {
        Object obj = ((ArrayMap) this.mContentParams).get(notificationEntry);
        if (obj != null) {
            return obj;
        }
        Log.wtf("BindStage", "Entry does not have any stage parameters. key: " + notificationEntry.key);
        RowContentBindParams rowContentBindParams = new RowContentBindParams();
        rowContentBindParams.mContentViews = 3;
        rowContentBindParams.mRedactionType = 0;
        rowContentBindParams.mDirtyContentViews = 3;
        return rowContentBindParams;
    }

    public final CancellationSignal requestRebind(NotificationEntry notificationEntry, NotifBindPipeline.BindCallback bindCallback) {
        CancellationSignal cancellationSignal = new CancellationSignal();
        NotifBindPipeline$$ExternalSyntheticLambda1 notifBindPipeline$$ExternalSyntheticLambda1 = this.mBindRequestListener;
        if (notifBindPipeline$$ExternalSyntheticLambda1 != null) {
            NotifBindPipeline notifBindPipeline = notifBindPipeline$$ExternalSyntheticLambda1.f$0;
            NotifBindPipeline.BindEntry bindEntry = (NotifBindPipeline.BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).get(notificationEntry);
            if (bindEntry != null) {
                bindEntry.invalidated = true;
                if (bindCallback != null) {
                    ArraySet arraySet = (ArraySet) bindEntry.callbacks;
                    arraySet.add(bindCallback);
                    NotifBindPipeline$$ExternalSyntheticLambda3 notifBindPipeline$$ExternalSyntheticLambda3 = new NotifBindPipeline$$ExternalSyntheticLambda3();
                    notifBindPipeline$$ExternalSyntheticLambda3.f$0 = arraySet;
                    notifBindPipeline$$ExternalSyntheticLambda3.f$1 = bindCallback;
                    VarHandle.storeStoreFence();
                    synchronized (cancellationSignal) {
                        while (cancellationSignal.mCancelInProgress) {
                            try {
                                try {
                                    cancellationSignal.wait();
                                } catch (InterruptedException unused) {
                                }
                            } finally {
                            }
                        }
                        if (cancellationSignal.mOnCancelListener != notifBindPipeline$$ExternalSyntheticLambda3) {
                            cancellationSignal.mOnCancelListener = notifBindPipeline$$ExternalSyntheticLambda3;
                            if (cancellationSignal.mIsCanceled) {
                                notifBindPipeline$$ExternalSyntheticLambda3.onCancel();
                            }
                        }
                    }
                }
                notifBindPipeline.requestPipelineRun(notificationEntry);
            }
        }
        return cancellationSignal;
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.RowContentBindStage$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotificationRowContentBinder.InflationCallback {
        public /* synthetic */ RowContentBindStage this$0;
        public /* synthetic */ NotifBindPipeline$$ExternalSyntheticLambda1 val$callback;
        public /* synthetic */ NotificationEntry val$entry;

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException(Exception exc) {
            this.this$0.mNotifInflationErrorManager.setInflationError(this.val$entry, exc);
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void onAsyncInflationFinished$1() {
            RowContentBindStage rowContentBindStage = this.this$0;
            NotifInflationErrorManager notifInflationErrorManager = rowContentBindStage.mNotifInflationErrorManager;
            NotificationEntry notificationEntry = this.val$entry;
            notifInflationErrorManager.clearInflationError(notificationEntry);
            ((RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry)).mDirtyContentViews = 0;
            NotifBindPipeline notifBindPipeline = this.val$callback.f$0;
            NotifBindPipeline.BindEntry bindEntry = (NotifBindPipeline.BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).get(notificationEntry);
            Set set = bindEntry.callbacks;
            NotifBindPipelineLogger notifBindPipelineLogger = notifBindPipeline.mLogger;
            ArraySet arraySet = (ArraySet) set;
            int size = arraySet.size();
            LogBuffer logBuffer = notifBindPipelineLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifBindPipeline", LogLevel.INFO, new NotifBindPipelineLogger$$ExternalSyntheticLambda0(1), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl.int1 = size;
            logBuffer.commit(logMessageObtain);
            bindEntry.invalidated = false;
            notifBindPipeline.mScratchCallbacksList.addAll(arraySet);
            arraySet.clear();
            for (int i = 0; i < ((ArrayList) notifBindPipeline.mScratchCallbacksList).size(); i++) {
                ((NotifBindPipeline.BindCallback) ((ArrayList) notifBindPipeline.mScratchCallbacksList).get(i)).onBindFinished(notificationEntry);
            }
            notifBindPipeline.mScratchCallbacksList.clear();
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void onAsyncInflationFinished() {
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException$1(Exception exc) {
        }
    }
}
