package androidx.compose.animation.graphics.res;

import android.R;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.animation.BounceInterpolator;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.EasingKt$$ExternalSyntheticLambda0;
import androidx.compose.animation.graphics.vector.Animator;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.compose.animation.graphics.vector.compat.XmlPullParserUtils_androidKt;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimatorResources_androidKt {
    public static final AnimatorResources_androidKt$$ExternalSyntheticLambda3 AccelerateDecelerateEasing;
    public static final AnimatorResources_androidKt$$ExternalSyntheticLambda3 AccelerateEasing;
    public static final AnimatorResources_androidKt$$ExternalSyntheticLambda0 BounceEasing;
    public static final AnimatorResources_androidKt$$ExternalSyntheticLambda3 DecelerateEasing;
    public static final HashMap builtinInterpolators;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3] */
    static {
        final int i = 0;
        AccelerateDecelerateEasing = new Easing() { // from class: androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3
            @Override // androidx.compose.animation.core.Easing
            public final float transform(float f) {
                switch (i) {
                    case 0:
                        return (float) ((Math.cos(((double) (f + 1)) * 3.141592653589793d) / ((double) 2.0f)) + ((double) 0.5f));
                    case 1:
                        return f * f;
                    default:
                        float f2 = 1.0f - f;
                        return 1.0f - (f2 * f2);
                }
            }
        };
        final int i2 = 1;
        AccelerateEasing = new Easing() { // from class: androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3
            @Override // androidx.compose.animation.core.Easing
            public final float transform(float f) {
                switch (i2) {
                    case 0:
                        return (float) ((Math.cos(((double) (f + 1)) * 3.141592653589793d) / ((double) 2.0f)) + ((double) 0.5f));
                    case 1:
                        return f * f;
                    default:
                        float f2 = 1.0f - f;
                        return 1.0f - (f2 * f2);
                }
            }
        };
        BounceInterpolator bounceInterpolator = new BounceInterpolator();
        AnimatorResources_androidKt$$ExternalSyntheticLambda0 animatorResources_androidKt$$ExternalSyntheticLambda0 = new AnimatorResources_androidKt$$ExternalSyntheticLambda0();
        animatorResources_androidKt$$ExternalSyntheticLambda0.f$0 = bounceInterpolator;
        VarHandle.storeStoreFence();
        BounceEasing = animatorResources_androidKt$$ExternalSyntheticLambda0;
        final int i3 = 2;
        DecelerateEasing = new Easing() { // from class: androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3
            @Override // androidx.compose.animation.core.Easing
            public final float transform(float f) {
                switch (i3) {
                    case 0:
                        return (float) ((Math.cos(((double) (f + 1)) * 3.141592653589793d) / ((double) 2.0f)) + ((double) 0.5f));
                    case 1:
                        return f * f;
                    default:
                        float f2 = 1.0f - f;
                        return 1.0f - (f2 * f2);
                }
            }
        };
        Integer numValueOf = Integer.valueOf(R.anim.linear_interpolator);
        EasingKt$$ExternalSyntheticLambda0 easingKt$$ExternalSyntheticLambda0 = EasingKt.LinearEasing;
        Pair pair = new Pair(numValueOf, easingKt$$ExternalSyntheticLambda0);
        Integer numValueOf2 = Integer.valueOf(R.interpolator.fast_out_linear_in);
        CubicBezierEasing cubicBezierEasing = EasingKt.FastOutLinearInEasing;
        Pair pair2 = new Pair(numValueOf2, cubicBezierEasing);
        Integer numValueOf3 = Integer.valueOf(R.interpolator.fast_out_slow_in);
        CubicBezierEasing cubicBezierEasing2 = EasingKt.FastOutSlowInEasing;
        Pair pair3 = new Pair(numValueOf3, cubicBezierEasing2);
        Pair pair4 = new Pair(Integer.valueOf(R.interpolator.linear), easingKt$$ExternalSyntheticLambda0);
        Integer numValueOf4 = Integer.valueOf(R.interpolator.linear_out_slow_in);
        CubicBezierEasing cubicBezierEasing3 = EasingKt.LinearOutSlowInEasing;
        Pair[] pairArr = {pair, pair2, pair3, pair4, new Pair(numValueOf4, cubicBezierEasing3), new Pair(numValueOf2, cubicBezierEasing), new Pair(numValueOf3, cubicBezierEasing2), new Pair(numValueOf4, cubicBezierEasing3)};
        HashMap map = new HashMap(MapsKt__MapsJVMKt.mapCapacity(pairArr.length));
        MapsKt.putAll(map, pairArr);
        builtinInterpolators = map;
    }

    public static final Animator loadAnimatorResource(int i, Resources.Theme theme, Resources resources) throws XmlPullParserException, IOException {
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        XmlPullParserUtils_androidKt.seekToStartTag(xml);
        String name = xml.getName();
        if (Intrinsics.areEqual(name, "set")) {
            return XmlAnimatorParser_androidKt.parseAnimatorSet(resources, xml, attributeSetAsAttributeSet, theme);
        }
        if (Intrinsics.areEqual(name, "objectAnimator")) {
            return XmlAnimatorParser_androidKt.parseObjectAnimator(resources, xml, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("Unknown tag: " + xml.getName());
    }
}
