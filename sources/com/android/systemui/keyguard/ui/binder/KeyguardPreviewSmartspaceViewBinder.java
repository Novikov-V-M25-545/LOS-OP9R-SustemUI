package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardPreviewSmartspaceViewBinder {
    public static Boolean currentShowSmartspace;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewSmartspaceViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ View $largeDateView;
        final /* synthetic */ ConstraintLayout $parentView;
        final /* synthetic */ KeyguardPreviewViewModel $previewViewModel;
        final /* synthetic */ View $smallDateView;
        final /* synthetic */ KeyguardPreviewSmartspaceViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewSmartspaceViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02061 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $largeDateView;
            final /* synthetic */ ConstraintLayout $parentView;
            final /* synthetic */ KeyguardPreviewViewModel $previewViewModel;
            final /* synthetic */ View $smallDateView;
            final /* synthetic */ KeyguardPreviewSmartspaceViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewSmartspaceViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02071 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $largeDateView;
                final /* synthetic */ ConstraintLayout $parentView;
                final /* synthetic */ KeyguardPreviewViewModel $previewViewModel;
                final /* synthetic */ View $smallDateView;
                final /* synthetic */ KeyguardPreviewSmartspaceViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewSmartspaceViewBinder$bind$1$1$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Boolean bool = (Boolean) obj2;
                        bool.booleanValue();
                        return new Pair((ClockSizeSetting) obj, bool);
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewSmartspaceViewBinder$bind$1$1$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ View $largeDateView;
                    public /* synthetic */ ConstraintLayout $parentView;
                    public /* synthetic */ KeyguardPreviewViewModel $previewViewModel;
                    public /* synthetic */ View $smallDateView;
                    public /* synthetic */ KeyguardPreviewSmartspaceViewModel $viewModel;

                    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
                        /*
                            Method dump skipped, instruction units count: 517
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.binder.KeyguardPreviewSmartspaceViewBinder.AnonymousClass1.C02061.C02071.AnonymousClass4.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02071(KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, View view, View view2, ConstraintLayout constraintLayout, KeyguardPreviewViewModel keyguardPreviewViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardPreviewSmartspaceViewModel;
                    this.$largeDateView = view;
                    this.$smallDateView = view2;
                    this.$parentView = constraintLayout;
                    this.$previewViewModel = keyguardPreviewViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02071(this.$viewModel, this.$largeDateView, this.$smallDateView, this.$parentView, this.$previewViewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel = this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(keyguardPreviewSmartspaceViewModel.previewClockSize, keyguardPreviewSmartspaceViewModel.showSmartspace, AnonymousClass3.INSTANCE);
                        KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel2 = this.$viewModel;
                        View view = this.$largeDateView;
                        View view2 = this.$smallDateView;
                        ConstraintLayout constraintLayout = this.$parentView;
                        KeyguardPreviewViewModel keyguardPreviewViewModel = this.$previewViewModel;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$viewModel = keyguardPreviewSmartspaceViewModel2;
                        anonymousClass4.$largeDateView = view;
                        anonymousClass4.$smallDateView = view2;
                        anonymousClass4.$parentView = constraintLayout;
                        anonymousClass4.$previewViewModel = keyguardPreviewViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass4, this) == coroutineSingletons) {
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
            public C02061(KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, View view, View view2, ConstraintLayout constraintLayout, KeyguardPreviewViewModel keyguardPreviewViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardPreviewSmartspaceViewModel;
                this.$largeDateView = view;
                this.$smallDateView = view2;
                this.$parentView = constraintLayout;
                this.$previewViewModel = keyguardPreviewViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02061 c02061 = new C02061(this.$viewModel, this.$largeDateView, this.$smallDateView, this.$parentView, this.$previewViewModel, continuation);
                c02061.L$0 = obj;
                return c02061;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C02061 c02061 = (C02061) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c02061.invokeSuspend(unit);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardPreviewSmartspaceViewBinder#viewModel.previewClockSize", null, null, new C02071(this.$viewModel, this.$largeDateView, this.$smallDateView, this.$parentView, this.$previewViewModel, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, View view, View view2, ConstraintLayout constraintLayout, KeyguardPreviewViewModel keyguardPreviewViewModel, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardPreviewSmartspaceViewModel;
            this.$largeDateView = view;
            this.$smallDateView = view2;
            this.$parentView = constraintLayout;
            this.$previewViewModel = keyguardPreviewViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$largeDateView, this.$smallDateView, this.$parentView, this.$previewViewModel, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.STARTED;
                C02061 c02061 = new C02061(this.$viewModel, this.$largeDateView, this.$smallDateView, this.$parentView, this.$previewViewModel, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02061, this) == coroutineSingletons) {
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

    public static final void bind(KeyguardRootView keyguardRootView, KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, KeyguardPreviewViewModel keyguardPreviewViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(keyguardRootView, null, new AnonymousClass1(keyguardPreviewSmartspaceViewModel, keyguardRootView.findViewById(R.id.date_smartspace_view_large), keyguardRootView.findViewById(R.id.date_smartspace_view), keyguardRootView, keyguardPreviewViewModel, null), 3);
    }
}
