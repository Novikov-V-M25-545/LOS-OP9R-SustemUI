package com.android.wm.shell.transition.tracing;

import android.tracing.transition.TransitionDataSource;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PerfettoTransitionTracer$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((AtomicInteger) obj).incrementAndGet();
                break;
            case 1:
                ((AtomicInteger) obj).decrementAndGet();
                break;
            default:
                PerfettoTransitionTracer perfettoTransitionTracer = (PerfettoTransitionTracer) obj;
                TransitionDataSource transitionDataSource = perfettoTransitionTracer.mDataSource;
                PerfettoTransitionTracer$$ExternalSyntheticLambda5 perfettoTransitionTracer$$ExternalSyntheticLambda5 = new PerfettoTransitionTracer$$ExternalSyntheticLambda5();
                perfettoTransitionTracer$$ExternalSyntheticLambda5.f$0 = perfettoTransitionTracer;
                VarHandle.storeStoreFence();
                transitionDataSource.trace(perfettoTransitionTracer$$ExternalSyntheticLambda5);
                break;
        }
    }
}
