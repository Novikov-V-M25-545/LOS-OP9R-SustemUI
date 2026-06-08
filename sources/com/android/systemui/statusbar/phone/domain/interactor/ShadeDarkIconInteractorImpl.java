package com.android.systemui.statusbar.phone.domain.interactor;

import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDarkIconInteractorImpl {
    public final Flow isShadeAreaDark;

    public ShadeDarkIconInteractorImpl(DarkIconInteractor darkIconInteractor, Lazy lazy) {
        Flow flowDistinctUntilChanged;
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            flowDistinctUntilChanged = FlowKt.transformLatest(((ShadeDisplaysInteractorImpl) lazy.get()).displayId, new ShadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1(null, darkIconInteractor));
        } else {
            StateFlow stateFlowDarkState = darkIconInteractor.repository.darkState(0);
            DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$1 = new DarkIconInteractor$darkState$$inlined$map$1(1);
            darkIconInteractor$darkState$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowDarkState;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(darkIconInteractor$darkState$$inlined$map$1);
            DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$12 = new DarkIconInteractor$darkState$$inlined$map$1(2);
            darkIconInteractor$darkState$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged2;
            VarHandle.storeStoreFence();
            flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.buffer$default(darkIconInteractor$darkState$$inlined$map$12, -1, 2));
        }
        this.isShadeAreaDark = flowDistinctUntilChanged;
    }
}
