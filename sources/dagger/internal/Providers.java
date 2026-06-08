package dagger.internal;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Providers {

    /* JADX INFO: renamed from: dagger.internal.Providers$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Provider {
        public /* synthetic */ javax.inject.Provider val$provider;

        @Override // javax.inject.Provider
        public final Object get() {
            return this.val$provider.get();
        }
    }

    public static Provider asDaggerProvider(javax.inject.Provider provider) {
        provider.getClass();
        if (provider instanceof Provider) {
            return (Provider) provider;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$provider = provider;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
