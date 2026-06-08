package com.airbnb.lottie.model.content;

import android.graphics.Matrix;
import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RepeaterContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Repeater implements ContentModel {
    public AnimatableFloatValue copies;
    public boolean hidden;
    public String name;
    public AnimatableFloatValue offset;
    public AnimatableTransform transform;

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        RepeaterContent repeaterContent = new RepeaterContent();
        repeaterContent.matrix = new Matrix();
        repeaterContent.path = new Path();
        repeaterContent.lottieDrawable = lottieDrawable;
        repeaterContent.layer = baseLayer;
        repeaterContent.name = this.name;
        repeaterContent.hidden = this.hidden;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = this.copies.createAnimation();
        repeaterContent.copies = floatKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation);
        floatKeyframeAnimationCreateAnimation.addUpdateListener(repeaterContent);
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = this.offset.createAnimation();
        repeaterContent.offset = floatKeyframeAnimationCreateAnimation2;
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation2);
        floatKeyframeAnimationCreateAnimation2.addUpdateListener(repeaterContent);
        TransformKeyframeAnimation transformKeyframeAnimationCreateAnimation = this.transform.createAnimation();
        repeaterContent.transform = transformKeyframeAnimationCreateAnimation;
        transformKeyframeAnimationCreateAnimation.addAnimationsToLayer(baseLayer);
        transformKeyframeAnimationCreateAnimation.addListener(repeaterContent);
        VarHandle.storeStoreFence();
        return repeaterContent;
    }
}
