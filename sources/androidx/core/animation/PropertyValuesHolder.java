package androidx.core.animation;

import android.util.Log;
import android.util.Property;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.core.animation.Keyframe;
import com.android.wm.shell.bubbles.bar.BubbleBarHandleView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PropertyValuesHolder implements Cloneable {
    public static final Class[] DOUBLE_VARIANTS;
    public static final Class[] FLOAT_VARIANTS;
    public static final Class[] INTEGER_VARIANTS;
    public static final HashMap sGetterPropertyMap;
    public static final HashMap sSetterPropertyMap;
    public TypeEvaluator mEvaluator;
    public Property mProperty;
    public String mPropertyName;
    public Class mValueType;
    public Method mSetter = null;
    public Method mGetter = null;
    public KeyframeSet mKeyframes = null;
    public Object[] mTmpValueArray = new Object[1];

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        FLOAT_VARIANTS = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        INTEGER_VARIANTS = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        DOUBLE_VARIANTS = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        sSetterPropertyMap = new HashMap();
        sGetterPropertyMap = new HashMap();
    }

    public PropertyValuesHolder(String str) {
        this.mPropertyName = str;
    }

    public static String getMethodName(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    public abstract void calculateValue(float f);

    public PropertyValuesHolder clone() {
        try {
            PropertyValuesHolder propertyValuesHolder = (PropertyValuesHolder) super.clone();
            propertyValuesHolder.mPropertyName = this.mPropertyName;
            propertyValuesHolder.mProperty = this.mProperty;
            propertyValuesHolder.mKeyframes = this.mKeyframes.m795clone();
            propertyValuesHolder.mEvaluator = this.mEvaluator;
            return propertyValuesHolder;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public abstract Object getAnimatedValue();

    /* JADX WARN: Multi-variable type inference failed */
    public final Method getPropertyFunction(Class cls, String str, Class cls2) {
        String methodName = getMethodName(str, this.mPropertyName);
        Method method = null;
        if (cls2 == null) {
            try {
                method = cls.getMethod(methodName, null);
            } catch (NoSuchMethodException unused) {
            }
        } else {
            Class[] clsArr = new Class[1];
            for (Class cls3 : cls2.equals(Float.class) ? FLOAT_VARIANTS : cls2.equals(Integer.class) ? INTEGER_VARIANTS : cls2.equals(Double.class) ? DOUBLE_VARIANTS : new Class[]{cls2}) {
                clsArr[0] = cls3;
                try {
                    try {
                        Method method2 = cls.getMethod(methodName, clsArr);
                        this.mValueType = cls3;
                        return method2;
                    } catch (NoSuchMethodException unused2) {
                        method = cls.getDeclaredMethod(methodName, clsArr);
                        method.setAccessible(true);
                        this.mValueType = cls3;
                        return method;
                    }
                } catch (NoSuchMethodException unused3) {
                }
            }
        }
        if (method == null) {
            Log.w("PropertyValuesHolder", "Method " + getMethodName(str, this.mPropertyName) + "() with type " + cls2 + " not found on target class " + cls);
        }
        return method;
    }

    public abstract void setAnimatedValue(Object obj);

    public void setFloatValues(float... fArr) {
        this.mValueType = Float.TYPE;
        int length = fArr.length;
        Keyframe.FloatKeyframe[] floatKeyframeArr = new Keyframe.FloatKeyframe[Math.max(length, 2)];
        boolean z = false;
        if (length == 1) {
            floatKeyframeArr[0] = new Keyframe.FloatKeyframe(0.0f);
            float f = fArr[0];
            floatKeyframeArr[1] = new Keyframe.FloatKeyframe(1.0f, f);
            if (Float.isNaN(f)) {
                z = true;
            }
        } else {
            floatKeyframeArr[0] = new Keyframe.FloatKeyframe(0.0f, fArr[0]);
            for (int i = 1; i < length; i++) {
                float f2 = fArr[i];
                floatKeyframeArr[i] = new Keyframe.FloatKeyframe(i / (length - 1), f2);
                if (Float.isNaN(f2)) {
                    z = true;
                }
            }
        }
        if (z) {
            Log.w("Animator", "Bad value (NaN) in float animator");
        }
        this.mKeyframes = new FloatKeyframeSet(floatKeyframeArr);
    }

    public void setIntValues(int... iArr) {
        this.mValueType = Integer.TYPE;
        int length = iArr.length;
        Keyframe.IntKeyframe[] intKeyframeArr = new Keyframe.IntKeyframe[Math.max(length, 2)];
        if (length == 1) {
            intKeyframeArr[0] = new Keyframe.IntKeyframe(0.0f);
            intKeyframeArr[1] = new Keyframe.IntKeyframe(1.0f, iArr[0]);
        } else {
            intKeyframeArr[0] = new Keyframe.IntKeyframe(0.0f, iArr[0]);
            for (int i = 1; i < length; i++) {
                intKeyframeArr[i] = new Keyframe.IntKeyframe(i / (length - 1), iArr[i]);
            }
        }
        this.mKeyframes = new IntKeyframeSet(intKeyframeArr);
    }

    public abstract void setProperty(Property property);

    public final Method setupSetterOrGetter(Class cls, HashMap map, String str, Class cls2) {
        Method propertyFunction;
        boolean zContainsKey;
        synchronized (map) {
            try {
                HashMap map2 = (HashMap) map.get(cls);
                propertyFunction = null;
                if (map2 != null) {
                    zContainsKey = map2.containsKey(this.mPropertyName);
                    if (zContainsKey) {
                        propertyFunction = (Method) map2.get(this.mPropertyName);
                    }
                } else {
                    zContainsKey = false;
                }
                if (!zContainsKey) {
                    propertyFunction = getPropertyFunction(cls, str, cls2);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(cls, map2);
                    }
                    map2.put(this.mPropertyName, propertyFunction);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return propertyFunction;
    }

    public final String toString() {
        return this.mPropertyName + ": " + this.mKeyframes.toString();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FloatPropertyValuesHolder extends PropertyValuesHolder {
        public float mFloatAnimatedValue;
        public FloatKeyframeSet mFloatKeyframes;

        @Override // androidx.core.animation.PropertyValuesHolder
        public final void calculateValue(float f) {
            float fFloatValue;
            FloatKeyframeSet floatKeyframeSet = this.mFloatKeyframes;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    Keyframe.FloatKeyframe floatKeyframe = (Keyframe.FloatKeyframe) floatKeyframeSet.mKeyframes.get(0);
                    int i = 1;
                    while (true) {
                        int i2 = floatKeyframeSet.mNumKeyframes;
                        if (i >= i2) {
                            fFloatValue = ((Float) ((Keyframe) floatKeyframeSet.mKeyframes.get(i2 - 1)).getValue()).floatValue();
                            break;
                        }
                        Keyframe.FloatKeyframe floatKeyframe2 = (Keyframe.FloatKeyframe) floatKeyframeSet.mKeyframes.get(i);
                        float f2 = floatKeyframe2.mFraction;
                        if (f < f2) {
                            float f3 = floatKeyframe.mFraction;
                            float f4 = (f - f3) / (f2 - f3);
                            float f5 = floatKeyframe.mValue;
                            float f6 = floatKeyframe2.mValue;
                            TypeEvaluator typeEvaluator = floatKeyframeSet.mEvaluator;
                            fFloatValue = typeEvaluator == null ? AndroidFlingSpline$$ExternalSyntheticOutline0.m(f6, f5, f4, f5) : ((Float) typeEvaluator.evaluate(f4, Float.valueOf(f5), Float.valueOf(f6))).floatValue();
                        } else {
                            i++;
                            floatKeyframe = floatKeyframe2;
                        }
                    }
                } else {
                    Keyframe.FloatKeyframe floatKeyframe3 = (Keyframe.FloatKeyframe) floatKeyframeSet.mKeyframes.get(floatKeyframeSet.mNumKeyframes - 2);
                    Keyframe.FloatKeyframe floatKeyframe4 = (Keyframe.FloatKeyframe) floatKeyframeSet.mKeyframes.get(floatKeyframeSet.mNumKeyframes - 1);
                    float f7 = floatKeyframe3.mValue;
                    float f8 = floatKeyframe4.mValue;
                    float f9 = floatKeyframe3.mFraction;
                    float f10 = (f - f9) / (floatKeyframe4.mFraction - f9);
                    TypeEvaluator typeEvaluator2 = floatKeyframeSet.mEvaluator;
                    fFloatValue = typeEvaluator2 == null ? AndroidFlingSpline$$ExternalSyntheticOutline0.m(f8, f7, f10, f7) : ((Float) typeEvaluator2.evaluate(f10, Float.valueOf(f7), Float.valueOf(f8))).floatValue();
                }
            } else {
                Keyframe.FloatKeyframe floatKeyframe5 = (Keyframe.FloatKeyframe) floatKeyframeSet.mKeyframes.get(0);
                Keyframe.FloatKeyframe floatKeyframe6 = (Keyframe.FloatKeyframe) floatKeyframeSet.mKeyframes.get(1);
                float f11 = floatKeyframe5.mValue;
                float f12 = floatKeyframe6.mValue;
                float f13 = floatKeyframe5.mFraction;
                float f14 = (f - f13) / (floatKeyframe6.mFraction - f13);
                TypeEvaluator typeEvaluator3 = floatKeyframeSet.mEvaluator;
                fFloatValue = typeEvaluator3 == null ? AndroidFlingSpline$$ExternalSyntheticOutline0.m(f12, f11, f14, f11) : ((Float) typeEvaluator3.evaluate(f14, Float.valueOf(f11), Float.valueOf(f12))).floatValue();
            }
            this.mFloatAnimatedValue = fFloatValue;
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final PropertyValuesHolder clone() {
            FloatPropertyValuesHolder floatPropertyValuesHolder = (FloatPropertyValuesHolder) super.clone();
            floatPropertyValuesHolder.mFloatKeyframes = (FloatKeyframeSet) floatPropertyValuesHolder.mKeyframes;
            return floatPropertyValuesHolder;
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final Object getAnimatedValue() {
            return Float.valueOf(this.mFloatAnimatedValue);
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final void setAnimatedValue(Object obj) {
            Property property = this.mProperty;
            if (property != null) {
                property.set(obj, Float.valueOf(this.mFloatAnimatedValue));
                return;
            }
            if (this.mSetter != null) {
                try {
                    this.mTmpValueArray[0] = Float.valueOf(this.mFloatAnimatedValue);
                    this.mSetter.invoke(obj, this.mTmpValueArray);
                } catch (IllegalAccessException e) {
                    Log.e("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    Log.e("PropertyValuesHolder", e2.toString());
                }
            }
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final void setFloatValues(float... fArr) {
            super.setFloatValues(fArr);
            this.mFloatKeyframes = (FloatKeyframeSet) this.mKeyframes;
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final void setProperty(Property property) {
            this.mProperty = property;
        }

        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public final Object m800clone() {
            FloatPropertyValuesHolder floatPropertyValuesHolder = (FloatPropertyValuesHolder) super.clone();
            floatPropertyValuesHolder.mFloatKeyframes = (FloatKeyframeSet) floatPropertyValuesHolder.mKeyframes;
            return floatPropertyValuesHolder;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IntPropertyValuesHolder extends PropertyValuesHolder {
        public int mIntAnimatedValue;
        public IntKeyframeSet mIntKeyframes;
        public BubbleBarHandleView.AnonymousClass1 mIntProperty;

        /* JADX WARN: Removed duplicated region for block: B:6:0x0028 A[PHI: r3 r4 r8
  0x0028: PHI (r3v7 int) = (r3v4 int), (r3v9 int) binds: [B:11:0x006d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0028: PHI (r4v8 int) = (r4v7 int), (r4v10 int) binds: [B:11:0x006d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0028: PHI (r8v16 float) = (r8v13 float), (r8v20 float) binds: [B:11:0x006d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // androidx.core.animation.PropertyValuesHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void calculateValue(float r8) {
            /*
                Method dump skipped, instruction units count: 226
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.PropertyValuesHolder.IntPropertyValuesHolder.calculateValue(float):void");
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final PropertyValuesHolder clone() {
            IntPropertyValuesHolder intPropertyValuesHolder = (IntPropertyValuesHolder) super.clone();
            intPropertyValuesHolder.mIntKeyframes = (IntKeyframeSet) intPropertyValuesHolder.mKeyframes;
            return intPropertyValuesHolder;
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final Object getAnimatedValue() {
            return Integer.valueOf(this.mIntAnimatedValue);
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final void setAnimatedValue(Object obj) {
            if (this.mIntProperty != null) {
                BubbleBarHandleView.AnonymousClass1.setValue(obj, this.mIntAnimatedValue);
                return;
            }
            Property property = this.mProperty;
            if (property != null) {
                property.set(obj, Integer.valueOf(this.mIntAnimatedValue));
                return;
            }
            try {
                this.mTmpValueArray[0] = Integer.valueOf(this.mIntAnimatedValue);
                this.mSetter.invoke(obj, this.mTmpValueArray);
            } catch (IllegalAccessException e) {
                Log.e("PropertyValuesHolder", e.toString());
            } catch (InvocationTargetException e2) {
                Log.e("PropertyValuesHolder", e2.toString());
            }
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final void setIntValues(int... iArr) {
            super.setIntValues(iArr);
            this.mIntKeyframes = (IntKeyframeSet) this.mKeyframes;
        }

        @Override // androidx.core.animation.PropertyValuesHolder
        public final void setProperty(Property property) {
            if (property instanceof BubbleBarHandleView.AnonymousClass1) {
                this.mIntProperty = (BubbleBarHandleView.AnonymousClass1) property;
            } else {
                this.mProperty = property;
            }
        }

        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public final Object m801clone() {
            IntPropertyValuesHolder intPropertyValuesHolder = (IntPropertyValuesHolder) super.clone();
            intPropertyValuesHolder.mIntKeyframes = (IntKeyframeSet) intPropertyValuesHolder.mKeyframes;
            return intPropertyValuesHolder;
        }
    }
}
