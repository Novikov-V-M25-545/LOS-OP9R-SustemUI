package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HandleMenu$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ HandleMenu f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HandleMenu handleMenu = this.f$0;
        AdditionalViewContainer additionalViewContainer = handleMenu.handleMenuViewContainer;
        if (additionalViewContainer != null) {
            additionalViewContainer.releaseView();
        }
        handleMenu.handleMenuViewContainer = null;
        return Unit.INSTANCE;
    }
}
