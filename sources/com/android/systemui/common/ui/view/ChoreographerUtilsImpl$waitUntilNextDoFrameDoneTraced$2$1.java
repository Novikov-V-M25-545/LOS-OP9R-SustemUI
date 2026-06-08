package com.android.systemui.common.ui.view;

import android.os.Trace;
import android.view.Choreographer;
import com.android.app.tracing.coroutines.TrackTracer;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1 implements Function0 {
    public /* synthetic */ CancellableContinuationImpl $cont;
    public /* synthetic */ ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 $frameCallback;

    /* JADX INFO: renamed from: com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function1 {
        public /* synthetic */ Choreographer $choreographer;
        public /* synthetic */ ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 $frameCallback;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            this.$choreographer.removeFrameCallback(this.$frameCallback);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 = this.$frameCallback;
        TrackTracer trackTracer = ChoreographerUtilsImpl.t;
        if (Trace.isEnabled()) {
            trackTracer.getClass();
            Trace.instantForTrack(4096L, trackTracer.trackName, "Waiting for next doFrame");
        }
        Choreographer choreographer = Choreographer.getInstance();
        CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$choreographer = choreographer;
        anonymousClass2.$frameCallback = choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(anonymousClass2);
        choreographer.postFrameCallback(choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1);
        return Unit.INSTANCE;
    }
}
