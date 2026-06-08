package com.android.systemui.common.ui.view;

import android.os.Handler;
import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import com.android.app.tracing.coroutines.TrackTracer;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ CancellableContinuationImpl $cont;
    public /* synthetic */ View $view;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        TrackTracer trackTracer = ChoreographerUtilsImpl.t;
        if (Trace.isEnabled()) {
            trackTracer.getClass();
            Trace.instantForTrack(4096L, trackTracer.trackName, "We're in doFrame, waiting for it to end.");
        }
        Handler handler = this.$view.getHandler();
        CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
        ChoreographerUtilsImpl$sam$java_lang_Runnable$0 choreographerUtilsImpl$sam$java_lang_Runnable$0 = new ChoreographerUtilsImpl$sam$java_lang_Runnable$0(1);
        choreographerUtilsImpl$sam$java_lang_Runnable$0.function = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(choreographerUtilsImpl$sam$java_lang_Runnable$0);
    }
}
