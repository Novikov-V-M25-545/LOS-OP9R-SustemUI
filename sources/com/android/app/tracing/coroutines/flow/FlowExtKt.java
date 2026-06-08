package com.android.app.tracing.coroutines.flow;

import com.android.app.tracing.coroutines.CoroutineTraceName;
import com.android.app.tracing.coroutines.DebugSysProps;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FlowExtKt {
    public static final StateFlow stateInTraced(Flow flow, String str, CoroutineScope coroutineScope, SharingStarted sharingStarted, Object obj) {
        if (DebugSysProps.coroutineTracingEnabled) {
            flow = FlowKt.flowOn(flow, new CoroutineTraceName(str));
        }
        return traceAs(str, (StateFlow) FlowKt.stateIn(flow, coroutineScope, sharingStarted, obj));
    }

    public static final Flow traceAs(Flow flow, String str) {
        if (!DebugSysProps.coroutineTracingEnabled) {
            return flow;
        }
        if (flow instanceof SharedFlow) {
            return traceAs(str, (SharedFlow) flow);
        }
        FlowExtKt$traceAs$$inlined$unsafeFlow$1 flowExtKt$traceAs$$inlined$unsafeFlow$1 = new FlowExtKt$traceAs$$inlined$unsafeFlow$1();
        flowExtKt$traceAs$$inlined$unsafeFlow$1.$name$inlined = str;
        flowExtKt$traceAs$$inlined$unsafeFlow$1.$this_traceAs$inlined = flow;
        VarHandle.storeStoreFence();
        return flowExtKt$traceAs$$inlined$unsafeFlow$1;
    }

    public static final SharedFlow traceAs(String str, SharedFlow sharedFlow) {
        return DebugSysProps.coroutineTracingEnabled ? sharedFlow instanceof MutableSharedFlow ? traceAs(str, (MutableSharedFlow) sharedFlow) : sharedFlow instanceof StateFlow ? traceAs(str, (StateFlow) sharedFlow) : new TracedSharedFlow(str, sharedFlow) : sharedFlow;
    }

    public static final StateFlow traceAs(String str, StateFlow stateFlow) {
        if (!DebugSysProps.coroutineTracingEnabled) {
            return stateFlow;
        }
        if (stateFlow instanceof MutableStateFlow) {
            return traceAs((MutableStateFlow) stateFlow, str);
        }
        TracedStateFlow tracedStateFlow = new TracedStateFlow(str, stateFlow);
        tracedStateFlow.name = str;
        tracedStateFlow.flow = stateFlow;
        VarHandle.storeStoreFence();
        return tracedStateFlow;
    }

    public static final MutableSharedFlow traceAs(String str, MutableSharedFlow mutableSharedFlow) {
        return DebugSysProps.coroutineTracingEnabled ? mutableSharedFlow instanceof MutableStateFlow ? traceAs((MutableStateFlow) mutableSharedFlow, str) : new TracedMutableSharedFlow(str, mutableSharedFlow) : mutableSharedFlow;
    }

    public static final MutableStateFlow traceAs(MutableStateFlow mutableStateFlow, String str) {
        if (!DebugSysProps.coroutineTracingEnabled) {
            return mutableStateFlow;
        }
        TracedMutableStateFlow tracedMutableStateFlow = new TracedMutableStateFlow(str, mutableStateFlow);
        tracedMutableStateFlow.name = str;
        tracedMutableStateFlow.flow = mutableStateFlow;
        VarHandle.storeStoreFence();
        return tracedMutableStateFlow;
    }
}
