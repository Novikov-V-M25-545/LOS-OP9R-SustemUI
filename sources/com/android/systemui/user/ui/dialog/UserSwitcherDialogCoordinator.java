package com.android.systemui.user.ui.dialog;

import android.app.Dialog;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import dagger.Lazy;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitcherDialogCoordinator implements CoreStartable {
    public final Lazy activityStarter;
    public final Lazy applicationScope;
    public Dialog currentDialog;
    public final Lazy dialogTransitionAnimator;
    public final Lazy displayPropertiesRepository;
    public final Lazy eventLogger;
    public final Lazy falsingCollector;
    public final Lazy falsingManager;
    public final Lazy interactor;
    public final Lazy shadeDialogContextInteractor;
    public final Provider userDetailAdapterProvider;
    public final Lazy userSwitcherViewModel;

    public UserSwitcherDialogCoordinator(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, dagger.internal.Provider provider, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11) {
        this.applicationScope = lazy;
        this.falsingManager = lazy2;
        this.dialogTransitionAnimator = lazy4;
        this.interactor = lazy5;
        this.userDetailAdapterProvider = provider;
        this.eventLogger = lazy6;
        this.activityStarter = lazy7;
        this.falsingCollector = lazy8;
        this.userSwitcherViewModel = lazy9;
        this.shadeDialogContextInteractor = lazy10;
        this.displayPropertiesRepository = lazy11;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Lazy lazy = this.applicationScope;
        CoroutineTracingKt.launchTraced$default((CoroutineScope) lazy.get(), null, null, null, new UserSwitcherDialogCoordinator$startHandlingDialogShowRequests$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default((CoroutineScope) lazy.get(), null, null, null, new UserSwitcherDialogCoordinator$startHandlingDialogDismissRequests$1(this, null), 7);
    }
}
