package com.android.systemui.accessibility.floatingmenu;

import android.content.Intent;
import android.view.View;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda13 implements View.OnClickListener {
    public /* synthetic */ MenuViewLayer f$0;
    public /* synthetic */ Intent f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MenuViewLayer menuViewLayer = this.f$0;
        menuViewLayer.getContext().startActivity(this.f$1);
        Optional optional = menuViewLayer.mEduTooltipView;
        MenuViewLayer$$ExternalSyntheticLambda9 menuViewLayer$$ExternalSyntheticLambda9 = new MenuViewLayer$$ExternalSyntheticLambda9(0);
        menuViewLayer$$ExternalSyntheticLambda9.f$0 = menuViewLayer;
        VarHandle.storeStoreFence();
        optional.ifPresent(menuViewLayer$$ExternalSyntheticLambda9);
    }
}
