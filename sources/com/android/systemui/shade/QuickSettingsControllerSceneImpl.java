package com.android.systemui.shade;

import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickSettingsControllerSceneImpl implements QuickSettingsController {
    public final EditModeViewModel editModeViewModel;
    public final ShadeInteractor shadeInteractor;

    public QuickSettingsControllerSceneImpl(ShadeInteractor shadeInteractor, EditModeViewModel editModeViewModel) {
        this.shadeInteractor = shadeInteractor;
        this.editModeViewModel = editModeViewModel;
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQsCustomizer() {
        this.editModeViewModel.stopEditing();
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean getExpanded() {
        return ((Boolean) ((ShadeInteractorImpl) this.shadeInteractor).baseShadeInteractor.isQsExpanded().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean isCustomizing() {
        return ((Boolean) this.editModeViewModel.isEditing.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean shouldQuickSettingsIntercept(float f, float f2, float f3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQs() {
    }
}
