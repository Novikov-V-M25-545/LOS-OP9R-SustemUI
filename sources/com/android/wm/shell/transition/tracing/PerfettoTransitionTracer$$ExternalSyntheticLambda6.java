package com.android.wm.shell.transition.tracing;

import android.os.SystemClock;
import android.tracing.perfetto.TraceFunction;
import android.tracing.perfetto.TracingContext;
import android.util.proto.ProtoOutputStream;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PerfettoTransitionTracer$$ExternalSyntheticLambda6 implements TraceFunction {
    public /* synthetic */ PerfettoTransitionTracer f$0;
    public /* synthetic */ Transitions.TransitionHandler f$1;
    public /* synthetic */ int f$2;

    public final void trace(TracingContext tracingContext) {
        int iIntValue;
        PerfettoTransitionTracer perfettoTransitionTracer = this.f$0;
        Transitions.TransitionHandler transitionHandler = this.f$1;
        int i = this.f$2;
        synchronized (perfettoTransitionTracer.mHandlerMapping) {
            try {
                if (perfettoTransitionTracer.mHandlerMapping.containsKey(transitionHandler.getClass().getName())) {
                    iIntValue = ((Integer) perfettoTransitionTracer.mHandlerMapping.get(transitionHandler.getClass().getName())).intValue();
                } else {
                    int size = perfettoTransitionTracer.mHandlerMapping.size() + 1;
                    perfettoTransitionTracer.mHandlerMapping.put(transitionHandler.getClass().getName(), Integer.valueOf(size));
                    iIntValue = size;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268128L);
        protoOutputStreamNewTracePacket.write(1120986464257L, i);
        protoOutputStreamNewTracePacket.write(1112396529668L, SystemClock.elapsedRealtimeNanos());
        protoOutputStreamNewTracePacket.write(1120986464268L, iIntValue);
        protoOutputStreamNewTracePacket.end(jStart);
    }
}
