package com.android.systemui.wallpapers.ui.presentation;

import android.app.Presentation;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectedDisplayWallpaperPresentation extends Presentation {
    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.flags |= 1048576;
        window.setAttributes(attributes);
    }
}
