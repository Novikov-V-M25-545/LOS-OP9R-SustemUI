package com.android.settingslib.devicestate;

import android.hardware.devicestate.DeviceState;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PostureDeviceStateConverter$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ PostureDeviceStateConverter f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Integer.valueOf(PostureDeviceStateConverter.toPosture((DeviceState) obj));
    }
}
