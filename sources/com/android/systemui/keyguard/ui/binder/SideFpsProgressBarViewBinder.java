package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.ui.view.SideFpsProgressBar;
import com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel;
import com.android.systemui.log.SideFpsLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsProgressBarViewBinder implements CoreStartable {
    public SideFpsLogger logger;
    public SideFpsProgressBar view;
    public SideFpsProgressBarViewModel viewModel;

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
