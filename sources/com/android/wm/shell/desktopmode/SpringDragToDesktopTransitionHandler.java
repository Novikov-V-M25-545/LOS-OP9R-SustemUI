package com.android.wm.shell.desktopmode;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.MoveToDesktopAnimator;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Supplier;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SpringDragToDesktopTransitionHandler extends DragToDesktopTransitionHandler {
    public static final float FREEFORM_TASKS_ANIM_OFFSET;
    public static final float FREEFORM_TASKS_INITIAL_SCALE;
    public static final float POSITION_SPRING_DAMPING_RATIO;
    public static final float POSITION_SPRING_STIFFNESS;
    public static final float SIZE_SPRING_DAMPING_RATIO;
    public static final float SIZE_SPRING_STIFFNESS;
    public PhysicsAnimator.SpringConfig positionSpringConfig;
    public PhysicsAnimator.SpringConfig sizeSpringConfig;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new SurfaceControl.Transaction();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler$animateEndDragToDesktop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08631 implements PhysicsAnimator.UpdateListener {
        public /* synthetic */ SurfaceControl $draggedTaskLeash;
        public /* synthetic */ Rect $endBounds;
        public /* synthetic */ List $freeformTaskChanges;
        public /* synthetic */ Rect $startBounds;
        public /* synthetic */ float $startScale;
        public /* synthetic */ DragToDesktopTransitionHandler.TransitionState $state;
        public /* synthetic */ SurfaceControl.Transaction $tx;
        public /* synthetic */ SpringDragToDesktopTransitionHandler this$0;

        @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
        public final void onAnimationUpdateForProperty(Object obj) {
            Rect rect = (Rect) obj;
            float f = SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_INITIAL_SCALE;
            float animationFraction = Companion.getAnimationFraction(this.$startBounds, this.$endBounds, rect);
            float f2 = this.$startScale;
            float f3 = 1;
            float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(f3, f2, animationFraction, f2);
            float f4 = SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_ANIM_OFFSET;
            float fMax = f4 != 1.0f ? Math.max(animationFraction - f4, 0.0f) / (1.0f - f4) : 0.0f;
            float f5 = SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_INITIAL_SCALE;
            float fM2 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(f3, f5, fMax, f5);
            SurfaceControl.Transaction transaction = this.$tx;
            SurfaceControl surfaceControl = this.$draggedTaskLeash;
            List<TransitionInfo.Change> list = this.$freeformTaskChanges;
            transaction.setScale(surfaceControl, fM, fM);
            transaction.setPosition(surfaceControl, rect.left, rect.top);
            for (TransitionInfo.Change change : list) {
                float f6 = f3 - fM2;
                float f7 = 2;
                transaction.setPosition(change.getLeash(), ((change.getEndAbsBounds().width() * f6) / f7) + change.getEndAbsBounds().left, ((change.getEndAbsBounds().height() * f6) / f7) + change.getEndAbsBounds().top);
                transaction.setScale(change.getLeash(), fM2, fM2);
                transaction.setAlpha(change.getLeash(), fMax);
            }
            DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.onTaskResizeAnimationListener;
            if (exclusionRegionListenerImpl == null) {
                exclusionRegionListenerImpl = null;
            }
            exclusionRegionListenerImpl.onBoundsChange(this.$state.getDraggedTaskId(), this.$tx, rect);
        }
    }

    static {
        Companion companion = new Companion();
        FREEFORM_TASKS_INITIAL_SCALE = companion.propertyValue("freeform_tasks_initial_scale", 100.0f, 0.9f);
        FREEFORM_TASKS_ANIM_OFFSET = companion.propertyValue("freeform_tasks_anim_offset", 100.0f, 0.5f);
        POSITION_SPRING_STIFFNESS = companion.propertyValue("position_stiffness", 1.0f, 200.0f);
        POSITION_SPRING_DAMPING_RATIO = companion.propertyValue("position_damping_ratio", 100.0f, 0.75f);
        SIZE_SPRING_STIFFNESS = companion.propertyValue("size_stiffness", 1.0f, 200.0f);
        SIZE_SPRING_DAMPING_RATIO = companion.propertyValue("size_damping_ratio", 100.0f, 1.0f);
    }

    @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler
    public final void animateEndDragToDesktop(SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
        PhysicsAnimator.SpringConfig springConfig = this.sizeSpringConfig;
        PhysicsAnimator.SpringConfig springConfig2 = this.positionSpringConfig;
        DragToDesktopTransitionHandler.TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null) {
            throw new IllegalStateException("Expected non-null change of dragged task");
        }
        SurfaceControl leash = draggedTaskChange.getLeash();
        List freeformTaskChanges = transitionStateRequireTransitionState.getFreeformTaskChanges();
        Rect startAbsBounds = draggedTaskChange.getStartAbsBounds();
        Rect endAbsBounds = draggedTaskChange.getEndAbsBounds();
        MoveToDesktopAnimator dragAnimator = transitionStateRequireTransitionState.getDragAnimator();
        dragAnimator.velocityTracker.computeCurrentVelocity(1000);
        PointF pointF = new PointF(dragAnimator.velocityTracker.getXVelocity(), dragAnimator.velocityTracker.getYVelocity());
        transitionStateRequireTransitionState.getDragAnimator().cancelAnimator();
        float scale = transitionStateRequireTransitionState.getDragAnimator().getScale();
        PointF pointF2 = transitionStateRequireTransitionState.getDragAnimator().position;
        Rect rect = new Rect(startAbsBounds);
        rect.offsetTo((int) pointF2.x, (int) pointF2.y);
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat("animateEndDragToDesktop: startBounds=" + startAbsBounds + ", endBounds=" + endAbsBounds + ", startScale=" + scale + ", startPosition=" + pointF2 + ", startBoundsWithOffset=" + rect);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "SpringDragToDesktopTransitionHandler", new Object[0]);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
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
        PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(rect);
        companion.spring(FloatProperties.RECT_X, endAbsBounds.left, pointF.x, springConfig2);
        companion.spring(FloatProperties.RECT_Y, endAbsBounds.top, pointF.y, springConfig2);
        companion.spring(FloatProperties.RECT_WIDTH, endAbsBounds.width(), 0.0f, springConfig);
        companion.spring(FloatProperties.RECT_HEIGHT, endAbsBounds.height(), 0.0f, springConfig);
        C08631 c08631 = new C08631();
        c08631.$startBounds = startAbsBounds;
        c08631.$endBounds = endAbsBounds;
        c08631.$startScale = scale;
        c08631.$tx = transaction2;
        c08631.this$0 = this;
        c08631.$state = transitionStateRequireTransitionState;
        c08631.$draggedTaskLeash = leash;
        c08631.$freeformTaskChanges = freeformTaskChanges;
        VarHandle.storeStoreFence();
        companion.updateListeners.add(c08631);
        SpringDragToDesktopTransitionHandler$$ExternalSyntheticLambda0 springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0 = new SpringDragToDesktopTransitionHandler$$ExternalSyntheticLambda0();
        springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$1 = transitionStateRequireTransitionState;
        springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        companion.withEndActions(springDragToDesktopTransitionHandler$$ExternalSyntheticLambda0);
        companion.start();
    }

    @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler
    public final DragToDesktopTransitionHandler.DragToDesktopLayers calculateStartDragLayersWithDesktop(TransitionInfo transitionInfo) {
        return new DragToDesktopTransitionHandler.DragToDesktopLayers(-1, DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1), (transitionInfo.getChanges().size() * 2) - 1, transitionInfo.getChanges().size() * 2);
    }

    @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler
    public final void setupEndDragToDesktop(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        super.setupEndDragToDesktop(transitionInfo, transaction, transaction2);
        DragToDesktopTransitionHandler.TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change homeChange = transitionStateRequireTransitionState.getHomeChange();
        SurfaceControl leash = homeChange != null ? homeChange.getLeash() : null;
        if (leash == null) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "SpringDragToDesktopTransitionHandler", new Object[0]);
            ProtoLog.e(shellProtoLogGroup, "%s: home leash is null", spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        } else {
            transaction2.hide(leash);
        }
        for (TransitionInfo.Change change : transitionStateRequireTransitionState.getFreeformTaskChanges()) {
            float f = change.getEndAbsBounds().left;
            float fWidth = change.getEndAbsBounds().width();
            float f2 = FREEFORM_TASKS_INITIAL_SCALE;
            float f3 = 1 - f2;
            float f4 = 2;
            transaction.setPosition(change.getLeash(), ((fWidth * f3) / f4) + f, ((change.getEndAbsBounds().height() * f3) / f4) + change.getEndAbsBounds().top);
            transaction.setScale(change.getLeash(), f2, f2);
            transaction.setAlpha(change.getLeash(), 0.0f);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static float getAnimationFraction(Rect rect, Rect rect2, Rect rect3) {
            float fHeight;
            int iHeight;
            int iHeight2;
            if (rect.width() != rect2.width()) {
                fHeight = rect3.width() - rect.width();
                iHeight = rect2.width();
                iHeight2 = rect.width();
            } else {
                if (rect.height() == rect2.height()) {
                    String str = "same start and end sizes, returning 0: startBounds=" + rect + ", endBounds=" + rect2 + ", animBounds=" + rect3;
                    ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
                    String strConcat = "%s: ".concat(str);
                    SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "SpringDragToDesktopTransitionHandler", new Object[0]);
                    ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
                    return 0.0f;
                }
                fHeight = rect3.height() - rect.height();
                iHeight = rect2.height();
                iHeight2 = rect.height();
            }
            return fHeight / (iHeight - iHeight2);
        }

        public final float propertyValue(String str, float f, float f2) {
            return SystemProperties.getInt(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("persist.wm.debug.desktop_transitions.drag_to_desktop.", str), (int) (f2 * f)) / f;
        }

        public static /* synthetic */ void getSYSTEM_PROPERTIES_GROUP$annotations() {
        }
    }
}
