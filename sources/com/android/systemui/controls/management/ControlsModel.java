package com.android.systemui.controls.management;

import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ControlsModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ControlsModelCallback {
        void onChange();

        void onFirstChange();
    }

    void changeFavoriteStatus(String str, boolean z);

    List getElements();

    FavoritesModel$moveHelper$1 getMoveHelper();
}
