package androidx.core.animation;

import android.util.Property;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import androidx.core.animation.AnimationHandler;
import androidx.core.animation.PropertyValuesHolder;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ObjectAnimator extends ValueAnimator {
    public Property mProperty;
    public String mPropertyName;
    public WeakReference mTarget;

    public static ObjectAnimator ofFloat(Object obj, Property property, float... fArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(obj);
        PropertyValuesHolder[] propertyValuesHolderArr = objectAnimator.mValues;
        if (propertyValuesHolderArr != null) {
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArr[0];
            String str = propertyValuesHolder.mPropertyName;
            propertyValuesHolder.setProperty(property);
            objectAnimator.mValuesMap.remove(str);
            objectAnimator.mValuesMap.put(objectAnimator.mPropertyName, propertyValuesHolder);
        }
        if (objectAnimator.mProperty != null) {
            objectAnimator.mPropertyName = property.getName();
        }
        objectAnimator.mProperty = property;
        objectAnimator.mInitialized = false;
        objectAnimator.setFloatValues(fArr);
        return objectAnimator;
    }

    @Override // androidx.core.animation.ValueAnimator
    public final void animateValue(float f) {
        WeakReference weakReference = this.mTarget;
        Object obj = weakReference == null ? null : weakReference.get();
        if (this.mTarget != null && obj == null) {
            cancel();
            return;
        }
        super.animateValue(f);
        int length = this.mValues.length;
        for (int i = 0; i < length; i++) {
            this.mValues[i].setAnimatedValue(obj);
        }
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    /* JADX INFO: renamed from: clone */
    public final Animator m792clone() {
        return (ObjectAnimator) super.m792clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e0 A[SYNTHETIC] */
    @Override // androidx.core.animation.ValueAnimator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void initAnimation$1() {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.ObjectAnimator.initAnimation$1():void");
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    public final boolean isInitialized() {
        return this.mInitialized;
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    public final Animator setDuration(long j) {
        super.setDuration(j);
        return this;
    }

    @Override // androidx.core.animation.ValueAnimator
    public final void setFloatValues(float... fArr) {
        PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
        if (propertyValuesHolderArr != null && propertyValuesHolderArr.length != 0) {
            super.setFloatValues(fArr);
            return;
        }
        Property property = this.mProperty;
        if (property == null) {
            String str = this.mPropertyName;
            Class[] clsArr = PropertyValuesHolder.FLOAT_VARIANTS;
            PropertyValuesHolder.FloatPropertyValuesHolder floatPropertyValuesHolder = new PropertyValuesHolder.FloatPropertyValuesHolder(str);
            floatPropertyValuesHolder.setFloatValues(fArr);
            setValues(floatPropertyValuesHolder);
            return;
        }
        Class[] clsArr2 = PropertyValuesHolder.FLOAT_VARIANTS;
        PropertyValuesHolder.FloatPropertyValuesHolder floatPropertyValuesHolder2 = new PropertyValuesHolder.FloatPropertyValuesHolder();
        floatPropertyValuesHolder2.mSetter = null;
        floatPropertyValuesHolder2.mGetter = null;
        floatPropertyValuesHolder2.mKeyframes = null;
        floatPropertyValuesHolder2.mTmpValueArray = new Object[1];
        floatPropertyValuesHolder2.mProperty = property;
        floatPropertyValuesHolder2.mPropertyName = property.getName();
        VarHandle.storeStoreFence();
        floatPropertyValuesHolder2.setFloatValues(fArr);
        setValues(floatPropertyValuesHolder2);
    }

    public final void setTarget(Object obj) {
        WeakReference weakReference = this.mTarget;
        if ((weakReference == null ? null : weakReference.get()) != obj) {
            if (this.mStarted) {
                cancel();
            }
            this.mTarget = obj != null ? new WeakReference(obj) : null;
            this.mInitialized = false;
        }
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    public final void start() {
        AnimationHandler animationHandler = AnimationHandler.getInstance();
        for (int size = animationHandler.mAnimationCallbacks.size() - 1; size >= 0; size--) {
            AnimationHandler.AnimationFrameCallback animationFrameCallback = (AnimationHandler.AnimationFrameCallback) animationHandler.mAnimationCallbacks.get(size);
            if (animationFrameCallback != null && (animationFrameCallback instanceof ObjectAnimator)) {
            }
        }
        start(false);
    }

    @Override // androidx.core.animation.ValueAnimator
    public final String toString() {
        StringBuilder sb = new StringBuilder("ObjectAnimator@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(", target ");
        WeakReference weakReference = this.mTarget;
        sb.append(weakReference == null ? null : weakReference.get());
        String string = sb.toString();
        if (this.mValues != null) {
            for (int i = 0; i < this.mValues.length; i++) {
                StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(string, "\n    ");
                sbM.append(this.mValues[i].toString());
                string = sbM.toString();
            }
        }
        return string;
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    /* JADX INFO: renamed from: clone */
    public final ValueAnimator m792clone() {
        return (ObjectAnimator) super.m792clone();
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    public final ValueAnimator setDuration(long j) {
        super.setDuration(j);
        return this;
    }

    @Override // androidx.core.animation.ValueAnimator
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object mo798clone() {
        return (ObjectAnimator) super.m792clone();
    }

    /* JADX INFO: renamed from: setDuration, reason: collision with other method in class */
    public final void m799setDuration(long j) {
        super.setDuration(j);
    }
}
