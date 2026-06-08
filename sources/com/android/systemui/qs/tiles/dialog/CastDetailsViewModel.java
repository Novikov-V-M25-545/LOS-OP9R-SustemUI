package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.internal.app.MediaRouteChooserContentManager;
import com.android.internal.app.MediaRouteControllerContentManager;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CastDetailsViewModel implements MediaRouteChooserContentManager.Delegate, MediaRouteControllerContentManager.Delegate, TileDetailsViewModel {
    public Context context;
    public ParcelableSnapshotMutableState detailsViewSubTitle$delegate;
    public ParcelableSnapshotMutableState detailsViewTitle$delegate;
    public ParcelableSnapshotMutableState deviceIcon$delegate;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.CAST_SETTINGS"), 0, null != null ? null.activityTransitionController(32, null, null, true) : null);
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getSubTitle() {
        return (String) this.detailsViewSubTitle$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getTitle() {
        return (String) this.detailsViewTitle$delegate.getValue();
    }

    public final void setMediaRouteDeviceIcon(Drawable drawable) {
        this.deviceIcon$delegate.setValue(drawable);
    }

    public final void setMediaRouteDeviceTitle(CharSequence charSequence) {
        this.detailsViewTitle$delegate.setValue(String.valueOf(charSequence));
    }

    public final boolean showProgressBarWhenEmpty() {
        return false;
    }

    public final void dismissView() {
    }
}
