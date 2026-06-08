package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposableLambdaImpl$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ComposableLambdaImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposableLambdaImpl composableLambdaImpl = this.f$0;
        Object obj3 = this.f$1;
        Object obj4 = this.f$2;
        Object obj5 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        composableLambdaImpl.invoke(obj3, obj4, obj5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i) | 1);
        return Unit.INSTANCE;
    }
}
