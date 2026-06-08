package com.android.wm.shell.pip2.phone;

import android.app.TaskInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.Preconditions;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipTransitionState {
    public List mCallbacks;
    public boolean mInFixedRotation;
    public boolean mInSwipePipToHomeTransition;
    public boolean mIsDisplayChangeScheduled;
    public Handler mMainHandler;
    public Runnable mOnIdlePipTransitionStateRunnable;
    public SurfaceControl mPinnedTaskLeash;
    public TaskInfo mPipCandidateTaskInfo;
    public PipDesktopState mPipDesktopState;
    public TaskInfo mPipTaskInfo;
    public int mState;
    public Rect mSwipePipToHomeAppBounds;
    public SurfaceControl mSwipePipToHomeOverlay;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PipTransitionStateChangedListener {
        void onPipTransitionStateChanged(int i, int i2, Bundle bundle);
    }

    public static String stateToString(int i) {
        switch (i) {
            case 0:
                return "undefined";
            case 1:
                return "swiping_to_pip";
            case 2:
                return "scheduled_enter_pip";
            case 3:
                return "entering-pip";
            case 4:
                return "entered-pip";
            case 5:
                return "scheduled_bounds_change";
            case 6:
                return "changing-bounds";
            case 7:
                return "changed-bounds";
            case 8:
                return "exiting-pip";
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return "exited-pip";
            default:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "custom-state(", ")");
        }
    }

    public final void addPipTransitionStateChangedListener(PipTransitionStateChangedListener pipTransitionStateChangedListener) {
        if (this.mCallbacks.contains(pipTransitionStateChangedListener)) {
            return;
        }
        this.mCallbacks.add(pipTransitionStateChangedListener);
    }

    public Runnable getOnIdlePipTransitionStateRunnable() {
        return this.mOnIdlePipTransitionStateRunnable;
    }

    public final WindowContainerToken getPipTaskToken() {
        TaskInfo taskInfo = this.mPipTaskInfo;
        if (taskInfo != null) {
            return taskInfo.getToken();
        }
        return null;
    }

    public final boolean isInPip() {
        int i = this.mState;
        return i > 3 && i < 8;
    }

    public final boolean isPipStateIdle() {
        int i = this.mState;
        return ((i != 4 && i != 7) || this.mInFixedRotation || this.mIsDisplayChangeScheduled) ? false : true;
    }

    public final void maybeRunOnIdlePipTransitionStateCallback() {
        Handler handler = this.mMainHandler;
        if (this.mOnIdlePipTransitionStateRunnable == null || !isPipStateIdle()) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(PipTransitionState.class.hashCode());
        messageObtainMessage.setCallback(this.mOnIdlePipTransitionStateRunnable);
        handler.sendMessage(messageObtainMessage);
        this.mOnIdlePipTransitionStateRunnable = null;
    }

    public final void setOnIdlePipTransitionStateRunnable(Runnable runnable) {
        this.mMainHandler.removeMessages(PipTransitionState.class.hashCode());
        this.mOnIdlePipTransitionStateRunnable = runnable;
        maybeRunOnIdlePipTransitionStateCallback();
    }

    public final void setState(int i, Bundle bundle) {
        if (i == 3 || i == 1 || i == 5 || i == 6) {
            Preconditions.checkArgument((bundle == null || bundle.isEmpty()) ? false : true, "No extra bundle for " + stateToString(i) + " state.");
        }
        if (!shouldTransitionToState(i)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1666289151864521045L, 0, "PipTransitionState", stateToString(i), String.valueOf(this));
                return;
            }
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4245566374450744781L, 0, "PipTransitionState", stateToString(this.mState), stateToString(i));
        }
        int i2 = this.mState;
        if (i2 != i) {
            this.mState = i;
            List list = this.mCallbacks;
            PipTransitionState$$ExternalSyntheticLambda0 pipTransitionState$$ExternalSyntheticLambda0 = new PipTransitionState$$ExternalSyntheticLambda0();
            pipTransitionState$$ExternalSyntheticLambda0.f$0 = i2;
            pipTransitionState$$ExternalSyntheticLambda0.f$1 = i;
            pipTransitionState$$ExternalSyntheticLambda0.f$2 = bundle;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(pipTransitionState$$ExternalSyntheticLambda0);
        }
        maybeRunOnIdlePipTransitionStateCallback();
    }

    public boolean shouldTransitionToState(int i) {
        if (i == 2) {
            return !(isInPip() || this.mState == 3) || isPipStateIdle();
        }
        if (i != 5) {
            return true;
        }
        if (isPipStateIdle()) {
            PipDesktopState pipDesktopState = this.mPipDesktopState;
            if (!pipDesktopState.isDesktopWindowingPipEnabled() || !((DragToDesktopTransitionHandler) pipDesktopState.dragToDesktopTransitionHandlerOptional.get()).getInProgress$1()) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String strStateToString = stateToString(this.mState);
        boolean z = this.mInSwipePipToHomeTransition;
        return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("PipTransitionState(mState=", strStateToString, ", mInSwipePipToHomeTransition=", z, ", mIsDisplayChangeScheduled="), this.mIsDisplayChangeScheduled, ", mInFixedRotation=", this.mInFixedRotation);
    }
}
