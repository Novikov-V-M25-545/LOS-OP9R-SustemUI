package com.android.systemui.shade.carrier;

import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.keyguard.CarrierTextManager;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ ShadeCarrierGroupController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        CarrierTextManager.CarrierTextCallbackInfo carrierTextCallbackInfo = (CarrierTextManager.CarrierTextCallbackInfo) obj;
        CellSignalState[] cellSignalStateArr = shadeCarrierGroupController.mInfos;
        ShadeCarrier[] shadeCarrierArr = shadeCarrierGroupController.mCarrierGroups;
        ShadeCarrierGroupControllerLogger shadeCarrierGroupControllerLogger = shadeCarrierGroupController.mLogger;
        ShadeCarrierGroupController.H h = shadeCarrierGroupController.mMainHandler;
        if (!h.getLooper().isCurrentThread()) {
            h.obtainMessage(0, carrierTextCallbackInfo).sendToTarget();
            return;
        }
        LogBuffer logBuffer = shadeCarrierGroupControllerLogger.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        final int i = 2;
        LogMessage logMessageObtain = logBuffer.obtain("SCGC", logLevel, new Function1() { // from class: com.android.systemui.shade.carrier.ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                LogMessage logMessage = (LogMessage) obj2;
                switch (i) {
                    case 0:
                        return TextFieldBuffer$$ExternalSyntheticOutline0.m("┗ carriers.length != subIds.length. carriers.length=", logMessage.getInt1(), logMessage.getInt2(), " subs.length=");
                    case 1:
                        return "┗ updating SIM views";
                    case 2:
                        String str1 = logMessage.getStr1();
                        boolean bool1 = logMessage.getBool1();
                        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("handleUpdateCarrierInfo: result=(carrierText=", str1, ", anySimReady=", bool1, ", airplaneMode="), logMessage.getBool2(), ")");
                    case 3:
                        return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with satellite text=", logMessage.getStr1());
                    default:
                        return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with text=", logMessage.getStr1());
                }
            }
        }, null);
        CharSequence charSequence = carrierTextCallbackInfo.carrierText;
        boolean z = carrierTextCallbackInfo.airplaneMode;
        boolean z2 = carrierTextCallbackInfo.anySimReady;
        int[] iArr = carrierTextCallbackInfo.subscriptionIds;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = String.valueOf(charSequence);
        logMessageImpl.bool1 = z2;
        logMessageImpl.bool2 = z;
        logBuffer.commit(logMessageObtain);
        shadeCarrierGroupController.mNoSimTextView.setVisibility(8);
        if (carrierTextCallbackInfo.isInSatelliteMode) {
            CharSequence charSequence2 = carrierTextCallbackInfo.carrierText;
            final int i2 = 3;
            LogMessage logMessageObtain2 = logBuffer.obtain("SCGC", logLevel, new Function1() { // from class: com.android.systemui.shade.carrier.ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    LogMessage logMessage = (LogMessage) obj2;
                    switch (i2) {
                        case 0:
                            return TextFieldBuffer$$ExternalSyntheticOutline0.m("┗ carriers.length != subIds.length. carriers.length=", logMessage.getInt1(), logMessage.getInt2(), " subs.length=");
                        case 1:
                            return "┗ updating SIM views";
                        case 2:
                            String str1 = logMessage.getStr1();
                            boolean bool1 = logMessage.getBool1();
                            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("handleUpdateCarrierInfo: result=(carrierText=", str1, ", anySimReady=", bool1, ", airplaneMode="), logMessage.getBool2(), ")");
                        case 3:
                            return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with satellite text=", logMessage.getStr1());
                        default:
                            return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with text=", logMessage.getStr1());
                    }
                }
            }, null);
            ((LogMessageImpl) logMessageObtain2).str1 = String.valueOf(charSequence2);
            logBuffer.commit(logMessageObtain2);
            shadeCarrierGroupController.showSingleText(carrierTextCallbackInfo.carrierText);
        } else if (z || !z2) {
            CharSequence charSequence3 = carrierTextCallbackInfo.carrierText;
            final int i3 = 4;
            LogMessage logMessageObtain3 = logBuffer.obtain("SCGC", logLevel, new Function1() { // from class: com.android.systemui.shade.carrier.ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    LogMessage logMessage = (LogMessage) obj2;
                    switch (i3) {
                        case 0:
                            return TextFieldBuffer$$ExternalSyntheticOutline0.m("┗ carriers.length != subIds.length. carriers.length=", logMessage.getInt1(), logMessage.getInt2(), " subs.length=");
                        case 1:
                            return "┗ updating SIM views";
                        case 2:
                            String str1 = logMessage.getStr1();
                            boolean bool1 = logMessage.getBool1();
                            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("handleUpdateCarrierInfo: result=(carrierText=", str1, ", anySimReady=", bool1, ", airplaneMode="), logMessage.getBool2(), ")");
                        case 3:
                            return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with satellite text=", logMessage.getStr1());
                        default:
                            return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with text=", logMessage.getStr1());
                    }
                }
            }, null);
            ((LogMessageImpl) logMessageObtain3).str1 = String.valueOf(charSequence3);
            logBuffer.commit(logMessageObtain3);
            shadeCarrierGroupController.showSingleText(carrierTextCallbackInfo.carrierText);
        } else {
            boolean[] zArr = new boolean[3];
            CharSequence[] charSequenceArr = carrierTextCallbackInfo.listOfCarriers;
            if (charSequenceArr.length == iArr.length) {
                final int i4 = 1;
                logBuffer.commit(logBuffer.obtain("SCGC", logLevel, new Function1() { // from class: com.android.systemui.shade.carrier.ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        LogMessage logMessage = (LogMessage) obj2;
                        switch (i4) {
                            case 0:
                                return TextFieldBuffer$$ExternalSyntheticOutline0.m("┗ carriers.length != subIds.length. carriers.length=", logMessage.getInt1(), logMessage.getInt2(), " subs.length=");
                            case 1:
                                return "┗ updating SIM views";
                            case 2:
                                String str1 = logMessage.getStr1();
                                boolean bool1 = logMessage.getBool1();
                                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("handleUpdateCarrierInfo: result=(carrierText=", str1, ", anySimReady=", bool1, ", airplaneMode="), logMessage.getBool2(), ")");
                            case 3:
                                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with satellite text=", logMessage.getStr1());
                            default:
                                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with text=", logMessage.getStr1());
                        }
                    }
                }, null));
                for (int i5 = 0; i5 < 3 && i5 < carrierTextCallbackInfo.listOfCarriers.length; i5++) {
                    int slotIndex = shadeCarrierGroupController.getSlotIndex(iArr[i5]);
                    if (slotIndex >= 3) {
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(slotIndex, "updateInfoCarrier - slot: ", "ShadeCarrierGroup");
                    } else if (slotIndex == -1) {
                        Log.e("ShadeCarrierGroup", "Invalid SIM slot index for subscription: " + iArr[i5]);
                    } else {
                        String strTrim = carrierTextCallbackInfo.listOfCarriers[i5].toString().trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            cellSignalStateArr[slotIndex] = cellSignalStateArr[slotIndex].changeVisibility(true);
                            zArr[slotIndex] = true;
                            shadeCarrierArr[slotIndex].mCarrierText.setText(strTrim);
                            shadeCarrierArr[slotIndex].setVisibility(0);
                        }
                    }
                }
                for (int i6 = 0; i6 < 3; i6++) {
                    if (!zArr[i6]) {
                        cellSignalStateArr[i6] = cellSignalStateArr[i6].changeVisibility(false);
                        shadeCarrierArr[i6].setVisibility(8);
                    }
                }
            } else {
                int length = charSequenceArr.length;
                int length2 = iArr.length;
                final int i7 = 0;
                LogMessage logMessageObtain4 = logBuffer.obtain("SCGC", LogLevel.ERROR, new Function1() { // from class: com.android.systemui.shade.carrier.ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        LogMessage logMessage = (LogMessage) obj2;
                        switch (i7) {
                            case 0:
                                return TextFieldBuffer$$ExternalSyntheticOutline0.m("┗ carriers.length != subIds.length. carriers.length=", logMessage.getInt1(), logMessage.getInt2(), " subs.length=");
                            case 1:
                                return "┗ updating SIM views";
                            case 2:
                                String str1 = logMessage.getStr1();
                                boolean bool1 = logMessage.getBool1();
                                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("handleUpdateCarrierInfo: result=(carrierText=", str1, ", anySimReady=", bool1, ", airplaneMode="), logMessage.getBool2(), ")");
                            case 3:
                                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with satellite text=", logMessage.getStr1());
                            default:
                                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┗ updating No SIM view with text=", logMessage.getStr1());
                        }
                    }
                }, null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain4;
                logMessageImpl2.int1 = length;
                logMessageImpl2.int2 = length2;
                logBuffer.commit(logMessageObtain4);
            }
        }
        shadeCarrierGroupController.handleUpdateState();
    }
}
