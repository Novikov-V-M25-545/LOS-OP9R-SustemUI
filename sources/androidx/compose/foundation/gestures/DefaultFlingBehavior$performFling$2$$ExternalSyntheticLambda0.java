package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ScrollScope f$1;
    public /* synthetic */ Ref$FloatRef f$2;
    public /* synthetic */ DefaultFlingBehavior f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        ScrollScope scrollScope = this.f$1;
        Ref$FloatRef ref$FloatRef2 = this.f$2;
        DefaultFlingBehavior defaultFlingBehavior = this.f$3;
        AnimationScope animationScope = (AnimationScope) obj;
        float fFloatValue = ((Number) animationScope.value$delegate.getValue()).floatValue() - ref$FloatRef.element;
        float fScrollBy = scrollScope.scrollBy(fFloatValue);
        ref$FloatRef.element = ((Number) animationScope.value$delegate.getValue()).floatValue();
        ref$FloatRef2.element = ((Number) animationScope.typeConverter.convertFromVector.invoke(animationScope.velocityVector)).floatValue();
        if (Math.abs(fFloatValue - fScrollBy) > 0.5f) {
            animationScope.cancelAnimation();
        }
        defaultFlingBehavior.getClass();
        return Unit.INSTANCE;
    }
}
