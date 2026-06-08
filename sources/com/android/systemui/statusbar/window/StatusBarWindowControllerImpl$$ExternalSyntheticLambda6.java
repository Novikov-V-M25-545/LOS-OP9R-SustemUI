package com.android.systemui.statusbar.window;

import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda6 implements StatusBarContentInsetsChangedListener {
    public /* synthetic */ StatusBarWindowControllerImpl f$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener
    public final void onStatusBarContentInsetsChanged() {
        this.f$0.calculateStatusBarLocationsForAllRotations();
    }
}
