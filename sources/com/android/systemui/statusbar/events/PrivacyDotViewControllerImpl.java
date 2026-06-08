package com.android.systemui.statusbar.events;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.leak.RotationUtils;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl implements PrivacyDotViewController {
    public final SystemStatusAnimationSchedulerImpl animationScheduler;
    public View bl;
    public View br;
    public ExecutorImpl.ExecutionToken cancelRunnable;
    public final ConfigurationController configurationController;
    public final PrivacyDotViewControllerImpl$configurationListener$1 configurationListener;
    public final StatusBarContentInsetsProvider contentInsetsProvider;
    public ViewState currentViewState;
    public final int displayId;
    public final PrivacyDotViewControllerImpl$insetsChangedListener$1 insetsChangedListener;
    public final Object lock;
    public final Executor mainExecutor;
    public ViewState nextViewState;
    public final Lazy shadeDisplaysInteractor;
    public PrivacyDotViewController.ShowingListener showingListener;
    public final StatusBarStateController stateController;
    public final PrivacyDotViewControllerImpl$statusBarStateListener$1 statusBarStateListener;
    public final PrivacyDotViewControllerImpl$systemStatusAnimationCallback$1 systemStatusAnimationCallback;
    public View tl;
    public View tr;
    public final DelayableExecutor uiExecutor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AvControlsChipInteractor $avControlsChipInteractor;
        int label;
        final /* synthetic */ PrivacyDotViewControllerImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C03511 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PrivacyDotViewControllerImpl this$0;

            public /* synthetic */ C03511(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
                        synchronized (privacyDotViewControllerImpl.lock) {
                            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, false, zBooleanValue, null, null, null, null, false, 0, 0, null, null, null, 65503));
                        }
                        return Unit.INSTANCE;
                    default:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        PrivacyDotViewControllerImpl privacyDotViewControllerImpl2 = this.this$0;
                        synchronized (privacyDotViewControllerImpl2.lock) {
                            privacyDotViewControllerImpl2.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl2.nextViewState, false, false, zBooleanValue2, false, null, null, null, null, false, 0, 0, null, null, null, 65519));
                        }
                        return Unit.INSTANCE;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AvControlsChipInteractor avControlsChipInteractor, PrivacyDotViewControllerImpl privacyDotViewControllerImpl, Continuation continuation) {
            super(2, continuation);
            this.$avControlsChipInteractor = avControlsChipInteractor;
            this.this$0 = privacyDotViewControllerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$avControlsChipInteractor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlowIsShowingAvChip;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AvControlsChipInteractor avControlsChipInteractor = this.$avControlsChipInteractor;
                if (avControlsChipInteractor == null || (stateFlowIsShowingAvChip = avControlsChipInteractor.isShowingAvChip()) == null) {
                    return Unit.INSTANCE;
                }
                PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
                C03511 c03511 = new C03511(0);
                c03511.this$0 = privacyDotViewControllerImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsShowingAvChip.collect(c03511, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ShadeInteractor $shadeInteractor;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            int label;
            final /* synthetic */ PrivacyDotViewControllerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PrivacyDotViewControllerImpl privacyDotViewControllerImpl, Continuation continuation) {
                super(3, continuation);
                this.this$0 = privacyDotViewControllerImpl;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ((Boolean) obj).booleanValue();
                ((Number) obj2).intValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj3);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PrivacyDotViewControllerImpl.access$updateStatusBarState(this.this$0);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ShadeInteractor shadeInteractor, Continuation continuation) {
            super(2, continuation);
            this.$shadeInteractor = shadeInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PrivacyDotViewControllerImpl.this.new AnonymousClass2(this.$shadeInteractor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlowIsQsExpanded;
            Flow flowFlowOf;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (StatusBarConnectedDisplays.FLAG.isTrue() && ShadeWindowGoesAround.FLAG.isTrue() && PrivacyDotViewControllerImpl.this.shadeDisplaysInteractor != null) {
                    ShadeInteractor shadeInteractor = this.$shadeInteractor;
                    if (shadeInteractor == null || (flowFlowOf = ((ShadeInteractorImpl) shadeInteractor).baseShadeInteractor.isQsExpanded()) == null) {
                        flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
                    }
                    FlowKt.flowCombine(flowFlowOf, ((ShadeDisplaysInteractorImpl) PrivacyDotViewControllerImpl.this.shadeDisplaysInteractor.get()).displayId, new AnonymousClass1(PrivacyDotViewControllerImpl.this, null));
                } else {
                    ShadeInteractor shadeInteractor2 = this.$shadeInteractor;
                    if (shadeInteractor2 != null && (stateFlowIsQsExpanded = ((ShadeInteractorImpl) shadeInteractor2).baseShadeInteractor.isQsExpanded()) != null) {
                        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = PrivacyDotViewControllerImpl.this;
                        AnonymousClass1.C03511 c03511 = new AnonymousClass1.C03511(i2);
                        c03511.this$0 = privacyDotViewControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsQsExpanded.collect(c03511, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07861 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PrivacyDotViewControllerImpl this$0;

        public /* synthetic */ RunnableC07861(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewState viewStateCopy$default;
            int i;
            int i2;
            View view;
            View view2;
            View view3;
            switch (this.$r8$classId) {
                case 0:
                    PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
                    privacyDotViewControllerImpl.animationScheduler.addCallback(privacyDotViewControllerImpl.systemStatusAnimationCallback);
                    return;
                default:
                    PrivacyDotViewControllerImpl privacyDotViewControllerImpl2 = this.this$0;
                    synchronized (privacyDotViewControllerImpl2.lock) {
                        viewStateCopy$default = ViewState.copy$default(privacyDotViewControllerImpl2.nextViewState, false, false, false, false, null, null, null, null, false, 0, 0, null, null, null, 65535);
                    }
                    Objects.toString(viewStateCopy$default);
                    boolean z = viewStateCopy$default.viewInitialized;
                    boolean z2 = viewStateCopy$default.layoutRtl;
                    int i3 = viewStateCopy$default.paddingTop;
                    int i4 = viewStateCopy$default.rotation;
                    String str = viewStateCopy$default.contentDescription;
                    if (z && !viewStateCopy$default.equals(privacyDotViewControllerImpl2.currentViewState)) {
                        boolean zAreEqual = Intrinsics.areEqual(viewStateCopy$default.designatedCorner, privacyDotViewControllerImpl2.currentViewState.designatedCorner);
                        if (i4 != privacyDotViewControllerImpl2.currentViewState.rotation || !zAreEqual) {
                            for (View view4 : privacyDotViewControllerImpl2.getViews()) {
                                view4.setPadding(0, i3, 0, 0);
                                int index = privacyDotViewControllerImpl2.cornerForView(view4).getIndex() - i4;
                                if (index < 0) {
                                    index += 4;
                                }
                                PrivacyDotCorner privacyDotCorner = (PrivacyDotCorner) PrivacyDotCorner.$ENTRIES.get(index);
                                ((FrameLayout.LayoutParams) view4.getLayoutParams()).gravity = privacyDotCorner.getGravity();
                                ((FrameLayout.LayoutParams) view4.requireViewById(R.id.privacy_dot).getLayoutParams()).gravity = privacyDotCorner.getInnerGravity();
                            }
                        }
                        ViewState viewState = privacyDotViewControllerImpl2.currentViewState;
                        if (i4 != viewState.rotation || z2 != viewState.layoutRtl || !Intrinsics.areEqual(viewStateCopy$default.portraitRect, viewState.portraitRect) || !Intrinsics.areEqual(viewStateCopy$default.landscapeRect, viewState.landscapeRect) || !Intrinsics.areEqual(viewStateCopy$default.upsideDownRect, viewState.upsideDownRect) || !Intrinsics.areEqual(viewStateCopy$default.seascapeRect, viewState.seascapeRect)) {
                            Point point = new Point();
                            View view5 = privacyDotViewControllerImpl2.tl;
                            if (view5 == null) {
                                view5 = null;
                            }
                            Display display = view5.getContext().getDisplay();
                            if (display != null) {
                                display.getRealSize(point);
                            }
                            View view6 = privacyDotViewControllerImpl2.tl;
                            if (view6 == null) {
                                view6 = null;
                            }
                            int exactRotation = RotationUtils.getExactRotation(view6.getContext());
                            if (exactRotation == 1 || exactRotation == 3) {
                                i = point.y;
                                i2 = point.x;
                            } else {
                                i = point.x;
                                i2 = point.y;
                            }
                            View view7 = privacyDotViewControllerImpl2.tl;
                            if (view7 == null) {
                                view7 = null;
                            }
                            Rect rectContentRectForRotation = viewStateCopy$default.contentRectForRotation(privacyDotViewControllerImpl2.activeRotationForCorner(view7, z2));
                            View view8 = privacyDotViewControllerImpl2.tl;
                            if (view8 == null) {
                                view8 = null;
                            }
                            view8.setPadding(0, i3, 0, 0);
                            View view9 = privacyDotViewControllerImpl2.tl;
                            if (view9 == null) {
                                view9 = null;
                            }
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view9.getLayoutParams();
                            layoutParams.topMargin = rectContentRectForRotation.top;
                            layoutParams.height = rectContentRectForRotation.height();
                            if (z2) {
                                layoutParams.width = rectContentRectForRotation.left;
                            } else {
                                layoutParams.width = i2 - rectContentRectForRotation.right;
                            }
                            View view10 = privacyDotViewControllerImpl2.tr;
                            if (view10 == null) {
                                view10 = null;
                            }
                            Rect rectContentRectForRotation2 = viewStateCopy$default.contentRectForRotation(privacyDotViewControllerImpl2.activeRotationForCorner(view10, z2));
                            View view11 = privacyDotViewControllerImpl2.tr;
                            if (view11 == null) {
                                view11 = null;
                            }
                            view11.setPadding(0, i3, 0, 0);
                            View view12 = privacyDotViewControllerImpl2.tr;
                            if (view12 == null) {
                                view12 = null;
                            }
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view12.getLayoutParams();
                            layoutParams2.topMargin = rectContentRectForRotation2.top;
                            layoutParams2.height = rectContentRectForRotation2.height();
                            if (z2) {
                                layoutParams2.width = rectContentRectForRotation2.left;
                            } else {
                                layoutParams2.width = i - rectContentRectForRotation2.right;
                            }
                            View view13 = privacyDotViewControllerImpl2.br;
                            if (view13 == null) {
                                view13 = null;
                            }
                            Rect rectContentRectForRotation3 = viewStateCopy$default.contentRectForRotation(privacyDotViewControllerImpl2.activeRotationForCorner(view13, z2));
                            View view14 = privacyDotViewControllerImpl2.br;
                            if (view14 == null) {
                                view14 = null;
                            }
                            view14.setPadding(0, i3, 0, 0);
                            View view15 = privacyDotViewControllerImpl2.br;
                            if (view15 == null) {
                                view15 = null;
                            }
                            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) view15.getLayoutParams();
                            layoutParams3.topMargin = rectContentRectForRotation3.top;
                            layoutParams3.height = rectContentRectForRotation3.height();
                            if (z2) {
                                layoutParams3.width = rectContentRectForRotation3.left;
                            } else {
                                layoutParams3.width = i2 - rectContentRectForRotation3.right;
                            }
                            View view16 = privacyDotViewControllerImpl2.bl;
                            if (view16 == null) {
                                view16 = null;
                            }
                            Rect rectContentRectForRotation4 = viewStateCopy$default.contentRectForRotation(privacyDotViewControllerImpl2.activeRotationForCorner(view16, z2));
                            View view17 = privacyDotViewControllerImpl2.bl;
                            if (view17 == null) {
                                view17 = null;
                            }
                            view17.setPadding(0, i3, 0, 0);
                            View view18 = privacyDotViewControllerImpl2.bl;
                            if (view18 == null) {
                                view18 = null;
                            }
                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view18.getLayoutParams();
                            layoutParams4.topMargin = rectContentRectForRotation4.top;
                            layoutParams4.height = rectContentRectForRotation4.height();
                            if (z2) {
                                layoutParams4.width = rectContentRectForRotation4.left;
                            } else {
                                layoutParams4.width = i - rectContentRectForRotation4.right;
                            }
                            Iterator it = privacyDotViewControllerImpl2.getViews().iterator();
                            while (it.hasNext()) {
                                ((View) it.next()).requestLayout();
                            }
                        }
                        if (!zAreEqual) {
                            View view19 = privacyDotViewControllerImpl2.currentViewState.designatedCorner;
                            if (view19 != null) {
                                view19.setContentDescription(null);
                            }
                            View view20 = viewStateCopy$default.designatedCorner;
                            if (view20 != null) {
                                view20.setContentDescription(str);
                            }
                            View view21 = viewStateCopy$default.designatedCorner;
                            if (viewStateCopy$default.shouldShowDot()) {
                                PrivacyDotViewController.ShowingListener showingListener = privacyDotViewControllerImpl2.showingListener;
                                if (showingListener != null) {
                                    showingListener.onPrivacyDotShown(view21);
                                }
                                if (view21 != null) {
                                    view21.clearAnimation();
                                    view21.setVisibility(0);
                                    view21.setAlpha(0.0f);
                                    view21.animate().alpha(1.0f).setDuration(300L).start();
                                }
                            }
                        } else if (!Intrinsics.areEqual(str, privacyDotViewControllerImpl2.currentViewState.contentDescription) && (view = viewStateCopy$default.designatedCorner) != null) {
                            view.setContentDescription(str);
                        }
                        boolean zShouldShowDot = viewStateCopy$default.shouldShowDot();
                        if (zShouldShowDot != privacyDotViewControllerImpl2.currentViewState.shouldShowDot()) {
                            if (zShouldShowDot && (view3 = viewStateCopy$default.designatedCorner) != null) {
                                view3.clearAnimation();
                                view3.setVisibility(0);
                                view3.setAlpha(0.0f);
                                view3.animate().alpha(1.0f).setDuration(160L).setInterpolator(Interpolators.ALPHA_IN).start();
                                PrivacyDotViewController.ShowingListener showingListener2 = privacyDotViewControllerImpl2.showingListener;
                                if (showingListener2 != null) {
                                    showingListener2.onPrivacyDotShown(view3);
                                }
                            } else if (!zShouldShowDot && (view2 = viewStateCopy$default.designatedCorner) != null) {
                                view2.clearAnimation();
                                ViewPropertyAnimator viewPropertyAnimatorAlpha = view2.animate().setDuration(160L).setInterpolator(Interpolators.ALPHA_OUT).alpha(0.0f);
                                PrivacyDotViewControllerImpl$hideDotView$1 privacyDotViewControllerImpl$hideDotView$1 = new PrivacyDotViewControllerImpl$hideDotView$1();
                                privacyDotViewControllerImpl$hideDotView$1.$dot = view2;
                                privacyDotViewControllerImpl$hideDotView$1.this$0 = privacyDotViewControllerImpl2;
                                VarHandle.storeStoreFence();
                                viewPropertyAnimatorAlpha.withEndAction(privacyDotViewControllerImpl$hideDotView$1).start();
                            }
                        }
                        privacyDotViewControllerImpl2.currentViewState = viewStateCopy$default;
                        return;
                    }
                    return;
            }
        }
    }

    public PrivacyDotViewControllerImpl(Executor executor, CoroutineScope coroutineScope, StatusBarStateController statusBarStateController, ConfigurationController configurationController, StatusBarContentInsetsProvider statusBarContentInsetsProvider, SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl, ShadeInteractor shadeInteractor, AvControlsChipInteractor avControlsChipInteractor, DelayableExecutor delayableExecutor, int i, Lazy lazy) {
        this.mainExecutor = executor;
        this.stateController = statusBarStateController;
        this.configurationController = configurationController;
        this.contentInsetsProvider = statusBarContentInsetsProvider;
        this.animationScheduler = systemStatusAnimationSchedulerImpl;
        this.uiExecutor = delayableExecutor;
        this.displayId = i;
        this.shadeDisplaysInteractor = lazy;
        ViewState viewState = new ViewState(false, false, false, false, false, false, null, null, null, null, false, 0, 0, null, null, null);
        this.currentViewState = viewState;
        this.nextViewState = ViewState.copy$default(viewState, false, false, false, false, null, null, null, null, false, 0, 0, null, null, null, 65535);
        this.lock = new Object();
        PrivacyDotViewControllerImpl$insetsChangedListener$1 privacyDotViewControllerImpl$insetsChangedListener$1 = new PrivacyDotViewControllerImpl$insetsChangedListener$1();
        privacyDotViewControllerImpl$insetsChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.insetsChangedListener = privacyDotViewControllerImpl$insetsChangedListener$1;
        PrivacyDotViewControllerImpl$configurationListener$1 privacyDotViewControllerImpl$configurationListener$1 = new PrivacyDotViewControllerImpl$configurationListener$1();
        privacyDotViewControllerImpl$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = privacyDotViewControllerImpl$configurationListener$1;
        PrivacyDotViewControllerImpl$statusBarStateListener$1 privacyDotViewControllerImpl$statusBarStateListener$1 = new PrivacyDotViewControllerImpl$statusBarStateListener$1();
        privacyDotViewControllerImpl$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = privacyDotViewControllerImpl$statusBarStateListener$1;
        ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).addCallback(privacyDotViewControllerImpl$insetsChangedListener$1);
        configurationController.addCallback(privacyDotViewControllerImpl$configurationListener$1);
        statusBarStateController.addCallback(privacyDotViewControllerImpl$statusBarStateListener$1);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(avControlsChipInteractor, this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(shadeInteractor, null), 7);
        PrivacyDotViewControllerImpl$systemStatusAnimationCallback$1 privacyDotViewControllerImpl$systemStatusAnimationCallback$1 = new PrivacyDotViewControllerImpl$systemStatusAnimationCallback$1();
        privacyDotViewControllerImpl$systemStatusAnimationCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.systemStatusAnimationCallback = privacyDotViewControllerImpl$systemStatusAnimationCallback$1;
    }

    public static final void access$updateStatusBarState(PrivacyDotViewControllerImpl privacyDotViewControllerImpl) {
        synchronized (privacyDotViewControllerImpl.lock) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, privacyDotViewControllerImpl.isShadeInQs(), false, false, null, null, null, null, false, 0, 0, null, null, null, 65527));
        }
    }

    public final int activeRotationForCorner(View view, boolean z) {
        View view2 = this.tr;
        if (view2 == null) {
            view2 = null;
        }
        if (Intrinsics.areEqual(view, view2)) {
            return z ? 1 : 0;
        }
        View view3 = this.tl;
        if (view3 == null) {
            view3 = null;
        }
        if (Intrinsics.areEqual(view, view3)) {
            return z ? 0 : 3;
        }
        View view4 = this.br;
        return Intrinsics.areEqual(view, view4 != null ? view4 : null) ? z ? 2 : 1 : z ? 3 : 2;
    }

    public final PrivacyDotCorner cornerForView(View view) {
        View view2 = this.tl;
        if (view2 == null) {
            view2 = null;
        }
        if (Intrinsics.areEqual(view, view2)) {
            return PrivacyDotCorner.TopLeft;
        }
        View view3 = this.tr;
        if (view3 == null) {
            view3 = null;
        }
        if (Intrinsics.areEqual(view, view3)) {
            return PrivacyDotCorner.TopRight;
        }
        View view4 = this.bl;
        if (view4 == null) {
            view4 = null;
        }
        if (Intrinsics.areEqual(view, view4)) {
            return PrivacyDotCorner.BottomLeft;
        }
        View view5 = this.br;
        if (Intrinsics.areEqual(view, view5 != null ? view5 : null)) {
            return PrivacyDotCorner.BottomRight;
        }
        throw new IllegalArgumentException("not a corner view");
    }

    public final Sequence getViews() {
        View view = this.tl;
        if (view == null) {
            return EmptySequence.INSTANCE;
        }
        View[] viewArr = new View[4];
        if (view == null) {
            view = null;
        }
        viewArr[0] = view;
        View view2 = this.tr;
        if (view2 == null) {
            view2 = null;
        }
        viewArr[1] = view2;
        View view3 = this.br;
        if (view3 == null) {
            view3 = null;
        }
        viewArr[2] = view3;
        View view4 = this.bl;
        viewArr[3] = view4 != null ? view4 : null;
        return ArraysKt.asSequence(viewArr);
    }

    public final void initialize(View view, View view2, View view3, View view4) {
        View view5 = this.tl;
        if (view5 != null && this.tr != null && this.bl != null && this.br != null && Intrinsics.areEqual(view5, view)) {
            View view6 = this.tr;
            if (view6 == null) {
                view6 = null;
            }
            if (Intrinsics.areEqual(view6, view2)) {
                View view7 = this.bl;
                if (view7 == null) {
                    view7 = null;
                }
                if (Intrinsics.areEqual(view7, view3)) {
                    View view8 = this.br;
                    if (view8 == null) {
                        view8 = null;
                    }
                    if (Intrinsics.areEqual(view8, view4)) {
                        return;
                    }
                }
            }
        }
        this.tl = view;
        this.tr = view2;
        this.bl = view3;
        this.br = view4;
        boolean zIsLayoutRtl = this.configurationController.isLayoutRtl();
        View view9 = this.tl;
        if (view9 == null) {
            view9 = null;
        }
        View viewSelectDesignatedCorner = selectDesignatedCorner(RotationUtils.getExactRotation(view9.getContext()), zIsLayoutRtl);
        PrivacyDotCorner privacyDotCornerCornerForView = viewSelectDesignatedCorner != null ? cornerForView(viewSelectDesignatedCorner) : null;
        Executor executor = this.mainExecutor;
        RunnableC07861 runnableC07861 = new RunnableC07861(0);
        runnableC07861.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC07861);
        Rect statusBarContentAreaForRotation = ((StatusBarContentInsetsProviderImpl) this.contentInsetsProvider).getStatusBarContentAreaForRotation(3);
        Rect statusBarContentAreaForRotation2 = ((StatusBarContentInsetsProviderImpl) this.contentInsetsProvider).getStatusBarContentAreaForRotation(0);
        Rect statusBarContentAreaForRotation3 = ((StatusBarContentInsetsProviderImpl) this.contentInsetsProvider).getStatusBarContentAreaForRotation(1);
        Rect statusBarContentAreaForRotation4 = ((StatusBarContentInsetsProviderImpl) this.contentInsetsProvider).getStatusBarContentAreaForRotation(2);
        int dimensionPixelSize = ((StatusBarContentInsetsProviderImpl) this.contentInsetsProvider).context.getResources().getDimensionPixelSize(R.dimen.status_bar_padding_top);
        synchronized (this.lock) {
            setNextViewState(ViewState.copy$default(this.nextViewState, false, false, false, false, statusBarContentAreaForRotation2, statusBarContentAreaForRotation3, statusBarContentAreaForRotation4, statusBarContentAreaForRotation, zIsLayoutRtl, 0, dimensionPixelSize, privacyDotCornerCornerForView, viewSelectDesignatedCorner, null, 34878));
        }
    }

    public final boolean isShadeInQs() {
        Lazy lazy;
        StatusBarStateController statusBarStateController = this.stateController;
        boolean z = statusBarStateController.isExpanded() && statusBarStateController.getState() == 0;
        if (StatusBarConnectedDisplays.FLAG.isTrue() && ShadeWindowGoesAround.FLAG.isTrue() && (lazy = this.shadeDisplaysInteractor) != null) {
            z = z && ((Number) ((ShadeDisplaysInteractorImpl) lazy.get()).displayId.getValue()).intValue() == this.displayId;
        }
        return z || statusBarStateController.getState() == 2;
    }

    public final View selectDesignatedCorner(int i, boolean z) {
        View view = this.tl;
        if (view == null) {
            return null;
        }
        if (i == 0) {
            if (z) {
                if (view == null) {
                    return null;
                }
                return view;
            }
            View view2 = this.tr;
            if (view2 == null) {
                return null;
            }
            return view2;
        }
        if (i == 1) {
            if (z) {
                View view3 = this.tr;
                if (view3 == null) {
                    return null;
                }
                return view3;
            }
            View view4 = this.br;
            if (view4 == null) {
                return null;
            }
            return view4;
        }
        if (i == 2) {
            if (z) {
                View view5 = this.br;
                if (view5 == null) {
                    return null;
                }
                return view5;
            }
            View view6 = this.bl;
            if (view6 == null) {
                return null;
            }
            return view6;
        }
        if (i != 3) {
            throw new IllegalStateException("unknown rotation");
        }
        if (!z) {
            if (view == null) {
                return null;
            }
            return view;
        }
        View view7 = this.bl;
        if (view7 == null) {
            return null;
        }
        return view7;
    }

    public final void setCornerVisibilities() {
        for (View view : getViews()) {
            view.setVisibility(4);
            PrivacyDotViewController.ShowingListener showingListener = this.showingListener;
            if (showingListener != null) {
                showingListener.onPrivacyDotHidden(view);
            }
        }
    }

    public final void setNextViewState(ViewState viewState) {
        this.nextViewState = viewState;
        ExecutorImpl.ExecutionToken executionToken = this.cancelRunnable;
        if (executionToken != null) {
            executionToken.run();
        }
        RunnableC07861 runnableC07861 = new RunnableC07861(1);
        runnableC07861.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelRunnable = this.uiExecutor.executeDelayed(runnableC07861, 100L);
    }
}
