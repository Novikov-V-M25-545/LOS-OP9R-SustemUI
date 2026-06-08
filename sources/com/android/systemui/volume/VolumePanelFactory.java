package com.android.systemui.volume;

import android.content.Context;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelFactory {
    public final ActivityStarter activityStarter;
    public final Context context;

    public VolumePanelFactory(Context context, ActivityStarter activityStarter, DialogTransitionAnimator dialogTransitionAnimator) {
        this.context = context;
        this.activityStarter = activityStarter;
    }
}
