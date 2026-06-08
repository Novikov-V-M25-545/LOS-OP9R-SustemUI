package com.android.wm.shell.transition.tracing;

import android.os.Trace;
import android.tracing.TracingUtils;
import android.tracing.transition.TransitionDataSource;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PerfettoTransitionTracer {
    public AtomicInteger mActiveTraces;
    public TransitionDataSource mDataSource;
    public Map mHandlerMapping;

    public final void logDispatched(int i, Transitions.TransitionHandler transitionHandler) {
        if (this.mActiveTraces.get() > 0) {
            Trace.traceBegin(32L, TracingUtils.uiTracingSliceName("Transition::logDispatched"));
            try {
                TransitionDataSource transitionDataSource = this.mDataSource;
                PerfettoTransitionTracer$$ExternalSyntheticLambda6 perfettoTransitionTracer$$ExternalSyntheticLambda6 = new PerfettoTransitionTracer$$ExternalSyntheticLambda6();
                perfettoTransitionTracer$$ExternalSyntheticLambda6.f$0 = this;
                perfettoTransitionTracer$$ExternalSyntheticLambda6.f$1 = transitionHandler;
                perfettoTransitionTracer$$ExternalSyntheticLambda6.f$2 = i;
                VarHandle.storeStoreFence();
                transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda6);
            } finally {
                Trace.traceEnd(32L);
            }
        }
    }
}
