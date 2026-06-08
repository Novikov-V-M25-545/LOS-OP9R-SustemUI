package androidx.compose.runtime.saveable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RememberSaveableKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SaverKt.AnonymousClass1 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SaverKt.AnonymousClass1 anonymousClass1 = this.f$0;
        SaveableHolder saveableHolder = (SaveableHolder) obj;
        MutableState mutableState = (MutableState) obj2;
        if (!(mutableState instanceof SnapshotMutableState)) {
            throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
        }
        SnapshotMutableState snapshotMutableState = (SnapshotMutableState) mutableState;
        Object objInvoke = anonymousClass1.$save.invoke(saveableHolder, snapshotMutableState.getValue());
        if (objInvoke != null) {
            return new ParcelableSnapshotMutableState(objInvoke, snapshotMutableState.getPolicy());
        }
        return null;
    }
}
