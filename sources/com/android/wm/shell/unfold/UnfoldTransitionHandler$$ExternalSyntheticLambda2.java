package com.android.wm.shell.unfold;

import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldTransitionHandler$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ UnfoldTaskAnimator f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        UnfoldTaskAnimator unfoldTaskAnimator = this.f$0;
        TransitionInfo.Change change = (TransitionInfo.Change) obj;
        if (change.getTaskInfo() != null && ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7334717703168078630L, 0, String.valueOf(change.getTaskInfo()), String.valueOf(TransitionInfo.modeToString(change.getMode())), String.valueOf(unfoldTaskAnimator.isApplicableTask(change.getTaskInfo())));
        }
        if (change.getTaskInfo() != null) {
            if ((change.getMode() == 6 || TransitionUtil.isOpeningType(change.getMode())) && unfoldTaskAnimator.isApplicableTask(change.getTaskInfo())) {
                unfoldTaskAnimator.onTaskAppeared(change.getTaskInfo(), change.getLeash());
            }
        }
    }
}
