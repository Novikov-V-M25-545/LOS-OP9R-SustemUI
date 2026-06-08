package com.android.systemui.util.kotlin;

import android.hardware.Sensor;
import com.android.systemui.util.sensors.AsyncSensorManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AsyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AtomicBoolean f$0;
    public /* synthetic */ AsyncSensorManager f$1;
    public /* synthetic */ AsyncSensorManagerExtKt$observeTriggerSensor$1$callback$1 f$2;
    public /* synthetic */ Sensor f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AtomicBoolean atomicBoolean = this.f$0;
        AsyncSensorManager asyncSensorManager = this.f$1;
        AsyncSensorManagerExtKt$observeTriggerSensor$1$callback$1 asyncSensorManagerExtKt$observeTriggerSensor$1$callback$1 = this.f$2;
        Sensor sensor = this.f$3;
        if (atomicBoolean.getAndSet(false)) {
            asyncSensorManager.cancelTriggerSensor(asyncSensorManagerExtKt$observeTriggerSensor$1$callback$1, sensor);
        }
        return Unit.INSTANCE;
    }
}
