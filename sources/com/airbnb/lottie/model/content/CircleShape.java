package com.airbnb.lottie.model.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.CompoundTrimPathContent;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.EllipseContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CircleShape implements ContentModel {
    public boolean hidden;
    public boolean isReversed;
    public String name;
    public AnimatableValue position;
    public AnimatablePointValue size;

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        EllipseContent ellipseContent = new EllipseContent();
        ellipseContent.path = new Path();
        ellipseContent.trimPaths = new CompoundTrimPathContent();
        ellipseContent.name = this.name;
        ellipseContent.lottieDrawable = lottieDrawable;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = this.size.createAnimation();
        ellipseContent.sizeAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = this.position.createAnimation();
        ellipseContent.positionAnimation = baseKeyframeAnimationCreateAnimation2;
        ellipseContent.circleShape = this;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(ellipseContent);
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(ellipseContent);
        VarHandle.storeStoreFence();
        return ellipseContent;
    }
}
