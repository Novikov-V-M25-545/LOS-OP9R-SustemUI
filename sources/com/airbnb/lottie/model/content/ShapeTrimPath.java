package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeTrimPath implements ContentModel {
    public AnimatableFloatValue end;
    public boolean hidden;
    public AnimatableFloatValue offset;
    public AnimatableFloatValue start;
    public Type type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Type {
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type INDIVIDUALLY;
        public static final Type SIMULTANEOUSLY;

        static {
            Type type = new Type("SIMULTANEOUSLY", 0);
            SIMULTANEOUSLY = type;
            Type type2 = new Type("INDIVIDUALLY", 1);
            INDIVIDUALLY = type2;
            $VALUES = new Type[]{type, type2};
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        TrimPathContent trimPathContent = new TrimPathContent();
        trimPathContent.listeners = new ArrayList();
        trimPathContent.hidden = this.hidden;
        trimPathContent.type = this.type;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = this.start.createAnimation();
        trimPathContent.startAnimation = floatKeyframeAnimationCreateAnimation;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = this.end.createAnimation();
        trimPathContent.endAnimation = floatKeyframeAnimationCreateAnimation2;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation3 = this.offset.createAnimation();
        trimPathContent.offsetAnimation = floatKeyframeAnimationCreateAnimation3;
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation3);
        floatKeyframeAnimationCreateAnimation.addUpdateListener(trimPathContent);
        floatKeyframeAnimationCreateAnimation2.addUpdateListener(trimPathContent);
        floatKeyframeAnimationCreateAnimation3.addUpdateListener(trimPathContent);
        VarHandle.storeStoreFence();
        return trimPathContent;
    }

    public final String toString() {
        return "Trim Path: {start: " + this.start + ", end: " + this.end + ", offset: " + this.offset + "}";
    }
}
