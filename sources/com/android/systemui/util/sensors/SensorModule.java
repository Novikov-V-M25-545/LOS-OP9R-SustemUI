package com.android.systemui.util.sensors;

import android.content.res.Resources;
import android.hardware.Sensor;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.sensors.ThresholdSensorImpl;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SensorModule {
    public static ThresholdSensor[] createPostureToSensorMapping(ThresholdSensorImpl.BuilderFactory builderFactory, String[] strArr, int i, int i2) {
        Resources resources = builderFactory.mResources;
        AsyncSensorManager asyncSensorManager = builderFactory.mSensorManager;
        ExecutionImpl executionImpl = builderFactory.mExecution;
        ThresholdSensorImpl.Builder builder = new ThresholdSensorImpl.Builder(resources, asyncSensorManager, executionImpl);
        builder.mSensor = null;
        builder.mSensorSet = true;
        builder.setThresholdValue(0.0f);
        ThresholdSensor[] thresholdSensorArr = new ThresholdSensor[5];
        Arrays.fill(thresholdSensorArr, builder.build());
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    HashMap map = new HashMap();
                    for (int i3 = 0; i3 < strArr.length; i3++) {
                        try {
                            String str2 = strArr[i3];
                            if (map.containsKey(str2)) {
                                thresholdSensorArr[i3] = (ThresholdSensor) map.get(str2);
                            } else {
                                Resources resources2 = builderFactory.mResources;
                                ThresholdSensorImpl.Builder builder2 = new ThresholdSensorImpl.Builder(resources2, asyncSensorManager, executionImpl);
                                Sensor sensorFindSensorByType = builder2.findSensorByType(strArr[i3], true);
                                if (sensorFindSensorByType != null) {
                                    builder2.mSensor = sensorFindSensorByType;
                                    builder2.mSensorSet = true;
                                }
                                try {
                                    builder2.setThresholdValue(resources2.getFloat(i));
                                } catch (Resources.NotFoundException unused) {
                                }
                                try {
                                    builder2.mThresholdLatchValue = builder2.mResources.getFloat(i2);
                                    builder2.mThresholdLatchValueSet = true;
                                } catch (Resources.NotFoundException unused2) {
                                }
                                ThresholdSensorImpl thresholdSensorImplBuild = builder2.build();
                                thresholdSensorArr[i3] = thresholdSensorImplBuild;
                                map.put(str2, thresholdSensorImplBuild);
                            }
                        } catch (IllegalStateException unused3) {
                        }
                    }
                    return thresholdSensorArr;
                }
            }
        }
        Log.e("SensorModule", "config doesn't support postures, but attempting to retrieve proxSensorMapping");
        return thresholdSensorArr;
    }
}
