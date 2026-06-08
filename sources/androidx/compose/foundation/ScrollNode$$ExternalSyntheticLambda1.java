package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollNode$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int intValue;
        int i = this.$r8$classId;
        ScrollNode scrollNode = this.f$0;
        switch (i) {
            case 0:
                intValue = scrollNode.state.value$delegate.getIntValue();
                break;
            default:
                intValue = scrollNode.state._maxValueState.getIntValue();
                break;
        }
        return Float.valueOf(intValue);
    }
}
