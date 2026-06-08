package androidx.compose.animation.graphics.vector.compat;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.graphics.res.AnimatorResources_androidKt;
import androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda0;
import androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda1;
import androidx.compose.animation.graphics.vector.AnimatorSet;
import androidx.compose.animation.graphics.vector.Keyframe;
import androidx.compose.animation.graphics.vector.ObjectAnimator;
import androidx.compose.animation.graphics.vector.Ordering;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder1D;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderColor;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderFloat;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderInt;
import androidx.compose.animation.graphics.vector.PropertyValuesHolderPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.core.graphics.PathParser;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class XmlAnimatorParser_androidKt {
    public static final ValueType FallbackValueType = ValueType.Float;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ValueType.values().length];
            try {
                ValueType valueType = ValueType.Float;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ValueType valueType2 = ValueType.Float;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ValueType valueType3 = ValueType.Float;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ValueType valueType4 = ValueType.Float;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Easing getInterpolator(TypedArray typedArray, Resources resources, Resources.Theme theme, int i, Easing easing) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes;
        Easing cubicBezierEasing;
        TypedArray typedArrayObtainAttributes2;
        TypedArray typedArrayObtainAttributes3;
        Easing easing2;
        TypedArray typedArrayObtainAttributes4;
        TypedArray typedArrayObtainAttributes5;
        TypedArray typedArrayObtainAttributes6;
        Easing easing3;
        TypedArray typedArrayObtainAttributes7;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return easing;
        }
        Easing easing4 = (Easing) AnimatorResources_androidKt.builtinInterpolators.get(Integer.valueOf(resourceId));
        if (easing4 != null) {
            return easing4;
        }
        XmlResourceParser xml = resources.getXml(resourceId);
        XmlPullParserUtils_androidKt.seekToStartTag(xml);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        String name = xml.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            int[] iArr = AndroidVectorResources.STYLEABLE_ANTICIPATEOVERSHOOT_INTERPOLATOR;
            switch (iHashCode) {
                case -2140409460:
                    if (name.equals("pathInterpolator")) {
                        int[] iArr2 = AndroidVectorResources.STYLEABLE_PATH_INTERPOLATOR;
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0)) == null) {
                            typedArrayObtainAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                        }
                        try {
                            String string = typedArrayObtainAttributes.getString(4);
                            if (string != null) {
                                PathInterpolator pathInterpolator = new PathInterpolator(PathParser.createPathFromPathData(string));
                                AnimatorResources_androidKt$$ExternalSyntheticLambda0 animatorResources_androidKt$$ExternalSyntheticLambda0 = new AnimatorResources_androidKt$$ExternalSyntheticLambda0();
                                animatorResources_androidKt$$ExternalSyntheticLambda0.f$0 = pathInterpolator;
                                VarHandle.storeStoreFence();
                                cubicBezierEasing = animatorResources_androidKt$$ExternalSyntheticLambda0;
                            } else if (typedArrayObtainAttributes.hasValue(2) && typedArrayObtainAttributes.hasValue(3)) {
                                cubicBezierEasing = new CubicBezierEasing(typedArrayObtainAttributes.getFloat(0, 0.0f), typedArrayObtainAttributes.getFloat(1, 0.0f), typedArrayObtainAttributes.getFloat(2, 1.0f), typedArrayObtainAttributes.getFloat(3, 1.0f));
                            } else {
                                PathInterpolator pathInterpolator2 = new PathInterpolator(typedArrayObtainAttributes.getFloat(0, 0.0f), typedArrayObtainAttributes.getFloat(1, 0.0f));
                                AnimatorResources_androidKt$$ExternalSyntheticLambda0 animatorResources_androidKt$$ExternalSyntheticLambda02 = new AnimatorResources_androidKt$$ExternalSyntheticLambda0();
                                animatorResources_androidKt$$ExternalSyntheticLambda02.f$0 = pathInterpolator2;
                                VarHandle.storeStoreFence();
                                cubicBezierEasing = animatorResources_androidKt$$ExternalSyntheticLambda02;
                            }
                            return cubicBezierEasing;
                        } finally {
                        }
                    }
                    break;
                case -2120889007:
                    if (name.equals("anticipateInterpolator")) {
                        if (theme == null || (typedArrayObtainAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0)) == null) {
                            typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr);
                        }
                        try {
                            float f = typedArrayObtainAttributes2.getFloat(0, 2.0f);
                            AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda1 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(0);
                            animatorResources_androidKt$$ExternalSyntheticLambda1.f$0 = f;
                            VarHandle.storeStoreFence();
                            return animatorResources_androidKt$$ExternalSyntheticLambda1;
                        } finally {
                        }
                    }
                    break;
                case -1248486260:
                    if (name.equals("linearInterpolator")) {
                        return EasingKt.LinearEasing;
                    }
                    break;
                case -935873468:
                    if (name.equals("accelerateInterpolator")) {
                        int[] iArr3 = AndroidVectorResources.STYLEABLE_ACCELERATE_INTERPOLATOR;
                        if (theme == null || (typedArrayObtainAttributes3 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0)) == null) {
                            typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr3);
                        }
                        try {
                            float f2 = typedArrayObtainAttributes3.getFloat(0, 1.0f);
                            if (f2 == 1.0f) {
                                easing2 = AnimatorResources_androidKt.AccelerateEasing;
                            } else {
                                AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda12 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(1);
                                animatorResources_androidKt$$ExternalSyntheticLambda12.f$0 = f2;
                                VarHandle.storeStoreFence();
                                easing2 = animatorResources_androidKt$$ExternalSyntheticLambda12;
                            }
                            return easing2;
                        } finally {
                        }
                    }
                    break;
                case -425326737:
                    if (name.equals("bounceInterpolator")) {
                        return AnimatorResources_androidKt.BounceEasing;
                    }
                    break;
                case 1192587314:
                    if (name.equals("overshootInterpolator")) {
                        int[] iArr4 = AndroidVectorResources.STYLEABLE_OVERSHOOT_INTERPOLATOR;
                        if (theme == null || (typedArrayObtainAttributes4 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0)) == null) {
                            typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                        }
                        try {
                            float f3 = typedArrayObtainAttributes4.getFloat(0, 2.0f);
                            AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda13 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(2);
                            animatorResources_androidKt$$ExternalSyntheticLambda13.f$0 = f3;
                            VarHandle.storeStoreFence();
                            return animatorResources_androidKt$$ExternalSyntheticLambda13;
                        } finally {
                        }
                    }
                    break;
                case 1472030440:
                    if (name.equals("anticipateOvershootInterpolator")) {
                        if (theme == null || (typedArrayObtainAttributes5 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0)) == null) {
                            typedArrayObtainAttributes5 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr);
                        }
                        try {
                            AnticipateOvershootInterpolator anticipateOvershootInterpolator = new AnticipateOvershootInterpolator(typedArrayObtainAttributes5.getFloat(0, 2.0f), typedArrayObtainAttributes5.getFloat(1, 1.5f));
                            AnimatorResources_androidKt$$ExternalSyntheticLambda0 animatorResources_androidKt$$ExternalSyntheticLambda03 = new AnimatorResources_androidKt$$ExternalSyntheticLambda0();
                            animatorResources_androidKt$$ExternalSyntheticLambda03.f$0 = anticipateOvershootInterpolator;
                            VarHandle.storeStoreFence();
                            return animatorResources_androidKt$$ExternalSyntheticLambda03;
                        } finally {
                        }
                    }
                    break;
                case 1962594083:
                    if (name.equals("decelerateInterpolator")) {
                        int[] iArr5 = AndroidVectorResources.STYLEABLE_DECELERATE_INTERPOLATOR;
                        if (theme == null || (typedArrayObtainAttributes6 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr5, 0, 0)) == null) {
                            typedArrayObtainAttributes6 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr5);
                        }
                        try {
                            float f4 = typedArrayObtainAttributes6.getFloat(0, 1.0f);
                            if (f4 == 1.0f) {
                                easing3 = AnimatorResources_androidKt.DecelerateEasing;
                            } else {
                                AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda14 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(4);
                                animatorResources_androidKt$$ExternalSyntheticLambda14.f$0 = f4;
                                VarHandle.storeStoreFence();
                                easing3 = animatorResources_androidKt$$ExternalSyntheticLambda14;
                            }
                            return easing3;
                        } finally {
                        }
                    }
                    break;
                case 2019672672:
                    if (name.equals("accelerateDecelerateInterpolator")) {
                        return AnimatorResources_androidKt.AccelerateDecelerateEasing;
                    }
                    break;
                case 2038238413:
                    if (name.equals("cycleInterpolator")) {
                        int[] iArr6 = AndroidVectorResources.STYLEABLE_CYCLE_INTERPOLATOR;
                        if (theme == null || (typedArrayObtainAttributes7 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr6, 0, 0)) == null) {
                            typedArrayObtainAttributes7 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr6);
                        }
                        try {
                            float f5 = typedArrayObtainAttributes7.getFloat(0, 1.0f);
                            AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda15 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(3);
                            animatorResources_androidKt$$ExternalSyntheticLambda15.f$0 = f5;
                            VarHandle.storeStoreFence();
                            return animatorResources_androidKt$$ExternalSyntheticLambda15;
                        } finally {
                        }
                    }
                    break;
            }
        }
        throw new RuntimeException("Unknown interpolator: " + xml.getName());
    }

    public static final Keyframe getKeyframe(TypedArray typedArray, float f, Easing easing, ValueType valueType, int i) {
        Object obj;
        int iOrdinal = valueType.ordinal();
        if (iOrdinal == 0) {
            return new Keyframe(f, Float.valueOf(typedArray.getFloat(i, 0.0f)), easing);
        }
        if (iOrdinal == 1) {
            return new Keyframe(f, Integer.valueOf(typedArray.getInt(i, 0)), easing);
        }
        if (iOrdinal == 2) {
            return new Keyframe(f, Color.m434boximpl(ColorKt.Color(typedArray.getColor(i, 0))), easing);
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string = typedArray.getString(i);
        if (string == null) {
            obj = VectorKt.EmptyPath;
        } else {
            EmptyList emptyList = VectorKt.EmptyPath;
            androidx.compose.ui.graphics.vector.PathParser pathParser = new androidx.compose.ui.graphics.vector.PathParser();
            ArrayList arrayList = pathParser.nodes;
            if (arrayList == null) {
                arrayList = new ArrayList();
                pathParser.nodes = arrayList;
            } else {
                arrayList.clear();
            }
            pathParser.pathStringToNodes(string, arrayList);
            obj = pathParser.nodes;
            if (obj == null) {
                obj = EmptyList.INSTANCE;
            }
        }
        return new Keyframe(f, obj, easing);
    }

    public static final PropertyValuesHolder1D getPropertyValuesHolder1D(TypedArray typedArray, String str, int i, int i2, int i3, Easing easing, Function2 function2) {
        int i4 = typedArray.getInt(i, 4);
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i5 = typedValuePeekValue != null ? typedValuePeekValue.type : 4;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        ValueType valueTypeInferValueType = inferValueType(i4, i5, typedValuePeekValue2 != null ? typedValuePeekValue2.type : 4);
        ArrayList arrayList = new ArrayList();
        if (valueTypeInferValueType == null && (z || z2)) {
            valueTypeInferValueType = ValueType.Float;
        }
        if (z) {
            valueTypeInferValueType.getClass();
            arrayList.add(getKeyframe(typedArray, 0.0f, easing, valueTypeInferValueType, i2));
        }
        if (z2) {
            valueTypeInferValueType.getClass();
            arrayList.add(getKeyframe(typedArray, 1.0f, easing, valueTypeInferValueType, i3));
        }
        ValueType valueType = (ValueType) function2.invoke(valueTypeInferValueType, arrayList);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new XmlAnimatorParser_androidKt$getPropertyValuesHolder1D$$inlined$sortBy$1());
        }
        int i6 = valueType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueType.ordinal()];
        if (i6 == 1) {
            PropertyValuesHolderFloat propertyValuesHolderFloat = new PropertyValuesHolderFloat(str);
            propertyValuesHolderFloat.animatorKeyframes = arrayList;
            VarHandle.storeStoreFence();
            return propertyValuesHolderFloat;
        }
        if (i6 == 2) {
            return new PropertyValuesHolderInt(str);
        }
        if (i6 == 3) {
            PropertyValuesHolderColor propertyValuesHolderColor = new PropertyValuesHolderColor(str);
            propertyValuesHolderColor.animatorKeyframes = arrayList;
            VarHandle.storeStoreFence();
            return propertyValuesHolderColor;
        }
        if (i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        PropertyValuesHolderPath propertyValuesHolderPath = new PropertyValuesHolderPath(str);
        propertyValuesHolderPath.animatorKeyframes = arrayList;
        VarHandle.storeStoreFence();
        return propertyValuesHolderPath;
    }

    public static final ValueType inferValueType(int i, int... iArr) {
        if (i == 0) {
            return ValueType.Float;
        }
        if (i == 1) {
            return ValueType.Int;
        }
        if (i == 2) {
            return ValueType.Path;
        }
        if (i == 3) {
            return ValueType.Color;
        }
        for (int i2 : iArr) {
            if (28 > i2 || i2 >= 32) {
                return null;
            }
        }
        return ValueType.Color;
    }

    public static final AnimatorSet parseAnimatorSet(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray typedArrayObtainAttributes;
        int[] iArr = AndroidVectorResources.STYLEABLE_ANIMATOR_SET;
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
        }
        try {
            int i = typedArrayObtainAttributes.getInt(0, 0);
            ArrayList arrayList = new ArrayList();
            xmlPullParser.next();
            while (!XmlPullParserUtils_androidKt.isAtEnd(xmlPullParser) && (xmlPullParser.getEventType() != 3 || !Intrinsics.areEqual(xmlPullParser.getName(), "set"))) {
                if (xmlPullParser.getEventType() == 2) {
                    String name = xmlPullParser.getName();
                    if (Intrinsics.areEqual(name, "set")) {
                        arrayList.add(parseAnimatorSet(resources, xmlPullParser, attributeSet, theme));
                    } else if (Intrinsics.areEqual(name, "objectAnimator")) {
                        arrayList.add(parseObjectAnimator(resources, xmlPullParser, attributeSet, theme));
                    }
                }
                xmlPullParser.next();
            }
            AnimatorSet animatorSet = new AnimatorSet(arrayList, i != 0 ? Ordering.Sequentially : Ordering.Together);
            typedArrayObtainAttributes.recycle();
            return animatorSet;
        } catch (Throwable th) {
            typedArrayObtainAttributes.recycle();
            throw th;
        }
    }

    public static final ObjectAnimator parseObjectAnimator(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray typedArrayObtainAttributes;
        TypedArray typedArrayObtainAttributes2;
        XmlPullParser xmlPullParser2;
        int[] iArr = AndroidVectorResources.STYLEABLE_ANIMATOR;
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
        }
        TypedArray typedArray = typedArrayObtainAttributes;
        try {
            int[] iArr2 = AndroidVectorResources.STYLEABLE_PROPERTY_ANIMATOR;
            if (theme == null || (typedArrayObtainAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr2, 0, 0)) == null) {
                typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, iArr2);
            }
            try {
                Easing interpolator = getInterpolator(typedArray, resources, theme, 0, AnimatorResources_androidKt.AccelerateDecelerateEasing);
                ArrayList arrayList = new ArrayList();
                String string = typedArrayObtainAttributes2.getString(1);
                if (string != null) {
                    String string2 = typedArrayObtainAttributes2.getString(2);
                    string2.getClass();
                    String string3 = typedArrayObtainAttributes2.getString(3);
                    string3.getClass();
                    EmptyList emptyList = VectorKt.EmptyPath;
                    androidx.compose.ui.graphics.vector.PathParser pathParser = new androidx.compose.ui.graphics.vector.PathParser();
                    ArrayList arrayList2 = pathParser.nodes;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        pathParser.nodes = arrayList2;
                    } else {
                        arrayList2.clear();
                    }
                    pathParser.pathStringToNodes(string, arrayList2);
                    List list = pathParser.nodes;
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    PropertyValuesHolder2D propertyValuesHolder2D = new PropertyValuesHolder2D();
                    propertyValuesHolder2D.xPropertyName = string2;
                    propertyValuesHolder2D.yPropertyName = string3;
                    propertyValuesHolder2D.pathData = list;
                    propertyValuesHolder2D.interpolator = interpolator;
                    VarHandle.storeStoreFence();
                    arrayList.add(propertyValuesHolder2D);
                } else {
                    String string4 = typedArrayObtainAttributes2.getString(0);
                    if (string4 != null) {
                        arrayList.add(getPropertyValuesHolder1D(typedArray, string4, 7, 5, 6, interpolator, new XmlAnimatorParser_androidKt$$ExternalSyntheticLambda1()));
                    }
                    xmlPullParser.next();
                    while (!XmlPullParserUtils_androidKt.isAtEnd(xmlPullParser) && (xmlPullParser.getEventType() != 3 || !Intrinsics.areEqual(xmlPullParser.getName(), "objectAnimator"))) {
                        if (xmlPullParser.getEventType() == 2 && Intrinsics.areEqual(xmlPullParser.getName(), "propertyValuesHolder")) {
                            xmlPullParser2 = xmlPullParser;
                            arrayList.add(parsePropertyValuesHolder(xmlPullParser2, resources, theme, attributeSet, interpolator));
                        } else {
                            xmlPullParser2 = xmlPullParser;
                        }
                        xmlPullParser2.next();
                    }
                }
                int i = typedArray.getInt(1, 300);
                int i2 = typedArray.getInt(2, 0);
                int i3 = typedArray.getInt(3, 0);
                RepeatMode repeatMode = typedArray.getInt(4, 0) == 2 ? RepeatMode.Reverse : RepeatMode.Restart;
                ObjectAnimator objectAnimator = new ObjectAnimator();
                objectAnimator.duration = i;
                objectAnimator.startDelay = i2;
                objectAnimator.repeatCount = i3;
                objectAnimator.repeatMode = repeatMode;
                objectAnimator.holders = arrayList;
                objectAnimator.totalDuration = i3 == -1 ? Integer.MAX_VALUE : ((i3 + 1) * i) + i2;
                VarHandle.storeStoreFence();
                typedArrayObtainAttributes2.recycle();
                typedArray.recycle();
                return objectAnimator;
            } catch (Throwable th) {
                typedArrayObtainAttributes2.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            typedArray.recycle();
            throw th2;
        }
    }

    public static final PropertyValuesHolder1D parsePropertyValuesHolder(XmlPullParser xmlPullParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, Easing easing) {
        TypedArray typedArrayObtainAttributes;
        int[] iArr = AndroidVectorResources.STYLEABLE_PROPERTY_VALUES_HOLDER;
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
        }
        TypedArray typedArray = typedArrayObtainAttributes;
        try {
            String string = typedArray.getString(3);
            string.getClass();
            XmlAnimatorParser_androidKt$$ExternalSyntheticLambda0 xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0 = new XmlAnimatorParser_androidKt$$ExternalSyntheticLambda0();
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$0 = xmlPullParser;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$1 = resources;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$2 = theme;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$3 = attributeSet;
            xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0.f$4 = easing;
            VarHandle.storeStoreFence();
            return getPropertyValuesHolder1D(typedArray, string, 2, 0, 1, easing, xmlAnimatorParser_androidKt$$ExternalSyntheticLambda0);
        } finally {
            typedArray.recycle();
        }
    }
}
