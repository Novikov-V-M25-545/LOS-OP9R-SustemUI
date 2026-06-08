package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.internal.TransactionStore;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EvalScopeImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ EvalScopeImpl f$1;

    public /* synthetic */ EvalScopeImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objM2298get66F5WcU;
        switch (this.$r8$classId) {
            case 0:
                State state = (State) this.f$0;
                EvalScopeImpl evalScopeImpl = this.f$1;
                return ((StateImpl) state.getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos().connect(evalScopeImpl)).store.getCurrentWithEpoch(evalScopeImpl).getFirst();
            case 1:
                EvalScopeImpl evalScopeImpl2 = this.f$1;
                TransactionalImpl$Impl transactionalImpl$Impl = (TransactionalImpl$Impl) evalScopeImpl2.sample(((Transactional) this.f$0).impl);
                if (!(transactionalImpl$Impl instanceof TransactionalImpl$Impl)) {
                    throw new NoWhenBranchMatchedException();
                }
                TransactionCache transactionCache = transactionalImpl$Impl.cache;
                if (transactionCache.epoch < evalScopeImpl2.$$delegate_0.epoch) {
                    transactionCache.epoch = evalScopeImpl2.$$delegate_0.epoch;
                    TransactionalImplKt$$ExternalSyntheticLambda0 transactionalImplKt$$ExternalSyntheticLambda0 = new TransactionalImplKt$$ExternalSyntheticLambda0();
                    transactionalImplKt$$ExternalSyntheticLambda0.f$0 = transactionalImpl$Impl;
                    transactionalImplKt$$ExternalSyntheticLambda0.f$1 = evalScopeImpl2;
                    VarHandle.storeStoreFence();
                    objM2298get66F5WcU = evalScopeImpl2.$$delegate_1.deferAsync(transactionalImplKt$$ExternalSyntheticLambda0);
                    TransactionStore transactionStore = evalScopeImpl2.$$delegate_0.transactionStore;
                    int size = transactionStore.storage.size();
                    transactionStore.storage.add(objM2298get66F5WcU);
                    TransactionStore.Key key = new TransactionStore.Key();
                    key.index = size;
                    VarHandle.storeStoreFence();
                    transactionCache.key = key;
                } else {
                    TransactionStore transactionStore2 = evalScopeImpl2.$$delegate_0.transactionStore;
                    TransactionStore.Key key2 = transactionCache.key;
                    key2.getClass();
                    objM2298get66F5WcU = transactionStore2.m2298get66F5WcU(key2.index);
                }
                return ((Lazy) objM2298get66F5WcU).getValue();
            default:
                return ((Function1) this.f$0).invoke(this.f$1);
        }
    }
}
