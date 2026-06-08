package com.android.systemui.common.ui.view;

import android.os.Trace;
import com.android.app.tracing.coroutines.TrackTracer;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ChoreographerUtilsImpl$sam$java_lang_Runnable$0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object function;

    public /* synthetic */ ChoreographerUtilsImpl$sam$java_lang_Runnable$0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1) this.function).invoke();
                break;
            default:
                TrackTracer trackTracer = ChoreographerUtilsImpl.t;
                if (Trace.isEnabled()) {
                    trackTracer.getClass();
                    Trace.instantForTrack(4096L, trackTracer.trackName, "DoFrame ended.");
                }
                ((CancellableContinuationImpl) this.function).resumeWith(Unit.INSTANCE);
                break;
        }
    }
}
