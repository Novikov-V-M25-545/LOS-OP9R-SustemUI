package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UpdatableAnimationState$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ UpdatableAnimationState f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UpdatableAnimationState updatableAnimationState = this.f$0;
        Function1 function1 = this.f$1;
        ((Long) obj).longValue();
        float f = updatableAnimationState.value;
        updatableAnimationState.value = 0.0f;
        function1.invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }
}
