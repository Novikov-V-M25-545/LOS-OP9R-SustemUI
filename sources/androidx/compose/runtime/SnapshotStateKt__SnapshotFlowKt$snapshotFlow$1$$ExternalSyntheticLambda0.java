package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableScatterSet f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableScatterSet mutableScatterSet = this.f$0;
        if (obj instanceof StateObjectImpl) {
            ((StateObjectImpl) obj).m341recordReadInh_f27i8$runtime(4);
        }
        mutableScatterSet.add(obj);
        return Unit.INSTANCE;
    }
}
