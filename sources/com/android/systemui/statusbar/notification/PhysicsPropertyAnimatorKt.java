package com.android.systemui.statusbar.notification;

import android.util.Log;
import android.view.View;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PhysicsPropertyAnimatorKt {
    public static final void limitOvershoot(SpringForce springForce, float f, float f2) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        double dAbs = Math.abs(f);
        if (dAbs == 0.0d) {
            return;
        }
        double stiffness = springForce.getStiffness();
        double dampingRatio = springForce.getDampingRatio();
        if (dampingRatio <= 0.0d || dampingRatio >= 1.0d) {
            PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
            Log.w(PhysicsPropertyAnimator.TAG, "limitOvershoot can be applied to under-damped springs only, but is " + dampingRatio);
            return;
        }
        double d = f2;
        if (d >= dAbs) {
            return;
        }
        double dLog = Math.log(dAbs / d);
        double d2 = 2;
        double dSqrt = dLog / Math.sqrt(Math.pow(dLog, d2) + Math.pow(3.141592653589793d, d2));
        if (dSqrt < dampingRatio) {
            return;
        }
        if (dSqrt < 1.0d) {
            springForce.setStiffness((float) Math.pow((Math.asin(dSqrt) + 1.5707963267948966d) / (Math.sqrt(1.0d - Math.pow(dSqrt, d2)) * ((Math.asin(dampingRatio) + 1.5707963267948966d) / (Math.sqrt(((double) 1.0f) - Math.pow(dampingRatio, d2)) * Math.sqrt(stiffness)))), d2));
            springForce.setDampingRatio((float) dSqrt);
            return;
        }
        PhysicsPropertyAnimator.Companion companion2 = PhysicsPropertyAnimator.Companion;
        Log.w(PhysicsPropertyAnimator.TAG, "Unexpected required damping of " + dSqrt + ". (original: " + dampingRatio + ", displacement: " + dAbs + ", maxOvershoot: " + f2 + ")");
    }

    public static final PropertyData obtainPropertyData(View view, PhysicsProperty physicsProperty) {
        PropertyData propertyData = (PropertyData) view.getTag(physicsProperty.tag);
        if (propertyData != null) {
            return propertyData;
        }
        float fFloatValue = ((Number) physicsProperty.property.get(view)).floatValue();
        PropertyData propertyData2 = new PropertyData();
        propertyData2.finalValue = fFloatValue;
        propertyData2.offset = 0.0f;
        propertyData2.animator = null;
        propertyData2.delayRunnable = null;
        propertyData2.endedBeforeStartingCleanupHandler = null;
        propertyData2.startOffset = 0.0f;
        propertyData2.doubleOvershootAvoidingListener = null;
        view.setTag(physicsProperty.tag, propertyData2);
        return propertyData2;
    }
}
