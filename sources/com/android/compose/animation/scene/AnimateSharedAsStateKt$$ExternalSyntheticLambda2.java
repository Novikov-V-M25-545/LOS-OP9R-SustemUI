package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimateSharedAsStateKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ ValueKey f$1;
    public /* synthetic */ ElementKey f$2;
    public /* synthetic */ SharedTargetValue f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        ValueKey valueKey = this.f$1;
        ElementKey elementKey = this.f$2;
        SharedTargetValue sharedTargetValue = this.f$3;
        Map map = (Map) MapsKt.getValue(sceneTransitionLayoutImpl.getSharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), valueKey);
        SharedValue sharedValue = (SharedValue) MapsKt.getValue(map, elementKey);
        SnapshotStateMap snapshotStateMap = sharedValue.targetValues;
        List list = sceneTransitionLayoutImpl.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Ancestor ancestor = (Ancestor) list.get(i);
            SharedTargetValue sharedTargetValue2 = (SharedTargetValue) snapshotStateMap.get(ancestor.inContent);
            if (sharedTargetValue2 == null || Intrinsics.areEqual(sharedTargetValue2.sourceState, sceneTransitionLayoutImpl.state)) {
                snapshotStateMap.put(ancestor.inContent, sharedTargetValue);
            }
        }
        AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 = new AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1(1);
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$layoutImpl$inlined = sceneTransitionLayoutImpl;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$element$inlined = elementKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$key$inlined = valueKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$valueMap$inlined = map;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$sharedValue$inlined = sharedValue;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$targetValues$inlined = snapshotStateMap;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$content$inlined = sharedTargetValue;
        VarHandle.storeStoreFence();
        return animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1;
    }
}
