package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotMutableFloatStateImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ParcelableSnapshotMutableFloatState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.setFloatValue(((Float) obj).floatValue());
        return Unit.INSTANCE;
    }
}
