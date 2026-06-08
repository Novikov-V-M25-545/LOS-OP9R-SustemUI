package com.android.systemui.accessibility.domain.interactor;

import com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityInteractor {
    public final AccessibilityRepositoryImpl a11yRepo;
    public final Flow isEnabled;
    public final StateFlow isEnabledFiltered;
    public final Flow isTouchExplorationEnabled;

    public AccessibilityInteractor(AccessibilityRepositoryImpl accessibilityRepositoryImpl) {
        this.a11yRepo = accessibilityRepositoryImpl;
        this.isTouchExplorationEnabled = accessibilityRepositoryImpl.isTouchExplorationEnabled;
        this.isEnabled = accessibilityRepositoryImpl.isEnabled;
        this.isEnabledFiltered = accessibilityRepositoryImpl.isEnabledFiltered;
    }
}
