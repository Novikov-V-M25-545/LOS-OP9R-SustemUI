package com.android.systemui.volume.dialog.ringer.ui.util;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RingerDrawerConstraintsUtilsKt {
    public static final void setButtonPositionLandscapeConstraints(ConstraintSet constraintSet, MotionLayout motionLayout, int i, View view) {
        int i2 = i + 1;
        if (motionLayout.getChildAt(i2) == null) {
            constraintSet.connect(view.getId(), 7, motionLayout.getId(), 7);
            constraintSet.setMargin(view.getId(), 7, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin));
        } else {
            constraintSet.connect(view.getId(), 7, motionLayout.getChildAt(i2).getId(), 6);
        }
        constraintSet.connect(view.getId(), 4, motionLayout.getId(), 4);
        if (i == 1) {
            constraintSet.clear(view.getId(), 6);
        }
    }

    public static final void setButtonPositionPortraitConstraints(ConstraintSet constraintSet, MotionLayout motionLayout, int i, View view) {
        int i2 = i + 1;
        if (motionLayout.getChildAt(i2) == null) {
            constraintSet.connect(view.getId(), 4, motionLayout.getId(), 4);
        } else {
            constraintSet.connect(view.getId(), 4, motionLayout.getChildAt(i2).getId(), 3);
        }
        constraintSet.connect(view.getId(), 7, motionLayout.getId(), 7);
        constraintSet.setMargin(view.getId(), 7, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin));
    }
}
