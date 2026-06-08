package com.android.wm.shell.transition;

import android.app.PendingIntent;
import android.os.IBinder;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.core.util.SparseArrayKt;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ExitReason;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultMixedHandler implements MixedTransitionHandler, Transitions.TransitionHandler {
    public ArrayList mActiveTransitions;
    public ActivityEmbeddingController mActivityEmbeddingController;
    public BubbleTransitions mBubbleTransitions;
    public DesktopTasksController mDesktopTasksController;
    public KeyguardTransitionHandler mKeyguardHandler;
    public PipTransitionController mPipHandler;
    public Transitions mPlayer;
    public RecentsTransitionHandler mRecentsHandler;
    public StageCoordinator mSplitHandler;
    public UnfoldTransitionHandler mUnfoldHandler;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class MixedTransition {
        public boolean mHasRequestToRemote;
        public final KeyguardTransitionHandler mKeyguardHandler;
        public final DefaultMixedHandler mMixedHandler;
        public final PipTransitionController mPipHandler;
        public final Transitions mPlayer;
        public final StageCoordinator mSplitHandler;
        public final IBinder mTransition;
        public final int mType;
        public int mAnimType = 0;
        public Transitions.TransitionHandler mLeftoversHandler = null;
        public TransitionInfo mInfo = null;
        public WindowContainerTransaction mFinishWCT = null;
        public SurfaceControl.Transaction mFinishT = null;
        public Transitions.TransitionFinishCallback mFinishCB = null;
        public int mInFlightSubAnimations = 0;

        public MixedTransition(int i, IBinder iBinder, Transitions transitions, DefaultMixedHandler defaultMixedHandler, PipTransitionController pipTransitionController, StageCoordinator stageCoordinator, KeyguardTransitionHandler keyguardTransitionHandler) {
            this.mType = i;
            this.mTransition = iBinder;
            this.mPlayer = transitions;
            this.mMixedHandler = defaultMixedHandler;
            this.mPipHandler = pipTransitionController;
            this.mSplitHandler = stageCoordinator;
            this.mKeyguardHandler = keyguardTransitionHandler;
        }

        public final void joinFinishArgs(WindowContainerTransaction windowContainerTransaction) {
            if (windowContainerTransaction != null) {
                WindowContainerTransaction windowContainerTransaction2 = this.mFinishWCT;
                if (windowContainerTransaction2 == null) {
                    this.mFinishWCT = windowContainerTransaction;
                } else {
                    windowContainerTransaction2.merge(windowContainerTransaction, true);
                }
            }
        }

        public abstract void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback);

        public abstract void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction);

        public abstract boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback);

        public final boolean startSubAnimation(Transitions.TransitionHandler transitionHandler, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            int i = 1;
            if (this.mInfo != null && ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2342603963533375943L, 5, Long.valueOf(r0.getDebugId()), Long.valueOf(transitionInfo.getDebugId()));
            }
            this.mInFlightSubAnimations++;
            IBinder iBinder = this.mTransition;
            DefaultMixedHandler$$ExternalSyntheticLambda5 defaultMixedHandler$$ExternalSyntheticLambda5 = new DefaultMixedHandler$$ExternalSyntheticLambda5(i);
            defaultMixedHandler$$ExternalSyntheticLambda5.f$0 = this;
            defaultMixedHandler$$ExternalSyntheticLambda5.f$1 = transitionInfo;
            VarHandle.storeStoreFence();
            if (transitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda5)) {
                return true;
            }
            this.mInFlightSubAnimations--;
            return false;
        }
    }

    public static TransitionInfo subCopy(TransitionInfo transitionInfo, int i, boolean z) {
        TransitionInfo transitionInfo2 = new TransitionInfo(i, z ? transitionInfo.getFlags() : 0);
        transitionInfo2.setTrack(transitionInfo.getTrack());
        transitionInfo2.setDebugId(transitionInfo.getDebugId());
        if (z) {
            for (int i2 = 0; i2 < transitionInfo.getChanges().size(); i2++) {
                transitionInfo2.getChanges().add((TransitionInfo.Change) transitionInfo.getChanges().get(i2));
            }
        }
        for (int i3 = 0; i3 < transitionInfo.getRootCount(); i3++) {
            transitionInfo2.addRoot(transitionInfo.getRoot(i3));
        }
        return transitionInfo2;
    }

    public final DefaultMixedTransition createDefaultMixedTransition(IBinder iBinder, int i) {
        Transitions transitions = this.mPlayer;
        PipTransitionController pipTransitionController = this.mPipHandler;
        StageCoordinator stageCoordinator = this.mSplitHandler;
        KeyguardTransitionHandler keyguardTransitionHandler = this.mKeyguardHandler;
        UnfoldTransitionHandler unfoldTransitionHandler = this.mUnfoldHandler;
        ActivityEmbeddingController activityEmbeddingController = this.mActivityEmbeddingController;
        DesktopTasksController desktopTasksController = this.mDesktopTasksController;
        BubbleTransitions bubbleTransitions = this.mBubbleTransitions;
        DefaultMixedTransition defaultMixedTransition = new DefaultMixedTransition(i, iBinder, transitions, this, pipTransitionController, stageCoordinator, keyguardTransitionHandler);
        defaultMixedTransition.mUnfoldHandler = unfoldTransitionHandler;
        defaultMixedTransition.mActivityEmbeddingController = activityEmbeddingController;
        defaultMixedTransition.mDesktopTasksController = desktopTasksController;
        defaultMixedTransition.mBubbleTransitions = bubbleTransitions;
        if (i != 8) {
            VarHandle.storeStoreFence();
            return defaultMixedTransition;
        }
        defaultMixedTransition.mLeftoversHandler = unfoldTransitionHandler;
        VarHandle.storeStoreFence();
        return defaultMixedTransition;
    }

    public final RecentsMixedTransition createRecentsMixedTransition(IBinder iBinder, int i, int i2) {
        Integer activeDeskId;
        Transitions transitions = this.mPlayer;
        PipTransitionController pipTransitionController = this.mPipHandler;
        StageCoordinator stageCoordinator = this.mSplitHandler;
        KeyguardTransitionHandler keyguardTransitionHandler = this.mKeyguardHandler;
        RecentsTransitionHandler recentsTransitionHandler = this.mRecentsHandler;
        DesktopTasksController desktopTasksController = this.mDesktopTasksController;
        RecentsMixedTransition recentsMixedTransition = new RecentsMixedTransition(i, iBinder, transitions, this, pipTransitionController, stageCoordinator, keyguardTransitionHandler);
        recentsMixedTransition.mRecentsHandler = recentsTransitionHandler;
        recentsMixedTransition.mDesktopTasksController = desktopTasksController;
        recentsMixedTransition.mLeftoversHandler = recentsTransitionHandler;
        if (i == 7) {
            activeDeskId = desktopTasksController.userRepositories.getProfile(desktopTasksController.shellController.mUserId).getActiveDeskId(i2);
        } else {
            activeDeskId = null;
        }
        recentsMixedTransition.mActiveDeskIdOnStart = activeDeskId;
        VarHandle.storeStoreFence();
        return recentsMixedTransition;
    }

    public final void handleFinishRecents(boolean z, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        Function1 function1PerformDesktopExitCleanUp$default;
        if (this.mRecentsHandler != null) {
            for (int size = this.mActiveTransitions.size() - 1; size >= 0; size--) {
                MixedTransition mixedTransition = (MixedTransition) this.mActiveTransitions.get(size);
                int i = mixedTransition.mType;
                if (i == 4) {
                    RecentsMixedTransition recentsMixedTransition = (RecentsMixedTransition) mixedTransition;
                    if (recentsMixedTransition.mAnimType != 2) {
                        recentsMixedTransition.mSplitHandler.onRecentsInSplitAnimationFinishing(z, windowContainerTransaction, transaction);
                    }
                } else if (i == 7) {
                    RecentsMixedTransition recentsMixedTransition2 = (RecentsMixedTransition) mixedTransition;
                    DesktopTasksController desktopTasksController = recentsMixedTransition2.mDesktopTasksController;
                    IBinder iBinder = recentsMixedTransition2.mTransition;
                    Integer num = recentsMixedTransition2.mActiveDeskIdOnStart;
                    int i2 = desktopTasksController.shellController.mUserId;
                    if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        DesktopTasksController.logV$4("onRecentsInDesktopAnimationFinishing returnToApp=%b activeDeskIdOnRecentsStart=%d", Boolean.valueOf(z), num);
                        if (z) {
                            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = desktopTasksController.snapEventHandler;
                            if (desktopModeWindowDecorViewModel == null) {
                                desktopModeWindowDecorViewModel = null;
                            }
                            DesktopTilingDecorViewModel desktopTilingDecorViewModel = desktopModeWindowDecorViewModel.mDesktopTilingDecorViewModel;
                            SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
                            if (sparseArray != null) {
                                SparseArrayKt.AnonymousClass1 anonymousClass1ValueIterator = SparseArrayKt.valueIterator(sparseArray);
                                while (anonymousClass1ValueIterator.hasNext()) {
                                    DesktopTilingWindowDecoration desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) anonymousClass1ValueIterator.next();
                                    DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = desktopTilingWindowDecoration.desktopTilingDividerWindowManager;
                                    if (desktopTilingDividerWindowManager != null) {
                                        desktopTilingDividerWindowManager.showDividerBar(desktopTilingWindowDecoration.hiddenByOverviewAnimation);
                                    }
                                    desktopTilingWindowDecoration.hiddenByOverviewAnimation = false;
                                }
                            }
                        } else {
                            DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i2);
                            if (num != null && profile.isDeskActive(num.intValue()) && (function1PerformDesktopExitCleanUp$default = DesktopTasksController.performDesktopExitCleanUp$default(desktopTasksController, windowContainerTransaction, num, 0, i2, true, null, false, DesktopModeEventLogger$Companion$ExitReason.RETURN_HOME_OR_OVERVIEW, 64)) != null) {
                                function1PerformDesktopExitCleanUp$default.invoke(iBinder);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (r1.mSideStage.mChildrenTaskInfo.size() == 0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0188  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.window.WindowContainerTransaction handleRequest(android.os.IBinder r13, android.window.TransitionRequestInfo r14) {
        /*
            Method dump skipped, instruction units count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.DefaultMixedHandler.handleRequest(android.os.IBinder, android.window.TransitionRequestInfo):android.window.WindowContainerTransaction");
    }

    public final boolean isIntentInPip(PendingIntent pendingIntent) {
        PipTransitionController pipTransitionController = this.mPipHandler;
        if (pipTransitionController != null) {
            return pipTransitionController.isPackageActiveInPip(ComponentUtils.getPackageName(pendingIntent.getIntent()));
        }
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        IBinder iBinder3;
        TransitionInfo transitionInfo2;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        IBinder iBinder4;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        int i = 0;
        while (i < this.mActiveTransitions.size()) {
            if (((MixedTransition) this.mActiveTransitions.get(i)).mTransition != iBinder2) {
                iBinder3 = iBinder;
                transitionInfo2 = transitionInfo;
                transaction3 = transaction;
                transaction4 = transaction2;
                iBinder4 = iBinder2;
                transitionFinishCallback2 = transitionFinishCallback;
            } else {
                MixedTransition mixedTransition = (MixedTransition) this.mActiveTransitions.get(i);
                if (mixedTransition.mInFlightSubAnimations <= 0) {
                    return;
                }
                iBinder3 = iBinder;
                transitionInfo2 = transitionInfo;
                transaction3 = transaction;
                transaction4 = transaction2;
                iBinder4 = iBinder2;
                transitionFinishCallback2 = transitionFinishCallback;
                mixedTransition.mergeAnimation(iBinder3, transitionInfo2, transaction3, transaction4, iBinder4, transitionFinishCallback2);
            }
            i++;
            iBinder = iBinder3;
            transitionInfo = transitionInfo2;
            transaction = transaction3;
            transaction2 = transaction4;
            iBinder2 = iBinder4;
            transitionFinishCallback = transitionFinishCallback2;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        MixedTransition mixedTransition;
        int size = this.mActiveTransitions.size() - 1;
        while (true) {
            if (size < 0) {
                mixedTransition = null;
                break;
            } else {
                if (((MixedTransition) this.mActiveTransitions.get(size)).mTransition == iBinder) {
                    mixedTransition = (MixedTransition) this.mActiveTransitions.remove(size);
                    break;
                }
                size--;
            }
        }
        if (mixedTransition != null) {
            mixedTransition.onTransitionConsumed(iBinder, z, transaction);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        MixedTransition mixedTransition;
        int i = 1;
        int size = this.mActiveTransitions.size() - 1;
        while (true) {
            if (size < 0) {
                mixedTransition = null;
                break;
            }
            if (((MixedTransition) this.mActiveTransitions.get(size)).mTransition == iBinder) {
                mixedTransition = (MixedTransition) this.mActiveTransitions.get(size);
                break;
            }
            size--;
        }
        if (KeyguardTransitionHandler.handles(transitionInfo)) {
            if (mixedTransition == null || mixedTransition.mType == 5) {
                PipTransitionController pipTransitionController = this.mPipHandler;
                if (pipTransitionController != null) {
                    pipTransitionController.syncPipSurfaceState(transitionInfo, transaction, transaction2);
                }
            } else {
                DefaultMixedTransition defaultMixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(iBinder, 5);
                this.mActiveTransitions.add(defaultMixedTransitionCreateDefaultMixedTransition);
                DefaultMixedHandler$$ExternalSyntheticLambda4 defaultMixedHandler$$ExternalSyntheticLambda4 = new DefaultMixedHandler$$ExternalSyntheticLambda4(i);
                defaultMixedHandler$$ExternalSyntheticLambda4.f$0 = this;
                defaultMixedHandler$$ExternalSyntheticLambda4.f$1 = defaultMixedTransitionCreateDefaultMixedTransition;
                defaultMixedHandler$$ExternalSyntheticLambda4.f$2 = transitionFinishCallback;
                VarHandle.storeStoreFence();
                KeyguardTransitionHandler keyguardTransitionHandler = this.mKeyguardHandler;
                PipTransitionController pipTransitionController2 = this.mPipHandler;
                if (defaultMixedTransitionCreateDefaultMixedTransition.mFinishT == null) {
                    defaultMixedTransitionCreateDefaultMixedTransition.mFinishT = transaction2;
                    defaultMixedTransitionCreateDefaultMixedTransition.mFinishCB = defaultMixedHandler$$ExternalSyntheticLambda4;
                }
                if (pipTransitionController2 != null) {
                    pipTransitionController2.syncPipSurfaceState(transitionInfo, transaction, transaction2);
                }
                if (defaultMixedTransitionCreateDefaultMixedTransition.startSubAnimation(keyguardTransitionHandler, transitionInfo, transaction, transaction2)) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                        ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2769322071729320114L, 0, null);
                    }
                    this.mActiveTransitions.remove(mixedTransition);
                    mixedTransition.onTransitionConsumed(iBinder, false, null);
                    return true;
                }
                this.mActiveTransitions.remove(defaultMixedTransitionCreateDefaultMixedTransition);
            }
        }
        if (mixedTransition == null) {
            return false;
        }
        DefaultMixedHandler$$ExternalSyntheticLambda4 defaultMixedHandler$$ExternalSyntheticLambda42 = new DefaultMixedHandler$$ExternalSyntheticLambda4(4);
        defaultMixedHandler$$ExternalSyntheticLambda42.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda42.f$1 = mixedTransition;
        defaultMixedHandler$$ExternalSyntheticLambda42.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        boolean zStartAnimation = mixedTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda42);
        if (!zStartAnimation) {
            this.mActiveTransitions.remove(mixedTransition);
        }
        return zStartAnimation;
    }
}
