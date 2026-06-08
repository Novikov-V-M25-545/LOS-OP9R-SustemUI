package com.android.systemui.accessibility.floatingmenu;

import androidx.lifecycle.Observer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda4 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuViewLayer f$0;

    public /* synthetic */ MenuViewLayer$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.$r8$classId;
        MenuViewLayer menuViewLayer = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                menuViewLayer.mShouldShowDockTooltip = !zBooleanValue;
                break;
            default:
                MenuViewLayer.m932$r8$lambda$_8a3GjMsPEVxDMzbacNAbGLnA(menuViewLayer, zBooleanValue);
                break;
        }
    }
}
