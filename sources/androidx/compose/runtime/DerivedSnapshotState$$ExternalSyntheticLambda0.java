package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.snapshots.StateObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DerivedSnapshotState$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DerivedSnapshotState f$0;
    public /* synthetic */ IntRef f$1;
    public /* synthetic */ MutableObjectIntMap f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DerivedSnapshotState derivedSnapshotState = this.f$0;
        IntRef intRef = this.f$1;
        MutableObjectIntMap mutableObjectIntMap = this.f$2;
        int i = this.f$3;
        if (obj == derivedSnapshotState) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof StateObject) {
            int i2 = intRef.element - i;
            int iFindKeyIndex = mutableObjectIntMap.findKeyIndex(obj);
            mutableObjectIntMap.set(Math.min(i2, iFindKeyIndex >= 0 ? mutableObjectIntMap.values[iFindKeyIndex] : Integer.MAX_VALUE), obj);
        }
        return Unit.INSTANCE;
    }
}
