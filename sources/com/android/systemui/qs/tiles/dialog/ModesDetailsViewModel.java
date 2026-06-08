package com.android.systemui.qs.tiles.dialog;

import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.ModesTile$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDetailsViewModel implements TileDetailsViewModel {
    public ModesTile$$ExternalSyntheticLambda0 onSettingsClick;

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final void clickOnSettingsButton() {
        this.onSettingsClick.invoke();
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getSubTitle() {
        return "Silences interruptions from people and apps in different circumstances";
    }

    @Override // com.android.systemui.plugins.qs.TileDetailsViewModel
    public final String getTitle() {
        return "Modes";
    }
}
