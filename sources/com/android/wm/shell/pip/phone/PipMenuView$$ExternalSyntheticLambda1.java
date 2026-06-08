package com.android.wm.shell.pip.phone;

import android.view.View;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMenuView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipMenuView f$0;

    public /* synthetic */ PipMenuView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        PipMenuView pipMenuView = this.f$0;
        switch (i) {
            case 0:
                PipMenuView.m2638$r8$lambda$kh7O2Rmd0Daiu_MbPcAw5t76mc(pipMenuView, view);
                break;
            case 1:
                if (pipMenuView.mMenuState != 0) {
                    pipMenuView.mController.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda2(0));
                    pipMenuView.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_TAP_TO_REMOVE);
                }
                break;
            default:
                if (pipMenuView.mMenuContainer.getAlpha() != 0.0f) {
                    PhonePipMenuController phonePipMenuController = pipMenuView.mController;
                    Objects.requireNonNull(phonePipMenuController);
                    PipMenuView$$ExternalSyntheticLambda0 pipMenuView$$ExternalSyntheticLambda0 = new PipMenuView$$ExternalSyntheticLambda0(3);
                    pipMenuView$$ExternalSyntheticLambda0.f$0 = phonePipMenuController;
                    VarHandle.storeStoreFence();
                    pipMenuView.hideMenu(pipMenuView$$ExternalSyntheticLambda0, false, true, 1);
                    pipMenuView.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_EXPAND_TO_FULLSCREEN);
                }
                break;
        }
    }
}
