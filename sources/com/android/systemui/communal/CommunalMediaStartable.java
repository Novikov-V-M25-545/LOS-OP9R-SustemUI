package com.android.systemui.communal;

import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.controls.ui.view.MediaHost$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalMediaStartable implements CoreStartable {
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final MediaHost mediaHost;

    public CommunalMediaStartable(CommunalSettingsInteractor communalSettingsInteractor, MediaHost mediaHost) {
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.mediaHost = mediaHost;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        MediaHost mediaHost = this.mediaHost;
        mediaHost.setExpansion(1.0f);
        MediaHost.MediaHostStateHolder mediaHostStateHolder = mediaHost.state;
        if (true != mediaHostStateHolder.expandedMatchesParentHeight) {
            mediaHostStateHolder.expandedMatchesParentHeight = true;
            MediaHost$$ExternalSyntheticLambda0 mediaHost$$ExternalSyntheticLambda0 = mediaHostStateHolder.changedListener;
            if (mediaHost$$ExternalSyntheticLambda0 != null) {
                mediaHost$$ExternalSyntheticLambda0.invoke();
            }
        }
        mediaHost.setShowsOnlyActiveMedia(this.communalSettingsInteractor.repository.getV2FlagEnabled());
        if (mediaHostStateHolder.falsingProtectionNeeded) {
            mediaHostStateHolder.falsingProtectionNeeded = false;
            MediaHost$$ExternalSyntheticLambda0 mediaHost$$ExternalSyntheticLambda02 = mediaHostStateHolder.changedListener;
            if (mediaHost$$ExternalSyntheticLambda02 != null) {
                mediaHost$$ExternalSyntheticLambda02.invoke();
            }
        }
        if (!mediaHostStateHolder.disableScrolling) {
            mediaHostStateHolder.disableScrolling = true;
            MediaHost$$ExternalSyntheticLambda0 mediaHost$$ExternalSyntheticLambda03 = mediaHostStateHolder.changedListener;
            if (mediaHost$$ExternalSyntheticLambda03 != null) {
                mediaHost$$ExternalSyntheticLambda03.invoke();
            }
        }
        mediaHost.init(4);
    }
}
