package com.android.compose.animation.scene;

import androidx.compose.ui.unit.Density;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PropertyTransformationScopeImpl implements Density {
    public /* synthetic */ ElementStateScopeImpl $$delegate_0;
    public SceneTransitionLayoutImpl layoutImpl;

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.layoutImpl.density.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.layoutImpl.density.getFontScale();
    }
}
