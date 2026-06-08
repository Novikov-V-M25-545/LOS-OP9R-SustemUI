package com.android.systemui.accessibility.floatingmenu;

import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuViewLayer f$0;

    public /* synthetic */ MenuViewLayer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        MenuViewLayer menuViewLayer = this.f$0;
        switch (i) {
            case 0:
                menuViewLayer.mMenuView.setVisibility(8);
                break;
            case 1:
                menuViewLayer.mShouldLoopDockDemo = false;
                break;
            case 2:
                Optional optional = menuViewLayer.mEduTooltipView;
                MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda9 = new MenuViewLayer$$ExternalSyntheticLambda9(0);
                menuViewLayer$$ExternalSyntheticLambda9.f$0 = menuViewLayer;
                VarHandle.storeStoreFence();
                optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda9);
                break;
            case 3:
                menuViewLayer.mMenuView.setVisibility(8);
                break;
            default:
                MenuViewLayer.$r8$lambda$hJVOPKG3uKij0Zkewl6JRXHaXWw(menuViewLayer);
                break;
        }
    }
}
