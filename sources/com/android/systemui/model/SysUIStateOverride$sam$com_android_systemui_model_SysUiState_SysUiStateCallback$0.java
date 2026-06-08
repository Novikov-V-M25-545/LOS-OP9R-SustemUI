package com.android.systemui.model;

import com.android.systemui.model.SysUiState;
import kotlin.Function;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SysUIStateOverride$sam$com_android_systemui_model_SysUiState_SysUiStateCallback$0 implements SysUiState.SysUiStateCallback, FunctionAdapter {
    public final /* synthetic */ Function2 function;

    public SysUIStateOverride$sam$com_android_systemui_model_SysUiState_SysUiStateCallback$0(SysUIStateOverride$$ExternalSyntheticLambda0 sysUIStateOverride$$ExternalSyntheticLambda0) {
        this.function = sysUIStateOverride$$ExternalSyntheticLambda0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SysUiState.SysUiStateCallback) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(this.function, ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return this.function.hashCode();
    }

    @Override // com.android.systemui.model.SysUiState.SysUiStateCallback
    public final /* synthetic */ void onSystemUiStateChanged(int i, long j) {
        this.function.invoke(Long.valueOf(j), Integer.valueOf(i));
    }
}
