package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.moshi.JsonUtf8Reader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimatableValueParser {
    public static AnimatableColorValue parseColor(JsonUtf8Reader jsonUtf8Reader, LottieComposition lottieComposition) {
        return new AnimatableColorValue(KeyframesParser.parse(jsonUtf8Reader, lottieComposition, 1.0f, ColorParser.INSTANCE, false));
    }

    public static AnimatableFloatValue parseFloat(JsonReader jsonReader, LottieComposition lottieComposition, boolean z) {
        return new AnimatableFloatValue(KeyframesParser.parse(jsonReader, lottieComposition, z ? Utils.dpScale() : 1.0f, FloatParser.INSTANCE, false));
    }

    public static AnimatableGradientColorValue parseGradientColor(JsonUtf8Reader jsonUtf8Reader, LottieComposition lottieComposition, int i) {
        GradientColorParser gradientColorParser = new GradientColorParser();
        gradientColorParser.colorPoints = i;
        List list = KeyframesParser.parse(jsonUtf8Reader, lottieComposition, 1.0f, gradientColorParser, false);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 >= arrayList.size()) {
                return new AnimatableGradientColorValue(list);
            }
            Keyframe keyframe = (Keyframe) arrayList.get(i2);
            GradientColor gradientColor = (GradientColor) keyframe.startValue;
            GradientColor gradientColor2 = (GradientColor) keyframe.endValue;
            if (gradientColor != null && gradientColor2 != null) {
                float[] fArr = gradientColor.positions;
                int length = fArr.length;
                float[] fArr2 = gradientColor2.positions;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f = Float.NaN;
                    int i3 = 0;
                    for (int i4 = 0; i4 < length2; i4++) {
                        float f2 = fArr3[i4];
                        if (f2 != f) {
                            fArr3[i3] = f2;
                            i3++;
                            f = fArr3[i4];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i3);
                    GradientColor gradientColorCopyWithPositions = gradientColor.copyWithPositions(fArrCopyOfRange);
                    GradientColor gradientColorCopyWithPositions2 = gradientColor2.copyWithPositions(fArrCopyOfRange);
                    Keyframe keyframe2 = new Keyframe();
                    keyframe2.startValueFloat = -3987645.8f;
                    keyframe2.endValueFloat = -3987645.8f;
                    keyframe2.startValueInt = 784923401;
                    keyframe2.endValueInt = 784923401;
                    keyframe2.startProgress = Float.MIN_VALUE;
                    keyframe2.endProgress = Float.MIN_VALUE;
                    keyframe2.pathCp1 = null;
                    keyframe2.pathCp2 = null;
                    keyframe2.composition = null;
                    keyframe2.startValue = gradientColorCopyWithPositions;
                    keyframe2.endValue = gradientColorCopyWithPositions2;
                    keyframe2.interpolator = null;
                    keyframe2.xInterpolator = null;
                    keyframe2.yInterpolator = null;
                    keyframe2.startFrame = Float.MIN_VALUE;
                    keyframe2.endFrame = Float.valueOf(Float.MAX_VALUE);
                    VarHandle.storeStoreFence();
                    keyframe = keyframe2;
                }
            }
            list.set(i2, keyframe);
            i2++;
        }
    }

    public static AnimatableIntegerValue parseInteger(JsonReader jsonReader, LottieComposition lottieComposition) {
        return new AnimatableIntegerValue(KeyframesParser.parse(jsonReader, lottieComposition, 1.0f, IntegerParser.INSTANCE, false));
    }

    public static AnimatablePointValue parsePoint(JsonUtf8Reader jsonUtf8Reader, LottieComposition lottieComposition) {
        return new AnimatablePointValue(KeyframesParser.parse(jsonUtf8Reader, lottieComposition, Utils.dpScale(), PointFParser.INSTANCE, true));
    }
}
