package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceOnTouchListener$dispatchClick$1 implements View.OnClickListener {
    public /* synthetic */ String $configKey;
    public /* synthetic */ KeyguardQuickAffordanceOnTouchListener this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyguardQuickAffordanceOnTouchListener keyguardQuickAffordanceOnTouchListener = this.this$0;
        VibratorHelper vibratorHelper = keyguardQuickAffordanceOnTouchListener.vibratorHelper;
        if (vibratorHelper != null) {
            vibratorHelper.vibrate(keyguardQuickAffordanceOnTouchListener.viewModel.isActivated ? KeyguardBottomAreaVibrations.ActivatedAlt : KeyguardBottomAreaVibrations.DeactivatedAlt);
        }
        KeyguardQuickAffordanceOnTouchListener keyguardQuickAffordanceOnTouchListener2 = this.this$0;
        KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = keyguardQuickAffordanceOnTouchListener2.viewModel;
        Function1 function1 = keyguardQuickAffordanceViewModel.onClicked;
        String str = this.$configKey;
        View view2 = keyguardQuickAffordanceOnTouchListener2.view;
        Expandable$Companion$fromView$1 expandable$Companion$fromView$1 = new Expandable$Companion$fromView$1();
        expandable$Companion$fromView$1.$view = view2;
        VarHandle.storeStoreFence();
        function1.invoke(new KeyguardQuickAffordanceViewModel.OnClickedParameters(str, expandable$Companion$fromView$1, keyguardQuickAffordanceViewModel.slotId));
    }
}
