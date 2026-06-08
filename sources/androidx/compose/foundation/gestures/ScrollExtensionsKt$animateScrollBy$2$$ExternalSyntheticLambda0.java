package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollExtensionsKt$animateScrollBy$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ScrollScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        ScrollScope scrollScope = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).floatValue();
        float f = ref$FloatRef.element;
        ref$FloatRef.element = scrollScope.scrollBy(fFloatValue - f) + f;
        return Unit.INSTANCE;
    }
}
