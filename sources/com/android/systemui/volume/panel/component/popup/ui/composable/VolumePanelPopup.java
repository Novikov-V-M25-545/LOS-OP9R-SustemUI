package com.android.systemui.volume.panel.component.popup.ui.composable;

import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelPopup {
    public SystemUIDialogFactory dialogFactory;
    public DialogTransitionAnimator dialogTransitionAnimator;

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void PopupComposable(com.android.systemui.statusbar.phone.SystemUIDialog r18, kotlin.jvm.functions.Function4 r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup.PopupComposable(com.android.systemui.statusbar.phone.SystemUIDialog, kotlin.jvm.functions.Function4, androidx.compose.runtime.Composer, int):void");
    }

    public final void show(Expandable expandable, int i, ComposableLambda composableLambda, ComposableLambda composableLambda2) {
        VolumePanelPopup$$ExternalSyntheticLambda0 volumePanelPopup$$ExternalSyntheticLambda0 = new VolumePanelPopup$$ExternalSyntheticLambda0();
        volumePanelPopup$$ExternalSyntheticLambda0.f$0 = composableLambda;
        volumePanelPopup$$ExternalSyntheticLambda0.f$1 = composableLambda2;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(887952208, true, volumePanelPopup$$ExternalSyntheticLambda0);
        SystemUIDialogFactory systemUIDialogFactory = this.dialogFactory;
        Integer numValueOf = Integer.valueOf(i);
        VolumePanelPopup$$ExternalSyntheticLambda1 volumePanelPopup$$ExternalSyntheticLambda1 = new VolumePanelPopup$$ExternalSyntheticLambda1();
        volumePanelPopup$$ExternalSyntheticLambda1.f$0 = this;
        volumePanelPopup$$ExternalSyntheticLambda1.f$1 = composableLambdaComposableLambdaInstance;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, null, R.style.Theme_VolumePanel_Popup, numValueOf, null, ComposableLambdaKt.composableLambdaInstance(-354938402, true, volumePanelPopup$$ExternalSyntheticLambda1), 21);
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(null) : null;
        if (controllerDialogTransitionController == null) {
            componentSystemUIDialogCreate$default.show();
            return;
        }
        DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
        TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
        dialogTransitionAnimator.show(componentSystemUIDialogCreate$default, controllerDialogTransitionController, false);
    }
}
