package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Transformations$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediatorLiveData f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.setValue(this.f$1.invoke(obj));
        return Unit.INSTANCE;
    }
}
