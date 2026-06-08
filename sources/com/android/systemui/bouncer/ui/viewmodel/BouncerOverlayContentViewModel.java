package com.android.systemui.bouncer.ui.viewmodel;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1;
import com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardMediaKeyInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.user.ui.viewmodel.UserActionViewModel;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel$special$$inlined$map$1;
import com.android.systemui.user.ui.viewmodel.UserViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerOverlayContentViewModel extends HydratedActivatable {
    public StateFlowImpl _actionButton;
    public StateFlowImpl _authMethodViewModel;
    public StateFlowImpl _dialogViewModel;
    public StateFlowImpl _isFoldSplitRequired;
    public StateFlowImpl _isInputEnabled;
    public StateFlowImpl _isInputPreferredOnLeftSide;
    public StateFlowImpl _isOneHandedModeSupported;
    public StateFlowImpl _isUserSwitcherVisible;
    public StateFlowImpl _selectedUserImage;
    public StateFlowImpl _selectedUserName;
    public StateFlowImpl _userSwitcherDropdown;
    public ReadonlyStateFlow actionButton;
    public BouncerActionButtonInteractor actionButtonInteractor;
    public Context applicationContext;
    public ReadonlyStateFlow authMethodViewModel;
    public AuthenticationInteractor authenticationInteractor;
    public ParcelableSnapshotMutableState backgroundColor$delegate;
    public BouncerActionButtonInteractor bouncerActionButtonInteractor;
    public BouncerHapticPlayer bouncerHapticPlayer;
    public BouncerInteractor bouncerInteractor;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass130 bouncerMessageViewModelFactory;
    public DevicePolicyManager devicePolicyManager;
    public ReadonlyStateFlow dialogViewModel;
    public ReadonlyStateFlow isFoldSplitRequired;
    public ReadonlyStateFlow isInputEnabled;
    public ReadonlyStateFlow isInputPreferredOnLeftSide;
    public ReadonlyStateFlow isOneHandedModeSupported;
    public ReadonlyStateFlow isUserSwitcherVisible;
    public KeyguardDismissActionInteractor keyguardDismissActionInteractor;
    public KeyguardMediaKeyInteractor keyguardMediaKeyInteractor;
    public StateFlowImpl lockoutDialogMessage;
    public Lazy message$delegate;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass135 passwordViewModelFactory;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass134 patternViewModelFactory;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass133 pinViewModelFactory;
    public ReadonlyStateFlow scale;
    public SceneInteractor sceneInteractor;
    public ReadonlyStateFlow selectedUserImage;
    public ReadonlyStateFlow selectedUserName;
    public UserSwitcherViewModel userSwitcher;
    public ReadonlyStateFlow userSwitcherDropdown;
    public StateFlowImpl wipeDialogMessage;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DialogViewModel {
        public final Function0 onDismiss;
        public final String text;

        public DialogViewModel(String str, Function0 function0) {
            this.text = str;
            this.onDismiss = function0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DialogViewModel)) {
                return false;
            }
            DialogViewModel dialogViewModel = (DialogViewModel) obj;
            return Intrinsics.areEqual(this.text, dialogViewModel.text) && Intrinsics.areEqual(this.onDismiss, dialogViewModel.onDismiss);
        }

        public final int hashCode() {
            return this.onDismiss.hashCode() + (this.text.hashCode() * 31);
        }

        public final String toString() {
            return "DialogViewModel(text=" + this.text + ", onDismiss=" + this.onDismiss + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserSwitcherDropdownItemViewModel {
        public final Icon.Loaded icon;
        public final Function0 onClick;
        public final Text text;

        public UserSwitcherDropdownItemViewModel(Icon.Loaded loaded, Text text, Function0 function0) {
            this.icon = loaded;
            this.text = text;
            this.onClick = function0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserSwitcherDropdownItemViewModel)) {
                return false;
            }
            UserSwitcherDropdownItemViewModel userSwitcherDropdownItemViewModel = (UserSwitcherDropdownItemViewModel) obj;
            return this.icon.equals(userSwitcherDropdownItemViewModel.icon) && Intrinsics.areEqual(this.text, userSwitcherDropdownItemViewModel.text) && this.onClick.equals(userSwitcherDropdownItemViewModel.onClick);
        }

        public final int hashCode() {
            return this.onClick.hashCode() + ((this.text.hashCode() + (this.icon.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "UserSwitcherDropdownItemViewModel(icon=" + this.icon + ", text=" + this.text + ", onClick=" + this.onClick + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1, reason: invalid class name */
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
            BouncerOverlayContentViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                BouncerMessageViewModel message = this.this$0.getMessage();
                this.label = 1;
                message.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$10, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass10 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass10(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass10(this.this$0, continuation);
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
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    BouncerInteractor$special$$inlined$map$1 bouncerInteractor$special$$inlined$map$1 = bouncerOverlayContentViewModel.bouncerInteractor.isUserSwitcherVisible;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(i2);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (bouncerInteractor$special$$inlined$map$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$11, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass11 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass11(this.this$0, continuation);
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
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = bouncerOverlayContentViewModel.bouncerInteractor.preferredBouncerInputSide;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(2);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$12, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass12 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass12(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass12(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                ReadonlyStateFlow readonlyStateFlow = bouncerOverlayContentViewModel.authMethodViewModel;
                AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(3);
                anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                BouncerOverlayContentViewModel$onActivated$2$12$invokeSuspend$$inlined$map$1$2 bouncerOverlayContentViewModel$onActivated$2$12$invokeSuspend$$inlined$map$1$2 = new BouncerOverlayContentViewModel$onActivated$2$12$invokeSuspend$$inlined$map$1$2();
                bouncerOverlayContentViewModel$onActivated$2$12$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = anonymousClass1;
                bouncerOverlayContentViewModel$onActivated$2$12$invokeSuspend$$inlined$map$1$2.this$0 = bouncerOverlayContentViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(bouncerOverlayContentViewModel$onActivated$2$12$invokeSuspend$$inlined$map$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$13, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass13 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass13(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass13(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                BouncerMessageViewModel$special$$inlined$map$1 bouncerMessageViewModel$special$$inlined$map$1 = this.this$0.getMessage().isLockoutMessagePresent;
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(4);
                anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                BouncerOverlayContentViewModel$onActivated$2$13$invokeSuspend$$inlined$map$1$2 bouncerOverlayContentViewModel$onActivated$2$13$invokeSuspend$$inlined$map$1$2 = new BouncerOverlayContentViewModel$onActivated$2$13$invokeSuspend$$inlined$map$1$2();
                bouncerOverlayContentViewModel$onActivated$2$13$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = anonymousClass1;
                VarHandle.storeStoreFence();
                bouncerMessageViewModel$special$$inlined$map$1.collect(bouncerOverlayContentViewModel$onActivated$2$13$invokeSuspend$$inlined$map$1$2, this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00912 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$2$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ CoroutineScope $$this$launch;
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                /* synthetic */ Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int label;
                final /* synthetic */ BouncerOverlayContentViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, CoroutineScope coroutineScope, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = bouncerOverlayContentViewModel;
                    this.$$this$launch = coroutineScope;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$$this$launch, continuation);
                    anonymousClass3.L$0 = obj;
                    return anonymousClass3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((AuthMethodBouncerViewModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    TraceStorage traceStorage;
                    TraceStorage traceStorage2;
                    AuthMethodBouncerViewModel authMethodBouncerViewModel = (AuthMethodBouncerViewModel) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    try {
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0._authMethodViewModel.setValue(authMethodBouncerViewModel);
                        if (authMethodBouncerViewModel == null) {
                            return Unit.INSTANCE;
                        }
                        String str = authMethodBouncerViewModel.traceName;
                        if (DebugSysProps.coroutineTracingEnabled && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                            traceStorage2.beginCoroutineTrace(str);
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.label = 1;
                        authMethodBouncerViewModel.activate(this);
                        return coroutineSingletons;
                    } catch (Throwable th) {
                        if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                            traceStorage.endCoroutineTrace();
                        }
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00912(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00912 c00912 = new C00912(this.this$0, continuation);
                c00912.L$0 = obj;
                return c00912;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00912) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    SafeFlow safeFlow = bouncerOverlayContentViewModel.authenticationInteractor.authenticationMethod;
                    BouncerOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1 bouncerOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1 = new BouncerOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1();
                    bouncerOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = safeFlow;
                    VarHandle.storeStoreFence();
                    BouncerOverlayContentViewModel$special$$inlined$map$1 bouncerOverlayContentViewModel$special$$inlined$map$1 = new BouncerOverlayContentViewModel$special$$inlined$map$1(i2);
                    bouncerOverlayContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = bouncerOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1;
                    bouncerOverlayContentViewModel$special$$inlined$map$1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(bouncerOverlayContentViewModel, coroutineScope, null);
                    this.L$0 = null;
                    this.label = 1;
                    if (FlowKt.collectLatest(bouncerOverlayContentViewModel$special$$inlined$map$1, anonymousClass3, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ BouncerOverlayContentViewModel this$0;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                /* JADX WARN: Removed duplicated region for block: B:43:0x0129 A[PHI: r9
  0x0129: PHI (r9v5 java.lang.String) = (r9v4 java.lang.String), (r9v8 java.lang.String) binds: [B:48:0x0161, B:41:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                    /*
                        Method dump skipped, instruction units count: 384
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.AnonymousClass2.AnonymousClass3.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AuthenticationInteractor$special$$inlined$map$1 authenticationInteractor$special$$inlined$map$1 = bouncerOverlayContentViewModel.authenticationInteractor.upcomingWipe;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (authenticationInteractor$special$$inlined$map$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$1 = bouncerOverlayContentViewModel.userSwitcher.selectedUser;
                AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(5);
                anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                BouncerOverlayContentViewModel$onActivated$2$4$invokeSuspend$$inlined$map$1$2 bouncerOverlayContentViewModel$onActivated$2$4$invokeSuspend$$inlined$map$1$2 = new BouncerOverlayContentViewModel$onActivated$2$4$invokeSuspend$$inlined$map$1$2();
                bouncerOverlayContentViewModel$onActivated$2$4$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = anonymousClass1;
                bouncerOverlayContentViewModel$onActivated$2$4$invokeSuspend$$inlined$map$1$2.this$0 = bouncerOverlayContentViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = userSwitcherViewModel$special$$inlined$map$1.collect(bouncerOverlayContentViewModel$onActivated$2$4$invokeSuspend$$inlined$map$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                UserSwitcherViewModel$special$$inlined$map$1 userSwitcherViewModel$special$$inlined$map$1 = bouncerOverlayContentViewModel.userSwitcher.selectedUser;
                AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(6);
                anonymousClass1.this$0 = bouncerOverlayContentViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                BouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2 bouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2 = new BouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2();
                bouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = anonymousClass1;
                VarHandle.storeStoreFence();
                Object objCollect = userSwitcherViewModel$special$$inlined$map$1.collect(bouncerOverlayContentViewModel$onActivated$2$5$invokeSuspend$$inlined$map$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$6$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function3 {
                /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;
                final /* synthetic */ BouncerOverlayContentViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = bouncerOverlayContentViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj3);
                    anonymousClass1.L$0 = (List) obj;
                    anonymousClass1.L$1 = (List) obj2;
                    return anonymousClass1.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    List<UserViewModel> list = (List) this.L$0;
                    List<UserActionViewModel> list2 = (List) this.L$1;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (UserViewModel userViewModel : list) {
                        Icon.Loaded loaded = new Icon.Loaded(userViewModel.image, (ContentDescription) null, (Integer) null, 12);
                        Text text = userViewModel.name;
                        Function0 animatedDialog$$ExternalSyntheticLambda4 = userViewModel.onClicked;
                        if (animatedDialog$$ExternalSyntheticLambda4 == null) {
                            animatedDialog$$ExternalSyntheticLambda4 = new AnimatedDialog$$ExternalSyntheticLambda4();
                        }
                        arrayList.add(new UserSwitcherDropdownItemViewModel(loaded, text, animatedDialog$$ExternalSyntheticLambda4));
                    }
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (UserActionViewModel userActionViewModel : list2) {
                        arrayList2.add(new UserSwitcherDropdownItemViewModel(new Icon.Loaded(bouncerOverlayContentViewModel.applicationContext.getResources().getDrawable(userActionViewModel.iconResourceId), (ContentDescription) null, (Integer) null, 12), new Text.Resource(userActionViewModel.textResourceId), userActionViewModel.onClicked));
                    }
                    return CollectionsKt.plus((Iterable) arrayList2, (Collection) arrayList);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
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
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    UserSwitcherViewModel userSwitcherViewModel = bouncerOverlayContentViewModel.userSwitcher;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(userSwitcherViewModel.users, userSwitcherViewModel.menu, new AnonymousClass1(bouncerOverlayContentViewModel, null));
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel2 = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(7);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel2;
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$7$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function3 {
                int label;
                final /* synthetic */ BouncerOverlayContentViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = bouncerOverlayContentViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return new AnonymousClass1(this.this$0, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return this.this$0.createDialogViewModel();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(bouncerOverlayContentViewModel.wipeDialogMessage, bouncerOverlayContentViewModel.lockoutDialogMessage, new AnonymousClass1(bouncerOverlayContentViewModel, null));
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel2 = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(8);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel2;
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$8, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    Flow flow = bouncerOverlayContentViewModel.actionButtonInteractor.actionButton;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(9);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$9, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BouncerOverlayContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2$9$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                public AnonymousClass3() {
                    super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return new Pair(bool, (Float) obj2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass9(this.this$0, continuation);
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
                    BouncerInteractor bouncerInteractor = this.this$0.bouncerInteractor;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(bouncerInteractor.isOneHandedModeSupported, bouncerInteractor.lastRecordedLockscreenTouchPosition, AnonymousClass3.INSTANCE);
                    BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.this$0;
                    AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(10);
                    anonymousClass1.this$0 = bouncerOverlayContentViewModel;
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = BouncerOverlayContentViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00912(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass10(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass11(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass12(BouncerOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass13(BouncerOverlayContentViewModel.this, null), 7);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public static final void access$onIntentionalUserInput(BouncerOverlayContentViewModel bouncerOverlayContentViewModel) {
        bouncerOverlayContentViewModel.getMessage().resetToDefault.tryEmit(Unit.INSTANCE);
        BouncerInteractor bouncerInteractor = bouncerOverlayContentViewModel.bouncerInteractor;
        bouncerInteractor.deviceEntryFaceAuthInteractor.onPrimaryBouncerUserInput();
        PowerInteractor.onUserTouch$default(bouncerInteractor.powerInteractor);
        FalsingInteractor falsingInteractor = bouncerInteractor.falsingInteractor;
        falsingInteractor.collector.updateFalseConfidence(FalsingClassifier.Result.passed(0.6d));
    }

    public final DialogViewModel createDialogViewModel() {
        String str = (String) this.wipeDialogMessage.getValue();
        String str2 = (String) this.lockoutDialogMessage.getValue();
        if (str != null) {
            BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda0 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(1);
            bouncerOverlayContentViewModel$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            return new DialogViewModel(str, bouncerOverlayContentViewModel$$ExternalSyntheticLambda0);
        }
        if (str2 == null) {
            return null;
        }
        BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 bouncerOverlayContentViewModel$$ExternalSyntheticLambda02 = new BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(2);
        bouncerOverlayContentViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return new DialogViewModel(str2, bouncerOverlayContentViewModel$$ExternalSyntheticLambda02);
    }

    public final BouncerMessageViewModel getMessage() {
        return (BouncerMessageViewModel) this.message$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L55
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.bouncer.domain.interactor.BouncerInteractor r6 = r5.bouncerInteractor
            com.android.systemui.bouncer.data.repository.BouncerRepository r6 = r6.repository
            kotlinx.coroutines.flow.StateFlowImpl r6 = r6.scale
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r6.getClass()
            r4 = 0
            r6.updateState(r4, r2)
            com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2 r6 = new com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel$onActivated$2
            r6.<init>(r4)
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r5 != r1) goto L55
            return r1
        L55:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
