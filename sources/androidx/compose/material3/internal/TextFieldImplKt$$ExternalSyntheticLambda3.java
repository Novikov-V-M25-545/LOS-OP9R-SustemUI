package androidx.compose.material3.internal;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        State state = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((Number) state.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) state.getValue()).floatValue() > 0.0f);
        }
    }
}
