package com.android.systemui.display.domain.interactor;

import android.os.Trace;
import android.util.Log;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.app.displaylib.DisplayRepositoryImpl;
import com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1;
import com.android.app.displaylib.ExternalDisplayConnectionType;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1 implements ConnectedDisplayInteractor$PendingDisplay {
    public /* synthetic */ DisplayRepositoryImpl$pendingDisplay$1$1 $this_toInteractorPendingDisplay;
    public ExternalDisplayConnectionType connectionType;
    public int id;

    public final Unit enable(ContinuationImpl continuationImpl) {
        DisplayRepositoryImpl$pendingDisplay$1$1 displayRepositoryImpl$pendingDisplay$1$1 = this.$this_toInteractorPendingDisplay;
        int i = displayRepositoryImpl$pendingDisplay$1$1.$id;
        String strM = ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "DisplayRepository#enable(", ")");
        DisplayRepositoryImpl displayRepositoryImpl = displayRepositoryImpl$pendingDisplay$1$1.this$0;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, strM);
        }
        try {
            if (DisplayRepositoryImpl.DEBUG) {
                Log.d("DisplayRepository", "Enabling display with id=" + i);
            }
            displayRepositoryImpl.displayManager.enableConnectedDisplay(i);
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            displayRepositoryImpl$pendingDisplay$1$1.ignore();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
