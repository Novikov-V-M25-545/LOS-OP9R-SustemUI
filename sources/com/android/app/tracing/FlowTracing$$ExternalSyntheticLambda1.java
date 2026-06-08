package com.android.app.tracing;

import android.os.Trace;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlowTracing$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        String str = this.f$0;
        Function0 function0 = this.f$1;
        if (Trace.isEnabled()) {
            String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "#TracedAwaitClose");
            int iNextInt = ThreadLocalRandom.current().nextInt();
            Trace.asyncTraceForTrackBegin(4096L, "FlowTracing", strM, iNextInt);
            try {
                if (Trace.isTagEnabled(4096L)) {
                    strM = str + "#TracedAwaitClose";
                }
                z = strM != null;
                if (z) {
                    strM.getClass();
                    Trace.traceBegin(4096L, strM);
                }
                try {
                    function0.invoke();
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                } finally {
                }
            } finally {
                Trace.asyncTraceForTrackEnd(4096L, "FlowTracing", iNextInt);
            }
        } else {
            strM = Trace.isTagEnabled(4096L) ? TextUndoManager$$ExternalSyntheticOutline0.m(str, "#TracedAwaitClose") : null;
            z = strM != null;
            if (z) {
                strM.getClass();
                Trace.traceBegin(4096L, strM);
            }
            try {
                function0.invoke();
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
