package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.content.Context;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface StackedMobileIconViewModel {
    boolean getActivityContainerVisible();

    boolean getActivityInVisible();

    boolean getActivityOutVisible();

    String getContentDescription();

    DualSim getDualSim();

    Context getMobileContext();

    Icon.Resource getNetworkTypeIcon();

    boolean getRoaming();
}
