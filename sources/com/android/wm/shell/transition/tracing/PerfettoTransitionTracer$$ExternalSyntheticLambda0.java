package com.android.wm.shell.transition.tracing;

import android.os.SystemClock;
import android.tracing.perfetto.TraceFunction;
import android.tracing.perfetto.TracingContext;
import android.util.proto.ProtoOutputStream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PerfettoTransitionTracer$$ExternalSyntheticLambda0 implements TraceFunction {
    public /* synthetic */ int f$0;

    public final void trace(TracingContext tracingContext) {
        int i = this.f$0;
        ProtoOutputStream protoOutputStreamNewTracePacket = tracingContext.newTracePacket();
        long jStart = protoOutputStreamNewTracePacket.start(1146756268128L);
        protoOutputStreamNewTracePacket.write(1120986464257L, i);
        protoOutputStreamNewTracePacket.write(1112396529671L, SystemClock.elapsedRealtimeNanos());
        protoOutputStreamNewTracePacket.end(jStart);
    }
}
