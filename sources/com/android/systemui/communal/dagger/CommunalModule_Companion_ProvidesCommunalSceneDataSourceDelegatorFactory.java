package com.android.systemui.communal.dagger;

import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.compose.CommunalContainerKt;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import com.android.systemui.scene.ui.composable.ConstantSceneContainerTransitionsBuilder;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalModule_Companion_ProvidesCommunalSceneDataSourceDelegatorFactory implements Provider {
    public static SceneDataSourceDelegator providesCommunalSceneDataSourceDelegator(CoroutineScope coroutineScope) {
        SceneKey sceneKey = CommunalScenes.Blank;
        SceneKey sceneKey2 = CommunalScenes.Communal;
        List listAsList = Arrays.asList(sceneKey, sceneKey2);
        Map mapMapOf = MapsKt.mapOf(new Pair(sceneKey, 0), new Pair(sceneKey2, 1));
        SceneTransitions sceneTransitions = CommunalContainerKt.sceneTransitions;
        ConstantSceneContainerTransitionsBuilder constantSceneContainerTransitionsBuilder = new ConstantSceneContainerTransitionsBuilder();
        constantSceneContainerTransitionsBuilder.transitions = sceneTransitions;
        VarHandle.storeStoreFence();
        return new SceneDataSourceDelegator(coroutineScope, new SceneContainerConfig(listAsList, sceneKey, EmptyList.INSTANCE, mapMapOf, constantSceneContainerTransitionsBuilder));
    }
}
