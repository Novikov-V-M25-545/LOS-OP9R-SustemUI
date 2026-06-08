package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxLifecycleEvent {
    public final WindowContainerToken containerToken;
    public final int displayId;
    public final boolean isBubble;
    public final boolean isTranslucent;
    public final Rect letterboxBounds;
    public final boolean supportsInput;
    public final Rect taskBounds;
    public final int taskId;
    public final SurfaceControl taskLeash;
    public final LetterboxLifecycleEventType type;

    public LetterboxLifecycleEvent(LetterboxLifecycleEventType letterboxLifecycleEventType, int i, int i2, Rect rect, Rect rect2, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, boolean z, boolean z2, boolean z3) {
        this.type = letterboxLifecycleEventType;
        this.taskId = i;
        this.displayId = i2;
        this.taskBounds = rect;
        this.letterboxBounds = rect2;
        this.containerToken = windowContainerToken;
        this.taskLeash = surfaceControl;
        this.isBubble = z;
        this.isTranslucent = z2;
        this.supportsInput = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxLifecycleEvent)) {
            return false;
        }
        LetterboxLifecycleEvent letterboxLifecycleEvent = (LetterboxLifecycleEvent) obj;
        return this.type == letterboxLifecycleEvent.type && this.taskId == letterboxLifecycleEvent.taskId && this.displayId == letterboxLifecycleEvent.displayId && Intrinsics.areEqual(this.taskBounds, letterboxLifecycleEvent.taskBounds) && Intrinsics.areEqual(this.letterboxBounds, letterboxLifecycleEvent.letterboxBounds) && Intrinsics.areEqual(this.containerToken, letterboxLifecycleEvent.containerToken) && Intrinsics.areEqual(this.taskLeash, letterboxLifecycleEvent.taskLeash) && this.isBubble == letterboxLifecycleEvent.isBubble && this.isTranslucent == letterboxLifecycleEvent.isTranslucent && this.supportsInput == letterboxLifecycleEvent.supportsInput;
    }

    public final int hashCode() {
        int iHashCode = (this.taskBounds.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, this.type.hashCode() * 31, 31), 31)) * 31;
        Rect rect = this.letterboxBounds;
        int iHashCode2 = (iHashCode + (rect == null ? 0 : rect.hashCode())) * 31;
        WindowContainerToken windowContainerToken = this.containerToken;
        int iHashCode3 = (iHashCode2 + (windowContainerToken == null ? 0 : windowContainerToken.hashCode())) * 31;
        SurfaceControl surfaceControl = this.taskLeash;
        return Boolean.hashCode(this.supportsInput) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode3 + (surfaceControl != null ? surfaceControl.hashCode() : 0)) * 31, 31, this.isBubble), 31, this.isTranslucent);
    }

    public final String toString() {
        Rect rect = this.taskBounds;
        Rect rect2 = this.letterboxBounds;
        WindowContainerToken windowContainerToken = this.containerToken;
        SurfaceControl surfaceControl = this.taskLeash;
        StringBuilder sb = new StringBuilder("LetterboxLifecycleEvent(type=");
        sb.append(this.type);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", displayId=");
        sb.append(this.displayId);
        sb.append(", taskBounds=");
        sb.append(rect);
        sb.append(", letterboxBounds=");
        sb.append(rect2);
        sb.append(", containerToken=");
        sb.append(windowContainerToken);
        sb.append(", taskLeash=");
        sb.append(surfaceControl);
        sb.append(", isBubble=");
        sb.append(this.isBubble);
        sb.append(", isTranslucent=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", supportsInput=", ")", sb, this.isTranslucent, this.supportsInput);
    }
}
