package com.android.systemui.qs.tiles.dialog;

import android.content.Intent;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetDetailsViewModel implements TileDetailsViewModel {
    public AccessPointControllerImpl accessPointController;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass48 contentManagerFactory;
    public Lazy internetDetailsContentManager$delegate;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIFI_SETTINGS"), 0, null != null ? null.activityTransitionController(32, null, null, true) : null);
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getSubTitle() {
        return (String) ((InternetDetailsContentManager) this.internetDetailsContentManager$delegate.getValue()).subTitle$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getTitle() {
        return (String) ((InternetDetailsContentManager) this.internetDetailsContentManager$delegate.getValue()).title$delegate.getValue();
    }
}
