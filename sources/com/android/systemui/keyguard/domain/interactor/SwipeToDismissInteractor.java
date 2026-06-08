package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeToDismissInteractor {
    public final ReadonlyStateFlow dismissFling;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardTransitionInteractor transitionInteractor;

    public SwipeToDismissInteractor(CoroutineScope coroutineScope, ShadeRepository shadeRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.keyguardInteractor = keyguardInteractor;
        SharedFlowImpl sharedFlowImpl = ((ShadeRepositoryImpl) shadeRepository).currentFling;
        SwipeToDismissInteractor$special$$inlined$filter$1 swipeToDismissInteractor$special$$inlined$filter$1 = new SwipeToDismissInteractor$special$$inlined$filter$1();
        swipeToDismissInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = sharedFlowImpl;
        swipeToDismissInteractor$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dismissFling = FlowKt.stateIn(swipeToDismissInteractor$special$$inlined$filter$1, coroutineScope, SharingStarted.Companion.Eagerly, null);
    }
}
