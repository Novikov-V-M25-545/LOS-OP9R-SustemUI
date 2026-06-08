package com.android.systemui.temporarydisplay.chipbar;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.TemporaryViewLogger;
import com.android.systemui.temporarydisplay.TemporaryViewUiEvent;
import com.android.systemui.temporarydisplay.TemporaryViewUiEventLogger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ChipbarCoordinator$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ChipbarCoordinator f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ChipbarCoordinator chipbarCoordinator = this.f$0;
        TemporaryViewLogger temporaryViewLogger = chipbarCoordinator.logger;
        TemporaryViewDisplayController.DisplayInfo displayInfo = (TemporaryViewDisplayController.DisplayInfo) CollectionsKt.getOrNull(0, chipbarCoordinator.activeViews);
        if (displayInfo == null) {
            ChipbarLogger chipbarLogger = (ChipbarLogger) temporaryViewLogger;
            LogBuffer logBuffer = chipbarLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain(chipbarLogger.tag, LogLevel.WARNING, new ChipbarLogger$$ExternalSyntheticLambda0(1), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = null;
            logMessageImpl.str2 = "No info is being displayed";
            logBuffer.commit(logMessageObtain);
        } else {
            ChipbarInfo chipbarInfo = (ChipbarInfo) displayInfo.info;
            if (chipbarInfo.allowSwipeToDismiss) {
                TemporaryViewUiEventLogger temporaryViewUiEventLogger = chipbarCoordinator.tempViewUiEventLogger;
                temporaryViewUiEventLogger.logger.log(TemporaryViewUiEvent.TEMPORARY_VIEW_MANUALLY_DISMISSED, chipbarInfo.instanceId);
                chipbarCoordinator.removeView(((ChipbarInfo) displayInfo.info).id, "SWIPE_UP_GESTURE_DETECTED");
                chipbarCoordinator.updateGestureListening$1();
            } else {
                ChipbarLogger chipbarLogger2 = (ChipbarLogger) temporaryViewLogger;
                String str = chipbarInfo.id;
                LogBuffer logBuffer2 = chipbarLogger2.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain(chipbarLogger2.tag, LogLevel.WARNING, new ChipbarLogger$$ExternalSyntheticLambda0(1), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.str1 = str;
                logMessageImpl2.str2 = "This view prohibits swipe-to-dismiss";
                logBuffer2.commit(logMessageObtain2);
            }
        }
        return Unit.INSTANCE;
    }
}
