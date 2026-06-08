package com.android.systemui.navigationbar.gestural.domain;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TaskMatcher {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TopActivityComponent implements TaskMatcher {
        public ComponentName component;

        @Override // com.android.systemui.navigationbar.gestural.domain.TaskMatcher
        public final boolean matches(TaskInfo taskInfo) {
            return Intrinsics.areEqual(this.component, taskInfo.topActivity);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TopActivityType implements TaskMatcher {
        @Override // com.android.systemui.navigationbar.gestural.domain.TaskMatcher
        public final boolean matches(TaskInfo taskInfo) {
            return taskInfo.topActivity != null && taskInfo.topActivityType == 5;
        }
    }

    boolean matches(TaskInfo taskInfo);
}
