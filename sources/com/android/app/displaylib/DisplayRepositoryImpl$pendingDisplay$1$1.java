package com.android.app.displaylib;

import android.os.Trace;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl$pendingDisplay$1$1 {
    public /* synthetic */ int $id;
    public /* synthetic */ String $uniqueId;
    public ExternalDisplayConnectionType connectionType;
    public int id;
    public /* synthetic */ DisplayRepositoryImpl this$0;

    public final void ignore() {
        int i = this.$id;
        String strM = ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "DisplayRepository#ignore(", ")");
        DisplayRepositoryImpl displayRepositoryImpl = this.this$0;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, strM);
        }
        try {
            StateFlowImpl stateFlowImpl = displayRepositoryImpl._ignoredDisplayIds;
            stateFlowImpl.updateState(null, SetsKt.plus((Set) stateFlowImpl.getValue(), new Integer(i)));
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
