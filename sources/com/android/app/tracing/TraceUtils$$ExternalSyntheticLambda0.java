package com.android.app.tracing;

import android.os.Trace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TraceUtils$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Trace.asyncTraceForTrackEnd(4096L, this.f$1, this.f$2);
        return Unit.INSTANCE;
    }
}
