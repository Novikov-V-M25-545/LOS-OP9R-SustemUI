package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;
import androidx.compose.ui.input.pointer.util.DataPointAtTime;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VerticalVelocityTracker implements Consumer {
    public VelocityTracker1D velocityTracker;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        if (motionEvent.getActionMasked() == 0) {
            VelocityTracker1D velocityTracker1D = this.velocityTracker;
            DataPointAtTime[] dataPointAtTimeArr = velocityTracker1D.samples;
            Arrays.fill(dataPointAtTimeArr, 0, dataPointAtTimeArr.length, (Object) null);
            velocityTracker1D.index = 0;
        }
        this.velocityTracker.addDataPoint(motionEvent.getY(), motionEvent.getEventTime());
    }
}
