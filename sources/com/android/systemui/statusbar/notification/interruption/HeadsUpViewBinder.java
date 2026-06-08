package com.android.systemui.statusbar.notification.interruption;

import android.util.ArrayMap;
import androidx.core.os.CancellationSignal;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpViewBinder {
    public HeadsUpViewBinderLogger mLogger;
    public Map mOngoingBindCallbacks;
    public RowContentBindStage mStage;

    public final void abortBindCallback(NotificationEntry notificationEntry) {
        CancellationSignal cancellationSignal = (CancellationSignal) ((ArrayMap) this.mOngoingBindCallbacks).remove(notificationEntry);
        if (cancellationSignal != null) {
            LogBuffer logBuffer = this.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", LogLevel.INFO, new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(0), null);
            ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
            logBuffer.commit(logMessageObtain);
            synchronized (cancellationSignal) {
                try {
                    if (cancellationSignal.mIsCanceled) {
                        return;
                    }
                    cancellationSignal.mIsCanceled = true;
                    cancellationSignal.mCancelInProgress = true;
                    NotifBindPipeline$$ExternalSyntheticLambda3 notifBindPipeline$$ExternalSyntheticLambda3 = cancellationSignal.mOnCancelListener;
                    if (notifBindPipeline$$ExternalSyntheticLambda3 != null) {
                        try {
                            notifBindPipeline$$ExternalSyntheticLambda3.onCancel();
                        } catch (Throwable th) {
                            synchronized (cancellationSignal) {
                                cancellationSignal.mCancelInProgress = false;
                                cancellationSignal.notifyAll();
                                throw th;
                            }
                        }
                    }
                    synchronized (cancellationSignal) {
                        cancellationSignal.mCancelInProgress = false;
                        cancellationSignal.notifyAll();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
