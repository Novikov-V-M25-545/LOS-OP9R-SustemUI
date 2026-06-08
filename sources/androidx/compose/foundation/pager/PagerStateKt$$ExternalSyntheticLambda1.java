package androidx.compose.foundation.pager;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerStateKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ PagerScrollScopeKt$LazyLayoutScrollScope$1 f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        PagerScrollScopeKt$LazyLayoutScrollScope$1 pagerScrollScopeKt$LazyLayoutScrollScope$1 = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        ref$FloatRef.element += pagerScrollScopeKt$LazyLayoutScrollScope$1.$$delegate_0.scrollBy(fFloatValue - ref$FloatRef.element);
        return Unit.INSTANCE;
    }
}
