package com.android.systemui.bouncer.ui.binder;

import android.view.ViewGroup;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.ui.viewmodel.KeyguardBouncerViewModel;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerViewBinder {
    public final Optional contextPlugins;
    public final Lazy legacyBouncerDependencies;

    public BouncerViewBinder(Lazy lazy, Optional optional) {
        this.legacyBouncerDependencies = lazy;
        this.contextPlugins = optional;
    }

    public final void bind(ViewGroup viewGroup) {
        LegacyBouncerDependencies legacyBouncerDependencies = (LegacyBouncerDependencies) this.legacyBouncerDependencies.get();
        CoroutineDispatcher coroutineDispatcher = legacyBouncerDependencies.mainDispatcher;
        KeyguardBouncerViewModel keyguardBouncerViewModel = legacyBouncerDependencies.viewModel;
        PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel = legacyBouncerDependencies.primaryBouncerToDreamingTransitionViewModel;
        PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = legacyBouncerDependencies.primaryBouncerToGoneTransitionViewModel;
        GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel = legacyBouncerDependencies.glanceableHubToPrimaryBouncerTransitionViewModel;
        DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentFactory keyguardBouncerComponentFactory = legacyBouncerDependencies.componentFactory;
        KeyguardMessageAreaController.Factory factory = legacyBouncerDependencies.messageAreaControllerFactory;
        BouncerMessageInteractor bouncerMessageInteractor = legacyBouncerDependencies.bouncerMessageInteractor;
        BouncerLogger bouncerLogger = legacyBouncerDependencies.bouncerLogger;
        SelectedUserInteractor selectedUserInteractor = legacyBouncerDependencies.selectedUserInteractor;
        if (this.contextPlugins.orElse(null) != null) {
            throw new ClassCastException();
        }
        KeyguardSecurityContainerController securityContainerController = ((DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentImpl) keyguardBouncerComponentFactory.create(viewGroup)).getSecurityContainerController();
        securityContainerController.init();
        KeyguardBouncerViewBinder$bind$delegate$1 keyguardBouncerViewBinder$bind$delegate$1 = new KeyguardBouncerViewBinder$bind$delegate$1();
        keyguardBouncerViewBinder$bind$delegate$1.$securityContainerController = securityContainerController;
        keyguardBouncerViewBinder$bind$delegate$1.$selectedUserInteractor = selectedUserInteractor;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, coroutineDispatcher, new KeyguardBouncerViewBinder$bind$1(keyguardBouncerViewModel, securityContainerController, primaryBouncerToDreamingTransitionViewModel, primaryBouncerToGoneTransitionViewModel, null), 2);
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new KeyguardBouncerViewBinder$bind$2(keyguardBouncerViewModel, keyguardBouncerViewBinder$bind$delegate$1, viewGroup, securityContainerController, bouncerMessageInteractor, glanceableHubToPrimaryBouncerTransitionViewModel, bouncerLogger, factory, selectedUserInteractor, null), 3);
    }
}
