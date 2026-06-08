package com.android.systemui.media.taptotransfer.receiver;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.MediaRoute2Info;
import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.taptotransfer.common.MediaTttLoggerUtils$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.temporarydisplay.TemporaryViewLogger;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttChipControllerReceiver$commandQueueCallbacks$1 implements CommandQueue.Callbacks {
    public /* synthetic */ MediaTttChipControllerReceiver this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void updateMediaTapToTransferReceiverDisplay(int i, MediaRoute2Info mediaRoute2Info, Icon icon, CharSequence charSequence) {
        String strName;
        int i2;
        MediaTttChipControllerReceiver mediaTttChipControllerReceiver = this.this$0;
        TemporaryViewLogger temporaryViewLogger = mediaTttChipControllerReceiver.logger;
        ChipStateReceiver.Companion.getClass();
        try {
        } catch (NoSuchElementException e) {
            Log.e("ChipStateReceiver", "Could not find requested state " + i, e);
            chipStateReceiver = null;
        }
        for (ChipStateReceiver chipStateReceiver : ChipStateReceiver.values()) {
            if (chipStateReceiver.getStateInt() == i) {
                if (chipStateReceiver == null || (strName = chipStateReceiver.name()) == null) {
                    strName = "Invalid";
                }
                MediaTttReceiverLogger mediaTttReceiverLogger = (MediaTttReceiverLogger) temporaryViewLogger;
                String id = mediaRoute2Info.getId();
                String clientPackageName = mediaRoute2Info.getClientPackageName();
                LogBuffer logBuffer = mediaTttReceiverLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("MediaTttReceiver", LogLevel.DEBUG, new MediaTttLoggerUtils$$ExternalSyntheticLambda0(2), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = strName;
                logMessageImpl.str2 = id;
                logMessageImpl.str3 = clientPackageName;
                logBuffer.commit(logMessageObtain);
                if (chipStateReceiver == null) {
                    LogBuffer logBuffer2 = mediaTttReceiverLogger.buffer;
                    LogMessage logMessageObtain2 = logBuffer2.obtain("MediaTttReceiver", LogLevel.ERROR, new MediaTttLoggerUtils$$ExternalSyntheticLambda0(0), null);
                    ((LogMessageImpl) logMessageObtain2).int1 = i;
                    logBuffer2.commit(logMessageObtain2);
                    return;
                }
                InstanceId instanceIdNewInstanceId = (InstanceId) mediaTttChipControllerReceiver.instanceMap.get(mediaRoute2Info.getId());
                if (instanceIdNewInstanceId == null) {
                    instanceIdNewInstanceId = mediaTttChipControllerReceiver.temporaryViewUiEventLogger.instanceIdSequence.newInstanceId();
                }
                InstanceId instanceId = instanceIdNewInstanceId;
                mediaTttChipControllerReceiver.uiEventLogger.logger.log(chipStateReceiver.getUiEvent(), instanceId);
                if (chipStateReceiver != ChipStateReceiver.CLOSE_TO_SENDER) {
                    mediaTttChipControllerReceiver.removeView(mediaRoute2Info.getId(), chipStateReceiver.name());
                    return;
                }
                mediaTttChipControllerReceiver.instanceMap.put(mediaRoute2Info.getId(), instanceId);
                if (icon == null) {
                    mediaTttChipControllerReceiver.displayView(new ChipReceiverInfo(mediaRoute2Info, null, charSequence, mediaRoute2Info.getId(), instanceId));
                    return;
                }
                Context context = mediaTttChipControllerReceiver.context;
                MediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1 mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1 = new MediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1();
                mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.this$0 = mediaTttChipControllerReceiver;
                mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.$routeInfo = mediaRoute2Info;
                mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.$appName = charSequence;
                mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.$instanceId = instanceId;
                VarHandle.storeStoreFence();
                icon.loadDrawableAsync(context, mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1, mediaTttChipControllerReceiver.mainHandler);
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
