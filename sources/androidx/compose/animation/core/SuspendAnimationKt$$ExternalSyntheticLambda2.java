package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SuspendAnimationKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Animation f$2;
    public /* synthetic */ AnimationState f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        float f = this.f$1;
        Animation animation = this.f$2;
        AnimationState animationState = this.f$3;
        Function1 function1 = this.f$4;
        long jLongValue = ((Long) obj).longValue();
        Object obj2 = ref$ObjectRef.element;
        obj2.getClass();
        SuspendAnimationKt.doAnimationFrameWithScale((AnimationScope) obj2, jLongValue, f, animation, animationState, function1);
        return Unit.INSTANCE;
    }
}
