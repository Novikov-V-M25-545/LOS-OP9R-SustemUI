package com.android.systemui.statusbar;

import android.view.View;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OperatorNameViewController$$ExternalSyntheticLambda1 implements DarkIconDispatcher.DarkReceiver {
    public /* synthetic */ OperatorNameViewController f$0;

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
        View view = this.f$0.mView;
        ((OperatorNameView) view).setTextColor(DarkIconDispatcher.getTint(arrayList, view, i));
    }
}
