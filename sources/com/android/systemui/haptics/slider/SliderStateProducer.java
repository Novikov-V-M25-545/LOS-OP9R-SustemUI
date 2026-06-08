package com.android.systemui.haptics.slider;

import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderStateProducer {
    public final StateFlowImpl _currentEvent = StateFlowKt.MutableStateFlow(new SliderEvent(SliderEventType.NOTHING, 0.0f));

    public final void onProgressChanged(float f, boolean z) {
        SliderEvent sliderEvent = new SliderEvent(z ? SliderEventType.PROGRESS_CHANGE_BY_USER : SliderEventType.PROGRESS_CHANGE_BY_PROGRAM, f);
        StateFlowImpl stateFlowImpl = this._currentEvent;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, sliderEvent);
    }

    public final void onStartTracking(boolean z) {
        StateFlowImpl stateFlowImpl;
        Object value;
        SliderEventType sliderEventType = z ? SliderEventType.STARTED_TRACKING_TOUCH : SliderEventType.STARTED_TRACKING_PROGRAM;
        do {
            stateFlowImpl = this._currentEvent;
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, new SliderEvent(sliderEventType, ((SliderEvent) value).currentProgress)));
    }

    public final void onStopTracking(boolean z) {
        StateFlowImpl stateFlowImpl;
        Object value;
        SliderEventType sliderEventType = z ? SliderEventType.STOPPED_TRACKING_TOUCH : SliderEventType.STOPPED_TRACKING_PROGRAM;
        do {
            stateFlowImpl = this._currentEvent;
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, new SliderEvent(sliderEventType, ((SliderEvent) value).currentProgress)));
    }
}
