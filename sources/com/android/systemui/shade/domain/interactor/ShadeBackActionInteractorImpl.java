package com.android.systemui.shade.domain.interactor;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeBackActionInteractorImpl implements ShadeBackActionInteractor {
    public final SceneInteractor sceneInteractor;
    public final ShadeInteractor shadeInteractor;
    public final ShadeModeInteractorImpl shadeModeInteractor;

    public ShadeBackActionInteractorImpl(ShadeInteractor shadeInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, SceneInteractor sceneInteractor) {
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.sceneInteractor = sceneInteractor;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void animateCollapseQs(boolean z) {
        if (((Boolean) ((ShadeInteractorImpl) this.shadeInteractor).baseShadeInteractor.isQsExpanded().getValue()).booleanValue()) {
            ShadeModeInteractorImpl shadeModeInteractorImpl = this.shadeModeInteractor;
            SceneInteractor.changeScene$default(this.sceneInteractor, (shadeModeInteractorImpl.isDualShade() || shadeModeInteractorImpl.isSplitShade()) ? SceneFamilies.Home : Scenes.Shade, "animateCollapseQs", null, null, false, false, 60);
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final boolean canBeCollapsed() {
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) this.shadeInteractor;
        return ((Boolean) shadeInteractorImpl.baseShadeInteractor.isAnyExpanded().getValue()).booleanValue() && !((Boolean) shadeInteractorImpl.isUserInteracting.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void onBackPressed() {
        animateCollapseQs(false);
    }
}
