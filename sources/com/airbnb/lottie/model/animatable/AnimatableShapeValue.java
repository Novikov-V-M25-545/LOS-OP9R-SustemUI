package com.airbnb.lottie.model.animatable;

import android.graphics.Path;
import com.airbnb.lottie.animation.keyframe.ShapeKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatableShapeValue extends BaseAnimatableValue {
    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final ShapeKeyframeAnimation createAnimation() {
        ShapeKeyframeAnimation shapeKeyframeAnimation = new ShapeKeyframeAnimation(this.keyframes);
        ShapeData shapeData = new ShapeData();
        shapeData.curves = new ArrayList();
        VarHandle.storeStoreFence();
        shapeKeyframeAnimation.tempShapeData = shapeData;
        shapeKeyframeAnimation.tempPath = new Path();
        VarHandle.storeStoreFence();
        return shapeKeyframeAnimation;
    }
}
