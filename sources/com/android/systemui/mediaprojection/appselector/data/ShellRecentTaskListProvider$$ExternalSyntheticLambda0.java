package com.android.systemui.mediaprojection.appselector.data;

import com.android.wm.shell.recents.RecentTasks;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellRecentTaskListProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ShellRecentTaskListProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return (RecentTasks) this.f$0.recentTasks.orElse(null);
    }
}
