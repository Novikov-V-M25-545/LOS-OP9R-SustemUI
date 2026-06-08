package com.android.wm.shell.shared.magnetictarget;

import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class MagnetizedObject$animateStuckToTarget$1 extends FunctionReferenceImpl implements Function5 {
    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        MagnetizedObject.MagneticTarget magneticTarget = (MagnetizedObject.MagneticTarget) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        Function0 function0 = (Function0) obj5;
        MagnetizedObject magnetizedObject = (MagnetizedObject) this.receiver;
        PhysicsAnimator physicsAnimator = magnetizedObject.animator;
        magneticTarget.updateLocationOnScreen();
        Object obj6 = magnetizedObject.underlyingObject;
        magnetizedObject.getLocationOnScreen(obj6, magnetizedObject.objectLocationOnScreen);
        float width = (magneticTarget.centerOnScreen.x - (magnetizedObject.getWidth(obj6) / 2.0f)) - r2[0];
        float height = (magneticTarget.centerOnScreen.y - (magnetizedObject.getHeight(obj6) / 2.0f)) - r2[1];
        PhysicsAnimator.SpringConfig springConfig = zBooleanValue ? magnetizedObject.flungIntoTargetSpringConfig : magnetizedObject.springConfig;
        magnetizedObject.cancelAnimations$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
        FloatPropertyCompat floatPropertyCompat = magnetizedObject.xProperty;
        physicsAnimator.spring(floatPropertyCompat, floatPropertyCompat.getValue(obj6) + width, fFloatValue, springConfig);
        FloatPropertyCompat floatPropertyCompat2 = magnetizedObject.yProperty;
        physicsAnimator.spring(floatPropertyCompat2, floatPropertyCompat2.getValue(obj6) + height, fFloatValue2, springConfig);
        if (function0 != null) {
            physicsAnimator.withEndActions(function0);
        }
        physicsAnimator.start();
        return Unit.INSTANCE;
    }
}
