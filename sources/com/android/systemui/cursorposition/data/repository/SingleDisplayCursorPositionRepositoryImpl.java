package com.android.systemui.cursorposition.data.repository;

import android.os.Handler;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SingleDisplayCursorPositionRepositoryImpl {
    public final FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 cursorPositions;
    public final InputMonitorBuilder inputMonitorBuilder;
    public final InputEventListenerBuilder listenerBuilder;
    public ProducerScope scope;

    public SingleDisplayCursorPositionRepositoryImpl(int i, Handler handler, InputEventListenerBuilder inputEventListenerBuilder, InputMonitorBuilder inputMonitorBuilder) {
        this.listenerBuilder = inputEventListenerBuilder;
        this.inputMonitorBuilder = inputMonitorBuilder;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1(this, i, null));
        int i2 = HandlerDispatcherKt.$r8$clinit;
        this.cursorPositions = FlowKt.m2681catch(FlowKt.flowOn(flowConflatedCallbackFlow, new HandlerContext(handler, null, false)), new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2(i, null));
    }
}
