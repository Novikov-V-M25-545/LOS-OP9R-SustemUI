package com.android.systemui.qs.ui.viewmodel;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.qs.panels.domain.interactor.QSPanelAppearanceInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.BaseShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickSettingsShadeOverlayContentViewModel extends ExclusiveActivatable {
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass139 audioDetailsViewModelFactory;
    public BlurConfig blurConfig;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass64 buildNumberViewModelFactory;
    public Hydrator hydrator;
    public ParcelableSnapshotMutableState isTransparencyEnabled$delegate;
    public CoroutineDispatcher mainDispatcher;
    public NotificationStackAppearanceInteractor notificationStackAppearanceInteractor;
    public QSPanelAppearanceInteractor qsPanelAppearanceInteractor;
    public SceneInteractor sceneInteractor;
    public ShadeInteractor shadeInteractor;
    public ShadeModeInteractorImpl shadeModeInteractor;
    public ParcelableSnapshotMutableState showHeader$delegate;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass140 toolbarViewModelFactory;

    /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$1, reason: invalid class name */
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
            QuickSettingsShadeOverlayContentViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsShadeOverlayContentViewModel;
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
                Hydrator hydrator = this.this$0.hydrator;
                this.label = 1;
                hydrator.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02952 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02962 implements FlowCollector {
                public /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

                /* JADX INFO: renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$2$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass1 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = quickSettingsShadeOverlayContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass1(this.this$0, continuation);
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
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        BaseShadeInteractor.collapseQuickSettingsShade$default(this.this$0.shadeInteractor, "device became non-interactive", null, 6);
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    ((Boolean) obj).booleanValue();
                    QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.this$0;
                    Object objWithContext = BuildersKt.withContext(quickSettingsShadeOverlayContentViewModel.mainDispatcher, new AnonymousClass1(quickSettingsShadeOverlayContentViewModel, null), continuation);
                    return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02952(QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsShadeOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02952(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02952) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(((ShadeInteractorImpl) this.this$0.shadeInteractor).isShadeTouchable);
                QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.this$0;
                C02962 c02962 = new C02962();
                c02962.this$0 = quickSettingsShadeOverlayContentViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                QuickSettingsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2 quickSettingsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2 = new QuickSettingsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2();
                quickSettingsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c02962;
                VarHandle.storeStoreFence();
                Object objCollect = flowDistinctUntilChanged.collect(quickSettingsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = QuickSettingsShadeOverlayContentViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(QuickSettingsShadeOverlayContentViewModel.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C02952(QuickSettingsShadeOverlayContentViewModel.this, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$1 r0 = (com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$1 r0 = new com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2 r6 = new com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2
            r2 = 0
            r6.<init>(r2)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
