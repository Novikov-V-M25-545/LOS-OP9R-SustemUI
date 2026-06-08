package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation {
    public PointF point;
    public PointF pointWithCallbackValues;
    public FloatKeyframeAnimation xAnimation;
    public LottieValueCallback xValueCallback;
    public FloatKeyframeAnimation yAnimation;
    public LottieValueCallback yValueCallback;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final /* bridge */ /* synthetic */ Object getValue(Keyframe keyframe, float f) {
        return getValue();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final void setProgress(float f) {
        FloatKeyframeAnimation floatKeyframeAnimation = this.xAnimation;
        floatKeyframeAnimation.setProgress(f);
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.yAnimation;
        floatKeyframeAnimation2.setProgress(f);
        this.point.set(((Float) floatKeyframeAnimation.getValue()).floatValue(), ((Float) floatKeyframeAnimation2.getValue()).floatValue());
        for (int i = 0; i < ((ArrayList) this.listeners).size(); i++) {
            ((BaseKeyframeAnimation.AnimationListener) ((ArrayList) this.listeners).get(i)).onValueChanged();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue() {
        return getValue();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final PointF getValue() {
        Float f;
        Keyframe currentKeyframe;
        Keyframe currentKeyframe2;
        FloatKeyframeAnimation floatKeyframeAnimation = this.yAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.xAnimation;
        Float f2 = null;
        if (this.xValueCallback == null || (currentKeyframe2 = floatKeyframeAnimation2.getCurrentKeyframe()) == null) {
            f = null;
        } else {
            Float f3 = currentKeyframe2.endFrame;
            LottieValueCallback lottieValueCallback = this.xValueCallback;
            float f4 = currentKeyframe2.startFrame;
            f = (Float) lottieValueCallback.getValueInternal(f4, f3 == null ? f4 : f3.floatValue(), (Float) currentKeyframe2.startValue, (Float) currentKeyframe2.endValue, floatKeyframeAnimation2.getInterpolatedCurrentKeyframeProgress(), floatKeyframeAnimation2.getLinearCurrentKeyframeProgress(), floatKeyframeAnimation2.progress);
        }
        if (this.yValueCallback != null && (currentKeyframe = floatKeyframeAnimation.getCurrentKeyframe()) != null) {
            Float f5 = currentKeyframe.endFrame;
            LottieValueCallback lottieValueCallback2 = this.yValueCallback;
            float f6 = currentKeyframe.startFrame;
            f2 = (Float) lottieValueCallback2.getValueInternal(f6, f5 == null ? f6 : f5.floatValue(), (Float) currentKeyframe.startValue, (Float) currentKeyframe.endValue, floatKeyframeAnimation.getInterpolatedCurrentKeyframeProgress(), floatKeyframeAnimation.getLinearCurrentKeyframeProgress(), floatKeyframeAnimation.progress);
        }
        if (f == null) {
            this.pointWithCallbackValues.set(this.point.x, 0.0f);
        } else {
            this.pointWithCallbackValues.set(f.floatValue(), 0.0f);
        }
        if (f2 == null) {
            PointF pointF = this.pointWithCallbackValues;
            pointF.set(pointF.x, this.point.y);
        } else {
            PointF pointF2 = this.pointWithCallbackValues;
            pointF2.set(pointF2.x, f2.floatValue());
        }
        return this.pointWithCallbackValues;
    }
}
