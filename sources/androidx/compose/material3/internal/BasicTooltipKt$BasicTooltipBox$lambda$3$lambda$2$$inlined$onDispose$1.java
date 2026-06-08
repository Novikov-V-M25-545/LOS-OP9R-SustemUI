package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.material3.TooltipStateImpl;
import androidx.compose.runtime.DisposableEffectResult;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTooltipKt$BasicTooltipBox$lambda$3$lambda$2$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ TooltipState $state$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        CancellableContinuationImpl cancellableContinuationImpl = ((TooltipStateImpl) this.$state$inlined).job;
        if (cancellableContinuationImpl != null) {
            cancellableContinuationImpl.cancel(null);
        }
    }
}
