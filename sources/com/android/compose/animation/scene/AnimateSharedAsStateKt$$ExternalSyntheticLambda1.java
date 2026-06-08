package com.android.compose.animation.scene;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimateSharedAsStateKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ SharedValueType f$1;
    public /* synthetic */ SceneTransitionLayoutImpl f$2;
    public /* synthetic */ ValueKey f$3;
    public /* synthetic */ ElementKey f$4;
    public /* synthetic */ ContentKey f$5;
    public /* synthetic */ SharedTargetValue f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SharedValue sharedValue;
        Object obj = this.f$0;
        SharedValueType sharedValueType = this.f$1;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$2;
        ValueKey valueKey = this.f$3;
        ElementKey elementKey = this.f$4;
        ContentKey contentKey = this.f$5;
        SharedTargetValue sharedTargetValue = this.f$6;
        sharedValueType.getClass();
        if (Intrinsics.areEqual(obj, Float.valueOf(Float.MIN_VALUE))) {
            throw new IllegalStateException(("value is equal to " + obj + ", which is the undefined value for this type.").toString());
        }
        Map map = (Map) sceneTransitionLayoutImpl.getSharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(valueKey);
        if (map == null || (sharedValue = (SharedValue) map.get(elementKey)) == null) {
            sharedValue = null;
        }
        if (sharedValue != null) {
            sharedValue.targetValues.put(contentKey, sharedTargetValue);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException(("Animated value " + valueKey + " was read before its target values were set. This probably means that you are reading it during composition, which you should not do. See the documentation of AnimatedState for more information.").toString());
    }
}
