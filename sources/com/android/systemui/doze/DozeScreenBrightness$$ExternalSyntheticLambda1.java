package com.android.systemui.doze;

import android.hardware.SensorEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeScreenBrightness$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DozeScreenBrightness f$0;
    public /* synthetic */ SensorEvent f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DozeScreenBrightness dozeScreenBrightness = this.f$0;
        SensorEvent sensorEvent = this.f$1;
        if (dozeScreenBrightness.mRegistered) {
            dozeScreenBrightness.mLastSensorValue = (int) sensorEvent.values[0];
            dozeScreenBrightness.updateBrightnessAndReady(false);
        }
        return Unit.INSTANCE;
    }
}
