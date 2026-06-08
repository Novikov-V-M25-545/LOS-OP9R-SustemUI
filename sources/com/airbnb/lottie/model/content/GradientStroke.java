package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.GradientStrokeContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.GradientColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GradientStroke implements ContentModel {
    public ShapeStroke.LineCapType capType;
    public AnimatableFloatValue dashOffset;
    public AnimatablePointValue endPoint;
    public AnimatableGradientColorValue gradientColor;
    public GradientType gradientType;
    public boolean hidden;
    public ShapeStroke.LineJoinType joinType;
    public List lineDashPattern;
    public float miterLimit;
    public String name;
    public AnimatableIntegerValue opacity;
    public AnimatablePointValue startPoint;
    public AnimatableFloatValue width;

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        Paint.Join join;
        Paint.Join join2;
        int iOrdinal = this.capType.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = this.joinType.ordinal();
        if (iOrdinal2 == 0) {
            join = Paint.Join.MITER;
        } else if (iOrdinal2 == 1) {
            join = Paint.Join.ROUND;
        } else {
            if (iOrdinal2 != 2) {
                join2 = null;
                GradientStrokeContent gradientStrokeContent = new GradientStrokeContent(lottieDrawable, baseLayer, cap, join2, this.miterLimit, this.opacity, this.width, this.lineDashPattern, this.dashOffset);
                gradientStrokeContent.linearGradientCache = new LongSparseArray((Object) null);
                gradientStrokeContent.radialGradientCache = new LongSparseArray((Object) null);
                gradientStrokeContent.boundsRect = new RectF();
                gradientStrokeContent.name = this.name;
                gradientStrokeContent.type = this.gradientType;
                gradientStrokeContent.hidden = this.hidden;
                gradientStrokeContent.cacheSteps = (int) (lottieDrawable.composition.getDuration() / 32.0f);
                BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = this.gradientColor.createAnimation();
                gradientStrokeContent.colorAnimation = (GradientColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
                baseKeyframeAnimationCreateAnimation.addUpdateListener(gradientStrokeContent);
                baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
                BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = this.startPoint.createAnimation();
                gradientStrokeContent.startPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
                baseKeyframeAnimationCreateAnimation2.addUpdateListener(gradientStrokeContent);
                baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
                BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = this.endPoint.createAnimation();
                gradientStrokeContent.endPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
                baseKeyframeAnimationCreateAnimation3.addUpdateListener(gradientStrokeContent);
                baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
                VarHandle.storeStoreFence();
                return gradientStrokeContent;
            }
            join = Paint.Join.BEVEL;
        }
        join2 = join;
        GradientStrokeContent gradientStrokeContent2 = new GradientStrokeContent(lottieDrawable, baseLayer, cap, join2, this.miterLimit, this.opacity, this.width, this.lineDashPattern, this.dashOffset);
        gradientStrokeContent2.linearGradientCache = new LongSparseArray((Object) null);
        gradientStrokeContent2.radialGradientCache = new LongSparseArray((Object) null);
        gradientStrokeContent2.boundsRect = new RectF();
        gradientStrokeContent2.name = this.name;
        gradientStrokeContent2.type = this.gradientType;
        gradientStrokeContent2.hidden = this.hidden;
        gradientStrokeContent2.cacheSteps = (int) (lottieDrawable.composition.getDuration() / 32.0f);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation4 = this.gradientColor.createAnimation();
        gradientStrokeContent2.colorAnimation = (GradientColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation4;
        baseKeyframeAnimationCreateAnimation4.addUpdateListener(gradientStrokeContent2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation22 = this.startPoint.createAnimation();
        gradientStrokeContent2.startPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation22;
        baseKeyframeAnimationCreateAnimation22.addUpdateListener(gradientStrokeContent2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation22);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation32 = this.endPoint.createAnimation();
        gradientStrokeContent2.endPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation32;
        baseKeyframeAnimationCreateAnimation32.addUpdateListener(gradientStrokeContent2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation32);
        VarHandle.storeStoreFence();
        return gradientStrokeContent2;
    }
}
