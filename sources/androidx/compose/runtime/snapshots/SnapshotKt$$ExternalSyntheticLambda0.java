package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = this.f$0;
                Function1 function12 = this.f$1;
                function1.invoke(obj);
                function12.invoke(obj);
                break;
            default:
                Function1 function13 = this.f$0;
                Function1 function14 = this.f$1;
                function13.invoke(obj);
                function14.invoke(obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
