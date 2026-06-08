package dagger.internal;

import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InstanceFactory implements Provider, Lazy {
    public Object instance;

    public static InstanceFactory create(Object obj) {
        obj.getClass();
        InstanceFactory instanceFactory = new InstanceFactory();
        instanceFactory.instance = obj;
        VarHandle.storeStoreFence();
        return instanceFactory;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return this.instance;
    }
}
