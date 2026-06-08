package com.android.systemui.keyguard.ui.view.layout.sections;

import android.view.View;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodBurnInSection$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AodBurnInSection f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View view = new View(this.f$0.context, null);
        view.setId(R.id.burn_in_layer_empty_view);
        view.setVisibility(8);
        return view;
    }
}
