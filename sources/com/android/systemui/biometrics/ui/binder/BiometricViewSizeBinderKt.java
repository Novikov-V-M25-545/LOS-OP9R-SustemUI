package com.android.systemui.biometrics.ui.binder;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricViewSizeBinderKt {
    public static final void access$applyMarginConstraint(ConstraintSet constraintSet, int i, int i2, int i3) {
        if (i2 == 0) {
            return;
        }
        constraintSet.clear(R.id.biometric_icon, i3);
        if (i == 1 || i == 2) {
            constraintSet.connect(R.id.biometric_icon, i, 0, i);
        }
        constraintSet.setMargin(R.id.biometric_icon, i, i2);
    }
}
