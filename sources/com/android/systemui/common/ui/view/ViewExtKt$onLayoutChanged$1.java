package com.android.systemui.common.ui.view;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewExtKt$onLayoutChanged$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ Function1 $onLayoutChanged;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Function1 function1 = this.$onLayoutChanged;
        view.getClass();
        function1.invoke(view);
    }
}
