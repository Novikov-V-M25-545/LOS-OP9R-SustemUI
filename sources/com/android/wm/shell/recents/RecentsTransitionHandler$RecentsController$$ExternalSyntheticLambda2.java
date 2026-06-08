package com.android.wm.shell.recents;

import android.os.IBinder;
import android.util.Slog;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ RemoteAnimationTarget[] f$1;
    public /* synthetic */ WindowAnimationState[] f$2;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        RecentsTransitionHandler.RecentsController recentsController = this.f$0;
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.f$1;
        WindowAnimationState[] windowAnimationStateArr = this.f$2;
        int i = RecentsTransitionHandler.RecentsController.$r8$clinit;
        recentsController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 7080950910277792428L, 1, Long.valueOf(recentsController.mInstanceId));
        }
        if (recentsController.mTakeoverHandler == null) {
            Slog.e("RecentsTransitionHandler", "Tried to hand off an animation without a valid takeover handler.");
            return;
        }
        if (remoteAnimationTargetArr.length != windowAnimationStateArr.length) {
            Slog.e("RecentsTransitionHandler", "Tried to hand off an animation, but the number of targets (" + remoteAnimationTargetArr.length + ") doesn't match the number of states (" + windowAnimationStateArr.length + ")");
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 8368627614333417427L, 21, Long.valueOf(recentsController.mInstanceId), Long.valueOf(windowAnimationStateArr.length), Long.valueOf(recentsController.mInfo.getChanges().size()));
        }
        int size = recentsController.mInfo.getChanges().size();
        WindowAnimationState[] windowAnimationStateArr2 = new WindowAnimationState[size];
        for (int i2 = 0; i2 < remoteAnimationTargetArr.length; i2++) {
            windowAnimationStateArr2[size - remoteAnimationTargetArr[i2].prefixOrderIndex] = windowAnimationStateArr[i2];
        }
        Transitions.TransitionFinishCallback transitionFinishCallback = recentsController.mFinishCB;
        recentsController.mFinishCB = null;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 5597521808764776610L, 5, Long.valueOf(recentsController.mInstanceId), Long.valueOf(size));
        }
        Transitions.TransitionHandler transitionHandler = recentsController.mTakeoverHandler;
        IBinder iBinder = recentsController.mTransition;
        TransitionInfo transitionInfo = recentsController.mInfo;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8 recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8 = new RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8();
        recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8.f$0 = recentsController;
        recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        transitionHandler.takeOverAnimation(iBinder, transitionInfo, transaction, recentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8, windowAnimationStateArr2);
    }
}
