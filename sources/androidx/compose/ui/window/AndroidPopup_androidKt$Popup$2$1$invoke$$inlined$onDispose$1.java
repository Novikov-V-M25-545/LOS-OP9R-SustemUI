package androidx.compose.ui.window;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ PopupLayout $popupLayout$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        PopupLayout popupLayout = this.$popupLayout$inlined;
        popupLayout.disposeComposition();
        popupLayout.setTag(R.id.view_tree_lifecycle_owner, null);
        popupLayout.windowManager.removeViewImmediate(popupLayout);
    }
}
