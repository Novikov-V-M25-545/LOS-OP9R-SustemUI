package androidx.compose.foundation.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ToggleableNode$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ToggleableNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.onValueChange.invoke(Boolean.valueOf(!r1.value));
        return Unit.INSTANCE;
    }
}
