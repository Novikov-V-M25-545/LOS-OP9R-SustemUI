package com.android.systemui.statusbar.policy.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ZenModeInteractor$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ ZenModeInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ZenModeInteractor zenModeInteractor = this.f$0;
        ReadonlyStateFlow readonlyStateFlow = zenModeInteractor.modes;
        ZenModeInteractor$special$$inlined$map$2 zenModeInteractor$special$$inlined$map$2 = new ZenModeInteractor$special$$inlined$map$2(1);
        zenModeInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$3 = new ZenModeInteractor$special$$inlined$map$3(3);
        zenModeInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = zenModeInteractor$special$$inlined$map$2;
        zenModeInteractor$special$$inlined$map$3.this$0 = zenModeInteractor;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(zenModeInteractor$special$$inlined$map$3, zenModeInteractor.bgDispatcher));
    }
}
