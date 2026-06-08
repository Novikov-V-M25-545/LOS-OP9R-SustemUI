package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SuspendAnimationKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ TwoWayConverterImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnimationScope animationScope = (AnimationScope) obj;
        this.f$0.invoke(animationScope.value$delegate.getValue(), this.f$1.convertFromVector.invoke(animationScope.velocityVector));
        return Unit.INSTANCE;
    }
}
