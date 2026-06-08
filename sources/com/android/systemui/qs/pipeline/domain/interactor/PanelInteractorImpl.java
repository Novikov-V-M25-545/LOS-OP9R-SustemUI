package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.shade.ShadeController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PanelInteractorImpl implements PanelInteractor {
    public final ShadeController shadeController;

    public PanelInteractorImpl(ShadeController shadeController) {
        this.shadeController = shadeController;
    }

    public final void collapsePanels() {
        this.shadeController.postAnimateCollapseShade();
    }
}
