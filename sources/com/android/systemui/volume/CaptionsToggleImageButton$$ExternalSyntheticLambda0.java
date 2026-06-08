package com.android.systemui.volume;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptionsToggleImageButton$$ExternalSyntheticLambda0 implements AccessibilityViewCommand {
    public /* synthetic */ CaptionsToggleImageButton f$0;

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view) {
        CaptionsToggleImageButton captionsToggleImageButton = this.f$0;
        int i = CaptionsToggleImageButton.$r8$clinit;
        VolumeDialogCaptionsButtonViewBinder.AnonymousClass4 anonymousClass4 = captionsToggleImageButton.mConfirmedTapListener;
        if (anonymousClass4 == null) {
            return false;
        }
        anonymousClass4.this$0.viewModel.interactor.onButtonClicked();
        Events.writeEvent(21, new Object[0]);
        return true;
    }
}
