package com.android.systemui.common.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.common.data.repository.PackageChangeRepositoryImpl;
import com.android.systemui.common.data.repository.PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1;
import com.android.systemui.common.domain.interactor.PackageChangeInteractor$packageChangedInternal$$inlined$filter$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $packageName$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PackageChangeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1(Continuation continuation, PackageChangeInteractor packageChangeInteractor, String str) {
        super(3, continuation);
        this.this$0 = packageChangeInteractor;
        this.$packageName$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1 packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1 = new PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$packageName$inlined);
        packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1.L$1 = obj2;
        return packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            PackageChangeInteractor packageChangeInteractor = this.this$0;
            UserHandle userHandleOf = UserHandle.of(iIntValue);
            String str = this.$packageName$inlined;
            PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1 packageChangeRepositoryImpl$packageChanged$$inlined$filter$1PackageChanged = ((PackageChangeRepositoryImpl) packageChangeInteractor.packageChangeRepository).packageChanged(userHandleOf);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            FlowKt.ensureActive(flowCollector);
            PackageChangeInteractor$packageChangedInternal$$inlined$filter$1.AnonymousClass2 anonymousClass2 = new PackageChangeInteractor$packageChangedInternal$$inlined$filter$1.AnonymousClass2();
            anonymousClass2.$this_unsafeFlow = flowCollector;
            anonymousClass2.$packageName$inlined = str;
            VarHandle.storeStoreFence();
            Object objCollect = packageChangeRepositoryImpl$packageChanged$$inlined$filter$1PackageChanged.collect(anonymousClass2, this);
            if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCollect = unit;
            }
            if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCollect = unit;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
