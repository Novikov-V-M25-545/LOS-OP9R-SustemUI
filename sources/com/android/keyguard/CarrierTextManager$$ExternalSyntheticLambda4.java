package com.android.keyguard;

import com.android.keyguard.logging.CarrierTextManagerLogger;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticLambda3;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CarrierTextManager$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ CarrierTextManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CarrierTextManager carrierTextManager = this.f$0;
        String str = (String) obj;
        CarrierTextManagerLogger carrierTextManagerLogger = carrierTextManager.mLogger;
        carrierTextManagerLogger.logUpdateCarrierTextForReason(5);
        LogBuffer logBuffer = carrierTextManagerLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", LogLevel.VERBOSE, new CarrierTextManagerLogger$$ExternalSyntheticLambda3(9), null);
        ((LogMessageImpl) logMessageObtain).str1 = str;
        logBuffer.commit(logMessageObtain);
        carrierTextManager.mSatelliteCarrierText = str;
        carrierTextManager.updateCarrierText();
    }
}
