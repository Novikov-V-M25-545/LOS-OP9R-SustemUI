package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.bubbles.appinfo.PackageManagerBubbleAppInfoProvider;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideBubbleTransitionsFactory implements Provider {
    public static BubbleTransitions provideBubbleTransitions(Context context, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, TaskViewRepository taskViewRepository, BubbleData bubbleData, TaskViewTransitions taskViewTransitions, PackageManagerBubbleAppInfoProvider packageManagerBubbleAppInfoProvider) {
        return new BubbleTransitions(context, transitions, shellTaskOrganizer, taskViewRepository, bubbleData, taskViewTransitions, packageManagerBubbleAppInfoProvider);
    }
}
