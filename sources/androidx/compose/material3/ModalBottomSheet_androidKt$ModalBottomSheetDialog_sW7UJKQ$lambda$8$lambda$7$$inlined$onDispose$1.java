package androidx.compose.material3;

import androidx.compose.runtime.DisposableEffectResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheet_androidKt$ModalBottomSheetDialog_sW7UJKQ$lambda$8$lambda$7$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ModalBottomSheetDialogWrapper $dialog$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper = this.$dialog$inlined;
        modalBottomSheetDialogWrapper.dismiss();
        modalBottomSheetDialogWrapper.dialogLayout.disposeComposition();
    }
}
