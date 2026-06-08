package androidx.compose.ui.platform;

import android.content.Context;
import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $callbacks$inlined;
    public /* synthetic */ Context $context$inlined;
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$context$inlined.getApplicationContext().unregisterComponentCallbacks((AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1) this.$callbacks$inlined);
                break;
            default:
                this.$context$inlined.getApplicationContext().unregisterComponentCallbacks((AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) this.$callbacks$inlined);
                break;
        }
    }
}
