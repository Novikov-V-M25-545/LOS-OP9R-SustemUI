package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserModeImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToolbarViewModel extends ExclusiveActivatable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long COLLAPSED_SECURITY_INFO_DELAY;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass65 editModeButtonViewModelFactory;
    public final FalsingInteractor falsingInteractor;
    public final FooterActionsInteractor footerActionsInteractor;
    public final ParcelableSnapshotMutableState globalActionsDialogLite$delegate;
    public final Provider globalActionsDialogLiteProvider;
    public final Hydrator hydrator;
    public final CoroutineDispatcher mainDispatcher;
    public final FooterActionsButtonViewModel.PowerActionViewModel powerButtonViewModel;
    public final ContextThemeWrapper qsThemedContext;
    public final ParcelableSnapshotMutableState securityInfoShowCollapsed$delegate;
    public final ParcelableSnapshotMutableState securityInfoViewModel$delegate;
    public final ParcelableSnapshotMutableState settingsButtonViewModel$delegate;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass74 textFeedbackContentViewModelFactory;
    public final ParcelableSnapshotMutableState userSwitcherViewModel$delegate;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$1, reason: invalid class name */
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
            ToolbarViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ToolbarViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = toolbarViewModel;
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
                try {
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        throw new KotlinNothingValueException();
                    }
                    ResultKt.throwOnFailure(obj);
                    ToolbarViewModel toolbarViewModel = this.this$0;
                    toolbarViewModel.globalActionsDialogLite$delegate.setValue((GlobalActionsDialogLite) toolbarViewModel.globalActionsDialogLiteProvider.get());
                    this.label = 1;
                    DelayKt.awaitCancellation(this);
                    return coroutineSingletons;
                } catch (Throwable th) {
                    ToolbarViewModel toolbarViewModel2 = this.this$0;
                    int i2 = ToolbarViewModel.$r8$clinit;
                    GlobalActionsDialogLite globalActionsDialogLite = (GlobalActionsDialogLite) toolbarViewModel2.globalActionsDialogLite$delegate.getValue();
                    if (globalActionsDialogLite != null) {
                        globalActionsDialogLite.destroy();
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02692 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ToolbarViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02692(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = toolbarViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02692(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C02692) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                Hydrator hydrator = this.this$0.hydrator;
                this.label = 1;
                hydrator.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ToolbarViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02702 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ ToolbarViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02702(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = toolbarViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C02702 c02702 = new C02702(this.this$0, continuation);
                    c02702.L$0 = obj;
                    return c02702;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02702) create((FooterActionsSecurityButtonViewModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = (FooterActionsSecurityButtonViewModel) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.securityInfoShowCollapsed$delegate.setValue(Boolean.valueOf(footerActionsSecurityButtonViewModel == null));
                        this.this$0.securityInfoViewModel$delegate.setValue(footerActionsSecurityButtonViewModel);
                        long j = ToolbarViewModel.COLLAPSED_SECURITY_INFO_DELAY;
                        this.L$0 = null;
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
                    this.this$0.securityInfoShowCollapsed$delegate.setValue(Boolean.TRUE);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = toolbarViewModel;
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
                    ToolbarViewModel toolbarViewModel = this.this$0;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = ((FooterActionsInteractorImpl) toolbarViewModel.footerActionsInteractor).securityButtonConfig;
                    ToolbarViewModel$special$$inlined$map$1 toolbarViewModel$special$$inlined$map$1 = new ToolbarViewModel$special$$inlined$map$1(i2);
                    toolbarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1;
                    toolbarViewModel$special$$inlined$map$1.this$0 = toolbarViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(toolbarViewModel$special$$inlined$map$1);
                    C02702 c02702 = new C02702(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(flowDistinctUntilChanged, c02702, this) == coroutineSingletons) {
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
            AnonymousClass2 anonymousClass2 = ToolbarViewModel.this.new AnonymousClass2(continuation);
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
            ToolbarViewModel toolbarViewModel = ToolbarViewModel.this;
            BuildersKt.launch$default(coroutineScope, toolbarViewModel.mainDispatcher, null, new AnonymousClass1(toolbarViewModel, null), 2);
            BuildersKt.launch$default(coroutineScope, null, null, new C02692(ToolbarViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(ToolbarViewModel.this, null), 3);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        COLLAPSED_SECURITY_INFO_DELAY = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public ToolbarViewModel(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass65 anonymousClass65, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass74 anonymousClass74, FooterActionsInteractor footerActionsInteractor, Provider provider, FalsingInteractor falsingInteractor, SelectedUserInteractor selectedUserInteractor, HeadlessSystemUserModeImpl headlessSystemUserModeImpl, Context context, CoroutineDispatcher coroutineDispatcher) {
        this.editModeButtonViewModelFactory = anonymousClass65;
        this.textFeedbackContentViewModelFactory = anonymousClass74;
        this.footerActionsInteractor = footerActionsInteractor;
        this.globalActionsDialogLiteProvider = provider;
        this.falsingInteractor = falsingInteractor;
        this.mainDispatcher = coroutineDispatcher;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_SystemUI_QuickSettings);
        this.qsThemedContext = contextThemeWrapper;
        Hydrator hydrator = new Hydrator("ToolbarViewModel.hydrator", null);
        this.hydrator = hydrator;
        this.powerButtonViewModel = new FooterActionsButtonViewModel.PowerActionViewModel(contextThemeWrapper, new ToolbarViewModel$powerButtonViewModel$1(1, this, ToolbarViewModel.class, "onPowerButtonClicked", "onPowerButtonClicked(Lcom/android/systemui/animation/Expandable;)V", 0));
        ToolbarViewModel$userSwitcherViewModel$2 toolbarViewModel$userSwitcherViewModel$2 = new ToolbarViewModel$userSwitcherViewModel$2(1, this, ToolbarViewModel.class, "onUserSwitcherClicked", "onUserSwitcherClicked(Lcom/android/systemui/animation/Expandable;)V", 0);
        Flow flow = ((FooterActionsInteractorImpl) footerActionsInteractor).userSwitcherStatus;
        int i = 0;
        FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 = new FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1(i);
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$themedContext$inlined = contextThemeWrapper;
        footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.$onUserSwitcherClicked$inlined = toolbarViewModel$userSwitcherViewModel$2;
        VarHandle.storeStoreFence();
        this.userSwitcherViewModel$delegate = hydrator.hydratedStateOf("userSwitcherViewModel", null, FlowKt.distinctUntilChanged(footerActionsViewModelKt$userSwitcherViewModel$$inlined$map$1));
        Flow flow2 = selectedUserInteractor.selectedUser;
        ToolbarViewModel$special$$inlined$map$1 toolbarViewModel$special$$inlined$map$1 = new ToolbarViewModel$special$$inlined$map$1(i);
        toolbarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flow2;
        toolbarViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.settingsButtonViewModel$delegate = hydrator.hydratedStateOf("settingsButtonViewModel", null, toolbarViewModel$special$$inlined$map$1);
        this.securityInfoViewModel$delegate = SnapshotStateKt.mutableStateOf$default(null);
        this.securityInfoShowCollapsed$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
        this.globalActionsDialogLite$delegate = SnapshotStateKt.mutableStateOf$default(null);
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
            boolean r0 = r5 instanceof com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2 r5 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
