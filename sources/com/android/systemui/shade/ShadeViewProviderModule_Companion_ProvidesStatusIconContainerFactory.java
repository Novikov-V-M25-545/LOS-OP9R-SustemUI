package com.android.systemui.shade;

import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesStatusIconContainerFactory implements Provider {
    public static StatusIconContainer providesStatusIconContainer(MotionLayout motionLayout) {
        StatusIconContainer statusIconContainer = (StatusIconContainer) motionLayout.requireViewById(R.id.statusIcons);
        statusIconContainer.getClass();
        return statusIconContainer;
    }
}
