package com.android.wm.shell.transition.tracing;

import android.tracing.perfetto.TraceFunction;
import android.tracing.perfetto.TracingContext;
import android.util.proto.ProtoOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PerfettoTransitionTracer$$ExternalSyntheticLambda5 implements TraceFunction {
    public /* synthetic */ PerfettoTransitionTracer f$0;

    public final void trace(TracingContext tracingContext) {
        PerfettoTransitionTracer perfettoTransitionTracer = this.f$0;
        perfettoTransitionTracer.getClass();
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268129L);
        for (Map.Entry entry : ((HashMap) perfettoTransitionTracer.mHandlerMapping).entrySet()) {
            String str = (String) entry.getKey();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            long jStart2 = protoOutputStreamNewTracePacket.start(2246267895809L);
            protoOutputStreamNewTracePacket.write(1120986464257L, iIntValue);
            protoOutputStreamNewTracePacket.write(1138166333442L, str);
            protoOutputStreamNewTracePacket.end(jStart2);
        }
        protoOutputStreamNewTracePacket.end(jStart);
    }
}
