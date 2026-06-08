package com.android.systemui.bouncer.ui.binder;

import com.android.keyguard.KeyguardMessageAreaController;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.ui.viewmodel.KeyguardBouncerViewModel;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LegacyBouncerDependencies {
    public final BouncerLogger bouncerLogger;
    public final BouncerMessageInteractor bouncerMessageInteractor;
    public final DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentFactory componentFactory;
    public final GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel;
    public final CoroutineDispatcher mainDispatcher;
    public final KeyguardMessageAreaController.Factory messageAreaControllerFactory;
    public final PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel;
    public final PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel;
    public final SelectedUserInteractor selectedUserInteractor;
    public final KeyguardBouncerViewModel viewModel;

    public LegacyBouncerDependencies(CoroutineDispatcher coroutineDispatcher, KeyguardBouncerViewModel keyguardBouncerViewModel, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentFactory keyguardBouncerComponentFactory, KeyguardMessageAreaController.Factory factory, BouncerMessageInteractor bouncerMessageInteractor, BouncerLogger bouncerLogger, SelectedUserInteractor selectedUserInteractor) {
        this.mainDispatcher = coroutineDispatcher;
        this.viewModel = keyguardBouncerViewModel;
        this.primaryBouncerToDreamingTransitionViewModel = primaryBouncerToDreamingTransitionViewModel;
        this.primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        this.glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
        this.componentFactory = keyguardBouncerComponentFactory;
        this.messageAreaControllerFactory = factory;
        this.bouncerMessageInteractor = bouncerMessageInteractor;
        this.bouncerLogger = bouncerLogger;
        this.selectedUserInteractor = selectedUserInteractor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyBouncerDependencies)) {
            return false;
        }
        LegacyBouncerDependencies legacyBouncerDependencies = (LegacyBouncerDependencies) obj;
        return Intrinsics.areEqual(this.mainDispatcher, legacyBouncerDependencies.mainDispatcher) && Intrinsics.areEqual(this.viewModel, legacyBouncerDependencies.viewModel) && Intrinsics.areEqual(this.primaryBouncerToDreamingTransitionViewModel, legacyBouncerDependencies.primaryBouncerToDreamingTransitionViewModel) && Intrinsics.areEqual(this.primaryBouncerToGoneTransitionViewModel, legacyBouncerDependencies.primaryBouncerToGoneTransitionViewModel) && Intrinsics.areEqual(this.glanceableHubToPrimaryBouncerTransitionViewModel, legacyBouncerDependencies.glanceableHubToPrimaryBouncerTransitionViewModel) && Intrinsics.areEqual(this.componentFactory, legacyBouncerDependencies.componentFactory) && Intrinsics.areEqual(this.messageAreaControllerFactory, legacyBouncerDependencies.messageAreaControllerFactory) && Intrinsics.areEqual(this.bouncerMessageInteractor, legacyBouncerDependencies.bouncerMessageInteractor) && Intrinsics.areEqual(this.bouncerLogger, legacyBouncerDependencies.bouncerLogger) && Intrinsics.areEqual(this.selectedUserInteractor, legacyBouncerDependencies.selectedUserInteractor);
    }

    public final int hashCode() {
        return this.selectedUserInteractor.hashCode() + ((this.bouncerLogger.hashCode() + ((this.bouncerMessageInteractor.hashCode() + ((this.messageAreaControllerFactory.hashCode() + ((this.componentFactory.hashCode() + ((this.glanceableHubToPrimaryBouncerTransitionViewModel.hashCode() + ((this.primaryBouncerToGoneTransitionViewModel.hashCode() + ((this.primaryBouncerToDreamingTransitionViewModel.hashCode() + ((this.viewModel.hashCode() + (this.mainDispatcher.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LegacyBouncerDependencies(mainDispatcher=" + this.mainDispatcher + ", viewModel=" + this.viewModel + ", primaryBouncerToDreamingTransitionViewModel=" + this.primaryBouncerToDreamingTransitionViewModel + ", primaryBouncerToGoneTransitionViewModel=" + this.primaryBouncerToGoneTransitionViewModel + ", glanceableHubToPrimaryBouncerTransitionViewModel=" + this.glanceableHubToPrimaryBouncerTransitionViewModel + ", componentFactory=" + this.componentFactory + ", messageAreaControllerFactory=" + this.messageAreaControllerFactory + ", bouncerMessageInteractor=" + this.bouncerMessageInteractor + ", bouncerLogger=" + this.bouncerLogger + ", selectedUserInteractor=" + this.selectedUserInteractor + ")";
    }
}
