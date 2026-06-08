package com.airbnb.lottie.model.content;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.CompoundTrimPathContent;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.PolystarContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PolystarShape implements ContentModel {
    public boolean hidden;
    public AnimatableFloatValue innerRadius;
    public AnimatableFloatValue innerRoundedness;
    public boolean isReversed;
    public String name;
    public AnimatableFloatValue outerRadius;
    public AnimatableFloatValue outerRoundedness;
    public AnimatableFloatValue points;
    public AnimatableValue position;
    public AnimatableFloatValue rotation;
    public Type type;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum Type {
        STAR(1),
        /* JADX INFO: Fake field, exist only in values array */
        POLYGON(2);

        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        PolystarContent polystarContent = new PolystarContent();
        polystarContent.path = new Path();
        polystarContent.lastSegmentPath = new Path();
        polystarContent.lastSegmentPathMeasure = new PathMeasure();
        polystarContent.lastSegmentPosition = new float[2];
        polystarContent.trimPaths = new CompoundTrimPathContent();
        polystarContent.lottieDrawable = lottieDrawable;
        polystarContent.name = this.name;
        Type type = this.type;
        polystarContent.type = type;
        polystarContent.hidden = this.hidden;
        polystarContent.isReversed = this.isReversed;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = this.points.createAnimation();
        polystarContent.pointsAnimation = floatKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = this.position.createAnimation();
        polystarContent.positionAnimation = baseKeyframeAnimationCreateAnimation;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = this.rotation.createAnimation();
        polystarContent.rotationAnimation = floatKeyframeAnimationCreateAnimation2;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation3 = this.outerRadius.createAnimation();
        polystarContent.outerRadiusAnimation = floatKeyframeAnimationCreateAnimation3;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation4 = this.outerRoundedness.createAnimation();
        polystarContent.outerRoundednessAnimation = floatKeyframeAnimationCreateAnimation4;
        Type type2 = Type.STAR;
        if (type == type2) {
            polystarContent.innerRadiusAnimation = this.innerRadius.createAnimation();
            polystarContent.innerRoundednessAnimation = this.innerRoundedness.createAnimation();
        } else {
            polystarContent.innerRadiusAnimation = null;
            polystarContent.innerRoundednessAnimation = null;
        }
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation3);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation4);
        if (type == type2) {
            baseLayer.addAnimation(polystarContent.innerRadiusAnimation);
            baseLayer.addAnimation(polystarContent.innerRoundednessAnimation);
        }
        floatKeyframeAnimationCreateAnimation.addUpdateListener(polystarContent);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(polystarContent);
        floatKeyframeAnimationCreateAnimation2.addUpdateListener(polystarContent);
        floatKeyframeAnimationCreateAnimation3.addUpdateListener(polystarContent);
        floatKeyframeAnimationCreateAnimation4.addUpdateListener(polystarContent);
        if (type != type2) {
            VarHandle.storeStoreFence();
            return polystarContent;
        }
        polystarContent.innerRadiusAnimation.addUpdateListener(polystarContent);
        polystarContent.innerRoundednessAnimation.addUpdateListener(polystarContent);
        VarHandle.storeStoreFence();
        return polystarContent;
    }
}
