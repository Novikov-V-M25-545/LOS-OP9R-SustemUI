package com.android.wm.shell.pip.phone;

import android.graphics.PointF;
import android.graphics.Rect;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipDismissTargetHandler$$ExternalSyntheticLambda1 implements Function5 {
    public /* synthetic */ PipDismissTargetHandler f$0;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        PipDismissTargetHandler pipDismissTargetHandler = this.f$0;
        MagnetizedObject.MagneticTarget magneticTarget = (MagnetizedObject.MagneticTarget) obj;
        Float f = (Float) obj2;
        Float f2 = (Float) obj3;
        Boolean bool = (Boolean) obj4;
        Function0 function0 = (Function0) obj5;
        if (pipDismissTargetHandler.mEnableDismissDragToEdge) {
            PipMotionHelper pipMotionHelper = pipDismissTargetHandler.mMotionHelper;
            float fFloatValue = f.floatValue();
            float fFloatValue2 = f2.floatValue();
            bool.getClass();
            PhysicsAnimator.SpringConfig springConfig = pipMotionHelper.mAnimateToDismissSpringConfig;
            PointF pointF = magneticTarget.centerOnScreen;
            float dimensionPixelSize = pipMotionHelper.mContext.getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size);
            PipBoundsState pipBoundsState = pipMotionHelper.mPipBoundsState;
            Rect bounds = pipBoundsState.getBounds();
            PipBoundsState.MotionBoundsState motionBoundsState = pipBoundsState.mMotionBoundsState;
            float f3 = dimensionPixelSize * 0.85f;
            float fWidth = f3 / (bounds.width() / pipBoundsState.getBounds().height());
            float f4 = pointF.x - (f3 / 2.0f);
            float f5 = pointF.y - (fWidth / 2.0f);
            if (!motionBoundsState.isInMotion()) {
                motionBoundsState.setBoundsInMotion(pipBoundsState.getBounds());
            }
            PhysicsAnimator physicsAnimator = pipMotionHelper.mTemporaryBoundsPhysicsAnimator;
            physicsAnimator.spring(FloatProperties.RECT_X, f4, fFloatValue, springConfig);
            physicsAnimator.spring(FloatProperties.RECT_Y, f5, fFloatValue2, springConfig);
            physicsAnimator.spring(FloatProperties.RECT_WIDTH, f3, 0.0f, springConfig);
            physicsAnimator.spring(FloatProperties.RECT_HEIGHT, fWidth, 0.0f, springConfig);
            physicsAnimator.withEndActions(function0);
            pipMotionHelper.startBoundsAnimator$1(f4, f5, null);
        }
        return Unit.INSTANCE;
    }
}
