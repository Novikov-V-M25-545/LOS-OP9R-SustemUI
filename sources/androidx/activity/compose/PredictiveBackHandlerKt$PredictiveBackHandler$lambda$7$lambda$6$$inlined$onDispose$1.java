package androidx.activity.compose;

import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PredictiveBackHandlerKt$PredictiveBackHandler$lambda$7$lambda$6$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ PredictiveBackHandlerCallback $backCallBack$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() throws Exception {
        this.$backCallBack$inlined.remove();
    }
}
