package com.android.systemui.dagger;

import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SystemUIModule_ProvidesSceneDataSourceDelegatorFactory implements Provider {
    public static SceneDataSourceDelegator providesSceneDataSourceDelegator(CoroutineScope coroutineScope, SceneContainerConfig sceneContainerConfig) {
        return new SceneDataSourceDelegator(coroutineScope, sceneContainerConfig);
    }
}
