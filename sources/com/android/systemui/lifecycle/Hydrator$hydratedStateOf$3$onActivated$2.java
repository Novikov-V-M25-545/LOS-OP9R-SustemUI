package com.android.systemui.lifecycle;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Hydrator$hydratedStateOf$3$onActivated$2 implements FlowCollector {
    public /* synthetic */ ParcelableSnapshotMutableState $mutableState;
    public /* synthetic */ String $traceName;
    public /* synthetic */ Hydrator this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Hydrator hydrator;
        TableLogBuffer tableLogBuffer;
        String str = this.$traceName;
        if (str != null && (tableLogBuffer = (hydrator = this.this$0).tableLogBuffer) != null) {
            ((TableLogBufferImpl) tableLogBuffer).logChange(hydrator.traceName, str, obj != null ? obj.toString() : null, false);
        }
        this.$mutableState.setValue(obj);
        return Unit.INSTANCE;
    }
}
