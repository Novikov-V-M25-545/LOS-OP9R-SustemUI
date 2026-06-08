package com.airbnb.lottie.model.content;

import android.graphics.Path;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.FillContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeFill implements ContentModel {
    public AnimatableColorValue color;
    public boolean fillEnabled;
    public Path.FillType fillType;
    public boolean hidden;
    public String name;
    public AnimatableIntegerValue opacity;

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        FillContent fillContent = new FillContent();
        Path path = new Path();
        fillContent.path = path;
        fillContent.paint = new LPaint(1);
        fillContent.paths = new ArrayList();
        fillContent.layer = baseLayer;
        String str = this.name;
        AnimatableIntegerValue animatableIntegerValue = this.opacity;
        AnimatableColorValue animatableColorValue = this.color;
        fillContent.name = str;
        fillContent.hidden = this.hidden;
        fillContent.lottieDrawable = lottieDrawable;
        if (baseLayer.getBlurEffect() != null) {
            FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = baseLayer.getBlurEffect().blurriness.createAnimation();
            fillContent.blurAnimation = floatKeyframeAnimationCreateAnimation;
            floatKeyframeAnimationCreateAnimation.addUpdateListener(fillContent);
            baseLayer.addAnimation(fillContent.blurAnimation);
        }
        if (baseLayer.getDropShadowEffect() != null) {
            fillContent.dropShadowAnimation = new DropShadowKeyframeAnimation(fillContent, baseLayer, baseLayer.getDropShadowEffect());
        }
        if (animatableColorValue != null) {
            path.setFillType(this.fillType);
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = animatableColorValue.createAnimation();
            fillContent.colorAnimation = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
            baseKeyframeAnimationCreateAnimation.addUpdateListener(fillContent);
            baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = animatableIntegerValue.createAnimation();
            fillContent.opacityAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
            baseKeyframeAnimationCreateAnimation2.addUpdateListener(fillContent);
            baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        } else {
            fillContent.colorAnimation = null;
            fillContent.opacityAnimation = null;
        }
        VarHandle.storeStoreFence();
        return fillContent;
    }

    public final String toString() {
        return ChangeSize$$ExternalSyntheticOutline0.m(new StringBuilder("ShapeFill{color=, fillEnabled="), this.fillEnabled, '}');
    }
}
