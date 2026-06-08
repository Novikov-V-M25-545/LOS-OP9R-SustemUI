package com.android.systemui.bluetooth.ui.viewModel;

import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.BluetoothTile$$ExternalSyntheticLambda5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsViewModel implements TileDetailsViewModel {
    public BluetoothDetailsContentViewModel detailsContentViewModel;
    public BluetoothTile$$ExternalSyntheticLambda5 onSettingsClick;

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.onSettingsClick.invoke();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getSubTitle() {
        return (String) this.detailsContentViewModel.subTitle$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getTitle() {
        return (String) this.detailsContentViewModel.title$delegate.getValue();
    }
}
