package com.android.systemui.communal.ui.compose;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import com.android.systemui.scene.ui.composable.SceneTransitionLayoutDataSource;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda37 implements Function1 {
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ SceneDataSourceDelegator f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        SceneDataSourceDelegator sceneDataSourceDelegator = this.f$2;
        sceneDataSourceDelegator.setDelegate(new SceneTransitionLayoutDataSource(mutableSceneTransitionLayoutStateImpl, coroutineScope));
        CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 = new CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1(0);
        communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1.$dataSourceDelegator$inlined = sceneDataSourceDelegator;
        VarHandle.storeStoreFence();
        return communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1;
    }
}
