package com.android.wm.shell.windowdecor;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.view.WindowInsets;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorationInsets {
    public final AppBoundsExclusion appBoundsExclusion;
    public final List boundingRects;
    public final int flags;
    public final WindowDecorationInsets$Frame$Relative frame;
    public final Binder owner;
    public final boolean shouldAddCaptionInset;
    public final WindowContainerToken token;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppBoundsExclusion {
        public Rect taskFrame;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AppBoundsExclusion) && Intrinsics.areEqual(this.taskFrame, ((AppBoundsExclusion) obj).taskFrame);
        }

        public final int hashCode() {
            return this.taskFrame.hashCode();
        }

        public final String toString() {
            return "AppBoundsExclusion(taskFrame=" + this.taskFrame + ")";
        }
    }

    public WindowDecorationInsets(WindowContainerToken windowContainerToken, Binder binder, Rect rect, Rect rect2, List list, int i, boolean z, boolean z2) {
        AppBoundsExclusion appBoundsExclusion;
        int iHeight = rect.height();
        WindowDecorationInsets$Frame$Relative windowDecorationInsets$Frame$Relative = new WindowDecorationInsets$Frame$Relative();
        windowDecorationInsets$Frame$Relative.height = iHeight;
        VarHandle.storeStoreFence();
        if (!z2) {
            appBoundsExclusion = null;
        } else {
            if (rect2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            appBoundsExclusion = new AppBoundsExclusion();
            appBoundsExclusion.taskFrame = rect2;
            VarHandle.storeStoreFence();
        }
        this.token = windowContainerToken;
        this.owner = binder;
        this.frame = windowDecorationInsets$Frame$Relative;
        this.boundingRects = list;
        this.flags = i;
        this.shouldAddCaptionInset = z;
        this.appBoundsExclusion = appBoundsExclusion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowDecorationInsets)) {
            return false;
        }
        WindowDecorationInsets windowDecorationInsets = (WindowDecorationInsets) obj;
        return Intrinsics.areEqual(this.token, windowDecorationInsets.token) && Intrinsics.areEqual(this.owner, windowDecorationInsets.owner) && Intrinsics.areEqual(this.frame, windowDecorationInsets.frame) && Intrinsics.areEqual(this.boundingRects, windowDecorationInsets.boundingRects) && this.flags == windowDecorationInsets.flags && this.shouldAddCaptionInset == windowDecorationInsets.shouldAddCaptionInset && Intrinsics.areEqual(this.appBoundsExclusion, windowDecorationInsets.appBoundsExclusion);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.flags, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.boundingRects, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.frame.height, (this.owner.hashCode() + (this.token.hashCode() * 31)) * 31, 31), 31), 31), 31, this.shouldAddCaptionInset);
        AppBoundsExclusion appBoundsExclusion = this.appBoundsExclusion;
        return iM + (appBoundsExclusion == null ? 0 : appBoundsExclusion.taskFrame.hashCode());
    }

    public final void remove(WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.removeInsetsSource(this.token, this.owner, 0, WindowInsets.Type.captionBar());
        windowContainerTransaction.removeInsetsSource(this.token, this.owner, 0, WindowInsets.Type.mandatorySystemGestures());
        if (this.appBoundsExclusion != null) {
            windowContainerTransaction.setAppBounds(this.token, new Rect());
        }
    }

    public final String toString() {
        return "WindowDecorationInsets(token=" + this.token + ", owner=" + this.owner + ", frame=" + this.frame + ", boundingRects=" + this.boundingRects + ", flags=" + this.flags + ", shouldAddCaptionInset=" + this.shouldAddCaptionInset + ", appBoundsExclusion=" + this.appBoundsExclusion + ")";
    }

    public final void update(WindowContainerTransaction windowContainerTransaction) {
        if (this.shouldAddCaptionInset) {
            WindowContainerToken windowContainerToken = this.token;
            List list = this.boundingRects;
            WindowDecorationInsets$Frame$Relative windowDecorationInsets$Frame$Relative = this.frame;
            AppBoundsExclusion appBoundsExclusion = this.appBoundsExclusion;
            Object[] objArr = {windowContainerToken, windowDecorationInsets$Frame$Relative, list, appBoundsExclusion};
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "WindowDecorationInsets", objArr);
            ProtoLog.d(shellProtoLogGroup, "%s: update insets for wc=%s with frame=%s, rects=%s, appBoundsExclusion=%s", spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
            Rect[] rectArr = this.boundingRects.isEmpty() ? null : (Rect[]) this.boundingRects.toArray(new Rect[0]);
            if (windowDecorationInsets$Frame$Relative == null) {
                throw new NoWhenBranchMatchedException();
            }
            int i = windowDecorationInsets$Frame$Relative.height;
            Insets insetsOf = Insets.of(0, i, 0, 0);
            windowContainerTransaction.addInsetsSource(this.token, this.owner, 0, WindowInsets.Type.captionBar(), insetsOf, rectArr, this.flags);
            windowContainerTransaction.addInsetsSource(this.token, this.owner, 0, WindowInsets.Type.mandatorySystemGestures(), insetsOf, rectArr, 0);
            if (appBoundsExclusion != null) {
                Rect rect = new Rect(appBoundsExclusion.taskFrame);
                rect.top = i + rect.top;
                windowContainerTransaction.setAppBounds(this.token, rect);
            }
        }
    }
}
