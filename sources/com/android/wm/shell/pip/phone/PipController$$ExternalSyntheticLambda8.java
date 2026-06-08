package com.android.wm.shell.pip.phone;

import android.content.ComponentName;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.phone.PipController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda8 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipController$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                PipController.AnonymousClass5 anonymousClass5 = new PipController.AnonymousClass5();
                anonymousClass5.this$0 = (PipController) obj2;
                VarHandle.storeStoreFence();
                ((OneHandedController) obj).mDisplayAreaOrganizer.mTransitionCallbacks.add(anonymousClass5);
                break;
            case 1:
                ((PipController) obj).setPinnedStackAnimationListener(((PipController.IPipImpl) obj2).mPipAnimationListener);
                break;
            default:
                ComponentName componentName = (ComponentName) obj2;
                PipTaskOrganizer pipTaskOrganizer = ((PipController) obj).mPipTaskOrganizer;
                PipTransitionState pipTransitionState = pipTaskOrganizer.mPipTransitionState;
                if (pipTransitionState.mInSwipePipToHomeTransition) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -308783681684358284L, 0, String.valueOf(componentName));
                    }
                    pipTaskOrganizer.mPipTransitionController.sendOnPipTransitionCancelled$1(2);
                    pipTransitionState.mInSwipePipToHomeTransition = false;
                    pipTaskOrganizer.mPictureInPictureParams = null;
                    pipTransitionState.setTransitionState(0);
                    break;
                }
                break;
        }
    }
}
