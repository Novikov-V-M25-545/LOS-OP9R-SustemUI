package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Animatable f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Animatable animatable = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((Number) animatable.internalState.value$delegate.getValue()).floatValue() == 1.0f);
            default:
                return Boolean.valueOf(((Number) animatable.internalState.value$delegate.getValue()).floatValue() > 0.0f);
        }
    }
}
