package com.android.wm.shell.windowdecor;

import android.content.Intent;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecoration;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    public /* synthetic */ DesktopModeWindowDecoration$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.f$0;
        switch (i) {
            case 0:
                Integer num = (Integer) obj;
                desktopModeWindowDecoration.closeManageWindowsMenu$2();
                if (desktopModeWindowDecoration.mTaskInfo.taskId != num.intValue()) {
                    ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) desktopModeWindowDecoration.mWindowDecorationActions).onOpenInstance(desktopModeWindowDecoration.mTaskInfo, num.intValue());
                }
                return Unit.INSTANCE;
            case 1:
                ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) desktopModeWindowDecoration.mWindowDecorationActions).onOpenInBrowser((Intent) obj, desktopModeWindowDecoration.mTaskInfo.taskId);
                DesktopModeWindowDecoration.CapturedLink capturedLink = desktopModeWindowDecoration.mCapturedLink;
                if (capturedLink != null) {
                    capturedLink.mUsed = true;
                }
                boolean zIsTrue = DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue();
                Unit unit = Unit.INSTANCE;
                if (zIsTrue) {
                    desktopModeWindowDecoration.mWindowDecorCaptionRepository._appToWebUsageFlow.tryEmit(unit);
                }
                return unit;
            default:
                desktopModeWindowDecoration.getClass();
                desktopModeWindowDecoration.mIsMaximizeMenuHovered = ((Boolean) obj).booleanValue();
                desktopModeWindowDecoration.onMaximizeHoverStateChanged();
                return null;
        }
    }
}
