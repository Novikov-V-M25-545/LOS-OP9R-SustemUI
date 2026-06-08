package com.android.wm.shell.windowdecor;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.ShellDesktopStateImpl;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda6 implements BiConsumer {
    public /* synthetic */ DesktopModeWindowDecorViewModel f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "DesktopModeWindowDecorViewModel");
        printWriter.println(strM + "DesktopModeStatus=" + ((ShellDesktopStateImpl) desktopModeWindowDecorViewModel.mShellDesktopState).desktopState.canEnterDesktopMode());
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mTransitionDragActive=");
        StringBuilder sbM = BackAnimationController$$ExternalSyntheticOutline0.m(sb, desktopModeWindowDecorViewModel.mTransitionDragActive, printWriter, strM, "mEventReceiversByDisplay=");
        sbM.append(desktopModeWindowDecorViewModel.mEventReceiversByDisplay);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mGestureExclusionTracker=" + desktopModeWindowDecorViewModel.mGestureExclusionTracker);
    }
}
