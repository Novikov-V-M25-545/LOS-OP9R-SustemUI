package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MobileIconInteractorImpl$networkTypeIconGroup$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ MobileConnectionRepository $connectionRepository;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ MobileIconInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileIconInteractorImpl$networkTypeIconGroup$1(MobileIconInteractorImpl mobileIconInteractorImpl, MobileConnectionRepository mobileConnectionRepository, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mobileIconInteractorImpl;
        this.$connectionRepository = mobileConnectionRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MobileIconInteractorImpl$networkTypeIconGroup$1 mobileIconInteractorImpl$networkTypeIconGroup$1 = new MobileIconInteractorImpl$networkTypeIconGroup$1(this.this$0, this.$connectionRepository, (Continuation) obj3);
        mobileIconInteractorImpl$networkTypeIconGroup$1.L$0 = (SignalIcon$MobileIconGroup) obj;
        mobileIconInteractorImpl$networkTypeIconGroup$1.Z$0 = zBooleanValue;
        return mobileIconInteractorImpl$networkTypeIconGroup$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return new NetworkTypeIconModel.DefaultIcon(signalIcon$MobileIconGroup);
        }
        MobileIconCarrierIdOverridesImpl mobileIconCarrierIdOverridesImpl = this.this$0.carrierIdOverrides;
        int overrideFor = MobileIconCarrierIdOverridesImpl.getOverrideFor(((Number) this.$connectionRepository.getCarrierId().getValue()).intValue(), this.this$0.context.getResources(), signalIcon$MobileIconGroup.name);
        return overrideFor > 0 ? new NetworkTypeIconModel.OverriddenIcon(signalIcon$MobileIconGroup, overrideFor) : new NetworkTypeIconModel.DefaultIcon(signalIcon$MobileIconGroup);
    }
}
