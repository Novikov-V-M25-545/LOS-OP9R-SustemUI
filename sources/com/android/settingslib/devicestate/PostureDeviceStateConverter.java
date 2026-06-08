package com.android.settingslib.devicestate;

import android.R;
import android.content.Context;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PostureDeviceStateConverter {
    public final Map mPostures;

    public PostureDeviceStateConverter(Context context, DeviceStateManager deviceStateManager) {
        if (deviceStateManager != null) {
            Stream stream = deviceStateManager.getSupportedDeviceStates().stream();
            PostureDeviceStateConverter$$ExternalSyntheticLambda0 postureDeviceStateConverter$$ExternalSyntheticLambda0 = new PostureDeviceStateConverter$$ExternalSyntheticLambda0();
            postureDeviceStateConverter$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            Stream streamFilter = stream.filter(postureDeviceStateConverter$$ExternalSyntheticLambda0);
            PostureDeviceStateConverter$$ExternalSyntheticLambda1 postureDeviceStateConverter$$ExternalSyntheticLambda1 = new PostureDeviceStateConverter$$ExternalSyntheticLambda1();
            postureDeviceStateConverter$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mPostures = (Map) streamFilter.collect(Collectors.groupingBy(postureDeviceStateConverter$$ExternalSyntheticLambda1, Collectors.mapping(new PostureDeviceStateConverter$$ExternalSyntheticLambda2(), Collectors.toSet())));
            return;
        }
        this.mPostures = new HashMap();
        int[] intArray = context.getResources().getIntArray(R.array.config_healthConnectRestoreKnownSigners);
        HashSet hashSet = new HashSet();
        for (int i : intArray) {
            hashSet.add(Integer.valueOf(i));
        }
        int[] intArray2 = context.getResources().getIntArray(R.array.config_healthConnectRestoreKnownSigners);
        HashSet hashSet2 = new HashSet();
        for (int i2 : intArray2) {
            hashSet2.add(Integer.valueOf(i2));
        }
        int[] intArray3 = context.getResources().getIntArray(R.array.config_requestVibrationParamsForUsages);
        HashSet hashSet3 = new HashSet();
        for (int i3 : intArray3) {
            hashSet3.add(Integer.valueOf(i3));
        }
        int[] intArray4 = context.getResources().getIntArray(R.array.config_roundedCornerTopRadiusArray);
        HashSet hashSet4 = new HashSet();
        for (int i4 : intArray4) {
            hashSet4.add(Integer.valueOf(i4));
        }
        this.mPostures.put(0, hashSet);
        this.mPostures.put(1, hashSet2);
        this.mPostures.put(2, hashSet3);
        this.mPostures.put(3, hashSet4);
    }

    public static int toPosture(DeviceState deviceState) {
        if (deviceState.hasProperty(16)) {
            return 3;
        }
        if (deviceState.hasProperty(11)) {
            return 0;
        }
        if (deviceState.hasProperties(new int[]{12, 2})) {
            return 1;
        }
        return deviceState.hasProperty(12) ? 2 : -1;
    }
}
