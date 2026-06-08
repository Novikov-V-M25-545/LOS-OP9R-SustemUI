package com.android.systemui.accessibility.floatingmenu;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuAnimationController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ MenuAnimationController f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MenuAnimationController menuAnimationController = this.f$0;
        float f = this.f$1;
        MenuView menuView = menuAnimationController.mMenuView;
        if (!menuAnimationController.mIsFadeEffectEnabled) {
            f = 1.0f;
        }
        menuView.setAlpha(f);
    }
}
