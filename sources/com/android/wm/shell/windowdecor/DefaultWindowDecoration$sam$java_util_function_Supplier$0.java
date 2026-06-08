package com.android.wm.shell.windowdecor;

import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultWindowDecoration$sam$java_util_function_Supplier$0 implements Supplier {
    public final /* synthetic */ Function0 function;

    public DefaultWindowDecoration$sam$java_util_function_Supplier$0(Function0 function0) {
        this.function = function0;
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return this.function.invoke();
    }
}
