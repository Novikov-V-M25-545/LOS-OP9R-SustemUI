package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackStateAnimator f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackStateAnimator stackStateAnimator = this.f$0;
                String str = this.f$1;
                LogBuffer logBuffer = stackStateAnimator.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("StackScroll", LogLevel.INFO, new StackStateLogger$$ExternalSyntheticLambda0(2), null);
                ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(str);
                logBuffer.commit(logMessageObtain);
                break;
            default:
                StackStateAnimator stackStateAnimator2 = this.f$0;
                String str2 = this.f$1;
                LogBuffer logBuffer2 = stackStateAnimator2.mLogger.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("StackScroll", LogLevel.INFO, new StackStateLogger$$ExternalSyntheticLambda0(2), null);
                ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(str2);
                logBuffer2.commit(logMessageObtain2);
                break;
        }
    }
}
