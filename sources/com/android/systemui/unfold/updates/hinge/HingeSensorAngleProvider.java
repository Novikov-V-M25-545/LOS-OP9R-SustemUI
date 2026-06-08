package com.android.systemui.unfold.updates.hinge;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Trace;
import androidx.core.util.Consumer;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HingeSensorAngleProvider implements HingeAngleProvider {
    public Handler listenerHandler;
    public List listeners;
    public HingeAngleSensorListener sensorListener;
    public SensorManager sensorManager;
    public Executor singleThreadBgExecutor;
    public boolean started;

    /* JADX INFO: renamed from: com.android.systemui.unfold.updates.hinge.HingeSensorAngleProvider$stop$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HingeSensorAngleProvider this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    HingeSensorAngleProvider hingeSensorAngleProvider = this.this$0;
                    if (hingeSensorAngleProvider.started) {
                        hingeSensorAngleProvider.sensorManager.unregisterListener(hingeSensorAngleProvider.sensorListener);
                        this.this$0.started = false;
                        break;
                    }
                    break;
                default:
                    if (!this.this$0.started) {
                        Trace.beginSection("HingeSensorAngleProvider#start");
                        Sensor defaultSensor = this.this$0.sensorManager.getDefaultSensor(36);
                        HingeSensorAngleProvider hingeSensorAngleProvider2 = this.this$0;
                        hingeSensorAngleProvider2.sensorManager.registerListener(hingeSensorAngleProvider2.sensorListener, defaultSensor, 0, hingeSensorAngleProvider2.listenerHandler);
                        Trace.endSection();
                        this.this$0.started = true;
                        break;
                    }
                    break;
            }
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void addCallback(Object obj) {
        ((CopyOnWriteArrayList) this.listeners).add((Consumer) obj);
    }

    @Override // com.android.systemui.unfold.updates.hinge.HingeAngleProvider
    public final void start() {
        Executor executor = this.singleThreadBgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.unfold.updates.hinge.HingeAngleProvider
    public final void stop() {
        Executor executor = this.singleThreadBgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HingeAngleSensorListener implements SensorEventListener {
        public /* synthetic */ HingeSensorAngleProvider this$0;

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Iterator it = this.this$0.listeners.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Float.valueOf(sensorEvent.values[0]));
            }
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }
    }
}
