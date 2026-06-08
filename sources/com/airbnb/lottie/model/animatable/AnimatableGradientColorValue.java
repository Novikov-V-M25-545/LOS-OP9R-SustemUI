package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.GradientColorKeyframeAnimation;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.value.Keyframe;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatableGradientColorValue extends BaseAnimatableValue {
    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation createAnimation() {
        List list = this.keyframes;
        GradientColorKeyframeAnimation gradientColorKeyframeAnimation = new GradientColorKeyframeAnimation(list);
        int iMax = 0;
        for (int i = 0; i < list.size(); i++) {
            GradientColor gradientColor = (GradientColor) ((Keyframe) list.get(i)).startValue;
            if (gradientColor != null) {
                iMax = Math.max(iMax, gradientColor.colors.length);
            }
        }
        gradientColorKeyframeAnimation.gradientColor = new GradientColor(new float[iMax], new int[iMax]);
        VarHandle.storeStoreFence();
        return gradientColorKeyframeAnimation;
    }
}
