package com.android.wm.shell.common;

import android.content.Context;
import android.util.SparseIntArray;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DevicePostureController {
    public Context mContext;
    public int mDevicePosture;
    public SparseIntArray mDeviceStateToPostureMap;
    public List mListeners;
    public ShellExecutor mMainExecutor;

    public void onDevicePostureChanged(int i) {
        if (i == this.mDevicePosture) {
            return;
        }
        this.mDevicePosture = i;
        List list = this.mListeners;
        DevicePostureController$$ExternalSyntheticLambda1 devicePostureController$$ExternalSyntheticLambda1 = new DevicePostureController$$ExternalSyntheticLambda1();
        devicePostureController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(devicePostureController$$ExternalSyntheticLambda1);
    }
}
