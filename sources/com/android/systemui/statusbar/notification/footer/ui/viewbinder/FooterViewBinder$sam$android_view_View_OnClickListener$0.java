package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterViewBinder$sam$android_view_View_OnClickListener$0 implements View.OnClickListener {
    public final /* synthetic */ Function1 function;

    public FooterViewBinder$sam$android_view_View_OnClickListener$0(Function1 function1) {
        this.function = function1;
    }

    @Override // android.view.View.OnClickListener
    public final /* synthetic */ void onClick(View view) {
        this.function.invoke(view);
    }
}
