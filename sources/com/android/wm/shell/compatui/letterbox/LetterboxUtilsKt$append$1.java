package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxUtilsKt$append$1 implements LetterboxController {
    public /* synthetic */ LetterboxController $other;
    public /* synthetic */ LetterboxController $this_append;

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        this.$this_append.destroyLetterboxSurface(letterboxKey, transaction);
        this.$other.destroyLetterboxSurface(letterboxKey, transaction);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void dump() {
        this.$this_append.dump();
        this.$other.dump();
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        this.$this_append.updateLetterboxSurfaceBounds(letterboxKey, transaction, rect, rect2);
        this.$other.updateLetterboxSurfaceBounds(letterboxKey, transaction, rect, rect2);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        this.$this_append.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
        this.$other.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
    }
}
