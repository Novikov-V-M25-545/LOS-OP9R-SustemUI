package com.android.systemui.communal.ui.compose;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.compose.animation.scene.ObservableTransitionStateKt;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda38 implements Function1 {
    public /* synthetic */ CommunalViewModel f$0;
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CommunalViewModel communalViewModel = this.f$0;
        communalViewModel.communalSceneInteractor.repository._transitionState.setValue(ObservableTransitionStateKt.observableTransitionState(this.f$1));
        CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 = new CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1(1);
        communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1.$dataSourceDelegator$inlined = communalViewModel;
        VarHandle.storeStoreFence();
        return communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1;
    }
}
