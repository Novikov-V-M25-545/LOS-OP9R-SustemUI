package com.android.wm.shell.shared.magnetictarget;

import android.content.Context;
import android.graphics.PointF;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.VelocityTracker;
import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MagnetizedObject {
    public final PhysicsAnimator animator;
    public final PhysicsAnimator.SpringConfig flungIntoTargetSpringConfig;
    public MagnetListener magnetListener;
    public boolean movedBeyondSlop;
    public final PhysicsAnimator.SpringConfig springConfig;
    public MagneticTarget targetObjectIsStuckTo;
    public int touchSlop;
    public final Object underlyingObject;
    public final Vibrator vibrator;
    public final FloatPropertyCompat xProperty;
    public final FloatPropertyCompat yProperty;
    public final int[] objectLocationOnScreen = new int[2];
    public final ArrayList associatedTargets = new ArrayList();
    public final VelocityTracker velocityTracker = VelocityTracker.obtain();
    public final VibrationAttributes vibrationAttributes = VibrationAttributes.createForUsage(18);
    public final PointF touchDown = new PointF();
    public Function5 animateStuckToTarget = new MagnetizedObject$animateStuckToTarget$1(5, this, MagnetizedObject.class, "animateStuckToTargetInternal", "animateStuckToTargetInternal(Lcom/android/wm/shell/shared/magnetictarget/MagnetizedObject$MagneticTarget;FFZLkotlin/jvm/functions/Function0;)V", 0);
    public boolean flingToTargetEnabled = true;
    public float flingToTargetWidthPercent = 3.0f;
    public float flingToTargetMinVelocity = 4000.0f;
    public final float flingUnstuckFromTargetMinVelocity = 4000.0f;
    public final float stickToTargetMaxXVelocity = 2000.0f;
    public boolean hapticsEnabled = true;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface MagnetListener {
        void onReleasedInTarget(MagneticTarget magneticTarget, MagnetizedObject magnetizedObject);

        void onStuckToTarget(MagneticTarget magneticTarget, MagnetizedObject magnetizedObject);

        void onUnstuckFromTarget(MagneticTarget magneticTarget, MagnetizedObject magnetizedObject, float f, float f2, boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MagneticTarget {
        public int magneticFieldRadiusPx;
        public int screenVerticalOffset;
        public final View targetView;
        public final PointF centerOnScreen = new PointF();
        public final int[] tempLoc = new int[2];

        public MagneticTarget(View view, int i) {
            this.targetView = view;
            this.magneticFieldRadiusPx = i;
        }

        public final void updateLocationOnScreen() {
            View view = this.targetView;
            MagnetizedObject$MagneticTarget$updateLocationOnScreen$1 magnetizedObject$MagneticTarget$updateLocationOnScreen$1 = new MagnetizedObject$MagneticTarget$updateLocationOnScreen$1();
            magnetizedObject$MagneticTarget$updateLocationOnScreen$1.this$0 = this;
            VarHandle.storeStoreFence();
            view.post(magnetizedObject$MagneticTarget$updateLocationOnScreen$1);
        }
    }

    public MagnetizedObject(Context context, Object obj, FloatPropertyCompat floatPropertyCompat, FloatPropertyCompat floatPropertyCompat2) {
        this.underlyingObject = obj;
        this.xProperty = floatPropertyCompat;
        this.yProperty = floatPropertyCompat2;
        this.animator = PhysicsAnimator.Companion.getInstance(obj);
        this.vibrator = (Vibrator) context.getSystemService("vibrator");
        PhysicsAnimator.SpringConfig springConfig = new PhysicsAnimator.SpringConfig(1500.0f, 1.0f);
        this.springConfig = springConfig;
        this.flungIntoTargetSpringConfig = springConfig;
    }

    public final void cancelAnimations$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        this.animator.cancel(this.xProperty, this.yProperty);
    }

    public abstract float getHeight(Object obj);

    public abstract void getLocationOnScreen(Object obj, int[] iArr);

    public final boolean getObjectStuckToTarget() {
        return this.targetObjectIsStuckTo != null;
    }

    public abstract float getWidth(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:110:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean maybeConsumeMotionEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.shared.magnetictarget.MagnetizedObject.maybeConsumeMotionEvent(android.view.MotionEvent):boolean");
    }

    public final void vibrateIfEnabled(int i) {
        if (this.hapticsEnabled) {
            this.vibrator.vibrate(VibrationEffect.createPredefined(i), this.vibrationAttributes);
        }
    }
}
