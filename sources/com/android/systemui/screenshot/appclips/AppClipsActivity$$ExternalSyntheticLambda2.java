package com.android.systemui.screenshot.appclips;

import android.content.pm.PackageManager;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda2 implements View.OnLayoutChangeListener {
    public /* synthetic */ AppClipsActivity f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        AppClipsActivity appClipsActivity = this.f$0;
        PackageManager.ApplicationInfoFlags applicationInfoFlags = AppClipsActivity.APPLICATION_INFO_FLAGS;
        appClipsActivity.updateImageDimensions();
    }
}
