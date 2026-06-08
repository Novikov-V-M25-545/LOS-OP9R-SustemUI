package com.airbnb.lottie.model.animatable;

import android.graphics.Matrix;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatableTransform implements ContentModel {
    public final AnimatablePathValue anchorPoint;
    public boolean autoOrient;
    public final AnimatableFloatValue endOpacity;
    public final AnimatableIntegerValue opacity;
    public final AnimatableValue position;
    public final AnimatableFloatValue rotation;
    public final AnimatableScaleValue scale;
    public final AnimatableFloatValue skew;
    public final AnimatableFloatValue skewAngle;
    public final AnimatableFloatValue startOpacity;

    public AnimatableTransform() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final TransformKeyframeAnimation createAnimation() {
        TransformKeyframeAnimation transformKeyframeAnimation = new TransformKeyframeAnimation();
        transformKeyframeAnimation.matrix = new Matrix();
        AnimatablePathValue animatablePathValue = this.anchorPoint;
        transformKeyframeAnimation.anchorPoint = animatablePathValue == null ? null : animatablePathValue.createAnimation();
        AnimatableValue animatableValue = this.position;
        transformKeyframeAnimation.position = animatableValue == null ? null : animatableValue.createAnimation();
        AnimatableScaleValue animatableScaleValue = this.scale;
        transformKeyframeAnimation.scale = animatableScaleValue == null ? null : animatableScaleValue.createAnimation();
        AnimatableFloatValue animatableFloatValue = this.rotation;
        transformKeyframeAnimation.rotation = animatableFloatValue == null ? null : animatableFloatValue.createAnimation();
        AnimatableFloatValue animatableFloatValue2 = this.skew;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = animatableFloatValue2 == null ? null : animatableFloatValue2.createAnimation();
        transformKeyframeAnimation.skew = floatKeyframeAnimationCreateAnimation;
        transformKeyframeAnimation.autoOrient = this.autoOrient;
        if (floatKeyframeAnimationCreateAnimation != null) {
            transformKeyframeAnimation.skewMatrix1 = new Matrix();
            transformKeyframeAnimation.skewMatrix2 = new Matrix();
            transformKeyframeAnimation.skewMatrix3 = new Matrix();
            transformKeyframeAnimation.skewValues = new float[9];
        } else {
            transformKeyframeAnimation.skewMatrix1 = null;
            transformKeyframeAnimation.skewMatrix2 = null;
            transformKeyframeAnimation.skewMatrix3 = null;
            transformKeyframeAnimation.skewValues = null;
        }
        AnimatableFloatValue animatableFloatValue3 = this.skewAngle;
        transformKeyframeAnimation.skewAngle = animatableFloatValue3 == null ? null : animatableFloatValue3.createAnimation();
        AnimatableIntegerValue animatableIntegerValue = this.opacity;
        if (animatableIntegerValue != null) {
            transformKeyframeAnimation.opacity = animatableIntegerValue.createAnimation();
        }
        AnimatableFloatValue animatableFloatValue4 = this.startOpacity;
        if (animatableFloatValue4 != null) {
            transformKeyframeAnimation.startOpacity = animatableFloatValue4.createAnimation();
        } else {
            transformKeyframeAnimation.startOpacity = null;
        }
        AnimatableFloatValue animatableFloatValue5 = this.endOpacity;
        if (animatableFloatValue5 != null) {
            transformKeyframeAnimation.endOpacity = animatableFloatValue5.createAnimation();
        } else {
            transformKeyframeAnimation.endOpacity = null;
        }
        VarHandle.storeStoreFence();
        return transformKeyframeAnimation;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        return null;
    }

    public AnimatableTransform(AnimatablePathValue animatablePathValue, AnimatableValue animatableValue, AnimatableScaleValue animatableScaleValue, AnimatableFloatValue animatableFloatValue, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5) {
        this.autoOrient = false;
        this.anchorPoint = animatablePathValue;
        this.position = animatableValue;
        this.scale = animatableScaleValue;
        this.rotation = animatableFloatValue;
        this.opacity = animatableIntegerValue;
        this.startOpacity = animatableFloatValue2;
        this.endOpacity = animatableFloatValue3;
        this.skew = animatableFloatValue4;
        this.skewAngle = animatableFloatValue5;
    }
}
