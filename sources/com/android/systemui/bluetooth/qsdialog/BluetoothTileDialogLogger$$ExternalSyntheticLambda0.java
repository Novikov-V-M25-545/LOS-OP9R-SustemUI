package com.android.systemui.bluetooth.qsdialog;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothTileDialogLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BluetoothTileDialogLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("AudioSharingRequest. apiCall=", logMessage.getStr1());
            case 1:
                return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ". deviceItem=", logMessage.getStr2());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("DeviceClick. in audio sharing=", logMessage.getStr1());
            case 3:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("ProfileConnectionStateChanged. address=", str1, " state=", str2, " profileId=");
                sbM.append(int1);
                return sbM.toString();
            case 4:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("AudioSharingStateChanged. state=", logMessage.getStr1());
            case 5:
                return "AudioSourceStateUpdate";
            case 6:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "ActiveDeviceChanged. address=", logMessage.getStr1(), " profileId=");
            case 7:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                long long1 = logMessage.getLong1();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("DeviceFetch. status=", str12, " trigger=", str22, " duration=");
                sbM2.append(long1);
                return sbM2.toString();
            case 8:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("AttributesChanged. address=", logMessage.getStr1());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("BluetoothState. stage=", logMessage.getStr1(), " state=", logMessage.getStr2());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "DeviceUiUpdate. duration=" + logMessage.getLong1() + " deviceItem=" + logMessage.getStr1();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("AudioSharingButtonClick. click=", logMessage.getStr1(), " deviceItem=", logMessage.getStr2());
            default:
                return TraceContextElement$$ExternalSyntheticOutline0.m("DeviceClick. address=", logMessage.getStr1(), " type=", logMessage.getStr2());
        }
    }
}
