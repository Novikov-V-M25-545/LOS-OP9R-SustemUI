package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.scene.data.model.EmptyStack;
import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.data.model.StackedNodes;
import com.android.systemui.scene.shared.logger.SceneLogger;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneBackInteractor {
    public final StateFlowImpl _backStack;
    public final SceneBackInteractor$special$$inlined$map$1 backScene;
    public final ReadonlyStateFlow backStack;
    public final SceneLogger logger;
    public final SceneContainerConfig sceneContainerConfig;
    public final TableLogBuffer tableLogBuffer;

    public SceneBackInteractor(SceneLogger sceneLogger, SceneContainerConfig sceneContainerConfig, TableLogBuffer tableLogBuffer) {
        List mutableList;
        this.logger = sceneLogger;
        this.sceneContainerConfig = sceneContainerConfig;
        this.tableLogBuffer = tableLogBuffer;
        int i = 0;
        SceneKey[] sceneKeyArr = new SceneKey[0];
        if (sceneKeyArr.length == 0) {
            mutableList = EmptyList.INSTANCE;
        } else {
            mutableList = ArraysKt.toMutableList(sceneKeyArr);
            Collections.reverse(mutableList);
        }
        int size = mutableList.size();
        SceneStack sceneStack = EmptyStack.INSTANCE;
        while (i < size) {
            SceneKey sceneKey = (SceneKey) mutableList.get(i);
            StackedNodes stackedNodes = new StackedNodes();
            stackedNodes.head = sceneKey;
            stackedNodes.tail = sceneStack;
            VarHandle.storeStoreFence();
            i++;
            sceneStack = stackedNodes;
        }
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(sceneStack);
        this._backStack = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.backStack = readonlyStateFlow;
        SceneBackInteractor$special$$inlined$map$1 sceneBackInteractor$special$$inlined$map$1 = new SceneBackInteractor$special$$inlined$map$1();
        sceneBackInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.backScene = sceneBackInteractor$special$$inlined$map$1;
    }
}
