package com.airbnb.lottie.model.content;

import android.graphics.Path;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.CompoundTrimPathContent;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ShapeContent;
import com.airbnb.lottie.animation.keyframe.ShapeKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShapePath implements ContentModel {
    public boolean hidden;
    public int index;
    public String name;
    public AnimatableShapeValue shapePath;

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        ShapeContent shapeContent = new ShapeContent();
        shapeContent.path = new Path();
        shapeContent.trimPaths = new CompoundTrimPathContent();
        shapeContent.name = this.name;
        shapeContent.hidden = this.hidden;
        shapeContent.lottieDrawable = lottieDrawable;
        ShapeKeyframeAnimation shapeKeyframeAnimationCreateAnimation = this.shapePath.createAnimation();
        shapeContent.shapeAnimation = shapeKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(shapeKeyframeAnimationCreateAnimation);
        shapeKeyframeAnimationCreateAnimation.addUpdateListener(shapeContent);
        VarHandle.storeStoreFence();
        return shapeContent;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.name);
        sb.append(", index=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.index, '}');
    }
}
