package com.android.systemui.keyguard.data.repository;

import android.app.trust.TrustManager;
import android.util.Log;
import com.android.keyguard.TrustGrantFlags;
import com.android.keyguard.logging.TrustRepositoryLogger$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.shared.model.ActiveUnlockModel;
import com.android.systemui.keyguard.shared.model.TrustManagedModel;
import com.android.systemui.keyguard.shared.model.TrustModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TrustRepositoryImpl$trust$1$callback$1 implements TrustManager.TrustListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ TrustRepositoryImpl this$0;

    public final void onIsActiveUnlockRunningChanged(boolean z, int i) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        ActiveUnlockModel activeUnlockModel = new ActiveUnlockModel();
        activeUnlockModel.isRunning = z;
        activeUnlockModel.userId = i;
        VarHandle.storeStoreFence();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(activeUnlockModel);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("TrustRepositoryLog", "Failed to send onActiveUnlockRunningChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    public final void onTrustChanged(boolean z, boolean z2, int i, int i2, List list) {
        LogBuffer logBuffer = this.this$0.logger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("TrustRepositoryLog", LogLevel.DEBUG, new TrustRepositoryLogger$$ExternalSyntheticLambda0(7), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logMessageImpl.int1 = i;
        logMessageImpl.int2 = i2;
        logMessageImpl.str1 = list != null ? CollectionsKt.joinToString$default(list, null, null, null, null, 63) : null;
        logBuffer.commit(logMessageObtain);
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        TrustGrantFlags trustGrantFlags = new TrustGrantFlags(i2);
        TrustModel trustModel = new TrustModel();
        trustModel.isTrusted = z;
        trustModel.userId = i;
        trustModel.flags = trustGrantFlags;
        VarHandle.storeStoreFence();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(trustModel);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("TrustRepositoryLog", "Failed to send onTrustChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    public final void onTrustManagedChanged(boolean z, int i) {
        LogBuffer logBuffer = this.this$0.logger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("TrustRepositoryLog", LogLevel.DEBUG, new TrustRepositoryLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        TrustManagedModel trustManagedModel = new TrustManagedModel();
        trustManagedModel.userId = i;
        trustManagedModel.isTrustManaged = z;
        VarHandle.storeStoreFence();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(trustManagedModel);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("TrustRepositoryLog", "Failed to send onTrustManagedChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    public final void onEnabledTrustAgentsChanged(int i) {
    }

    public final void onTrustError(CharSequence charSequence) {
    }
}
