package com.android.wm.shell.pip.phone;

import android.graphics.Rect;
import com.android.wm.shell.common.pip.PipBoundsState;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMotionHelper$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipMotionHelper f$0;

    public /* synthetic */ PipMotionHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        PipMotionHelper pipMotionHelper = this.f$0;
        switch (i) {
            case 0:
                pipMotionHelper.getClass();
                break;
            case 1:
                Rect rect = (Rect) obj;
                PipBoundsState pipBoundsState = pipMotionHelper.mPipBoundsState;
                if (!pipBoundsState.getBounds().equals(rect)) {
                    PhonePipMenuController phonePipMenuController = pipMotionHelper.mMenuController;
                    if (phonePipMenuController.isMenuVisible()) {
                        phonePipMenuController.mPipMenuView.mPipMenuIconsAlgorithm.getClass();
                    }
                    pipBoundsState.setBounds(rect);
                    break;
                }
                break;
            default:
                PhonePipMenuController phonePipMenuController2 = pipMotionHelper.mMenuController;
                if (phonePipMenuController2.isMenuVisible()) {
                    phonePipMenuController2.mPipMenuView.mPipMenuIconsAlgorithm.getClass();
                }
                break;
        }
    }
}
