package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.TouchpadEventsFilterKt;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EasterEggGestureViewModel implements Consumer {
    public final BufferedChannel easterEggFinished;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 easterEggTriggered;
    public final EasterEggGestureViewModel$special$$inlined$map$1 gestureDone;
    public final GestureRecognizerAdapter gestureRecognizer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Event {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class GestureFinished implements Event {
            public static final GestureFinished INSTANCE = new GestureFinished();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GestureFinished);
            }

            public final int hashCode() {
                return -909786848;
            }

            public final String toString() {
                return "GestureFinished";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class StateRestarted implements Event {
            public static final StateRestarted INSTANCE = new StateRestarted();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof StateRestarted);
            }

            public final int hashCode() {
                return 425467000;
            }

            public final String toString() {
                return "StateRestarted";
            }
        }
    }

    public EasterEggGestureViewModel(GestureRecognizerAdapter gestureRecognizerAdapter) {
        this.gestureRecognizer = gestureRecognizerAdapter;
        ChannelFlowTransformLatest channelFlowTransformLatest = gestureRecognizerAdapter.gestureState;
        EasterEggGestureViewModel$special$$inlined$map$1 easterEggGestureViewModel$special$$inlined$map$1 = new EasterEggGestureViewModel$special$$inlined$map$1(1);
        easterEggGestureViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatest;
        VarHandle.storeStoreFence();
        this.gestureDone = easterEggGestureViewModel$special$$inlined$map$1;
        BufferedChannel bufferedChannelChannel$default = ChannelKt.Channel$default(0, 7, null);
        this.easterEggFinished = bufferedChannelChannel$default;
        EasterEggGestureViewModel$special$$inlined$map$1 easterEggGestureViewModel$special$$inlined$map$12 = new EasterEggGestureViewModel$special$$inlined$map$1(0);
        easterEggGestureViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = easterEggGestureViewModel$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        ChannelAsFlow channelAsFlowReceiveAsFlow = FlowKt.receiveAsFlow(bufferedChannelChannel$default);
        EasterEggGestureViewModel$special$$inlined$map$1 easterEggGestureViewModel$special$$inlined$map$13 = new EasterEggGestureViewModel$special$$inlined$map$1(2);
        easterEggGestureViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = channelAsFlowReceiveAsFlow;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(easterEggGestureViewModel$special$$inlined$map$12, easterEggGestureViewModel$special$$inlined$map$13);
        EasterEggGestureViewModel$special$$inlined$map$1 easterEggGestureViewModel$special$$inlined$map$14 = new EasterEggGestureViewModel$special$$inlined$map$1(3);
        easterEggGestureViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        this.easterEggTriggered = FlowKt.onStart(easterEggGestureViewModel$special$$inlined$map$14, new EasterEggGestureViewModel$easterEggTriggered$4(2, null));
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TouchpadEventsFilterKt.handleTouchpadMotionEvent(this.gestureRecognizer, (MotionEvent) obj);
    }
}
