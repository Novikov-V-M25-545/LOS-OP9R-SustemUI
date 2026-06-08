package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $dataSourceDelegator$inlined;
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                ((SceneDataSourceDelegator) this.$dataSourceDelegator$inlined).setDelegate(null);
                break;
            default:
                ((CommunalViewModel) this.$dataSourceDelegator$inlined).communalSceneInteractor.repository._transitionState.setValue(null);
                break;
        }
    }
}
