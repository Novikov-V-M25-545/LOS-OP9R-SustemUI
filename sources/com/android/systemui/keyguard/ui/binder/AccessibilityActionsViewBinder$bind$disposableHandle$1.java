package com.android.systemui.keyguard.ui.binder;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingView;
import com.android.systemui.keyguard.ui.viewmodel.AccessibilityActionsViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AccessibilityActionsViewBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
    final /* synthetic */ AccessibilityActionsViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
        final /* synthetic */ AccessibilityActionsViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01531 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
            final /* synthetic */ AccessibilityActionsViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01541 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;

                public /* synthetic */ C01541(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            this.$view.setImportantForAccessibility(((Boolean) obj).booleanValue() ? 1 : 2);
                            break;
                        default:
                            this.$view.overlappingAccessibilityViewBounds = (Rect) obj;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01531(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = accessibilityActionsViewModel;
                this.$view = udfpsAccessibilityOverlayOverlappingView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01531(this.$view, this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$viewModel.isOnKeyguard;
                    UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                    C01541 c01541 = new C01541(0);
                    c01541.$view = udfpsAccessibilityOverlayOverlappingView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c01541, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
            final /* synthetic */ AccessibilityActionsViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01551 implements FlowCollector {
                public /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
                public /* synthetic */ AccessibilityActionsViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    final boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    final UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                    final AccessibilityActionsViewModel accessibilityActionsViewModel = this.$viewModel;
                    udfpsAccessibilityOverlayOverlappingView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder.bind.disposableHandle.1.1.2.1.1
                        @Override // android.view.View.AccessibilityDelegate
                        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                            if (zBooleanValue) {
                                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_open_communal_hub, udfpsAccessibilityOverlayOverlappingView.getResources().getString(R.string.accessibility_action_open_communal_hub)));
                            }
                        }

                        @Override // android.view.View.AccessibilityDelegate
                        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                            if (i != R.id.accessibility_action_open_communal_hub) {
                                return super.performAccessibilityAction(view, i, bundle);
                            }
                            CommunalInteractor communalInteractor = accessibilityActionsViewModel.communalInteractor;
                            SceneKey sceneKey = CommunalScenes.Communal;
                            int i2 = CommunalInteractor.$r8$clinit;
                            CommunalSceneInteractor.changeScene$default(communalInteractor.communalSceneInteractor, sceneKey, "accessibility", null, null, 8);
                            return true;
                        }
                    });
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder$bind$disposableHandle$1$1$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01572 extends SuspendLambda implements Function2 {
                final /* synthetic */ UdfpsAccessibilityOverlayOverlappingView $view;
                final /* synthetic */ AccessibilityActionsViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01572(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = accessibilityActionsViewModel;
                    this.$view = udfpsAccessibilityOverlayOverlappingView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01572(this.$view, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01572) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$viewModel.accessibilityOverlayBoundsWhenListeningForUdfps;
                        UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                        C01531.C01541 c01541 = new C01531.C01541(i2);
                        c01541.$view = udfpsAccessibilityOverlayOverlappingView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c01541, this) == coroutineSingletons) {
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
            public AnonymousClass2(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = accessibilityActionsViewModel;
                this.$view = udfpsAccessibilityOverlayOverlappingView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.$viewModel, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AccessibilityActionsViewModel accessibilityActionsViewModel = this.$viewModel;
                    ReadonlySharedFlow readonlySharedFlow = accessibilityActionsViewModel.isCommunalAvailable;
                    UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
                    C01551 c01551 = new C01551();
                    c01551.$view = udfpsAccessibilityOverlayOverlappingView;
                    c01551.$viewModel = accessibilityActionsViewModel;
                    VarHandle.storeStoreFence();
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (readonlySharedFlow.$$delegate_0.collect(c01551, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01572(this.$view, this.$viewModel, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
            super(2, continuation);
            this.$view = udfpsAccessibilityOverlayOverlappingView;
            this.$viewModel = accessibilityActionsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, continuation);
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
            UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = this.$view;
            udfpsAccessibilityOverlayOverlappingView.setContentDescription(udfpsAccessibilityOverlayOverlappingView.getResources().getString(R.string.accessibility_desc_lock_screen));
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01531(this.$view, this.$viewModel, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$view, this.$viewModel, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityActionsViewBinder$bind$disposableHandle$1(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel, Continuation continuation) {
        super(3, continuation);
        this.$view = udfpsAccessibilityOverlayOverlappingView;
        this.$viewModel = accessibilityActionsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AccessibilityActionsViewBinder$bind$disposableHandle$1 accessibilityActionsViewBinder$bind$disposableHandle$1 = new AccessibilityActionsViewBinder$bind$disposableHandle$1(this.$view, this.$viewModel, (Continuation) obj3);
        accessibilityActionsViewBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return accessibilityActionsViewBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, null);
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
