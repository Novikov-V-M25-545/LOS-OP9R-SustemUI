package com.android.systemui.bouncer.ui.viewmodel;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldBufferKt;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PasswordBouncerViewModel extends AuthMethodBouncerViewModel {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DELAY_TO_FETCH_IMES;
    public StateFlowImpl _isImeSwitcherButtonVisible;
    public StateFlowImpl _isTextFieldFocusRequested;
    public StateFlowImpl _selectedUserId;
    public AuthenticationMethodModel.Password authenticationMethod;
    public InputMethodInteractor inputMethodInteractor;
    public ReadonlyStateFlow isImeSwitcherButtonVisible;
    public ReadonlyStateFlow isTextFieldFocusRequested;
    public StateFlowImpl isTextFieldFocused;
    public Function0 onIntentionalUserInput;
    public BufferedChannel requests;
    public ReadonlyStateFlow selectedUserId;
    public SelectedUserInteractor selectedUserInteractor;
    public TextFieldState textFieldState;
    public boolean wasSuccessfullyAuthenticated;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class OnImeDismissed implements Request {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class OnImeSwitcherButtonClicked implements Request {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Request {
    }

    /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            PasswordBouncerViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                this.label = 1;
                int i2 = PasswordBouncerViewModel.$r8$clinit;
                passwordBouncerViewModel.getClass();
                AuthMethodBouncerViewModel.onActivated$suspendImpl(passwordBouncerViewModel, this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00922 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ PasswordBouncerViewModel this$0;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object objEmit;
                    switch (this.$r8$classId) {
                        case 0:
                            Request request = (Request) obj;
                            PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                            boolean z = request instanceof OnImeSwitcherButtonClicked;
                            Unit unit = Unit.INSTANCE;
                            if (z) {
                                objEmit = passwordBouncerViewModel.inputMethodInteractor.repository.showInputMethodPicker(0, continuation);
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objEmit != coroutineSingletons) {
                                    objEmit = unit;
                                }
                                if (objEmit != coroutineSingletons) {
                                    return unit;
                                }
                            } else {
                                if (!(request instanceof OnImeDismissed)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                objEmit = passwordBouncerViewModel.interactor._onImeHiddenByUser.emit(unit, continuation);
                                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objEmit != coroutineSingletons2) {
                                    objEmit = unit;
                                }
                                if (objEmit != coroutineSingletons2) {
                                    return unit;
                                }
                            }
                            return objEmit;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            StateFlowImpl stateFlowImpl = this.this$0._isTextFieldFocusRequested;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, bool);
                            return Unit.INSTANCE;
                        case 2:
                            int iIntValue = ((Number) obj).intValue();
                            StateFlowImpl stateFlowImpl2 = this.this$0._selectedUserId;
                            Integer num = new Integer(iIntValue);
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, num);
                            return Unit.INSTANCE;
                        case 3:
                            Boolean bool2 = (Boolean) obj;
                            bool2.getClass();
                            StateFlowImpl stateFlowImpl3 = this.this$0._isImeSwitcherButtonVisible;
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, bool2);
                            return Unit.INSTANCE;
                        default:
                            if (((String) obj).length() > 0) {
                                this.this$0.onIntentionalUserInput.invoke();
                            }
                            return Unit.INSTANCE;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00922(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00922(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00922) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ChannelAsFlow channelAsFlowReceiveAsFlow = FlowKt.receiveAsFlow(this.this$0.requests);
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelAsFlowReceiveAsFlow.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function3 {
                /* synthetic */ boolean Z$0;
                /* synthetic */ boolean Z$1;
                int label;
                final /* synthetic */ PasswordBouncerViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = passwordBouncerViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj3);
                    anonymousClass1.Z$0 = zBooleanValue;
                    anonymousClass1.Z$1 = zBooleanValue2;
                    return anonymousClass1.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    boolean z2 = this.Z$1;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boolean.valueOf((!z || z2 || this.this$0.wasSuccessfullyAuthenticated) ? false : true);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(passwordBouncerViewModel.isInputEnabled, passwordBouncerViewModel.isTextFieldFocused, new AnonymousClass1(passwordBouncerViewModel, null));
                    PasswordBouncerViewModel passwordBouncerViewModel2 = this.this$0;
                    C00922.AnonymousClass1 anonymousClass1 = new C00922.AnonymousClass1(i2);
                    anonymousClass1.this$0 = passwordBouncerViewModel2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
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
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    Flow flow = passwordBouncerViewModel.selectedUserInteractor.selectedUser;
                    C00922.AnonymousClass1 anonymousClass1 = new C00922.AnonymousClass1(2);
                    anonymousClass1.this$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$5$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass1(2, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        int i2 = PasswordBouncerViewModel.$r8$clinit;
                        long j = PasswordBouncerViewModel.DELAY_TO_FETCH_IMES;
                        this.label = 1;
                        if (DelayKt.m2668delayVtjQ1oo(j, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$5$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00932 extends SuspendLambda implements Function3 {
                /* synthetic */ int I$0;
                int label;
                final /* synthetic */ PasswordBouncerViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00932(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = passwordBouncerViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int iIntValue = ((Number) obj).intValue();
                    C00932 c00932 = new C00932(this.this$0, (Continuation) obj3);
                    c00932.I$0 = iIntValue;
                    return c00932.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = this.I$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i2 = this.label;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    InputMethodInteractor inputMethodInteractor = this.this$0.inputMethodInteractor;
                    this.I$0 = i;
                    this.label = 1;
                    Object objHasMultipleEnabledImesOrSubtypes = inputMethodInteractor.hasMultipleEnabledImesOrSubtypes(i, this);
                    return objHasMultipleEnabledImesOrSubtypes == coroutineSingletons ? coroutineSingletons : objHasMultipleEnabledImesOrSubtypes;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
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
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(FlowKt.onEach(this.this$0.selectedUserInteractor.selectedUser, new AnonymousClass1(2, null)), com.android.systemui.util.kotlin.FlowKt.onSubscriberAdded(this.this$0._isImeSwitcherButtonVisible), new C00932(this.this$0, null));
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    C00922.AnonymousClass1 anonymousClass1 = new C00922.AnonymousClass1(3);
                    anonymousClass1.this$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PasswordBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(PasswordBouncerViewModel passwordBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = passwordBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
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
                    PasswordBouncerViewModel passwordBouncerViewModel = this.this$0;
                    PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0 = new PasswordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0();
                    passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0.f$0 = passwordBouncerViewModel;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(passwordBouncerViewModel$onActivated$2$6$$ExternalSyntheticLambda0);
                    PasswordBouncerViewModel passwordBouncerViewModel2 = this.this$0;
                    C00922.AnonymousClass1 anonymousClass1 = new C00922.AnonymousClass1(4);
                    anonymousClass1.this$0 = passwordBouncerViewModel2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (safeFlowSnapshotFlow.collect(anonymousClass1, this) == coroutineSingletons) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = PasswordBouncerViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(PasswordBouncerViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00922(PasswordBouncerViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(PasswordBouncerViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(PasswordBouncerViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(PasswordBouncerViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(PasswordBouncerViewModel.this, null), 7);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        DELAY_TO_FETCH_IMES = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public final void clearInput() {
        TextFieldState textFieldState = this.textFieldState;
        textFieldState.getClass();
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (((Boolean) textFieldState.isEditing$delegate.getValue()).booleanValue()) {
                InlineClassHelperKt.throwIllegalStateException("TextFieldState does not support concurrent or nested editing.");
            }
            textFieldState.setEditing(true);
            TextFieldBuffer textFieldBuffer = new TextFieldBuffer(textFieldState.getValue$foundation(), null, null, 14);
            try {
                textFieldBuffer.replace(0, textFieldBuffer.buffer.length(), "");
                TextFieldBufferKt.placeCursorAtEnd(textFieldBuffer);
                textFieldState.commitEdit(textFieldBuffer);
            } finally {
                textFieldState.setEditing(false);
            }
        } finally {
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public final AuthenticationMethodModel getAuthenticationMethod() {
        return this.authenticationMethod;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L31
            goto L45
        L31:
            r5 = move-exception
            goto L4b
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2 r5 = new com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel$onActivated$2     // Catch: java.lang.Throwable -> L31
            r2 = 0
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)     // Catch: java.lang.Throwable -> L31
            if (r5 != r1) goto L45
            return r1
        L45:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L4b:
            r0 = 0
            r4.wasSuccessfullyAuthenticated = r0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public final void onSuccessfulAuthentication() {
        this.wasSuccessfullyAuthenticated = true;
    }
}
