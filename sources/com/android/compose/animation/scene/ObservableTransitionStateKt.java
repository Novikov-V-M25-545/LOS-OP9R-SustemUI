package com.android.compose.animation.scene;

import androidx.compose.runtime.SnapshotStateKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ObservableTransitionStateKt {
    public static final Flow observableTransitionState(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl) {
        ObservableTransitionStateKt$$ExternalSyntheticLambda6 observableTransitionStateKt$$ExternalSyntheticLambda6 = new ObservableTransitionStateKt$$ExternalSyntheticLambda6(5);
        observableTransitionStateKt$$ExternalSyntheticLambda6.f$0 = mutableSceneTransitionLayoutStateImpl;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda6));
    }
}
