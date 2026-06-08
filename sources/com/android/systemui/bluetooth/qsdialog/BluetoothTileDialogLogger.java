package com.android.systemui.bluetooth.qsdialog;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothTileDialogLogger {
    public LogBuffer logBuffer;

    public final void logAudioSharingButtonClick(AudioSharingButtonClick audioSharingButtonClick, DeviceItem deviceItem) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(11), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = audioSharingButtonClick.toString();
        logMessageImpl.str2 = deviceItem.toString();
        logBuffer.commit(logMessageObtain);
    }

    public final void logAudioSharingRequest(AudioSharingRequest audioSharingRequest) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = audioSharingRequest.toString();
        logBuffer.commit(logMessageObtain);
    }

    public final void logBluetoothState(BluetoothStateStage bluetoothStateStage, String str) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(9), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = bluetoothStateStage.toString();
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logDeviceFetch(JobStatus jobStatus, DeviceFetchTrigger deviceFetchTrigger, long j) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(7), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = jobStatus.toString();
        logMessageImpl.str2 = deviceFetchTrigger.toString();
        logMessageImpl.long1 = j;
        logBuffer.commit(logMessageObtain);
    }

    public final void logLaunchSettingsCriteriaMatched(String str, DeviceItem deviceItem) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = deviceItem.toString();
        logBuffer.commit(logMessageObtain);
    }
}
