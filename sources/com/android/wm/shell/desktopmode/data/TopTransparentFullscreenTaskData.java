package com.android.wm.shell.desktopmode.data;

import android.window.WindowContainerToken;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TopTransparentFullscreenTaskData {
    public int taskId;
    public WindowContainerToken token;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopTransparentFullscreenTaskData)) {
            return false;
        }
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = (TopTransparentFullscreenTaskData) obj;
        return this.taskId == topTransparentFullscreenTaskData.taskId && Intrinsics.areEqual(this.token, topTransparentFullscreenTaskData.token);
    }

    public final int hashCode() {
        return this.token.hashCode() + (Integer.hashCode(this.taskId) * 31);
    }

    public final String toString() {
        return "TopTransparentFullscreenTaskData(taskId=" + this.taskId + ", token=" + this.token + ")";
    }
}
