package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.animation.ValueAnimator;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.common.ui.view.ViewExtKt$onLayoutChanged$1;
import com.android.systemui.common.ui.view.ViewExtKt$onLayoutChanged$2;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.ui.viewmodel.ViewStateAccessor;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLogger;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedNotificationContainerBinder {
    public final SharedNotificationContainerBinder$$ExternalSyntheticLambda0 calculateMaxNotifications;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final NotificationStackScrollLayoutController controller;
    public final KeyguardInteractor keyguardInteractor;
    public final CoroutineDispatcher mainImmediateDispatcher;
    public final NotificationStackSizeCalculator notificationStackSizeCalculator;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ SharedNotificationContainer $view;
        final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SharedNotificationContainerBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03791 extends SuspendLambda implements Function2 {
            final /* synthetic */ SharedNotificationContainer $view;
            final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SharedNotificationContainerBinder this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03801 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainer $view;
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C03811 implements FlowCollector {
                    public /* synthetic */ SharedNotificationContainer $view;
                    public /* synthetic */ SharedNotificationContainerBinder this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        SharedNotificationContainerViewModel.ConfigurationBasedDimensions configurationBasedDimensions = (SharedNotificationContainerViewModel.ConfigurationBasedDimensions) obj;
                        SharedNotificationContainer sharedNotificationContainer = this.$view;
                        SharedNotificationContainerViewModel.HorizontalPosition horizontalPosition = configurationBasedDimensions.horizontalPosition;
                        int i = configurationBasedDimensions.marginStart;
                        int i2 = configurationBasedDimensions.marginTop;
                        int i3 = configurationBasedDimensions.marginEnd;
                        int i4 = configurationBasedDimensions.marginBottom;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController = sharedNotificationContainerBinder.controller;
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = sharedNotificationContainerBinder.controller;
                        float alpha = notificationStackScrollLayoutController.mView.getAlpha();
                        sharedNotificationContainer.getClass();
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.clone(sharedNotificationContainer.baseConstraintSet);
                        int i5 = horizontalPosition instanceof SharedNotificationContainerViewModel.HorizontalPosition.MiddleToEdge ? R.id.nssl_guideline : 0;
                        constraintSet.setAlpha(R.id.notification_stack_scroller, alpha);
                        constraintSet.connect(R.id.notification_stack_scroller, 6, i5, 6, i);
                        constraintSet.connect(R.id.notification_stack_scroller, 7, 0, 7, i3);
                        constraintSet.connect(R.id.notification_stack_scroller, 4, 0, 4, i4);
                        constraintSet.connect(R.id.notification_stack_scroller, 3, 0, 3, i2);
                        constraintSet.applyTo(sharedNotificationContainer);
                        notificationStackScrollLayoutController2.setOverExpansion(0.0f);
                        notificationStackScrollLayoutController2.setOverScrollAmount(0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03801(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.$view = sharedNotificationContainer;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03801(this.$viewModel, this.$view, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03801) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.configurationBasedDimensions;
                        SharedNotificationContainer sharedNotificationContainer = this.$view;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03811 c03811 = new C03811();
                        c03811.$view = sharedNotificationContainer;
                        c03811.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c03811, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03791(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = sharedNotificationContainerViewModel;
                this.$view = sharedNotificationContainer;
                this.this$0 = sharedNotificationContainerBinder;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03791 c03791 = new C03791(this.$viewModel, this.$view, this.this$0, continuation);
                c03791.L$0 = obj;
                return c03791;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C03791 c03791 = (C03791) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c03791.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new C03801(this.$viewModel, this.$view, this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = sharedNotificationContainerViewModel;
            this.$view = sharedNotificationContainer;
            this.this$0 = sharedNotificationContainerBinder;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$view, this.this$0, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C03791 c03791 = new C03791(this.$viewModel, this.$view, this.this$0, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03791, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ SharedNotificationContainer $view;
        final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
        final /* synthetic */ ViewStateAccessor $viewState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ SharedNotificationContainer $view;
            final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
            final /* synthetic */ ViewStateAccessor $viewState;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SharedNotificationContainerBinder this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03821 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C03831 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object this$0;

                    public /* synthetic */ C03831(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        NotificationStackScrollLayout notificationStackScrollLayout;
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                if (((Boolean) obj).booleanValue()) {
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    SharedNotificationContainerBinder sharedNotificationContainerBinder = (SharedNotificationContainerBinder) this.this$0;
                                    valueAnimatorOfFloat.setDuration(250L);
                                    SharedNotificationContainerBinder$bind$2$1$1$1$1$1 sharedNotificationContainerBinder$bind$2$1$1$1$1$1 = new SharedNotificationContainerBinder$bind$2$1$1$1$1$1();
                                    sharedNotificationContainerBinder$bind$2$1$1$1$1$1.this$0 = sharedNotificationContainerBinder;
                                    VarHandle.storeStoreFence();
                                    valueAnimatorOfFloat.addUpdateListener(sharedNotificationContainerBinder$bind$2$1$1$1$1$1);
                                    valueAnimatorOfFloat.start();
                                }
                                break;
                            case 1:
                                float fFloatValue = ((Number) obj).floatValue();
                                NotificationStackScrollLayoutController notificationStackScrollLayoutController = ((SharedNotificationContainerBinder) this.this$0).controller;
                                notificationStackScrollLayoutController.mMaxAlphaForGlanceableHub = fFloatValue;
                                notificationStackScrollLayoutController.updateAlpha();
                                break;
                            case 2:
                                int iIntValue = ((Number) obj).intValue();
                                NotificationStackScrollLayout notificationStackScrollLayout2 = ((SharedNotificationContainerBinder) this.this$0).controller.mNotificationListContainer.this$0.mView;
                                if (notificationStackScrollLayout2.mMaxDisplayedNotifications != iIntValue) {
                                    NotificationStackScrollLogger notificationStackScrollLogger = notificationStackScrollLayout2.mLogger;
                                    if (notificationStackScrollLogger != null) {
                                        LogBuffer logBuffer = notificationStackScrollLogger.notificationRenderBuffer;
                                        LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(1), null);
                                        ((LogMessageImpl) logMessageObtain).int1 = iIntValue;
                                        logBuffer.commit(logMessageObtain);
                                    }
                                    notificationStackScrollLayout2.mMaxDisplayedNotifications = iIntValue;
                                    notificationStackScrollLayout2.updateContentHeight();
                                    notificationStackScrollLayout2.notifyHeightChangeListener(notificationStackScrollLayout2.mShelf, false);
                                }
                                break;
                            case 3:
                                NotificationContainerBounds notificationContainerBounds = (NotificationContainerBounds) obj;
                                SharedNotificationContainerBinder sharedNotificationContainerBinder2 = (SharedNotificationContainerBinder) this.this$0;
                                boolean z = notificationContainerBounds.isAnimated || !((notificationStackScrollLayout = sharedNotificationContainerBinder2.controller.mView) == null || !notificationStackScrollLayout.mNeedsAnimation || (notificationStackScrollLayout.mChildrenToAddAnimated.isEmpty() && notificationStackScrollLayout.mChildrenToRemoveAnimated.isEmpty()));
                                NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = sharedNotificationContainerBinder2.controller;
                                float f = notificationContainerBounds.top;
                                NotificationStackScrollLayout notificationStackScrollLayout3 = notificationStackScrollLayoutController2.mView;
                                int i2 = (int) f;
                                if (notificationStackScrollLayout3.getLayoutMinHeightInternal() + i2 > notificationStackScrollLayout3.getHeight()) {
                                    notificationStackScrollLayout3.mTopPaddingOverflow = r5 - notificationStackScrollLayout3.getHeight();
                                } else {
                                    notificationStackScrollLayout3.mTopPaddingOverflow = 0.0f;
                                }
                                AmbientState ambientState = notificationStackScrollLayout3.mAmbientState;
                                if (ambientState.mTopPadding != i2) {
                                    ambientState.mTopPadding = i2;
                                    boolean z2 = (z && !notificationStackScrollLayout3.mKeyguardBypassEnabled) || notificationStackScrollLayout3.mAnimateNextTopPaddingChange;
                                    notificationStackScrollLayout3.updateAlgorithmHeightAndPadding();
                                    notificationStackScrollLayout3.updateContentHeight();
                                    if (notificationStackScrollLayout3.mAmbientState.isOnKeyguard() && !notificationStackScrollLayout3.mShouldUseSplitNotificationShade && notificationStackScrollLayout3.mShouldSkipTopPaddingAnimationAfterFold) {
                                        notificationStackScrollLayout3.mShouldSkipTopPaddingAnimationAfterFold = false;
                                    } else if (z2 && notificationStackScrollLayout3.mAnimationsEnabled && notificationStackScrollLayout3.mIsExpanded) {
                                        notificationStackScrollLayout3.mTopPaddingNeedsAnimation = true;
                                        notificationStackScrollLayout3.mNeedsAnimation = true;
                                    }
                                    notificationStackScrollLayout3.updateStackPosition(false);
                                    notificationStackScrollLayout3.requestChildrenUpdate();
                                    notificationStackScrollLayout3.notifyHeightChangeListener(null, z2);
                                    notificationStackScrollLayout3.mAnimateNextTopPaddingChange = false;
                                }
                                notificationStackScrollLayout3.setExpandedHeight(notificationStackScrollLayout3.mExpandedHeight);
                                break;
                            case 4:
                                ((SharedNotificationContainerBinder) this.this$0).controller.mView.setTranslationY(((Number) obj).floatValue());
                                break;
                            case 5:
                                ClockEventController$$ExternalSyntheticOutline0.m(((Number) r8.component2()).intValue() + ((Number) ((Pair) obj).component1()).floatValue(), ((SharedNotificationContainerBinder) this.this$0).keyguardInteractor.wallpaperFocalAreaInteractor.wallpaperFocalAreaRepository.notificationStackAbsoluteBottom, (Object) null);
                                break;
                            case 6:
                                ((SharedNotificationContainerBinder) this.this$0).controller.mView.setTranslationX(((Number) obj).floatValue());
                                break;
                            case 7:
                                ((SharedNotificationContainerBinder) this.this$0).controller.setMaxAlphaForKeyguard("SharedNotificationContainerVB", ((Number) obj).floatValue());
                                break;
                            case 8:
                                float fFloatValue2 = ((Number) obj).floatValue();
                                NotificationStackScrollLayoutController notificationStackScrollLayoutController3 = ((SharedNotificationContainerBinder) this.this$0).controller;
                                notificationStackScrollLayoutController3.mMaxAlphaFromView = fFloatValue2;
                                notificationStackScrollLayoutController3.updateAlpha();
                                break;
                            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                                float fFloatValue3 = ((Number) obj).floatValue();
                                NotificationStackScrollLayout notificationStackScrollLayout4 = ((SharedNotificationContainerBinder) this.this$0).controller.mView;
                                if (fFloatValue3 <= 0.0f) {
                                    if (NotificationStackScrollLayoutController.DEBUG) {
                                        Log.d("StackScrollerController", "Resetting blur RenderEffect for NotificationStackScrollLayoutController");
                                    }
                                    notificationStackScrollLayout4.setRenderEffect(null);
                                } else {
                                    String str = "Setting blur RenderEffect for NotificationStackScrollLayoutController with radius " + fFloatValue3;
                                    if (NotificationStackScrollLayoutController.DEBUG) {
                                        Log.d("StackScrollerController", str);
                                    }
                                    notificationStackScrollLayout4.setRenderEffect(RenderEffect.createBlurEffect(fFloatValue3, fFloatValue3, Shader.TileMode.CLAMP));
                                }
                                break;
                            default:
                                float fFloatValue4 = ((Number) obj).floatValue();
                                SharedNotificationContainer sharedNotificationContainer = (SharedNotificationContainer) this.this$0;
                                sharedNotificationContainer.setScaleX(fFloatValue4);
                                sharedNotificationContainer.setScaleY(fFloatValue4);
                                break;
                        }
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03821(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03821(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03821) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.shadeCollapseFadeIn;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03831 c03831 = new C03831(0);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$10, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass10 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass10(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.glanceableHubAlpha;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(i2);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$11, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass11 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainer $view;
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass11(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.$view = sharedNotificationContainer;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass11(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.viewScale;
                        SharedNotificationContainer sharedNotificationContainer = this.$view;
                        C03821.C03831 c03831 = new C03821.C03831(10);
                        c03831.this$0 = sharedNotificationContainer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03842 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03842(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03842(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03842) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow maxNotifications = this.$viewModel.getMaxNotifications(this.this$0.calculateMaxNotifications);
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(2);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (maxNotifications.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlow = (StateFlow) this.$viewModel.bounds$delegate.getValue();
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(3);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlow.collect(c03831, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.translationY;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(4);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$5$5, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class C03855 extends AdaptedFunctionReference implements Function3 {
                    public static final C03855 INSTANCE = new C03855();

                    public C03855() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair(new Float(((Number) obj).floatValue()), new Integer(((Number) obj2).intValue()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SharedNotificationContainerViewModel sharedNotificationContainerViewModel = this.$viewModel;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        SharedNotificationContainerBinder$$ExternalSyntheticLambda0 sharedNotificationContainerBinder$$ExternalSyntheticLambda0 = sharedNotificationContainerBinder.calculateMaxNotifications;
                        SharedNotificationContainerBinder$$ExternalSyntheticLambda2 sharedNotificationContainerBinder$$ExternalSyntheticLambda2 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda2(i2);
                        sharedNotificationContainerBinder$$ExternalSyntheticLambda2.f$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        ChannelFlowTransformLatest notificationStackAbsoluteBottomOnLockscreen = sharedNotificationContainerViewModel.getNotificationStackAbsoluteBottomOnLockscreen(sharedNotificationContainerBinder$$ExternalSyntheticLambda0, sharedNotificationContainerBinder$$ExternalSyntheticLambda2);
                        SafeFlow safeFlow = this.$viewModel.configurationBasedDimensions;
                        SharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 sharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 = new SharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1();
                        sharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = safeFlow;
                        VarHandle.storeStoreFence();
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(notificationStackAbsoluteBottomOnLockscreen, sharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1, C03855.INSTANCE);
                        SharedNotificationContainerBinder sharedNotificationContainerBinder2 = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(5);
                        c03831.this$0 = sharedNotificationContainerBinder2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.translationX;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(6);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                final /* synthetic */ ViewStateAccessor $viewState;
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, ViewStateAccessor viewStateAccessor, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.$viewState = viewStateAccessor;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$viewModel, this.$viewState, this.this$0, continuation);
                    anonymousClass7.L$0 = obj;
                    return anonymousClass7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlowKeyguardAlpha = this.$viewModel.keyguardAlpha(this.$viewState, coroutineScope);
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(7);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.L$0 = null;
                        this.label = 1;
                        if (safeFlowKeyguardAlpha.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$8, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.panelAlpha;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(8);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c03831, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$9, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SafeFlow safeFlow = this.$viewModel.blurRadius;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C03821.C03831 c03831 = new C03821.C03831(9);
                        c03831.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (safeFlow.collect(c03831, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SharedNotificationContainerBinder sharedNotificationContainerBinder, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, ViewStateAccessor viewStateAccessor, SharedNotificationContainer sharedNotificationContainer, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sharedNotificationContainerBinder;
                this.$viewModel = sharedNotificationContainerViewModel;
                this.$viewState = viewStateAccessor;
                this.$view = sharedNotificationContainer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$viewModel, this.$viewState, this.$view, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new C03821(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new C03842(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$viewModel, this.$viewState, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass9(this.$viewModel, this.this$0, null), 3);
                if (this.this$0.communalSettingsInteractor.isCommunalFlagEnabled()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass10(this.$viewModel, this.this$0, null), 3);
                    BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass11(this.$viewModel, this.$view, null), 3);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, ViewStateAccessor viewStateAccessor, SharedNotificationContainer sharedNotificationContainer, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = sharedNotificationContainerViewModel;
            this.$viewState = viewStateAccessor;
            this.$view = sharedNotificationContainer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = SharedNotificationContainerBinder.this.new AnonymousClass2(this.$viewModel, this.$viewState, this.$view, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SharedNotificationContainerBinder.this, this.$viewModel, this.$viewState, this.$view, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SharedNotificationContainerViewModel $viewModel;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.$viewModel.notificationStackChanged();
                    break;
                default:
                    StateFlowImpl stateFlowImpl = this.$viewModel.interactor.notificationStackChangedInstant;
                    stateFlowImpl.updateState(null, Long.valueOf(((Number) stateFlowImpl.getValue()).longValue() + 1));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements DisposableHandle {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SharedNotificationContainerBinder this$0;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.controller.mView.mOnHeightChangedRunnable = null;
                    break;
                default:
                    this.this$0.controller.mView.mOnKeyguardTopLevelNotificationRemovedRunnable = null;
                    break;
            }
        }
    }

    public SharedNotificationContainerBinder(NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationStackSizeCalculator notificationStackSizeCalculator, NotificationScrollViewBinder notificationScrollViewBinder, CommunalSettingsInteractor communalSettingsInteractor, CoroutineDispatcher coroutineDispatcher, KeyguardInteractor keyguardInteractor) {
        this.controller = notificationStackScrollLayoutController;
        this.notificationStackSizeCalculator = notificationStackSizeCalculator;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.mainImmediateDispatcher = coroutineDispatcher;
        this.keyguardInteractor = keyguardInteractor;
        SharedNotificationContainerBinder$$ExternalSyntheticLambda0 sharedNotificationContainerBinder$$ExternalSyntheticLambda0 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda0();
        sharedNotificationContainerBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.calculateMaxNotifications = sharedNotificationContainerBinder$$ExternalSyntheticLambda0;
    }

    public final DisposableHandles bind(SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerViewModel sharedNotificationContainerViewModel) {
        DisposableHandles disposableHandles = new DisposableHandles();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(sharedNotificationContainer, null, new AnonymousClass1(sharedNotificationContainerViewModel, sharedNotificationContainer, this, null), 3));
        SharedNotificationContainerBinder$$ExternalSyntheticLambda1 sharedNotificationContainerBinder$$ExternalSyntheticLambda1 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda1();
        sharedNotificationContainerBinder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(sharedNotificationContainer, this.mainImmediateDispatcher, new AnonymousClass2(sharedNotificationContainerViewModel, new ViewStateAccessor(sharedNotificationContainerBinder$$ExternalSyntheticLambda1), sharedNotificationContainer, null), 2));
        int i = 0;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(i);
        anonymousClass3.$viewModel = sharedNotificationContainerViewModel;
        VarHandle.storeStoreFence();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.controller;
        notificationStackScrollLayoutController.mView.mOnHeightChangedRunnable = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(i);
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass4);
        int i2 = 1;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3(i2);
        anonymousClass32.$viewModel = sharedNotificationContainerViewModel;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController.mView.mOnKeyguardTopLevelNotificationRemovedRunnable = anonymousClass32;
        AnonymousClass4 anonymousClass42 = new AnonymousClass4(i2);
        anonymousClass42.this$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass42);
        SharedNotificationContainerBinder$$ExternalSyntheticLambda2 sharedNotificationContainerBinder$$ExternalSyntheticLambda2 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda2(i);
        sharedNotificationContainerBinder$$ExternalSyntheticLambda2.f$0 = sharedNotificationContainerViewModel;
        VarHandle.storeStoreFence();
        ViewExtKt$onLayoutChanged$1 viewExtKt$onLayoutChanged$1 = new ViewExtKt$onLayoutChanged$1();
        viewExtKt$onLayoutChanged$1.$onLayoutChanged = sharedNotificationContainerBinder$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        sharedNotificationContainer.addOnLayoutChangeListener(viewExtKt$onLayoutChanged$1);
        ViewExtKt$onLayoutChanged$2 viewExtKt$onLayoutChanged$2 = new ViewExtKt$onLayoutChanged$2();
        viewExtKt$onLayoutChanged$2.$this_onLayoutChanged = sharedNotificationContainer;
        viewExtKt$onLayoutChanged$2.$listener = viewExtKt$onLayoutChanged$1;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(viewExtKt$onLayoutChanged$2);
        return disposableHandles;
    }
}
