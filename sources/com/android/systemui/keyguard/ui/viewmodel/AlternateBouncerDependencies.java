package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.SwipeUpAnywhereGestureHandler;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.gesture.TapGestureDetector;
import dagger.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerDependencies {
    public TouchHandlingViewLogger logger;
    public AlternateBouncerMessageAreaViewModel messageAreaViewModel;
    public PowerInteractor powerInteractor;
    public SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler;
    public TapGestureDetector tapGestureDetector;
    public Lazy udfpsAccessibilityOverlayViewModel;
    public AlternateBouncerUdfpsIconViewModel udfpsIconViewModel;
    public AlternateBouncerViewModel viewModel;
}
