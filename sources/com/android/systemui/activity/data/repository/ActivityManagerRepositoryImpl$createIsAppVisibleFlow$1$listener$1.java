package com.android.systemui.activity.data.repository;

import android.app.ActivityManager;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1 implements ActivityManager.OnUidImportanceListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ int $creationUid;
    public /* synthetic */ String $identifyingLogTag;
    public /* synthetic */ Logger $logger;
    public /* synthetic */ ActivityManagerRepositoryImpl this$0;

    public final void onUidImportance(int i, int i2) {
        if (i != this.$creationUid) {
            return;
        }
        this.this$0.getClass();
        boolean z = i2 <= 100;
        Logger logger = this.$logger;
        ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1(2);
        String str = this.$identifyingLogTag;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setBool1(z);
        logger.getBuffer().commit(logMessageObtain);
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(z));
    }
}
