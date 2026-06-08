package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda11;
import com.android.wm.shell.windowdecor.MoveToDesktopAnimator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DragToDesktopTransitionHandler implements Transitions.TransitionHandler {
    public final Optional bubbleController;
    public final Context context;
    public final DesksOrganizer desksOrganizer;
    public final DesktopUserRepositories desktopUserRepositories;
    public DesktopTasksController$dragToDesktopStateListener$1 dragToDesktopStateListener;
    public final InteractionJankMonitor interactionJankMonitor;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl onTaskResizeAnimationListener;
    public final RectEvaluator rectEvaluator = new RectEvaluator(new Rect());
    public SplitScreenController splitScreenController;
    public final RootTaskDisplayAreaOrganizer taskDisplayAreaOrganizer;
    public final Supplier transactionSupplier;
    public TransitionState transitionState;
    public final Transitions transitions;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CancelState {
        public static final /* synthetic */ CancelState[] $VALUES;
        public static final CancelState CANCEL_BUBBLE_LEFT;
        public static final CancelState CANCEL_BUBBLE_RIGHT;
        public static final CancelState CANCEL_SPLIT_LEFT;
        public static final CancelState CANCEL_SPLIT_RIGHT;
        public static final CancelState NO_CANCEL;
        public static final CancelState STANDARD_CANCEL;

        static {
            CancelState cancelState = new CancelState("NO_CANCEL", 0);
            NO_CANCEL = cancelState;
            CancelState cancelState2 = new CancelState("STANDARD_CANCEL", 1);
            STANDARD_CANCEL = cancelState2;
            CancelState cancelState3 = new CancelState("CANCEL_SPLIT_LEFT", 2);
            CANCEL_SPLIT_LEFT = cancelState3;
            CancelState cancelState4 = new CancelState("CANCEL_SPLIT_RIGHT", 3);
            CANCEL_SPLIT_RIGHT = cancelState4;
            CancelState cancelState5 = new CancelState("CANCEL_BUBBLE_LEFT", 4);
            CANCEL_BUBBLE_LEFT = cancelState5;
            CancelState cancelState6 = new CancelState("CANCEL_BUBBLE_RIGHT", 5);
            CANCEL_BUBBLE_RIGHT = cancelState6;
            CancelState[] cancelStateArr = {cancelState, cancelState2, cancelState3, cancelState4, cancelState5, cancelState6};
            $VALUES = cancelStateArr;
            EnumEntriesKt.enumEntries(cancelStateArr);
        }

        public static CancelState valueOf(String str) {
            return (CancelState) Enum.valueOf(CancelState.class, str);
        }

        public static CancelState[] values() {
            return (CancelState[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DragToDesktopLayers {
        public final int dragLayer;
        public final int topAppLayer;
        public final int topHomeLayer;
        public final int topWallpaperLayer;

        public DragToDesktopLayers(int i, int i2, int i3, int i4) {
            this.topAppLayer = i;
            this.topHomeLayer = i2;
            this.topWallpaperLayer = i3;
            this.dragLayer = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DragToDesktopLayers)) {
                return false;
            }
            DragToDesktopLayers dragToDesktopLayers = (DragToDesktopLayers) obj;
            return this.topAppLayer == dragToDesktopLayers.topAppLayer && this.topHomeLayer == dragToDesktopLayers.topHomeLayer && this.topWallpaperLayer == dragToDesktopLayers.topWallpaperLayer && this.dragLayer == dragToDesktopLayers.dragLayer;
        }

        public final int hashCode() {
            return Integer.hashCode(this.dragLayer) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.topWallpaperLayer, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.topHomeLayer, Integer.hashCode(this.topAppLayer) * 31, 31), 31);
        }

        public final String toString() {
            return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.topAppLayer, this.topHomeLayer, "DragToDesktopLayers(topAppLayer=", ", topHomeLayer=", ", topWallpaperLayer="), this.topWallpaperLayer, ", dragLayer=", this.dragLayer, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class TransitionState {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class FromFullscreen extends TransitionState {
            public Animator activeCancelAnimation;
            public CancelState cancelState;
            public IBinder cancelTransitionToken;
            public MoveToDesktopAnimator dragAnimator;
            public DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda11 dragCancelCallback;
            public TransitionInfo.Change draggedTaskChange;
            public int draggedTaskId;
            public IBinder endTransitionToken;
            public List freeformTaskChanges;
            public TransitionInfo.Change homeChange;
            public boolean mergedEndTransition;
            public List otherRootChanges;
            public boolean startAborted;
            public boolean startInterrupted;
            public Transitions.TransitionFinishCallback startTransitionFinishCb;
            public SurfaceControl.Transaction startTransitionFinishTransaction;
            public IBinder startTransitionToken;
            public DragToDesktopLayers surfaceLayers;
            public DesktopModeVisualIndicator visualIndicator;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FromFullscreen)) {
                    return false;
                }
                FromFullscreen fromFullscreen = (FromFullscreen) obj;
                return this.draggedTaskId == fromFullscreen.draggedTaskId && Intrinsics.areEqual(this.dragAnimator, fromFullscreen.dragAnimator) && this.startTransitionToken.equals(fromFullscreen.startTransitionToken) && Intrinsics.areEqual(this.startTransitionFinishCb, fromFullscreen.startTransitionFinishCb) && Intrinsics.areEqual(this.startTransitionFinishTransaction, fromFullscreen.startTransitionFinishTransaction) && Intrinsics.areEqual(this.cancelTransitionToken, fromFullscreen.cancelTransitionToken) && Intrinsics.areEqual(this.homeChange, fromFullscreen.homeChange) && Intrinsics.areEqual(this.draggedTaskChange, fromFullscreen.draggedTaskChange) && Intrinsics.areEqual(this.freeformTaskChanges, fromFullscreen.freeformTaskChanges) && Intrinsics.areEqual(this.surfaceLayers, fromFullscreen.surfaceLayers) && this.cancelState == fromFullscreen.cancelState && this.startAborted == fromFullscreen.startAborted && Intrinsics.areEqual(this.visualIndicator, fromFullscreen.visualIndicator) && this.startInterrupted == fromFullscreen.startInterrupted && Intrinsics.areEqual(this.endTransitionToken, fromFullscreen.endTransitionToken) && this.mergedEndTransition == fromFullscreen.mergedEndTransition && Intrinsics.areEqual(this.activeCancelAnimation, fromFullscreen.activeCancelAnimation) && this.dragCancelCallback.equals(fromFullscreen.dragCancelCallback) && this.otherRootChanges.equals(fromFullscreen.otherRootChanges);
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final Animator getActiveCancelAnimation() {
                return this.activeCancelAnimation;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final CancelState getCancelState() {
                return this.cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final IBinder getCancelTransitionToken() {
                return this.cancelTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final MoveToDesktopAnimator getDragAnimator() {
                return this.dragAnimator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final Runnable getDragCancelCallback() {
                return this.dragCancelCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final TransitionInfo.Change getDraggedTaskChange() {
                return this.draggedTaskChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final int getDraggedTaskId() {
                return this.draggedTaskId;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final IBinder getEndTransitionToken() {
                return this.endTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final List getFreeformTaskChanges() {
                return this.freeformTaskChanges;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final TransitionInfo.Change getHomeChange() {
                return this.homeChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final boolean getMergedEndTransition() {
                return this.mergedEndTransition;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final boolean getStartAborted() {
                return this.startAborted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final boolean getStartInterrupted() {
                return this.startInterrupted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final Transitions.TransitionFinishCallback getStartTransitionFinishCb() {
                return this.startTransitionFinishCb;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final SurfaceControl.Transaction getStartTransitionFinishTransaction() {
                return this.startTransitionFinishTransaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final IBinder getStartTransitionToken() {
                return this.startTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final DragToDesktopLayers getSurfaceLayers() {
                return this.surfaceLayers;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final DesktopModeVisualIndicator getVisualIndicator() {
                return this.visualIndicator;
            }

            public final int hashCode() {
                int iHashCode = (this.startTransitionToken.hashCode() + ((this.dragAnimator.hashCode() + (Integer.hashCode(this.draggedTaskId) * 31)) * 31)) * 31;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.startTransitionFinishCb;
                int iHashCode2 = (iHashCode + (transitionFinishCallback == null ? 0 : transitionFinishCallback.hashCode())) * 31;
                SurfaceControl.Transaction transaction = this.startTransitionFinishTransaction;
                int iHashCode3 = (iHashCode2 + (transaction == null ? 0 : transaction.hashCode())) * 31;
                IBinder iBinder = this.cancelTransitionToken;
                int iHashCode4 = (iHashCode3 + (iBinder == null ? 0 : iBinder.hashCode())) * 31;
                TransitionInfo.Change change = this.homeChange;
                int iHashCode5 = (iHashCode4 + (change == null ? 0 : change.hashCode())) * 31;
                TransitionInfo.Change change2 = this.draggedTaskChange;
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.freeformTaskChanges, (iHashCode5 + (change2 == null ? 0 : change2.hashCode())) * 31, 31);
                DragToDesktopLayers dragToDesktopLayers = this.surfaceLayers;
                int iM2 = TransitionData$$ExternalSyntheticOutline0.m((this.cancelState.hashCode() + ((iM + (dragToDesktopLayers == null ? 0 : dragToDesktopLayers.hashCode())) * 31)) * 31, 31, this.startAborted);
                DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
                int iM3 = TransitionData$$ExternalSyntheticOutline0.m((iM2 + (desktopModeVisualIndicator == null ? 0 : desktopModeVisualIndicator.hashCode())) * 31, 31, this.startInterrupted);
                IBinder iBinder2 = this.endTransitionToken;
                int iM4 = TransitionData$$ExternalSyntheticOutline0.m((iM3 + (iBinder2 == null ? 0 : iBinder2.hashCode())) * 31, 31, this.mergedEndTransition);
                Animator animator = this.activeCancelAnimation;
                int iHashCode6 = animator != null ? animator.hashCode() : 0;
                return this.otherRootChanges.hashCode() + ((this.dragCancelCallback.hashCode() + ((iM4 + iHashCode6) * 31)) * 31);
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setActiveCancelAnimation(Animator animator) {
                this.activeCancelAnimation = animator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setCancelState(CancelState cancelState) {
                this.cancelState = cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setCancelTransitionToken(IBinder iBinder) {
                this.cancelTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setDraggedTaskChange(TransitionInfo.Change change) {
                this.draggedTaskChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setEndTransitionToken(IBinder iBinder) {
                this.endTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setFreeformTaskChanges(List list) {
                this.freeformTaskChanges = list;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setHomeChange(TransitionInfo.Change change) {
                this.homeChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setMergedEndTransition() {
                this.mergedEndTransition = true;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartAborted() {
                this.startAborted = true;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartInterrupted() {
                this.startInterrupted = true;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartTransitionFinishCb(Transitions.TransitionFinishCallback transitionFinishCallback) {
                this.startTransitionFinishCb = transitionFinishCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartTransitionFinishTransaction(SurfaceControl.Transaction transaction) {
                this.startTransitionFinishTransaction = transaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setSurfaceLayers(DragToDesktopLayers dragToDesktopLayers) {
                this.surfaceLayers = dragToDesktopLayers;
            }

            public final String toString() {
                return "FromFullscreen(draggedTaskId=" + this.draggedTaskId + ", dragAnimator=" + this.dragAnimator + ", startTransitionToken=" + this.startTransitionToken + ", startTransitionFinishCb=" + this.startTransitionFinishCb + ", startTransitionFinishTransaction=" + this.startTransitionFinishTransaction + ", cancelTransitionToken=" + this.cancelTransitionToken + ", homeChange=" + this.homeChange + ", draggedTaskChange=" + this.draggedTaskChange + ", freeformTaskChanges=" + this.freeformTaskChanges + ", surfaceLayers=" + this.surfaceLayers + ", cancelState=" + this.cancelState + ", startAborted=" + this.startAborted + ", visualIndicator=" + this.visualIndicator + ", startInterrupted=" + this.startInterrupted + ", endTransitionToken=" + this.endTransitionToken + ", mergedEndTransition=" + this.mergedEndTransition + ", activeCancelAnimation=" + this.activeCancelAnimation + ", dragCancelCallback=" + this.dragCancelCallback + ", otherRootChanges=" + this.otherRootChanges + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class FromSplit extends TransitionState {
            public Animator activeCancelAnimation;
            public CancelState cancelState;
            public IBinder cancelTransitionToken;
            public MoveToDesktopAnimator dragAnimator;
            public DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda11 dragCancelCallback;
            public TransitionInfo.Change draggedTaskChange;
            public int draggedTaskId;
            public IBinder endTransitionToken;
            public List freeformTaskChanges;
            public TransitionInfo.Change homeChange;
            public boolean mergedEndTransition;
            public int otherSplitTask;
            public TransitionInfo.Change splitRootChange;
            public boolean startAborted;
            public boolean startInterrupted;
            public Transitions.TransitionFinishCallback startTransitionFinishCb;
            public SurfaceControl.Transaction startTransitionFinishTransaction;
            public IBinder startTransitionToken;
            public DragToDesktopLayers surfaceLayers;
            public DesktopModeVisualIndicator visualIndicator;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FromSplit)) {
                    return false;
                }
                FromSplit fromSplit = (FromSplit) obj;
                return this.draggedTaskId == fromSplit.draggedTaskId && Intrinsics.areEqual(this.dragAnimator, fromSplit.dragAnimator) && this.startTransitionToken.equals(fromSplit.startTransitionToken) && Intrinsics.areEqual(this.startTransitionFinishCb, fromSplit.startTransitionFinishCb) && Intrinsics.areEqual(this.startTransitionFinishTransaction, fromSplit.startTransitionFinishTransaction) && Intrinsics.areEqual(this.cancelTransitionToken, fromSplit.cancelTransitionToken) && Intrinsics.areEqual(this.homeChange, fromSplit.homeChange) && Intrinsics.areEqual(this.draggedTaskChange, fromSplit.draggedTaskChange) && Intrinsics.areEqual(this.freeformTaskChanges, fromSplit.freeformTaskChanges) && Intrinsics.areEqual(this.surfaceLayers, fromSplit.surfaceLayers) && this.cancelState == fromSplit.cancelState && this.startAborted == fromSplit.startAborted && Intrinsics.areEqual(this.visualIndicator, fromSplit.visualIndicator) && this.startInterrupted == fromSplit.startInterrupted && Intrinsics.areEqual(this.endTransitionToken, fromSplit.endTransitionToken) && this.mergedEndTransition == fromSplit.mergedEndTransition && Intrinsics.areEqual(this.activeCancelAnimation, fromSplit.activeCancelAnimation) && this.dragCancelCallback.equals(fromSplit.dragCancelCallback) && Intrinsics.areEqual(this.splitRootChange, fromSplit.splitRootChange) && this.otherSplitTask == fromSplit.otherSplitTask;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final Animator getActiveCancelAnimation() {
                return this.activeCancelAnimation;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final CancelState getCancelState() {
                return this.cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final IBinder getCancelTransitionToken() {
                return this.cancelTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final MoveToDesktopAnimator getDragAnimator() {
                return this.dragAnimator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final Runnable getDragCancelCallback() {
                return this.dragCancelCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final TransitionInfo.Change getDraggedTaskChange() {
                return this.draggedTaskChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final int getDraggedTaskId() {
                return this.draggedTaskId;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final IBinder getEndTransitionToken() {
                return this.endTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final List getFreeformTaskChanges() {
                return this.freeformTaskChanges;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final TransitionInfo.Change getHomeChange() {
                return this.homeChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final boolean getMergedEndTransition() {
                return this.mergedEndTransition;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final boolean getStartAborted() {
                return this.startAborted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final boolean getStartInterrupted() {
                return this.startInterrupted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final Transitions.TransitionFinishCallback getStartTransitionFinishCb() {
                return this.startTransitionFinishCb;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final SurfaceControl.Transaction getStartTransitionFinishTransaction() {
                return this.startTransitionFinishTransaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final IBinder getStartTransitionToken() {
                return this.startTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final DragToDesktopLayers getSurfaceLayers() {
                return this.surfaceLayers;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final DesktopModeVisualIndicator getVisualIndicator() {
                return this.visualIndicator;
            }

            public final int hashCode() {
                int iHashCode = (this.startTransitionToken.hashCode() + ((this.dragAnimator.hashCode() + (Integer.hashCode(this.draggedTaskId) * 31)) * 31)) * 31;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.startTransitionFinishCb;
                int iHashCode2 = (iHashCode + (transitionFinishCallback == null ? 0 : transitionFinishCallback.hashCode())) * 31;
                SurfaceControl.Transaction transaction = this.startTransitionFinishTransaction;
                int iHashCode3 = (iHashCode2 + (transaction == null ? 0 : transaction.hashCode())) * 31;
                IBinder iBinder = this.cancelTransitionToken;
                int iHashCode4 = (iHashCode3 + (iBinder == null ? 0 : iBinder.hashCode())) * 31;
                TransitionInfo.Change change = this.homeChange;
                int iHashCode5 = (iHashCode4 + (change == null ? 0 : change.hashCode())) * 31;
                TransitionInfo.Change change2 = this.draggedTaskChange;
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.freeformTaskChanges, (iHashCode5 + (change2 == null ? 0 : change2.hashCode())) * 31, 31);
                DragToDesktopLayers dragToDesktopLayers = this.surfaceLayers;
                int iM2 = TransitionData$$ExternalSyntheticOutline0.m((this.cancelState.hashCode() + ((iM + (dragToDesktopLayers == null ? 0 : dragToDesktopLayers.hashCode())) * 31)) * 31, 31, this.startAborted);
                DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
                int iM3 = TransitionData$$ExternalSyntheticOutline0.m((iM2 + (desktopModeVisualIndicator == null ? 0 : desktopModeVisualIndicator.hashCode())) * 31, 31, this.startInterrupted);
                IBinder iBinder2 = this.endTransitionToken;
                int iM4 = TransitionData$$ExternalSyntheticOutline0.m((iM3 + (iBinder2 == null ? 0 : iBinder2.hashCode())) * 31, 31, this.mergedEndTransition);
                Animator animator = this.activeCancelAnimation;
                int iHashCode6 = (this.dragCancelCallback.hashCode() + ((iM4 + (animator == null ? 0 : animator.hashCode())) * 31)) * 31;
                TransitionInfo.Change change3 = this.splitRootChange;
                return Integer.hashCode(this.otherSplitTask) + ((iHashCode6 + (change3 != null ? change3.hashCode() : 0)) * 31);
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setActiveCancelAnimation(Animator animator) {
                this.activeCancelAnimation = animator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setCancelState(CancelState cancelState) {
                this.cancelState = cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setCancelTransitionToken(IBinder iBinder) {
                this.cancelTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setDraggedTaskChange(TransitionInfo.Change change) {
                this.draggedTaskChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setEndTransitionToken(IBinder iBinder) {
                this.endTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setFreeformTaskChanges(List list) {
                this.freeformTaskChanges = list;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setHomeChange(TransitionInfo.Change change) {
                this.homeChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setMergedEndTransition() {
                this.mergedEndTransition = true;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartAborted() {
                this.startAborted = true;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartInterrupted() {
                this.startInterrupted = true;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartTransitionFinishCb(Transitions.TransitionFinishCallback transitionFinishCallback) {
                this.startTransitionFinishCb = transitionFinishCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setStartTransitionFinishTransaction(SurfaceControl.Transaction transaction) {
                this.startTransitionFinishTransaction = transaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public final void setSurfaceLayers(DragToDesktopLayers dragToDesktopLayers) {
                this.surfaceLayers = dragToDesktopLayers;
            }

            public final String toString() {
                return "FromSplit(draggedTaskId=" + this.draggedTaskId + ", dragAnimator=" + this.dragAnimator + ", startTransitionToken=" + this.startTransitionToken + ", startTransitionFinishCb=" + this.startTransitionFinishCb + ", startTransitionFinishTransaction=" + this.startTransitionFinishTransaction + ", cancelTransitionToken=" + this.cancelTransitionToken + ", homeChange=" + this.homeChange + ", draggedTaskChange=" + this.draggedTaskChange + ", freeformTaskChanges=" + this.freeformTaskChanges + ", surfaceLayers=" + this.surfaceLayers + ", cancelState=" + this.cancelState + ", startAborted=" + this.startAborted + ", visualIndicator=" + this.visualIndicator + ", startInterrupted=" + this.startInterrupted + ", endTransitionToken=" + this.endTransitionToken + ", mergedEndTransition=" + this.mergedEndTransition + ", activeCancelAnimation=" + this.activeCancelAnimation + ", dragCancelCallback=" + this.dragCancelCallback + ", splitRootChange=" + this.splitRootChange + ", otherSplitTask=" + this.otherSplitTask + ")";
            }
        }

        public abstract Animator getActiveCancelAnimation();

        public abstract CancelState getCancelState();

        public abstract IBinder getCancelTransitionToken();

        public abstract MoveToDesktopAnimator getDragAnimator();

        public abstract Runnable getDragCancelCallback();

        public abstract TransitionInfo.Change getDraggedTaskChange();

        public abstract int getDraggedTaskId();

        public abstract IBinder getEndTransitionToken();

        public abstract List getFreeformTaskChanges();

        public abstract TransitionInfo.Change getHomeChange();

        public abstract boolean getMergedEndTransition();

        public abstract boolean getStartAborted();

        public abstract boolean getStartInterrupted();

        public abstract Transitions.TransitionFinishCallback getStartTransitionFinishCb();

        public abstract SurfaceControl.Transaction getStartTransitionFinishTransaction();

        public abstract IBinder getStartTransitionToken();

        public abstract DragToDesktopLayers getSurfaceLayers();

        public abstract DesktopModeVisualIndicator getVisualIndicator();

        public abstract void setActiveCancelAnimation(Animator animator);

        public abstract void setCancelState(CancelState cancelState);

        public abstract void setCancelTransitionToken(IBinder iBinder);

        public abstract void setDraggedTaskChange(TransitionInfo.Change change);

        public abstract void setEndTransitionToken(IBinder iBinder);

        public abstract void setFreeformTaskChanges(List list);

        public abstract void setHomeChange(TransitionInfo.Change change);

        public abstract void setMergedEndTransition();

        public abstract void setStartAborted();

        public abstract void setStartInterrupted();

        public abstract void setStartTransitionFinishCb(Transitions.TransitionFinishCallback transitionFinishCallback);

        public abstract void setStartTransitionFinishTransaction(SurfaceControl.Transaction transaction);

        public abstract void setSurfaceLayers(DragToDesktopLayers dragToDesktopLayers);
    }

    public DragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional optional, Supplier supplier, DesktopState desktopState) {
        this.context = context;
        this.transitions = transitions;
        this.taskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.desksOrganizer = desksOrganizer;
        this.desktopUserRepositories = desktopUserRepositories;
        this.interactionJankMonitor = interactionJankMonitor;
        this.bubbleController = optional;
        this.transactionSupplier = supplier;
    }

    public static ValueAnimator createInterruptAlphaAnimator(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        transaction.show(surfaceControl);
        valueAnimatorOfFloat.setDuration(336L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        DragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1 dragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1 = new DragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1();
        dragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1.$transaction = transaction;
        dragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1.$leash = surfaceControl;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public static void logV$5(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DragToDesktopTransitionHandler", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW$4(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DragToDesktopTransitionHandler", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public void animateEndDragToDesktop(SurfaceControl.Transaction transaction, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        final TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null) {
            throw new IllegalStateException("Expected non-null change of dragged task");
        }
        SurfaceControl leash = draggedTaskChange.getLeash();
        Rect startAbsBounds = draggedTaskChange.getStartAbsBounds();
        Rect endAbsBounds = draggedTaskChange.getEndAbsBounds();
        transitionStateRequireTransitionState.getDragAnimator().cancelAnimator();
        float scale = transitionStateRequireTransitionState.getDragAnimator().getScale();
        PointF pointF = transitionStateRequireTransitionState.getDragAnimator().position;
        int iWidth = startAbsBounds.width();
        int iHeight = startAbsBounds.height();
        int i = (int) pointF.x;
        int i2 = (int) pointF.y;
        Rect rect = new Rect(i, i2, iWidth + i, iHeight + i2);
        DesktopTasksController$dragToDesktopStateListener$1 desktopTasksController$dragToDesktopStateListener$1 = this.dragToDesktopStateListener;
        if (desktopTasksController$dragToDesktopStateListener$1 != null) {
            desktopTasksController$dragToDesktopStateListener$1.removeVisualIndicator();
        }
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        exclusionRegionListenerImpl.onAnimationStart(transitionStateRequireTransitionState.getDraggedTaskId(), transaction, rect);
        SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) this.transactionSupplier.get();
        ValueAnimator duration = ValueAnimator.ofObject(this.rectEvaluator, rect, endAbsBounds).setDuration(336L);
        DragToDesktopTransitionHandler$animateEndDragToDesktop$1$1 dragToDesktopTransitionHandler$animateEndDragToDesktop$1$1 = new DragToDesktopTransitionHandler$animateEndDragToDesktop$1$1();
        dragToDesktopTransitionHandler$animateEndDragToDesktop$1$1.$startScale = scale;
        dragToDesktopTransitionHandler$animateEndDragToDesktop$1$1.$tx = transaction2;
        dragToDesktopTransitionHandler$animateEndDragToDesktop$1$1.this$0 = this;
        dragToDesktopTransitionHandler$animateEndDragToDesktop$1$1.$state = transitionStateRequireTransitionState;
        dragToDesktopTransitionHandler$animateEndDragToDesktop$1$1.$draggedTaskLeash = leash;
        VarHandle.storeStoreFence();
        duration.addUpdateListener(dragToDesktopTransitionHandler$animateEndDragToDesktop$1$1);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$animateEndDragToDesktop$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl2 = this.this$0.onTaskResizeAnimationListener;
                if (exclusionRegionListenerImpl2 == null) {
                    exclusionRegionListenerImpl2 = null;
                }
                exclusionRegionListenerImpl2.onAnimationEnd(transitionStateRequireTransitionState.getDraggedTaskId());
                transitionFinishCallback.onTransitionFinished(null);
                DragToDesktopTransitionHandler dragToDesktopTransitionHandler = this.this$0;
                dragToDesktopTransitionHandler.transitionState = null;
                dragToDesktopTransitionHandler.interactionJankMonitor.end(116);
            }
        });
        duration.start();
    }

    public abstract DragToDesktopLayers calculateStartDragLayersWithDesktop(TransitionInfo transitionInfo);

    public final void cancelDragToDesktopTransition(CancelState cancelState) {
        CancelState cancelState2;
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        ActivityManager.RunningTaskInfo taskInfo3;
        logV$5("cancelDragToDesktop cancel=%s", cancelState);
        if (!getInProgress$1()) {
            logV$5("cancelDragToDesktop: not in progress, returning", new Object[0]);
            return;
        }
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        if (transitionStateRequireTransitionState.getStartAborted()) {
            logV$5("cancelDragToDesktop: start was aborted, clearing state", new Object[0]);
            this.transitionState = null;
            return;
        }
        if (transitionStateRequireTransitionState.getStartInterrupted()) {
            logV$5("cancelDragToDesktop: start was interrupted, returning", new Object[0]);
            return;
        }
        transitionStateRequireTransitionState.setCancelState(cancelState);
        if (transitionStateRequireTransitionState.getDraggedTaskChange() != null && cancelState == CancelState.STANDARD_CANCEL) {
            transitionStateRequireTransitionState.setActiveCancelAnimation(startCancelAnimation());
            return;
        }
        if (transitionStateRequireTransitionState.getDraggedTaskChange() == null || !(cancelState == (cancelState2 = CancelState.CANCEL_SPLIT_LEFT) || cancelState == CancelState.CANCEL_SPLIT_RIGHT)) {
            if (transitionStateRequireTransitionState.getDraggedTaskChange() != null) {
                if (cancelState == CancelState.CANCEL_BUBBLE_LEFT || cancelState == CancelState.CANCEL_BUBBLE_RIGHT) {
                    if (this.bubbleController.isEmpty() || !(transitionStateRequireTransitionState instanceof TransitionState.FromFullscreen)) {
                        transitionStateRequireTransitionState.setActiveCancelAnimation(startCancelAnimation());
                        return;
                    }
                    TransitionState transitionStateRequireTransitionState2 = requireTransitionState();
                    TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState2.getDraggedTaskChange();
                    if (draggedTaskChange == null || draggedTaskChange.getTaskInfo() == null) {
                        throw new IllegalStateException("Expected non-null taskInfo");
                    }
                    new PointF(transitionStateRequireTransitionState2.getDragAnimator().position);
                    transitionStateRequireTransitionState2.getDragAnimator().getScale();
                    float f = transitionStateRequireTransitionState2.getDragAnimator().cornerRadius;
                    transitionStateRequireTransitionState2.getDragAnimator().cancelAnimator();
                    ((BubbleController) this.bubbleController.orElseThrow(DragToDesktopTransitionHandler$requestBubble$controller$1.INSTANCE)).getClass();
                    return;
                }
                return;
            }
            return;
        }
        int i = cancelState != cancelState2 ? 1 : 0;
        logV$5("cancelDragToDesktop finishing start-transition and starting split-select request to position=%s with state=%s", Integer.valueOf(i), transitionStateRequireTransitionState);
        SurfaceControl.Transaction startTransitionFinishTransaction = transitionStateRequireTransitionState.getStartTransitionFinishTransaction();
        if (startTransitionFinishTransaction != null) {
            startTransitionFinishTransaction.apply();
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        TransitionInfo.Change draggedTaskChange2 = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange2 == null || (taskInfo = draggedTaskChange2.getTaskInfo()) == null) {
            throw new IllegalStateException("Expected non-null taskInfo");
        }
        windowContainerTransaction.setDoNotPip(taskInfo.token);
        Transitions.TransitionFinishCallback startTransitionFinishCb = transitionStateRequireTransitionState.getStartTransitionFinishCb();
        if (startTransitionFinishCb != null) {
            startTransitionFinishCb.onTransitionFinished(windowContainerTransaction);
        }
        TransitionState transitionStateRequireTransitionState3 = requireTransitionState();
        TransitionInfo.Change draggedTaskChange3 = transitionStateRequireTransitionState3.getDraggedTaskChange();
        if (draggedTaskChange3 == null || (taskInfo2 = draggedTaskChange3.getTaskInfo()) == null) {
            throw new IllegalStateException("Expected non-null taskInfo");
        }
        TransitionState transitionStateRequireTransitionState4 = requireTransitionState();
        TransitionInfo.Change draggedTaskChange4 = transitionStateRequireTransitionState4.getDraggedTaskChange();
        if (draggedTaskChange4 == null || (taskInfo3 = draggedTaskChange4.getTaskInfo()) == null) {
            throw new IllegalStateException("Expected non-null taskInfo");
        }
        Rect rect = new Rect(taskInfo3.configuration.windowConfiguration.getBounds());
        float scale = transitionStateRequireTransitionState4.getDragAnimator().getScale();
        float fWidth = rect.width() * scale;
        float fHeight = rect.height() * scale;
        PointF pointF = new PointF(transitionStateRequireTransitionState4.getDragAnimator().position);
        float f2 = pointF.x;
        float f3 = pointF.y;
        Rect rect2 = new Rect((int) f2, (int) f3, (int) (f2 + fWidth), (int) (f3 + fHeight));
        transitionStateRequireTransitionState3.getDragAnimator().cancelAnimator();
        requestSplitSelect(taskInfo2, i, rect2);
        this.transitionState = null;
    }

    public final boolean getInProgress$1() {
        return this.transitionState != null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final boolean isHomeChange(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return (taskInfo == null || taskInfo.getActivityType() != 2 || (taskInfo.isTopActivityTransparent && taskInfo.numActivities == 1)) ? false : true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        SurfaceControl leash;
        SurfaceControl leash2;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        if (transitionStateRequireTransitionState.getCancelState() == CancelState.CANCEL_SPLIT_LEFT || transitionStateRequireTransitionState.getCancelState() == CancelState.CANCEL_SPLIT_RIGHT) {
            logV$5("mergeAnimation: cancel through split", new Object[0]);
            this.transitionState = null;
            return;
        }
        if (transitionInfo.getType() == 1024) {
            logV$5("mergeAnimation: convert-to-bubble", new Object[0]);
            Transitions.TransitionFinishCallback startTransitionFinishCb = transitionStateRequireTransitionState.getStartTransitionFinishCb();
            if (startTransitionFinishCb != null) {
                startTransitionFinishCb.onTransitionFinished(null);
            }
            this.transitionState = null;
            return;
        }
        boolean z = transitionInfo.getType() == 1111 && Intrinsics.areEqual(iBinder, transitionStateRequireTransitionState.getCancelTransitionToken()) && Intrinsics.areEqual(iBinder2, transitionStateRequireTransitionState.getStartTransitionToken());
        boolean z2 = transitionInfo.getType() == 1110 && Intrinsics.areEqual(iBinder2, transitionStateRequireTransitionState.getStartTransitionToken());
        SurfaceControl.Transaction startTransitionFinishTransaction = transitionStateRequireTransitionState.getStartTransitionFinishTransaction();
        if (startTransitionFinishTransaction == null) {
            throw new IllegalStateException("Start transition expected to be waiting for merge but wasn't");
        }
        Transitions.TransitionFinishCallback startTransitionFinishCb2 = transitionStateRequireTransitionState.getStartTransitionFinishCb();
        if (startTransitionFinishCb2 == null) {
            throw new IllegalStateException("Start transition expected to be waiting for merge but wasn't");
        }
        if (z2) {
            logV$5("mergeAnimation: end-transition, target=" + iBinder2, new Object[0]);
            transitionStateRequireTransitionState.setMergedEndTransition();
            setupEndDragToDesktop(transitionInfo, transaction, startTransitionFinishTransaction);
            transitionFinishCallback.onTransitionFinished(null);
            LatencyTracker.getInstance(this.context).onActionEnd(30);
            animateEndDragToDesktop(transaction, startTransitionFinishCb2);
            return;
        }
        if (z) {
            logV$5("mergeAnimation: cancel-transition, target=" + iBinder2, new Object[0]);
            LatencyTracker.getInstance(this.context).onActionCancel(30);
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                transaction.show(change.getLeash());
                startTransitionFinishTransaction.show(change.getLeash());
            }
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(null);
            startTransitionFinishCb2.onTransitionFinished(null);
            if (transitionStateRequireTransitionState instanceof TransitionState.FromSplit) {
                SplitScreenController splitScreenController = this.splitScreenController;
                if (splitScreenController == null) {
                    splitScreenController = null;
                }
                splitScreenController.moveTaskToFullscreen(((TransitionState.FromSplit) transitionStateRequireTransitionState).draggedTaskId, 15);
            }
            this.transitionState = null;
            return;
        }
        logW$4("unhandled merge transition: transitionInfo=" + transitionInfo, new Object[0]);
        if (Intrinsics.areEqual(iBinder2, transitionStateRequireTransitionState.getStartTransitionToken()) && !transitionStateRequireTransitionState.getMergedEndTransition() && DesktopModeFlags.ENABLE_DRAG_TO_DESKTOP_INCOMING_TRANSITIONS_BUGFIX.isTrue()) {
            if (transitionStateRequireTransitionState.getCancelTransitionToken() == null && transitionStateRequireTransitionState.getEndTransitionToken() == null) {
                logV$5("interruptStartTransition, bookend not requested -> animate to Home", new Object[0]);
                transitionStateRequireTransitionState.getDragAnimator().cancelAnimator();
                Runnable dragCancelCallback = transitionStateRequireTransitionState.getDragCancelCallback();
                if (dragCancelCallback != null) {
                    dragCancelCallback.run();
                }
                SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) this.transactionSupplier.get();
                final DragToDesktopTransitionHandler$interruptStartTransition$1 dragToDesktopTransitionHandler$interruptStartTransition$1 = new DragToDesktopTransitionHandler$interruptStartTransition$1();
                dragToDesktopTransitionHandler$interruptStartTransition$1.$state = transitionStateRequireTransitionState;
                dragToDesktopTransitionHandler$interruptStartTransition$1.this$0 = this;
                VarHandle.storeStoreFence();
                TransitionInfo.Change homeChange = transitionStateRequireTransitionState.getHomeChange();
                if (homeChange == null || (leash = homeChange.getLeash()) == null) {
                    throw new IllegalStateException("Expected home leash to be non-null");
                }
                TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
                if (draggedTaskChange == null || (leash2 = draggedTaskChange.getLeash()) == null) {
                    throw new IllegalStateException("Expected dragged leash to be non-null");
                }
                ValueAnimator valueAnimatorCreateInterruptAlphaAnimator = createInterruptAlphaAnimator(transaction3, leash, true);
                ValueAnimator valueAnimatorCreateInterruptAlphaAnimator2 = createInterruptAlphaAnimator(transaction3, leash2, false);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorCreateInterruptAlphaAnimator, valueAnimatorCreateInterruptAlphaAnimator2);
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$createInterruptToHomeAnimator$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        dragToDesktopTransitionHandler$interruptStartTransition$1.run();
                    }
                });
                animatorSet.start();
            } else {
                logV$5("interruptStartTransition, bookend requested -> finish start transition", new Object[0]);
                Transitions.TransitionFinishCallback startTransitionFinishCb3 = transitionStateRequireTransitionState.getStartTransitionFinishCb();
                if (startTransitionFinishCb3 != null) {
                    startTransitionFinishCb3.onTransitionFinished(null);
                }
                transitionStateRequireTransitionState.getDragAnimator().cancelAnimator();
            }
            Animator activeCancelAnimation = transitionStateRequireTransitionState.getActiveCancelAnimation();
            if (activeCancelAnimation != null) {
                activeCancelAnimation.removeAllListeners();
            }
            Animator activeCancelAnimation2 = transitionStateRequireTransitionState.getActiveCancelAnimation();
            if (activeCancelAnimation2 != null) {
                activeCancelAnimation2.cancel();
            }
            transitionStateRequireTransitionState.setActiveCancelAnimation(null);
            transitionStateRequireTransitionState.setStartInterrupted();
            DesktopTasksController$dragToDesktopStateListener$1 desktopTasksController$dragToDesktopStateListener$1 = this.dragToDesktopStateListener;
            if (desktopTasksController$dragToDesktopStateListener$1 != null) {
                desktopTasksController$dragToDesktopStateListener$1.removeVisualIndicator();
            }
            this.interactionJankMonitor.cancel(107);
            this.interactionJankMonitor.cancel(116);
            LatencyTracker.getInstance(this.context).onActionCancel(30);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        SurfaceControl leash;
        SurfaceControl.Transaction startTransitionFinishTransaction;
        TransitionState transitionState = this.transitionState;
        if (transitionState != null && z) {
            if (Intrinsics.areEqual(transitionState.getStartTransitionToken(), iBinder)) {
                logV$5("onTransitionConsumed() start transition aborted", new Object[0]);
                transitionState.setStartAborted();
                this.interactionJankMonitor.cancel(107);
            } else {
                if (!Intrinsics.areEqual(transitionState.getCancelTransitionToken(), iBinder)) {
                    this.interactionJankMonitor.cancel(116);
                    this.interactionJankMonitor.cancel(144);
                    return;
                }
                TransitionInfo.Change draggedTaskChange = transitionState.getDraggedTaskChange();
                if (draggedTaskChange != null && (leash = draggedTaskChange.getLeash()) != null && (startTransitionFinishTransaction = transitionState.getStartTransitionFinishTransaction()) != null) {
                    startTransitionFinishTransaction.show(leash);
                }
                Transitions.TransitionFinishCallback startTransitionFinishCb = transitionState.getStartTransitionFinishCb();
                if (startTransitionFinishCb != null) {
                    startTransitionFinishCb.onTransitionFinished(null);
                }
                this.transitionState = null;
            }
        }
    }

    public final void requestSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (!DesktopModeFlags.ENABLE_INPUT_LAYER_TRANSITION_FIX.isTrue()) {
            windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 6);
        }
        windowContainerTransaction.setDensityDpi(runningTaskInfo.token, this.context.getResources().getDisplayMetrics().densityDpi);
        if (!windowContainerTransaction.isEmpty()) {
            this.transitions.startTransition(6, windowContainerTransaction, null);
        }
        SplitScreenController splitScreenController = this.splitScreenController;
        (splitScreenController == null ? null : splitScreenController).requestEnterSplitSelect(runningTaskInfo, i, rect, false, null);
    }

    public final TransitionState requireTransitionState() {
        TransitionState transitionState = this.transitionState;
        if (transitionState != null) {
            return transitionState;
        }
        throw new IllegalStateException("Expected non-null transition state");
    }

    public void setupEndDragToDesktop(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        SurfaceControl leash;
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : transitionInfo.getChanges()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if ((transitionStateRequireTransitionState instanceof TransitionState.FromSplit) && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId == ((TransitionState.FromSplit) transitionStateRequireTransitionState).otherSplitTask) {
                transaction.hide(change.getLeash());
                transaction2.hide(change.getLeash());
            } else if (change.getMode() == 2) {
                transaction.hide(change.getLeash());
                transaction2.hide(change.getLeash());
            } else {
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                if (taskInfo2 == null || taskInfo2.taskId != transitionStateRequireTransitionState.getDraggedTaskId()) {
                    ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
                    if (taskInfo3 != null && taskInfo3.getWindowingMode() == 5 && !((RootTaskDesksOrganizer) this.desksOrganizer).isDeskChange(change)) {
                        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
                        if (draggedTaskChange == null || (leash = draggedTaskChange.getLeash()) == null) {
                            throw new IllegalStateException("Expected dragged leash to be non-null");
                        }
                        int i3 = -i;
                        transaction.setRelativeLayer(change.getLeash(), leash, i3);
                        transaction2.setRelativeLayer(change.getLeash(), leash, i3);
                        arrayList.add(change);
                    }
                } else {
                    transaction.show(change.getLeash());
                    transaction2.show(change.getLeash());
                    transitionStateRequireTransitionState.setDraggedTaskChange(change);
                    DragToDesktopLayers surfaceLayers = transitionStateRequireTransitionState.getSurfaceLayers();
                    if (surfaceLayers != null) {
                        transaction.setLayer(change.getLeash(), surfaceLayers.dragLayer);
                    }
                }
            }
            i = i2;
        }
        transitionStateRequireTransitionState.setFreeformTaskChanges(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x020c  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startAnimation(android.os.IBinder r19, android.window.TransitionInfo r20, android.view.SurfaceControl.Transaction r21, android.view.SurfaceControl.Transaction r22, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r23) {
        /*
            Method dump skipped, instruction units count: 1141
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    public final Animator startCancelAnimation() {
        final TransitionState transitionStateRequireTransitionState = requireTransitionState();
        MoveToDesktopAnimator dragAnimator = transitionStateRequireTransitionState.getDragAnimator();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null) {
            throw new IllegalStateException("Expected non-null task change");
        }
        SurfaceControl leash = draggedTaskChange.getLeash();
        dragAnimator.cancelAnimator();
        PointF pointF = dragAnimator.position;
        float f = pointF.x;
        float f2 = pointF.y;
        int i = draggedTaskChange.getEndAbsBounds().left;
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.transactionSupplier.get();
        ValueAnimator duration = ValueAnimator.ofFloat(0.4f, 1.0f).setDuration(336L);
        DragToDesktopTransitionHandler$startCancelAnimation$1$1 dragToDesktopTransitionHandler$startCancelAnimation$1$1 = new DragToDesktopTransitionHandler$startCancelAnimation$1$1();
        dragToDesktopTransitionHandler$startCancelAnimation$1$1.$x = f;
        dragToDesktopTransitionHandler$startCancelAnimation$1$1.$dx = i - f;
        dragToDesktopTransitionHandler$startCancelAnimation$1$1.$y = f2;
        dragToDesktopTransitionHandler$startCancelAnimation$1$1.$dy = draggedTaskChange.getEndAbsBounds().top - f2;
        dragToDesktopTransitionHandler$startCancelAnimation$1$1.$tx = transaction;
        dragToDesktopTransitionHandler$startCancelAnimation$1$1.$sc = leash;
        VarHandle.storeStoreFence();
        duration.addUpdateListener(dragToDesktopTransitionHandler$startCancelAnimation$1$1);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$startCancelAnimation$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                transitionStateRequireTransitionState.setActiveCancelAnimation(null);
                DesktopTasksController$dragToDesktopStateListener$1 desktopTasksController$dragToDesktopStateListener$1 = this.dragToDesktopStateListener;
                if (desktopTasksController$dragToDesktopStateListener$1 != null) {
                    desktopTasksController$dragToDesktopStateListener$1.removeVisualIndicator();
                }
                this.startCancelDragToDesktopTransition();
            }
        });
        duration.start();
        return duration;
    }

    public final void startCancelDragToDesktopTransition() {
        WindowContainerToken container;
        WindowContainerToken container2;
        WindowContainerToken container3;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (transitionStateRequireTransitionState instanceof TransitionState.FromFullscreen) {
            TransitionState.FromFullscreen fromFullscreen = (TransitionState.FromFullscreen) transitionStateRequireTransitionState;
            List list = fromFullscreen.otherRootChanges;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                WindowContainerToken container4 = ((TransitionInfo.Change) it.next()).getContainer();
                if (container4 != null) {
                    arrayList.add(container4);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                windowContainerTransaction.reorder((WindowContainerToken) obj, true);
            }
            TransitionInfo.Change change = fromFullscreen.draggedTaskChange;
            if (change == null || (container3 = change.getContainer()) == null) {
                throw new IllegalStateException("Dragged task should be non-null before cancelling");
            }
            windowContainerTransaction.reorder(container3, true);
        } else {
            if (!(transitionStateRequireTransitionState instanceof TransitionState.FromSplit)) {
                throw new NoWhenBranchMatchedException();
            }
            TransitionInfo.Change change2 = ((TransitionState.FromSplit) transitionStateRequireTransitionState).splitRootChange;
            if (change2 == null || (container = change2.getContainer()) == null) {
                throw new IllegalStateException("Split root should be non-null before cancelling");
            }
            windowContainerTransaction.reorder(container, true);
        }
        TransitionInfo.Change homeChange = transitionStateRequireTransitionState.getHomeChange();
        if (homeChange == null || (container2 = homeChange.getContainer()) == null) {
            throw new IllegalStateException("Home task should be non-null before cancelling");
        }
        windowContainerTransaction.restoreTransientOrder(container2);
        transitionStateRequireTransitionState.setCancelTransitionToken(this.transitions.startTransition(1111, windowContainerTransaction, this));
    }
}
