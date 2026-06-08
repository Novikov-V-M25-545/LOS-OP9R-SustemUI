package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileIconViewModelKairosCommon {
    State getActivityContainerVisible();

    State getActivityInVisible();

    State getActivityOutVisible();

    State getContentDescription();

    State getIcon();

    State getNetworkTypeBackground();

    State getNetworkTypeIcon();

    State getRoaming();

    State isVisible();
}
