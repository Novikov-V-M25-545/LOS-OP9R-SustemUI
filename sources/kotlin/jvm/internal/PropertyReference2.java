package kotlin.jvm.internal;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.KCallable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference2 extends PropertyReference implements Function2 {
    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable computeReflected() {
        Reflection.factory.getClass();
        return this;
    }

    public final void getGetter$2() {
        ((PropertyReference2) getReflected()).getGetter$2();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((PropertyReference2Impl) this).getGetter$2();
        throw null;
    }
}
