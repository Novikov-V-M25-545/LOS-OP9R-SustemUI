package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.SplitDimensionPathKeyframeAnimation;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatableSplitDimensionPathValue implements AnimatableValue {
    public AnimatableFloatValue animatableXDimension;
    public AnimatableFloatValue animatableYDimension;

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation createAnimation() {
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = this.animatableXDimension.createAnimation();
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = this.animatableYDimension.createAnimation();
        SplitDimensionPathKeyframeAnimation splitDimensionPathKeyframeAnimation = new SplitDimensionPathKeyframeAnimation(Collections.EMPTY_LIST);
        splitDimensionPathKeyframeAnimation.point = new PointF();
        splitDimensionPathKeyframeAnimation.pointWithCallbackValues = new PointF();
        splitDimensionPathKeyframeAnimation.xAnimation = floatKeyframeAnimationCreateAnimation;
        splitDimensionPathKeyframeAnimation.yAnimation = floatKeyframeAnimationCreateAnimation2;
        splitDimensionPathKeyframeAnimation.setProgress(splitDimensionPathKeyframeAnimation.progress);
        VarHandle.storeStoreFence();
        return splitDimensionPathKeyframeAnimation;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final List getKeyframes() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final boolean isStatic() {
        return this.animatableXDimension.isStatic() && this.animatableYDimension.isStatic();
    }
}
