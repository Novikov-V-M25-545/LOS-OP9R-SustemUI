package com.android.wm.shell.pip2.phone;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.pip2.phone.PipController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$PipImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipController.PipImpl f$0;
    public /* synthetic */ Consumer f$1;

    public /* synthetic */ PipController$PipImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PipController.PipImpl pipImpl = this.f$0;
                Consumer consumer = this.f$1;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2959126245708513312L, 0, String.valueOf(consumer));
                }
                PipBoundsState pipBoundsState = pipImpl.this$0.mPipBoundsState;
                if (consumer == null) {
                    pipBoundsState.getClass();
                } else {
                    pipBoundsState.mOnPipExclusionBoundsChangeCallbacks.add(consumer);
                    consumer.accept(pipBoundsState.getBounds());
                }
                break;
            case 1:
                PipController.PipImpl pipImpl2 = this.f$0;
                Consumer consumer2 = this.f$1;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3007956570924988161L, 0, String.valueOf(consumer2));
                }
                PipBoundsState pipBoundsState2 = pipImpl2.this$0.mPipBoundsState;
                if (consumer2 == null) {
                    pipBoundsState2.getClass();
                } else {
                    pipBoundsState2.mOnPipExclusionBoundsChangeCallbacks.remove(consumer2);
                }
                break;
            case 2:
                PipController.PipImpl pipImpl3 = this.f$0;
                Consumer consumer3 = this.f$1;
                PipController pipController = pipImpl3.this$0;
                if (consumer3 == null) {
                    pipController.getClass();
                } else {
                    pipController.mOnIsInPipStateChangedListeners.add(consumer3);
                    consumer3.accept(Boolean.valueOf(pipController.mPipTransitionState.isInPip()));
                }
                break;
            default:
                PipController.PipImpl pipImpl4 = this.f$0;
                Consumer consumer4 = this.f$1;
                PipController pipController2 = pipImpl4.this$0;
                if (consumer4 == null) {
                    pipController2.getClass();
                } else {
                    pipController2.mOnIsInPipStateChangedListeners.remove(consumer4);
                }
                break;
        }
    }
}
