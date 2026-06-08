package com.android.wm.shell.common.pip;

import android.window.DesktopExperienceFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionStateListener;
import com.android.wm.shell.shared.pip.PipFlags;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipDesktopState {
    public Optional desktopUserRepositoriesOptional;
    public Optional dragToDesktopTransitionHandlerOptional;
    public PipDisplayLayoutState pipDisplayLayoutState;
    public int recentsTransitionState;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;

    /* JADX INFO: renamed from: com.android.wm.shell.common.pip.PipDesktopState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements RecentsTransitionStateListener {
        public /* synthetic */ PipDesktopState this$0;

        @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
        public final void onTransitionStateChanged(int i) {
            PipDesktopState pipDesktopState = this.this$0;
            PipDesktopState.logV("Recents transition state changed: %s", i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "TRANSITION_STATE_ANIMATING" : "TRANSITION_STATE_REQUESTED" : "TRANSITION_STATE_NOT_RUNNING");
            pipDesktopState.recentsTransitionState = i;
        }
    }

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "PipDesktopState", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final boolean isDesktopWindowingPipEnabled() {
        return DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue() && this.desktopUserRepositoriesOptional.isPresent() && this.dragToDesktopTransitionHandlerOptional.isPresent();
    }

    public final boolean isDraggingPipAcrossDisplaysEnabled() {
        if (!DesktopExperienceFlags.ENABLE_DRAGGING_PIP_ACROSS_DISPLAYS.isTrue() || !isDesktopWindowingPipEnabled() || !DesktopExperienceFlags.ENABLE_CONNECTED_DISPLAYS_PIP.isTrue()) {
            return false;
        }
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        return PipFlags.Companion.isPip2ExperimentEnabled();
    }

    public final boolean isPipInDesktopMode() {
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        if (!isDesktopWindowingPipEnabled()) {
            return false;
        }
        int i = this.pipDisplayLayoutState.mDisplayId;
        logV("isPipInDesktopMode isAnyDeskActive=%b isDisplayDesktopFirst=%b", Boolean.valueOf(((DesktopUserRepositories) this.desktopUserRepositoriesOptional.get()).getCurrent().isAnyDeskActive(i)), Boolean.valueOf(DesktopFirstUtilsKt.isDisplayDesktopFirst(rootTaskDisplayAreaOrganizer, i)));
        return ((DesktopUserRepositories) this.desktopUserRepositoriesOptional.get()).getCurrent().isAnyDeskActive(i) || DesktopFirstUtilsKt.isDisplayDesktopFirst(rootTaskDisplayAreaOrganizer, i);
    }
}
