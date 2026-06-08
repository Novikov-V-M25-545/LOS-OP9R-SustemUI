package com.android.systemui.display.domain.interactor;

import com.android.systemui.unfold.updates.FoldProvider;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 implements FoldProvider.FoldCallback, FunctionAdapter {
    public /* synthetic */ DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0 function;

    public final boolean equals(Object obj) {
        if ((obj instanceof FoldProvider.FoldCallback) && (obj instanceof FunctionAdapter)) {
            return this.function.equals(((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return this.function.hashCode();
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
    public final /* synthetic */ void onFoldUpdated(boolean z) {
        this.function.invoke(Boolean.valueOf(z));
    }
}
