package com.android.systemui.keyguard.ui.view;

import android.content.Context;
import android.view.WindowManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerWindowViewBinder implements CoreStartable {
    public Context context;
    public AlternateBouncerDependencies dependencies;
    public AlternateBouncerViewModel viewModel;
    public WindowManager windowManager;

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
