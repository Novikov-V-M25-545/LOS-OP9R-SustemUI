package com.android.systemui.shade.domain.interactor;

import android.os.Trace;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.shade.ShadeTraceLogger;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ShadeDisplaysInteractorImpl f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl = this.f$0;
        int i = this.f$1;
        shadeDisplaysInteractorImpl.shadeDisplayChangePerformanceTracker.onShadeDisplayChanging(i);
        TrackTracer trackTracer = ShadeTraceLogger.t;
        trackTracer.getClass();
        if (Trace.isEnabled()) {
            String strM = ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "reparentToDisplayId(id=", ")");
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, strM);
            }
            try {
                String str = trackTracer.trackName;
                int iNextInt = ThreadLocalRandom.current().nextInt();
                Trace.asyncTraceForTrackBegin(4096L, str, strM, iNextInt);
                try {
                    shadeDisplaysInteractorImpl.shadeContext.reparentToDisplay(i);
                } finally {
                    Trace.asyncTraceForTrackEnd(4096L, str, iNextInt);
                }
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        } else {
            shadeDisplaysInteractorImpl.shadeContext.reparentToDisplay(i);
        }
        return Unit.INSTANCE;
    }
}
