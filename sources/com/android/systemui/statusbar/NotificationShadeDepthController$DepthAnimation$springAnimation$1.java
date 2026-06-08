package com.android.systemui.statusbar;

import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.statusbar.NotificationShadeDepthController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeDepthController$DepthAnimation$springAnimation$1 extends FloatPropertyCompat {
    public /* synthetic */ NotificationShadeDepthController.DepthAnimation this$0;
    public /* synthetic */ NotificationShadeDepthController this$1;

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        return this.this$0.radius;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        this.this$0.radius = f;
        this.this$1.scheduleUpdate();
    }
}
