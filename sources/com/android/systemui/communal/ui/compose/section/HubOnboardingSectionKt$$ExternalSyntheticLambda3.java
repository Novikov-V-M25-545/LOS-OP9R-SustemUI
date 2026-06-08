package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HubOnboardingSectionKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ComponentSystemUIDialog componentSystemUIDialog = (ComponentSystemUIDialog) this.f$0.getValue();
        if (componentSystemUIDialog != null) {
            componentSystemUIDialog.dismiss();
        }
        return Unit.INSTANCE;
    }
}
