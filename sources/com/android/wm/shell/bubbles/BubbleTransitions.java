package com.android.wm.shell.bubbles;

import android.animation.AnimatorSet;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.UserHandle;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.View;
import android.window.TaskAppearedInfo;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.ValueAnimator;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl;
import com.android.wm.shell.bubbles.appinfo.PackageManagerBubbleAppInfoProvider;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewTaskController;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.DefaultMixedTransition$$ExternalSyntheticLambda4;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleTransitions {
    public final PackageManagerBubbleAppInfoProvider mAppInfoProvider;
    public BubbleController mBubbleController;
    public final BubbleData mBubbleData;
    public final Context mContext;
    public final ShellExecutor mMainExecutor;
    public final TaskViewRepository mRepository;
    public final ShellTaskOrganizer mTaskOrganizer;
    public final TaskViewTransitions mTaskViewTransitions;
    public final Transitions mTransitions;
    final Map mPendingEnterTransitions = new HashMap();
    final Map mEnterTransitions = new HashMap();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransactionProvider {
        SurfaceControl.Transaction get();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionProgress {
        public Bubble mBubble;
        public boolean mInflated;
        public boolean mReadyToExpand;
        public boolean mSurfaceReady;
        public boolean mTransitionReady;

        public final boolean isReadyToAnimate() {
            return this.mTransitionReady && this.mSurfaceReady && this.mInflated;
        }

        public final void onUpdate() {
            if (this.mTransitionReady && this.mReadyToExpand && this.mSurfaceReady && this.mInflated) {
                this.mBubble.setPreparingTransition(null);
            }
        }

        public final void setReadyToExpand() {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8465426916611967587L, 0, null);
            }
            this.mReadyToExpand = true;
            onUpdate();
        }
    }

    public BubbleTransitions(Context context, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, TaskViewRepository taskViewRepository, BubbleData bubbleData, TaskViewTransitions taskViewTransitions, PackageManagerBubbleAppInfoProvider packageManagerBubbleAppInfoProvider) {
        this.mTransitions = transitions;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mRepository = taskViewRepository;
        this.mMainExecutor = transitions.mMainExecutor;
        this.mBubbleData = bubbleData;
        this.mTaskViewTransitions = taskViewTransitions;
        this.mContext = context;
        this.mAppInfoProvider = packageManagerBubbleAppInfoProvider;
    }

    public final TransitionInfo.Change getEnterBubbleTask(TransitionInfo transitionInfo) {
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.getActivityType() == 1 && ((TransitionUtil.isOpeningMode(change.getMode()) || change.getMode() == 6) && this.mBubbleController.shouldBeAppBubble(taskInfo))) {
                return change;
            }
        }
        return null;
    }

    public final Transitions.TransitionHandler getRunningEnterTransition(IBinder iBinder) {
        if (this.mEnterTransitions.containsKey(iBinder)) {
            return (Transitions.TransitionHandler) this.mEnterTransitions.get(iBinder);
        }
        return null;
    }

    public void setBubbleController(BubbleController bubbleController) {
        this.mBubbleController = bubbleController;
    }

    public final void startBubbleToBubbleLaunchOrExistingBubbleConvert(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, DefaultMixedTransition$$ExternalSyntheticLambda4 defaultMixedTransition$$ExternalSyntheticLambda4) {
        Context context;
        BubbleController bubbleController = this.mBubbleController;
        BubbleData bubbleData = bubbleController.mBubbleData;
        Bubble bubbleInStackWithTaskId = bubbleData.getBubbleInStackWithTaskId(runningTaskInfo.taskId);
        if (bubbleInStackWithTaskId != null) {
            bubbleData.setSelectedBubbleAndExpandStack(bubbleInStackWithTaskId);
        } else {
            UserHandle userHandleOf = UserHandle.of(bubbleData.mCurrentUserId);
            Bubble bubbleFindAndRemoveBubbleFromOverflow = bubbleData.findAndRemoveBubbleFromOverflow("key_app_bubble:" + ((TaskInfo) runningTaskInfo).taskId);
            if (bubbleFindAndRemoveBubbleFromOverflow == null) {
                ShellExecutor shellExecutor = bubbleData.mMainExecutor;
                ShellExecutor shellExecutor2 = bubbleData.mBgExecutor;
                String str = "key_app_bubble:" + ((TaskInfo) runningTaskInfo).taskId;
                Bubble bubble = new Bubble();
                bubble.mAppUid = -1;
                bubble.mGroupKey = null;
                bubble.mLocusId = null;
                bubble.mFlags = 0;
                bubble.mUser = userHandleOf;
                bubble.mIcon = null;
                bubble.mType = Bubble.BubbleType.TYPE_APP;
                bubble.mKey = str;
                bubble.mShowBubbleUpdateDot = false;
                bubble.mMainExecutor = shellExecutor;
                bubble.mBgExecutor = shellExecutor2;
                bubble.mTaskId = ((TaskInfo) runningTaskInfo).taskId;
                bubble.mIntent = ((TaskInfo) runningTaskInfo).baseIntent;
                bubble.mDesiredHeight = Integer.MAX_VALUE;
                bubble.mPackageName = ((TaskInfo) runningTaskInfo).baseActivity.getPackageName();
                VarHandle.storeStoreFence();
                bubbleInStackWithTaskId = bubble;
            } else {
                bubbleInStackWithTaskId = bubbleFindAndRemoveBubbleFromOverflow;
            }
        }
        Bubble bubble2 = bubbleInStackWithTaskId;
        BubbleLog.v$default(4, "BubbleController.expandStackAndSelectBubbleForExistingTransition() taskId=%d", new Object[]{Integer.valueOf(runningTaskInfo.taskId)});
        bubble2.mFlags |= 1;
        bubbleController.ensureBubbleViewsAndWindowCreated();
        BubbleTransitions bubbleTransitions = bubbleController.mBubbleTransitions;
        BubbleExpandedViewManager$Companion$fromBubbleController$1 bubbleExpandedViewManager$Companion$fromBubbleController$1 = bubbleController.mExpandedViewManager;
        BubbleController.AnonymousClass1 anonymousClass1 = bubbleController.mBubbleTaskViewFactory;
        BubblePositioner bubblePositioner = bubbleController.mBubblePositioner;
        BubbleStackView bubbleStackView = bubbleController.mStackView;
        BubbleIconFactory bubbleIconFactory = bubbleController.mBubbleIconFactory;
        boolean z = bubbleController.mInflateSynchronously;
        Context context2 = bubbleTransitions.mContext;
        LaunchNewTaskBubbleForExistingTransition launchNewTaskBubbleForExistingTransition = new LaunchNewTaskBubbleForExistingTransition();
        launchNewTaskBubbleForExistingTransition.this$0 = bubbleTransitions;
        launchNewTaskBubbleForExistingTransition.mFinishWct = null;
        launchNewTaskBubbleForExistingTransition.mStartBounds = new Rect();
        launchNewTaskBubbleForExistingTransition.mSnapshot = null;
        launchNewTaskBubbleForExistingTransition.mExpandedViewAnimator = bubbleStackView;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            context = context2;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7222762170270038509L, 0, String.valueOf(bubbleStackView.mIsExpanded));
        } else {
            context = context2;
        }
        launchNewTaskBubbleForExistingTransition.mBubble = bubble2;
        launchNewTaskBubbleForExistingTransition.mTransition = iBinder;
        TransitionProgress transitionProgress = new TransitionProgress();
        transitionProgress.mBubble = bubble2;
        VarHandle.storeStoreFence();
        launchNewTaskBubbleForExistingTransition.mTransitionProgress = transitionProgress;
        bubble2.setInflateSynchronously(z);
        bubble2.setPreparingTransition(launchNewTaskBubbleForExistingTransition);
        BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0 bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0 = new BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0();
        bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0.f$0 = launchNewTaskBubbleForExistingTransition;
        bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0.f$1 = defaultMixedTransition$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        bubble2.inflate(bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0, context, bubbleExpandedViewManager$Companion$fromBubbleController$1, anonymousClass1, bubblePositioner, bubbleStackView, bubbleIconFactory, bubbleTransitions.mAppInfoProvider, false);
        VarHandle.storeStoreFence();
        this.mEnterTransitions.put(iBinder, launchNewTaskBubbleForExistingTransition);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface BubbleTransition {
        default void continueConvert() {
        }

        default void continueExpand() {
        }

        default void surfaceCreated() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class ConvertFromBubble implements Transitions.TransitionHandler, BubbleTransition {
        public final Bubble mBubble;
        public SurfaceControl mRootLeash;
        public final TaskInfo mTaskInfo;
        public SurfaceControl mTaskLeash;
        public IBinder mTransition;
        public final /* synthetic */ BubbleTransitions this$0;

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                this.mTransition = null;
                Bubble bubble = this.mBubble;
                bubble.setPreparingTransition(null);
                TaskViewTaskController taskViewTaskController = bubble.mBubbleTaskView.taskView.mTaskViewTaskController;
                taskViewTaskController.notifyTaskRemovalStarted(taskViewTaskController.mTaskInfo);
                this.mTaskLeash = null;
                this.this$0.mTaskViewTransitions.onExternalDone(iBinder);
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            boolean z;
            TransitionInfo.Change change;
            if (this.mTransition != iBinder) {
                return false;
            }
            Bubble bubble = this.mBubble;
            TaskViewTaskController taskViewTaskController = bubble.mBubbleTaskView.taskView.mTaskViewTaskController;
            BubbleTransitions bubbleTransitions = this.this$0;
            if (taskViewTaskController == null) {
                bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
                return false;
            }
            int i = 0;
            while (true) {
                if (i >= transitionInfo.getChanges().size()) {
                    z = false;
                    change = null;
                    break;
                }
                change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change.getTaskInfo() != null && change.getMode() == 6 && this.mTaskInfo.token.equals(change.getTaskInfo().token)) {
                    bubbleTransitions.mRepository.remove(taskViewTaskController);
                    z = true;
                    break;
                }
                i++;
            }
            if (!z) {
                Slog.w("BubbleTransitions", "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
                taskViewTaskController.setTaskNotFound();
                bubble.setPreparingTransition(null);
                TaskViewTaskController taskViewTaskController2 = bubble.mBubbleTaskView.taskView.mTaskViewTaskController;
                taskViewTaskController2.notifyTaskRemovalStarted(taskViewTaskController2.mTaskInfo);
                this.mTaskLeash = null;
                bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
                return false;
            }
            this.mTaskLeash = change.getLeash();
            this.mRootLeash = transitionInfo.getRoot(0).getLeash();
            View view = bubble.mBubbleBarExpandedView;
            if (view == null) {
                view = bubble.mExpandedView;
            }
            SurfaceControl surfaceControl = view.getViewRootImpl().getSurfaceControl();
            BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 = new BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0();
            bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.f$0 = this;
            bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.f$1 = taskViewTaskController;
            VarHandle.storeStoreFence();
            if (surfaceControl != null) {
                SurfaceControl surfaceControl2 = this.mTaskLeash;
                View view2 = bubble.mBubbleBarExpandedView;
                if (view2 == null) {
                    view2 = bubble.mExpandedView;
                }
                float f = change.getStartAbsBounds().left - transitionInfo.getRoot(0).getOffset().x;
                float f2 = change.getStartAbsBounds().top - transitionInfo.getRoot(0).getOffset().y;
                BubbleBarExpandedView bubbleBarExpandedView = bubble.mBubbleBarExpandedView;
                float f3 = bubbleBarExpandedView != null ? bubbleBarExpandedView.mCurrentCornerRadius : bubble.mExpandedView.mCornerRadius;
                bubbleTransitions.getClass();
                SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
                transaction3.reparent(surfaceControl2, surfaceControl);
                transaction.reparent(surfaceControl2, surfaceControl);
                transaction3.setPosition(surfaceControl2, f, f2);
                transaction.setPosition(surfaceControl2, f, f2);
                transaction3.show(surfaceControl2);
                transaction3.setAlpha(surfaceControl2, 1.0f);
                float elevation = view2.getElevation() * 2.0f;
                transaction3.setShadowRadius(surfaceControl2, elevation);
                transaction3.setCornerRadius(surfaceControl2, f3);
                transaction.setShadowRadius(surfaceControl2, elevation);
                transaction.setCornerRadius(surfaceControl2, f3);
                ShellExecutor shellExecutor = bubbleTransitions.mMainExecutor;
                BubbleTransitions$$ExternalSyntheticLambda0 bubbleTransitions$$ExternalSyntheticLambda0 = new BubbleTransitions$$ExternalSyntheticLambda0();
                bubbleTransitions$$ExternalSyntheticLambda0.f$0 = bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                transaction3.addTransactionCommittedListener(shellExecutor, bubbleTransitions$$ExternalSyntheticLambda0);
                view2.getViewRootImpl().applyTransactionOnDraw(transaction3);
                view2.setVisibility(4);
                View view3 = bubble.mBubbleBarExpandedView;
                if (view3 == null) {
                    view3 = bubble.mExpandedView;
                }
                BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1 bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1 = new BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1();
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1.f$0 = this;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1.f$1 = transitionInfo;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1.f$2 = transaction;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1.f$3 = transaction2;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1.f$4 = transitionFinishCallback;
                VarHandle.storeStoreFence();
                view3.post(bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1);
            } else {
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.run();
                bubbleTransitions.mTransitions.dispatchTransition(this.mTransition, transitionInfo, transaction, transaction2, transitionFinishCallback, null);
            }
            bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
            return true;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class ConvertToBubble implements Transitions.TransitionHandler, BubbleTransition {
        public final TaskInfo mTaskInfo;
        public IBinder mTransition;

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void continueExpand() {
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        public void onInflated(Bubble bubble) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5770126265297978449L, 0, null);
            }
            if (bubble != null) {
                throw new IllegalArgumentException("inflate callback doesn't match bubble");
            }
            new Rect();
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                this.mTransition = null;
                throw null;
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (this.mTransition != iBinder) {
                return false;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -7875362569343519165L, 0, null);
            }
            for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change.getTaskInfo() != null && ((change.getMode() == 6 || change.getMode() == 3) && this.mTaskInfo.token.equals(change.getTaskInfo().token))) {
                    change.getStartAbsBounds();
                    throw null;
                }
            }
            Slog.w("BubbleTransitions", "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
            throw null;
        }

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void surfaceCreated() {
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class DraggedBubbleIconToFullscreen implements Transitions.TransitionHandler, BubbleTransition {
        public final Bubble mBubble;
        public final Point mDropLocation;
        public final TransactionProvider mTransactionProvider;
        public IBinder mTransition;

        /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleTransitions$DraggedBubbleIconToFullscreen$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Animator.AnimatorUpdateListener {
            public /* synthetic */ DraggedBubbleIconToFullscreen this$1;
            public /* synthetic */ SurfaceControl.Transaction val$animT;
            public /* synthetic */ ValueAnimator val$animator;
            public /* synthetic */ SurfaceControl val$taskLeash;

            @Override // androidx.core.animation.Animator.AnimatorUpdateListener
            public final void onAnimationUpdate(Animator animator) {
                float f = this.val$animator.mCurrentFraction;
                Point point = this.this$1.mDropLocation;
                float f2 = 1.0f - f;
                this.val$animT.setPosition(this.val$taskLeash, point.x * f2, point.y * f2);
                this.val$animT.setScale(this.val$taskLeash, f, f);
                this.val$animT.apply();
            }
        }

        /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleTransitions$DraggedBubbleIconToFullscreen$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 extends AnimatorListenerAdapter {
            public /* synthetic */ SurfaceControl.Transaction val$animT;
            public /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;

            @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
            public final void onAnimationEnd$1(Animator animator) {
                this.val$animT.close();
                this.val$finishCallback.onTransitionFinished(null);
            }
        }

        public DraggedBubbleIconToFullscreen(Bubble bubble, Point point, TransactionProvider transactionProvider) {
            this.mBubble = bubble;
            this.mDropLocation = point;
            this.mTransactionProvider = transactionProvider;
            bubble.setPreparingTransition(this);
            WindowContainerToken token = bubble.mBubbleTaskView.taskView.mTaskViewTaskController.mTaskInfo.getToken();
            Binder binder = bubble.mBubbleTaskView.taskView.mTaskViewTaskController.mCaptionInsetsOwner;
            WindowContainerTransaction exitBubbleTransaction = BubbleUtils.getExitBubbleTransaction(token);
            exitBubbleTransaction.reorder(token, true);
            TaskViewTransitions taskViewTransitions = BubbleTransitions.this.mTaskViewTransitions;
            TaskViewTaskController taskViewTaskController = bubble.mBubbleTaskView.taskView.mTaskViewTaskController;
            BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0 bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0 = new BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0();
            bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0.f$0 = this;
            bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0.f$1 = exitBubbleTransaction;
            VarHandle.storeStoreFence();
            taskViewTransitions.enqueueExternal(taskViewTaskController, bubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                this.mTransition = null;
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            TransitionInfo.Change change;
            if (this.mTransition != iBinder) {
                return false;
            }
            Bubble bubble = this.mBubble;
            TaskViewTaskController taskViewTaskController = bubble.mBubbleTaskView.taskView.mTaskViewTaskController;
            BubbleTransitions bubbleTransitions = BubbleTransitions.this;
            if (taskViewTaskController == null) {
                bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
                transitionFinishCallback.onTransitionFinished(null);
                return true;
            }
            WindowContainerToken token = taskViewTaskController.mTaskInfo.getToken();
            int i = 0;
            while (true) {
                if (i >= transitionInfo.getChanges().size()) {
                    change = null;
                    break;
                }
                change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change.getTaskInfo() != null && change.getMode() == 3 && token.equals(change.getTaskInfo().token)) {
                    break;
                }
                i++;
            }
            if (change == null) {
                Slog.w("BubbleTransitions", "Expected a TaskView transition to front but didn't find one, cleaning up the task view");
                taskViewTaskController.setTaskNotFound();
                bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
                transitionFinishCallback.onTransitionFinished(null);
                return true;
            }
            bubbleTransitions.mRepository.remove(taskViewTaskController);
            SurfaceControl leash = change.getLeash();
            Point point = this.mDropLocation;
            transaction.setPosition(leash, point.x, point.y);
            transaction.setScale(leash, 0.0f, 0.0f);
            transaction.apply();
            SurfaceControl.Transaction transaction3 = this.mTransactionProvider.get();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(250L);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            anonymousClass1.val$animator = valueAnimatorOfFloat;
            anonymousClass1.val$animT = transaction3;
            anonymousClass1.val$taskLeash = leash;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.val$animT = transaction3;
            anonymousClass2.val$finishCallback = transitionFinishCallback;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(anonymousClass2);
            valueAnimatorOfFloat.start(false);
            taskViewTaskController.notifyTaskRemovalStarted(bubble.mBubbleTaskView.taskView.mTaskViewTaskController.mTaskInfo);
            bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
            return true;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class FloatingToBarConversion implements Transitions.TransitionHandler, BubbleTransition {
        public final Bubble mBubble;
        public SurfaceControl.Transaction mFinishTransaction;
        public final BubblePositioner mPositioner;
        public SurfaceControl mTaskLeash;
        public final TransactionProvider mTransactionProvider;
        public IBinder mTransition;
        public final Rect mBounds = new Rect();
        public final WindowContainerTransaction mWct = new WindowContainerTransaction();
        public boolean mIsStarted = false;
        public boolean mHasBounds = false;
        public boolean mCanExpand = false;

        public FloatingToBarConversion(Bubble bubble, TransactionProvider transactionProvider, BubblePositioner bubblePositioner) {
            this.mBubble = bubble;
            bubble.setPreparingTransition(this);
            this.mTransactionProvider = transactionProvider;
            this.mPositioner = bubblePositioner;
        }

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void continueConvert() {
            this.mHasBounds = true;
            this.mPositioner.getTaskViewRestBounds(this.mBounds);
            this.mWct.setBounds(this.mBubble.mBubbleTaskView.taskView.mTaskViewTaskController.mTaskInfo.token, this.mBounds);
            if (this.mHasBounds && this.mCanExpand && !this.mIsStarted) {
                startTransition();
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void continueExpand() {
            this.mCanExpand = true;
            if (!this.mHasBounds || this.mIsStarted) {
                return;
            }
            startTransition();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                this.mBubble.setPreparingTransition(null);
                this.mTransition = null;
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            TransitionInfo.Change change;
            if (this.mTransition != iBinder) {
                return false;
            }
            Bubble bubble = this.mBubble;
            TaskViewTaskController taskViewTaskController = bubble.mBubbleTaskView.taskView.mTaskViewTaskController;
            BubbleTransitions bubbleTransitions = BubbleTransitions.this;
            if (taskViewTaskController == null) {
                bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
                transitionFinishCallback.onTransitionFinished(null);
                return true;
            }
            WindowContainerToken token = taskViewTaskController.mTaskInfo.getToken();
            int i = 0;
            while (true) {
                if (i >= transitionInfo.getChanges().size()) {
                    change = null;
                    break;
                }
                change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change.getTaskInfo() != null && token.equals(change.getTaskInfo().token)) {
                    break;
                }
                i++;
            }
            if (change == null) {
                Slog.w("BubbleTransitions", "Expected a TaskView transition to front but didn't find one, cleaning up the task view");
                taskViewTaskController.setTaskNotFound();
                bubbleTransitions.mTaskViewTransitions.onExternalDone(iBinder);
                transitionFinishCallback.onTransitionFinished(null);
                return true;
            }
            this.mTaskLeash = change.getLeash();
            this.mFinishTransaction = transaction2;
            TaskView taskView = bubble.mBubbleTaskView.taskView;
            TaskViewTaskController taskViewTaskController2 = taskView.mTaskViewTaskController;
            SurfaceControl surfaceControl = taskView.getSurfaceControl();
            TaskViewRepository.TaskViewState taskViewStateByTaskView = bubbleTransitions.mRepository.byTaskView(taskViewTaskController2);
            if (taskViewStateByTaskView != null) {
                BubbleBarExpandedView bubbleBarExpandedView = bubble.mBubbleBarExpandedView;
                if (bubbleBarExpandedView != null) {
                    taskViewStateByTaskView.mVisible = true;
                    taskViewStateByTaskView.mBounds.set(this.mBounds);
                    SurfaceControl.Transaction transaction3 = this.mTransactionProvider.get();
                    transaction3.reparent(surfaceControl, bubbleBarExpandedView.getViewRootImpl().updateAndGetBoundsLayer(transaction3));
                    transaction3.reparent(this.mTaskLeash, surfaceControl);
                    transaction3.setPosition(this.mTaskLeash, 0.0f, 0.0f);
                    transaction3.setCornerRadius(this.mTaskLeash, bubble.mBubbleBarExpandedView.mRestingCornerRadius);
                    transaction3.setWindowCrop(this.mTaskLeash, this.mBounds.width(), this.mBounds.height());
                    transaction3.apply();
                    bubble.setPreparingTransition(null);
                    this.mFinishTransaction.reparent(this.mTaskLeash, surfaceControl);
                    this.mFinishTransaction.setPosition(this.mTaskLeash, 0.0f, 0.0f);
                    this.mFinishTransaction.setWindowCrop(this.mTaskLeash, this.mBounds.width(), this.mBounds.height());
                    bubbleTransitions.mTaskViewTransitions.onExternalDone(this.mTransition);
                    this.mTransition = null;
                    return true;
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[4]) {
                    ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BUBBLES, 7034241833335995595L, 0, String.valueOf(bubble.mKey));
                }
            }
            return true;
        }

        public final void startTransition() {
            this.mIsStarted = true;
            TaskView taskView = this.mBubble.mBubbleTaskView.taskView;
            BubbleTransitions bubbleTransitions = BubbleTransitions.this;
            this.mTransition = bubbleTransitions.mTransitions.startTransition(1025, this.mWct, this);
            bubbleTransitions.mTaskViewTransitions.removePendingTransitions(taskView.mTaskViewTaskController);
            bubbleTransitions.mTaskViewTransitions.enqueueRunningExternal(taskView.mTaskViewTaskController, this.mTransition);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class JumpcutBubbleSwitchTransition implements Transitions.TransitionHandler, BubbleTransition {
        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void continueExpand() {
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        public void onInflated(Bubble bubble) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1038227902050220996L, 0, null);
            }
            if (bubble != null) {
                throw new IllegalArgumentException("inflate callback doesn't match bubble");
            }
            bubble.mBubbleTaskView.taskView.setSurfaceLifecycle(2);
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                throw null;
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                throw null;
            }
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8931405465416681762L, 0, null);
            throw null;
        }

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void surfaceCreated() {
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class LaunchNewTaskBubbleForExistingTransition implements Transitions.TransitionHandler, BubbleTransition {
        public Bubble mBubble;
        public BubbleStackView mExpandedViewAnimator;
        public Transitions.TransitionFinishCallback mFinishCb;
        public SurfaceControl.Transaction mFinishT;
        public WindowContainerTransaction mFinishWct;
        public SurfaceControl mSnapshot;
        public Rect mStartBounds;
        public TaskInfo mTaskInfo;
        public SurfaceControl mTaskLeash;
        public IBinder mTransition;
        public TransitionProgress mTransitionProgress;
        public /* synthetic */ BubbleTransitions this$0;

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void continueExpand() {
            this.mTransitionProgress.setReadyToExpand();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        public void onInflated(Bubble bubble) {
            Bubble bubble2 = this.mBubble;
            BubbleTransitions bubbleTransitions = this.this$0;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3332471061920140227L, 0, null);
            }
            if (bubble != bubble2) {
                throw new IllegalArgumentException("inflate callback doesn't match bubble");
            }
            if (!bubble2.isShortcut() && !bubble2.isApp()) {
                throw new IllegalArgumentException("Unsupported bubble type");
            }
            TaskView taskView = bubble.mBubbleTaskView.taskView;
            taskView.setSurfaceLifecycle(2);
            TaskViewRepository.TaskViewState taskViewStateByTaskView = bubbleTransitions.mRepository.byTaskView(taskView.mTaskViewTaskController);
            if (taskViewStateByTaskView != null) {
                taskViewStateByTaskView.mVisible = true;
            }
            TransitionProgress transitionProgress = this.mTransitionProgress;
            transitionProgress.getClass();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5730516280956340091L, 0, null);
            }
            transitionProgress.mInflated = true;
            transitionProgress.onUpdate();
            bubbleTransitions.mTaskViewTransitions.removePendingTransitions(taskView.mTaskViewTaskController);
            bubbleTransitions.mTaskViewTransitions.enqueueRunningExternal(taskView.mTaskViewTaskController, this.mTransition);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                this.this$0.mTaskViewTransitions.onExternalDone(this.mTransition);
                this.mTransition = null;
            }
        }

        public final void playAnimation() {
            int i;
            BubbleStackView bubbleStackView = this.mExpandedViewAnimator;
            Bubble bubble = this.mBubble;
            BubbleTransitions bubbleTransitions = this.this$0;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5583844794875693354L, 3, Boolean.FALSE);
            }
            bubbleTransitions.mTaskViewTransitions.onExternalDone(this.mTransition);
            TaskViewTaskController taskViewTaskController = bubble.mBubbleTaskView.taskView.mTaskViewTaskController;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setPosition(this.mTaskLeash, 0.0f, 0.0f).reparent(this.mTaskLeash, bubble.mBubbleTaskView.taskView.getSurfaceControl()).setAlpha(this.mTaskLeash, 1.0f).show(this.mTaskLeash);
            bubbleTransitions.mTaskViewTransitions.prepareOpenAnimation(taskViewTaskController, true, transaction, this.mFinishT, (ActivityManager.RunningTaskInfo) this.mTaskInfo, this.mTaskLeash, this.mFinishWct);
            ShellTaskOrganizer shellTaskOrganizer = bubbleTransitions.mTaskOrganizer;
            int i2 = this.mTaskInfo.taskId;
            synchronized (shellTaskOrganizer.mLock) {
                try {
                    i = 0;
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 4879833607462664106L, 0, String.valueOf(i2));
                    }
                    ShellTaskOrganizer.TaskListener taskListener = (ShellTaskOrganizer.TaskListener) shellTaskOrganizer.mTaskListeners.get(i2);
                    if (taskListener == null) {
                        TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) shellTaskOrganizer.mTasks.get(i2);
                        if (taskAppearedInfo == null) {
                            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -275453194482074594L, 0, null);
                            }
                            shellTaskOrganizer.mPendingTaskToListener.put(Integer.valueOf(i2), taskViewTaskController);
                        } else {
                            ShellTaskOrganizer.TaskListener taskListener2 = shellTaskOrganizer.getTaskListener(taskAppearedInfo.getTaskInfo(), false);
                            shellTaskOrganizer.mTaskListeners.put(i2, taskViewTaskController);
                            ShellTaskOrganizer.updateTaskListenerIfNeeded(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash(), taskListener2, taskViewTaskController);
                        }
                    } else if (taskListener != taskViewTaskController) {
                        throw new IllegalArgumentException("Listener for taskId=" + i2 + " already exists");
                    }
                } finally {
                }
            }
            if (this.mFinishWct.isEmpty()) {
                this.mFinishWct = null;
            }
            transaction.apply();
            BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 = new BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0(i);
            bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            bubbleStackView.getClass();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6297452626749409262L, 0, null);
            }
            bubbleStackView.mAfterTransitionRunnable = bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            BubbleTransition bubbleTransition;
            BubbleViewProvider bubbleViewProvider;
            TransitionProgress transitionProgress = this.mTransitionProgress;
            BubbleTransitions bubbleTransitions = this.this$0;
            Bubble bubble = this.mBubble;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2830656890788919822L, 0, null);
            }
            boolean z = false;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && (change.getMode() == 6 || TransitionUtil.isOpeningMode(change.getMode()))) {
                    this.mStartBounds.set(change.getStartAbsBounds());
                    this.mFinishWct = new WindowContainerTransaction();
                    this.mTaskInfo = taskInfo;
                    this.mFinishT = transaction2;
                    this.mTaskLeash = change.getLeash();
                    this.mSnapshot = change.getSnapshot();
                    z = true;
                } else if (transitionInfo.getType() == 1 && TransitionUtil.isOpeningMode(change.getMode())) {
                    transaction.setAlpha(change.getLeash(), 1.0f);
                }
            }
            if (!z) {
                Slog.w("BubbleTransitions", "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
                bubble.mBubbleTaskView.taskView.mTaskViewTaskController.setTaskNotFound();
                bubbleTransitions.mTaskViewTransitions.onExternalDone(this.mTransition);
                transitionFinishCallback.onTransitionFinished(null);
                return true;
            }
            this.mFinishCb = transitionFinishCallback;
            bubbleTransitions.mBubbleData.notificationEntryUpdated(bubble, true, false, null);
            transaction.setPosition(this.mTaskLeash, this.mStartBounds.left - transitionInfo.getRoot(0).getOffset().x, this.mStartBounds.top - transitionInfo.getRoot(0).getOffset().y);
            transaction.apply();
            transitionProgress.getClass();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6420160780103762494L, 0, null);
            }
            transitionProgress.mTransitionReady = true;
            transitionProgress.onUpdate();
            BubbleStackView bubbleStackView = this.mExpandedViewAnimator;
            boolean z2 = false;
            if (bubbleStackView.mExpandedBubble == null || !bubbleStackView.mIsExpanded || !bubble.getKey().equals(bubbleStackView.mExpandedBubble.getKey())) {
                if ((bubble instanceof Bubble) && (bubbleTransition = bubble.mPreparingTransition) != null) {
                    bubbleTransition.continueExpand();
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1723399342912058334L, 0, null);
                }
                z2 = true;
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2248925438865428374L, 0, String.valueOf(bubble.getKey()));
            }
            if (z2) {
                if (bubbleStackView.mIsExpanded && (bubbleViewProvider = bubbleStackView.mExpandedBubble) != null && bubbleViewProvider.getKey().equals("Overflow")) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -7756658014162567322L, 0, null);
                    }
                    BubbleViewProvider bubbleViewProvider2 = bubbleStackView.mExpandedBubble;
                    bubbleStackView.mExpandedBubble = bubble;
                    BubbleExpandedView expandedView = bubble.getExpandedView();
                    if (expandedView == null) {
                        throw new IllegalStateException("Can't animate bubble without an expanded view");
                    }
                    ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = bubbleStackView.mExpandedViewAnimationController;
                    if (expandedViewAnimationControllerImpl.mExpandedView != null) {
                        AnimatorSet animatorSet = expandedViewAnimationControllerImpl.mCollapseAnimation;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        SpringAnimation springAnimation = expandedViewAnimationControllerImpl.mBackToExpandedAnimation;
                        if (springAnimation != null) {
                            springAnimation.cancel();
                        }
                        expandedViewAnimationControllerImpl.reset();
                    }
                    expandedViewAnimationControllerImpl.mExpandedView = expandedView;
                    bubbleStackView.updateExpandedBubble();
                    bubbleStackView.updateExpandedView();
                    expandedView.mIsAnimating = true;
                    expandedView.setContentVisibility(true);
                    expandedView.setSurfaceZOrderedOnTop(true);
                    expandedView.setContentAlpha(0.0f);
                    expandedView.setBackgroundAlpha(0.0f);
                    expandedView.setVisibility(0);
                } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6697609237804628237L, 0, null);
                }
            } else if (bubbleStackView.mIsExpanded) {
                transitionProgress.setReadyToExpand();
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3171890121601371303L, 3, Boolean.valueOf(transitionProgress.isReadyToAnimate()));
            }
            if (transitionProgress.isReadyToAnimate()) {
                playAnimation();
            }
            return true;
        }

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void surfaceCreated() {
            TransitionProgress transitionProgress = this.mTransitionProgress;
            transitionProgress.getClass();
            int i = 1;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1826421564858812950L, 0, null);
            }
            transitionProgress.mSurfaceReady = true;
            transitionProgress.onUpdate();
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 = new BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0(i);
            bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class LaunchOrConvertToBubble implements Transitions.TransitionHandler, BubbleTransition {
        public final ActivityOptions.LaunchCookie mLaunchCookie;
        public IBinder mPlayingTransition;

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void continueExpand() {
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        public void onInflated(Bubble bubble) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8457731038815110144L, 0, null);
            }
            if (bubble != null) {
                throw new IllegalArgumentException("inflate callback doesn't match bubble");
            }
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                throw null;
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6171836582693029440L, 0, null);
            }
            this.mPlayingTransition = iBinder;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change.getTaskInfo() != null && ((change.getMode() == 6 || TransitionUtil.isOpeningMode(change.getMode())) && change.getTaskInfo().launchCookies.contains(this.mLaunchCookie.binder))) {
                    change.getStartAbsBounds();
                    throw null;
                }
                if (transitionInfo.getType() == 1 && TransitionUtil.isOpeningMode(change.getMode())) {
                    transaction.setAlpha(change.getLeash(), 1.0f);
                }
            }
            Slog.w("BubbleTransitions", "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
            throw null;
        }

        @Override // com.android.wm.shell.bubbles.BubbleTransitions.BubbleTransition
        public final void surfaceCreated() {
            throw null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }
    }
}
