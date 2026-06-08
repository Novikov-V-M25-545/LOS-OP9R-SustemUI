package androidx.compose.runtime.saveable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RememberSaveableKt$mutableStateSaver$1$2 implements Function1 {
    public /* synthetic */ SaverKt.AnonymousClass1 $this_with;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objInvoke;
        MutableState mutableState = (MutableState) obj;
        if (!(mutableState instanceof SnapshotMutableState)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        SnapshotMutableState snapshotMutableState = (SnapshotMutableState) mutableState;
        if (snapshotMutableState.getValue() != null) {
            SaverKt.AnonymousClass1 anonymousClass1 = this.$this_with;
            Object value = snapshotMutableState.getValue();
            value.getClass();
            objInvoke = anonymousClass1.$restore.invoke(value);
        } else {
            objInvoke = null;
        }
        return new ParcelableSnapshotMutableState(objInvoke, snapshotMutableState.getPolicy());
    }
}
