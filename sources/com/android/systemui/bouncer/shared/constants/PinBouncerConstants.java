package com.android.systemui.bouncer.shared.constants;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PinBouncerConstants {
    public static final int pinShapes = Integer.valueOf(R.array.updated_bouncer_pin_shapes).intValue();
    public static final int pinDotAvd = Integer.valueOf(R.drawable.bouncer_shape_outline).intValue();
    public static final int pinDeleteAvd = Integer.valueOf(R.drawable.bouncer_shape_delete).intValue();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Animation {
        public static final Interpolator contractionColorInterpolator;
        public static final int contractionDuration;
        public static final Interpolator contractionRadiusInterpolator;
        public static final int contractionStartDelay;
        public static final int expansionColorDuration;
        public static final int expansionDuration;
        public static final Interpolator expansionInterpolator;

        static {
            Integer num = 33;
            int iIntValue = num.intValue();
            expansionDuration = iIntValue;
            expansionColorDuration = Integer.valueOf(iIntValue).intValue();
            Interpolator interpolator = Interpolators.LINEAR;
            interpolator.getClass();
            expansionInterpolator = interpolator;
            Integer num2 = 300;
            contractionDuration = num2.intValue();
            Integer num3 = 0;
            contractionStartDelay = num3.intValue();
            Interpolator interpolator2 = Interpolators.EMPHASIZED;
            Interpolator interpolator3 = Interpolators.STANDARD;
            interpolator3.getClass();
            contractionRadiusInterpolator = interpolator3;
            interpolator3.getClass();
            contractionColorInterpolator = interpolator3;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Color {
        public static final int action;
        public static final int actionWithAutoConfirm;
        public static final int bgPressed;
        public static final int digit;
        public static final int digitPressed;

        static {
            Integer numValueOf = Integer.valueOf(android.R.color.materialColorOnTertiaryFixed);
            digit = numValueOf.intValue();
            digitPressed = Integer.valueOf(android.R.color.materialColorOnSecondaryContainer).intValue();
            bgPressed = Integer.valueOf(android.R.color.materialColorSecondaryContainer).intValue();
            actionWithAutoConfirm = numValueOf.intValue();
            action = numValueOf.intValue();
        }
    }
}
