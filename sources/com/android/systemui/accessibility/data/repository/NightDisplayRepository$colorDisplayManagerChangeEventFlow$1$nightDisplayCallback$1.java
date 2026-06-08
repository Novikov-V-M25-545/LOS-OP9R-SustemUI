package com.android.systemui.accessibility.data.repository;

import android.hardware.display.NightDisplayListener;
import com.android.systemui.accessibility.data.model.NightDisplayChangeEvent;
import java.lang.invoke.VarHandle;
import java.time.LocalTime;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1 implements NightDisplayListener.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onActivated(boolean z) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        NightDisplayChangeEvent.OnActivatedChanged onActivatedChanged = new NightDisplayChangeEvent.OnActivatedChanged();
        onActivatedChanged.isActivated = z;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(onActivatedChanged);
    }

    public final void onAutoModeChanged(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        NightDisplayChangeEvent.OnAutoModeChanged onAutoModeChanged = new NightDisplayChangeEvent.OnAutoModeChanged();
        onAutoModeChanged.autoMode = i;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(onAutoModeChanged);
    }

    public final void onCustomEndTimeChanged(LocalTime localTime) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        NightDisplayChangeEvent.OnCustomEndTimeChanged onCustomEndTimeChanged = new NightDisplayChangeEvent.OnCustomEndTimeChanged();
        onCustomEndTimeChanged.endTime = localTime;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(onCustomEndTimeChanged);
    }

    public final void onCustomStartTimeChanged(LocalTime localTime) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        NightDisplayChangeEvent.OnCustomStartTimeChanged onCustomStartTimeChanged = new NightDisplayChangeEvent.OnCustomStartTimeChanged();
        onCustomStartTimeChanged.startTime = localTime;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(onCustomStartTimeChanged);
    }
}
