package com.google.android.material.sidesheet;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SideSheetBehavior$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SideSheetBehavior f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SideSheetBehavior sideSheetBehavior = this.f$0;
        int i = this.f$1;
        View view = (View) sideSheetBehavior.viewRef.get();
        if (view != null) {
            sideSheetBehavior.startSettling$1(view, i, false);
        }
    }
}
