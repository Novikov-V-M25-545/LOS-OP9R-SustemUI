package com.android.wm.shell.compatui.letterbox.state;

import android.content.res.Configuration;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxTaskInfoState {
    public Configuration configuration;
    public SurfaceControl containerLeash;
    public WindowContainerToken containerToken;
    public int parentTaskId;
    public int taskId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxTaskInfoState)) {
            return false;
        }
        LetterboxTaskInfoState letterboxTaskInfoState = (LetterboxTaskInfoState) obj;
        return Intrinsics.areEqual(this.containerToken, letterboxTaskInfoState.containerToken) && Intrinsics.areEqual(this.containerLeash, letterboxTaskInfoState.containerLeash) && this.taskId == letterboxTaskInfoState.taskId && this.parentTaskId == letterboxTaskInfoState.parentTaskId && Intrinsics.areEqual(this.configuration, letterboxTaskInfoState.configuration);
    }

    public final int hashCode() {
        WindowContainerToken windowContainerToken = this.containerToken;
        return this.configuration.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.parentTaskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, (this.containerLeash.hashCode() + ((windowContainerToken == null ? 0 : windowContainerToken.hashCode()) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        WindowContainerToken windowContainerToken = this.containerToken;
        SurfaceControl surfaceControl = this.containerLeash;
        int i = this.taskId;
        int i2 = this.parentTaskId;
        Configuration configuration = this.configuration;
        StringBuilder sb = new StringBuilder("LetterboxTaskInfoState(containerToken=");
        sb.append(windowContainerToken);
        sb.append(", containerLeash=");
        sb.append(surfaceControl);
        sb.append(", taskId=");
        ViewPager$$ExternalSyntheticOutline0.m(sb, i, ", parentTaskId=", i2, ", configuration=");
        sb.append(configuration);
        sb.append(")");
        return sb.toString();
    }
}
