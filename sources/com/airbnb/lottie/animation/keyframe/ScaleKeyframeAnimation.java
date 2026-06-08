package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScaleKeyframeAnimation extends KeyframeAnimation {
    public ScaleXY scaleXY;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        Object obj;
        float f2;
        ScaleXY scaleXY = this.scaleXY;
        Object obj2 = keyframe.startValue;
        if (obj2 == null || (obj = keyframe.endValue) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        ScaleXY scaleXY2 = (ScaleXY) obj2;
        ScaleXY scaleXY3 = (ScaleXY) obj;
        LottieValueCallback lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != null) {
            f2 = f;
            ScaleXY scaleXY4 = (ScaleXY) lottieValueCallback.getValueInternal(keyframe.startFrame, keyframe.endFrame.floatValue(), scaleXY2, scaleXY3, f2, getLinearCurrentKeyframeProgress(), this.progress);
            if (scaleXY4 != null) {
                return scaleXY4;
            }
        } else {
            f2 = f;
        }
        float fLerp = MiscUtils.lerp(scaleXY2.scaleX, scaleXY3.scaleX, f2);
        float fLerp2 = MiscUtils.lerp(scaleXY2.scaleY, scaleXY3.scaleY, f2);
        scaleXY.scaleX = fLerp;
        scaleXY.scaleY = fLerp2;
        return scaleXY;
    }
}
