package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimateSharedAsStateKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ ValueKey f$1;
    public /* synthetic */ ElementKey f$2;
    public /* synthetic */ ContentKey f$3;
    public /* synthetic */ SharedTargetValue f$4;
    public /* synthetic */ SharedValueType f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        ValueKey valueKey = this.f$1;
        ElementKey elementKey = this.f$2;
        ContentKey contentKey = this.f$3;
        SharedTargetValue sharedTargetValue = this.f$4;
        SharedValueType sharedValueType = this.f$5;
        Map sharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getSharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        Object linkedHashMap = sharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(valueKey);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            sharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.put(valueKey, linkedHashMap);
        }
        Map map = (Map) linkedHashMap;
        Object obj2 = map.get(elementKey);
        Object obj3 = obj2;
        if (obj2 == null) {
            SharedValue sharedValue = new SharedValue();
            sharedValue.type = sharedValueType;
            sharedValue.targetValues = new SnapshotStateMap();
            sharedValueType.getClass();
            Float fValueOf = Float.valueOf(Float.MIN_VALUE);
            sharedValue.lastValue = fValueOf;
            sharedValue.valueBeforeInterruption = fValueOf;
            sharedValue.valueInterruptionDelta = Float.valueOf(0.0f);
            VarHandle.storeStoreFence();
            map.put(elementKey, sharedValue);
            obj3 = sharedValue;
        }
        SharedValue sharedValue2 = (SharedValue) obj3;
        SnapshotStateMap snapshotStateMap = sharedValue2.targetValues;
        snapshotStateMap.put(contentKey, sharedTargetValue);
        AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 = new AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1(0);
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$targetValues$inlined = snapshotStateMap;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$content$inlined = contentKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$layoutImpl$inlined = sceneTransitionLayoutImpl;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$element$inlined = elementKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$key$inlined = valueKey;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$valueMap$inlined = map;
        animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1.$sharedValue$inlined = sharedValue2;
        VarHandle.storeStoreFence();
        return animateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1;
    }
}
