package com.android.wm.shell.windowdecor;

import android.widget.Button;
import com.android.wm.shell.windowdecor.MaximizeMenu;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaximizeMenu$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MaximizeMenu.MaximizeMenuView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MaximizeMenu.MaximizeMenuView maximizeMenuView = this.f$0;
        if (maximizeMenuView.immersiveToggleButton.getVisibility() == 0) {
            Button button = maximizeMenuView.immersiveToggleButton;
            MaximizeMenu$MaximizeMenuView$requestAccessibilityFocus$1 maximizeMenu$MaximizeMenuView$requestAccessibilityFocus$1 = new MaximizeMenu$MaximizeMenuView$requestAccessibilityFocus$1(0);
            maximizeMenu$MaximizeMenuView$requestAccessibilityFocus$1.this$0 = maximizeMenuView;
            VarHandle.storeStoreFence();
            button.post(maximizeMenu$MaximizeMenuView$requestAccessibilityFocus$1);
        } else {
            Button button2 = maximizeMenuView.sizeToggleButton;
            MaximizeMenu$MaximizeMenuView$requestAccessibilityFocus$1 maximizeMenu$MaximizeMenuView$requestAccessibilityFocus$12 = new MaximizeMenu$MaximizeMenuView$requestAccessibilityFocus$1(1);
            maximizeMenu$MaximizeMenuView$requestAccessibilityFocus$12.this$0 = maximizeMenuView;
            VarHandle.storeStoreFence();
            button2.post(maximizeMenu$MaximizeMenuView$requestAccessibilityFocus$12);
        }
        return Unit.INSTANCE;
    }
}
