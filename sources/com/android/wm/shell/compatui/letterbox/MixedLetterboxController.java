package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersLetterboxController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MixedLetterboxController implements LetterboxController {
    public final /* synthetic */ LetterboxUtilsKt$append$1 $$delegate_0;
    public final LetterboxControllerStrategy controllerStrategy;
    public final LetterboxInputController inputController;
    public final MultiSurfaceLetterboxController multipleSurfaceController;
    public final SingleSurfaceLetterboxController singleSurfaceController;

    public MixedLetterboxController(LetterboxConfiguration letterboxConfiguration, SingleSurfaceLetterboxController singleSurfaceLetterboxController, MultiSurfaceLetterboxController multiSurfaceLetterboxController, LetterboxControllerStrategy letterboxControllerStrategy, LetterboxInputController letterboxInputController, RoundedCornersLetterboxController roundedCornersLetterboxController) {
        LetterboxUtilsKt$append$1 letterboxUtilsKt$append$1 = new LetterboxUtilsKt$append$1();
        letterboxUtilsKt$append$1.$this_append = singleSurfaceLetterboxController;
        letterboxUtilsKt$append$1.$other = multiSurfaceLetterboxController;
        VarHandle.storeStoreFence();
        LetterboxUtilsKt$append$1 letterboxUtilsKt$append$12 = new LetterboxUtilsKt$append$1();
        letterboxUtilsKt$append$12.$this_append = letterboxUtilsKt$append$1;
        letterboxUtilsKt$append$12.$other = letterboxInputController;
        VarHandle.storeStoreFence();
        LetterboxUtilsKt$append$1 letterboxUtilsKt$append$13 = new LetterboxUtilsKt$append$1();
        letterboxUtilsKt$append$13.$this_append = letterboxUtilsKt$append$12;
        letterboxUtilsKt$append$13.$other = roundedCornersLetterboxController;
        VarHandle.storeStoreFence();
        this.$$delegate_0 = letterboxUtilsKt$append$13;
        this.singleSurfaceController = singleSurfaceLetterboxController;
        this.multipleSurfaceController = multiSurfaceLetterboxController;
        this.controllerStrategy = letterboxControllerStrategy;
        this.inputController = letterboxInputController;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        this.$$delegate_0.destroyLetterboxSurface(letterboxKey, transaction);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void dump() {
        this.$$delegate_0.dump();
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        this.$$delegate_0.updateLetterboxSurfaceBounds(letterboxKey, transaction, rect, rect2);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        this.$$delegate_0.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
    }
}
