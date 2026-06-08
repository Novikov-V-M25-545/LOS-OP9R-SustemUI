package com.android.systemui.statusbar.policy;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.sensorprivacy.ui.model.SensorPrivacyTileResources;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideMicrophoneToggleTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideMicrophoneToggleTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass49 anonymousClass49, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass50 anonymousClass50, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass51 anonymousClass51) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("mictoggle"), anonymousClass51.create(1), anonymousClass50.create(1), anonymousClass49.create(SensorPrivacyTileResources.MicrophonePrivacyTileResources.INSTANCE), null);
    }
}
