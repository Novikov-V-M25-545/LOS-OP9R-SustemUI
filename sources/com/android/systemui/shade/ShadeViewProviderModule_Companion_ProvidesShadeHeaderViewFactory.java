package com.android.systemui.shade;

import android.view.ViewStub;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesShadeHeaderViewFactory implements Provider {
    public static MotionLayout providesShadeHeaderView(NotificationShadeWindowView notificationShadeWindowView) {
        ViewStub viewStub = (ViewStub) notificationShadeWindowView.requireViewById(R.id.qs_header_stub);
        viewStub.setLayoutResource(R.layout.combined_qs_header);
        MotionLayout motionLayout = (MotionLayout) viewStub.inflate();
        motionLayout.getClass();
        return motionLayout;
    }
}
