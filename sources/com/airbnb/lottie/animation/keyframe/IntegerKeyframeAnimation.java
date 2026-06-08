package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IntegerKeyframeAnimation extends KeyframeAnimation {
    public final int getIntValue(Keyframe keyframe, float f) {
        int i;
        float f2;
        Object obj = keyframe.startValue;
        Object obj2 = keyframe.startValue;
        if (obj == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Object obj3 = keyframe.endValue;
        if (obj3 == null) {
            if (keyframe.startValueInt == 784923401) {
                keyframe.startValueInt = ((Integer) obj).intValue();
            }
            i = keyframe.startValueInt;
        } else {
            if (keyframe.endValueInt == 784923401) {
                keyframe.endValueInt = ((Integer) obj3).intValue();
            }
            i = keyframe.endValueInt;
        }
        LottieValueCallback lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != null) {
            f2 = f;
            Integer num = (Integer) lottieValueCallback.getValueInternal(keyframe.startFrame, keyframe.endFrame.floatValue(), (Integer) obj2, Integer.valueOf(i), f2, getLinearCurrentKeyframeProgress(), this.progress);
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        if (keyframe.startValueInt == 784923401) {
            keyframe.startValueInt = ((Integer) obj2).intValue();
        }
        int i2 = keyframe.startValueInt;
        PointF pointF = MiscUtils.pathFromDataCurrentPoint;
        return (int) ((f2 * (i - i2)) + i2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        return Integer.valueOf(getIntValue(keyframe, f));
    }
}
