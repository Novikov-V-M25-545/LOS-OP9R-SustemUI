package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewHostViewContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaximizeMenu$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ AdditionalViewHostViewContainer f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AdditionalViewHostViewContainer additionalViewHostViewContainer = this.f$0;
        Function0 function0 = this.f$1;
        if (additionalViewHostViewContainer != null) {
            additionalViewHostViewContainer.releaseView();
        }
        function0.invoke();
        return Unit.INSTANCE;
    }
}
