package com.android.systemui.util.view;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ Function1 $fillBounds;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        Function1 function1 = this.$fillBounds;
        internalInsetsInfo.getClass();
        function1.invoke(internalInsetsInfo);
    }
}
