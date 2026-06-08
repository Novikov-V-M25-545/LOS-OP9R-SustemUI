package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsForegroundServicesButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FooterActionsKt$FooterActions$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $foregroundServices$delegate;
    final /* synthetic */ MutableState $security$delegate;
    final /* synthetic */ MutableState $settings$delegate;
    final /* synthetic */ MutableState $textFeedback$delegate;
    final /* synthetic */ MutableState $userSwitcher$delegate;
    final /* synthetic */ FooterActionsViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.compose.FooterActionsKt$FooterActions$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableState $security$delegate;
        final /* synthetic */ FooterActionsViewModel $viewModel;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.compose.FooterActionsKt$FooterActions$2$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C02621 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ MutableState $security$delegate;

            public /* synthetic */ C02621(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$security$delegate.setValue((FooterActionsSecurityButtonViewModel) obj);
                        break;
                    case 1:
                        this.$security$delegate.setValue((FooterActionsForegroundServicesButtonViewModel) obj);
                        break;
                    case 2:
                        this.$security$delegate.setValue((FooterActionsButtonViewModel) obj);
                        break;
                    case 3:
                        this.$security$delegate.setValue((TextFeedbackViewModel) obj);
                        break;
                    default:
                        this.$security$delegate.setValue((FooterActionsButtonViewModel) obj);
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterActionsViewModel footerActionsViewModel, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = footerActionsViewModel;
            this.$security$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$viewModel, this.$security$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$viewModel.security;
                MutableState mutableState = this.$security$delegate;
                C02621 c02621 = new C02621(0);
                c02621.$security$delegate = mutableState;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c02621, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.compose.FooterActionsKt$FooterActions$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableState $foregroundServices$delegate;
        final /* synthetic */ FooterActionsViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FooterActionsViewModel footerActionsViewModel, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = footerActionsViewModel;
            this.$foregroundServices$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$viewModel, this.$foregroundServices$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$viewModel.foregroundServices;
                MutableState mutableState = this.$foregroundServices$delegate;
                AnonymousClass1.C02621 c02621 = new AnonymousClass1.C02621(i2);
                c02621.$security$delegate = mutableState;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c02621, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.compose.FooterActionsKt$FooterActions$2$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableState $userSwitcher$delegate;
        final /* synthetic */ FooterActionsViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(FooterActionsViewModel footerActionsViewModel, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = footerActionsViewModel;
            this.$userSwitcher$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$viewModel, this.$userSwitcher$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$viewModel.userSwitcher;
                MutableState mutableState = this.$userSwitcher$delegate;
                AnonymousClass1.C02621 c02621 = new AnonymousClass1.C02621(2);
                c02621.$security$delegate = mutableState;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c02621, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.compose.FooterActionsKt$FooterActions$2$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableState $textFeedback$delegate;
        final /* synthetic */ FooterActionsViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(FooterActionsViewModel footerActionsViewModel, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = footerActionsViewModel;
            this.$textFeedback$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$viewModel, this.$textFeedback$delegate, continuation);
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
                FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3 footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3 = this.$viewModel.textFeedback;
                MutableState mutableState = this.$textFeedback$delegate;
                AnonymousClass1.C02621 c02621 = new AnonymousClass1.C02621(3);
                c02621.$security$delegate = mutableState;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$3.collect(c02621, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.compose.FooterActionsKt$FooterActions$2$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableState $settings$delegate;
        final /* synthetic */ FooterActionsViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(FooterActionsViewModel footerActionsViewModel, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = footerActionsViewModel;
            this.$settings$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass5(this.$viewModel, this.$settings$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$viewModel.settings;
                MutableState mutableState = this.$settings$delegate;
                AnonymousClass1.C02621 c02621 = new AnonymousClass1.C02621(4);
                c02621.$security$delegate = mutableState;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c02621, this) == coroutineSingletons) {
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
    public FooterActionsKt$FooterActions$2$1(FooterActionsViewModel footerActionsViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = footerActionsViewModel;
        this.$security$delegate = mutableState;
        this.$foregroundServices$delegate = mutableState2;
        this.$userSwitcher$delegate = mutableState3;
        this.$textFeedback$delegate = mutableState4;
        this.$settings$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FooterActionsKt$FooterActions$2$1 footerActionsKt$FooterActions$2$1 = new FooterActionsKt$FooterActions$2$1(this.$viewModel, this.$security$delegate, this.$foregroundServices$delegate, this.$userSwitcher$delegate, this.$textFeedback$delegate, this.$settings$delegate, continuation);
        footerActionsKt$FooterActions$2$1.L$0 = obj;
        return footerActionsKt$FooterActions$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FooterActionsKt$FooterActions$2$1 footerActionsKt$FooterActions$2$1 = (FooterActionsKt$FooterActions$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        footerActionsKt$FooterActions$2$1.invokeSuspend(unit);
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
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$viewModel, this.$security$delegate, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$foregroundServices$delegate, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$userSwitcher$delegate, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$textFeedback$delegate, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$settings$delegate, null), 3);
        return Unit.INSTANCE;
    }
}
