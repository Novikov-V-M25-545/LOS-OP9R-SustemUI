package com.android.systemui.statusbar.phone;

import android.os.Build;
import android.util.Log;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEventLogger;
import com.android.systemui.notetask.NoteTaskInfo;
import com.android.systemui.notetask.NoteTaskLaunchMode;
import com.android.wm.shell.bubbles.Bubble;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda32 implements Runnable {
    public /* synthetic */ CentralSurfacesImpl f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NoteTaskInfo noteTaskInfo;
        String str;
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        boolean z = this.f$1;
        String str2 = this.f$2;
        centralSurfacesImpl.updateScrimController();
        NoteTaskController noteTaskController = (NoteTaskController) centralSurfacesImpl.mNoteTaskControllerLazy.get();
        NoteTaskEventLogger noteTaskEventLogger = noteTaskController.eventLogger;
        if (noteTaskController.isEnabled && (noteTaskInfo = (NoteTaskInfo) noteTaskController.infoReference.getAndSet(null)) != null && Intrinsics.areEqual(str2, Bubble.getNoteBubbleKeyForApp(noteTaskInfo.packageName, noteTaskInfo.user)) && (noteTaskInfo.launchMode instanceof NoteTaskLaunchMode.AppBubble)) {
            if (z) {
                boolean z2 = Build.IS_DEBUGGABLE;
                String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
                str = simpleName != null ? simpleName : "";
                if (z2) {
                    Log.println(3, str, "onBubbleExpandChanged - expanding: " + noteTaskInfo);
                }
                noteTaskEventLogger.logNoteTaskOpened(noteTaskInfo);
                return;
            }
            boolean z3 = Build.IS_DEBUGGABLE;
            String simpleName2 = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
            str = simpleName2 != null ? simpleName2 : "";
            if (z3) {
                Log.println(3, str, "onBubbleExpandChanged - collapsing: " + noteTaskInfo);
            }
            noteTaskEventLogger.logNoteTaskClosed(noteTaskInfo);
        }
    }
}
