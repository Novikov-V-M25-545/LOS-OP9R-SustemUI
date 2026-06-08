package com.android.systemui.plugins.keyguard.ui.clocks;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import java.util.List;
import kotlin.Deprecated;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ClockFaceLayout extends LockscreenElementProvider {
    void applyAodBurnIn(AodClockBurnInModel aodClockBurnInModel);

    @Deprecated
    ConstraintSet applyConstraints(ConstraintSet constraintSet);

    @Deprecated
    ConstraintSet applyExternalDisplayPresentationConstraints(ConstraintSet constraintSet);

    @Deprecated
    ConstraintSet applyPreviewConstraints(ClockPreviewConfig clockPreviewConfig, ConstraintSet constraintSet);

    List getViews();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultImpls {
        @Deprecated
        public static /* synthetic */ void getViews$annotations() {
        }
    }
}
