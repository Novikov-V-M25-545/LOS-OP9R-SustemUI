package com.android.systemui.notifications.ui.viewmodel;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Alignment;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.disableflags.domain.interactor.DisableFlagsInteractor;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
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
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsShadeOverlayContentViewModel extends ExclusiveActivatable {
    public final ParcelableSnapshotMutableState alignmentOnWideScreens$delegate;
    public final BlurConfig blurConfig;
    public final Hydrator hydrator;
    public final ParcelableSnapshotMutableState isTransparencyEnabled$delegate;
    public final CoroutineDispatcher mainDispatcher;
    public final MediaCarouselInteractor mediaCarouselInteractor;
    public final MediaUiBehavior mediaUiBehavior;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 mediaViewModelFactory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass86 notificationsPlaceholderViewModelFactory;
    public final SceneInteractor sceneInteractor;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass105 shadeHeaderViewModelFactory;
    public final ShadeInteractor shadeInteractor;
    public final ShadeModeInteractorImpl shadeModeInteractor;
    public final ParcelableSnapshotMutableState showHeader$delegate;
    public final ParcelableSnapshotMutableState showMedia$delegate;

    /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$1, reason: invalid class name */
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
            NotificationsShadeOverlayContentViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsShadeOverlayContentViewModel;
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

        /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02522 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02532 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

                /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$2$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass1 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = notificationsShadeOverlayContentViewModel;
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
                        ((ShadeInteractorImpl) this.this$0.shadeInteractor).collapseNotificationsShade("device became non-interactive", null);
                        return Unit.INSTANCE;
                    }
                }

                public /* synthetic */ C02532(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    switch (this.$r8$classId) {
                        case 0:
                            ((Boolean) obj).booleanValue();
                            NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.this$0;
                            Object objWithContext = BuildersKt.withContext(notificationsShadeOverlayContentViewModel.mainDispatcher, new AnonymousClass1(notificationsShadeOverlayContentViewModel, null), continuation);
                            if (objWithContext != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                break;
                            }
                            break;
                        default:
                            NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel2 = this.this$0;
                            Object objWithContext2 = BuildersKt.withContext(notificationsShadeOverlayContentViewModel2.mainDispatcher, new NotificationsShadeOverlayContentViewModel$onActivated$2$3$2$1(notificationsShadeOverlayContentViewModel2, null), continuation);
                            if (objWithContext2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                break;
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02522(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsShadeOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02522(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02522) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.this$0;
                C02532 c02532 = new C02532(0);
                c02532.this$0 = notificationsShadeOverlayContentViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                NotificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2 notificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2 = new NotificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2();
                notificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c02532;
                VarHandle.storeStoreFence();
                Object objCollect = flowDistinctUntilChanged.collect(notificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsShadeOverlayContentViewModel;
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
                    ReadonlyStateFlow readonlyStateFlow = this.this$0.shadeModeInteractor.shadeMode;
                    NotificationsShadeOverlayContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1 notificationsShadeOverlayContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1 = new NotificationsShadeOverlayContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1();
                    notificationsShadeOverlayContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(notificationsShadeOverlayContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1);
                    NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.this$0;
                    C02522.C02532 c02532 = new C02522.C02532(i2);
                    c02532.this$0 = notificationsShadeOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(c02532, this) == coroutineSingletons) {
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
            AnonymousClass2 anonymousClass2 = NotificationsShadeOverlayContentViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(NotificationsShadeOverlayContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02522(NotificationsShadeOverlayContentViewModel.this, null), 7);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(NotificationsShadeOverlayContentViewModel.this, null), 7);
        }
    }

    public NotificationsShadeOverlayContentViewModel(CoroutineDispatcher coroutineDispatcher, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass105 anonymousClass105, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass86 anonymousClass86, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, DisableFlagsInteractor disableFlagsInteractor, MediaCarouselInteractor mediaCarouselInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14, BlurConfig blurConfig, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        this.mainDispatcher = coroutineDispatcher;
        this.shadeHeaderViewModelFactory = anonymousClass105;
        this.notificationsPlaceholderViewModelFactory = anonymousClass86;
        this.sceneInteractor = sceneInteractor;
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.mediaViewModelFactory = anonymousClass14;
        this.blurConfig = blurConfig;
        Hydrator hydrator = new Hydrator("NotificationsShadeOverlayContentViewModel.hydrator", null);
        this.hydrator = hydrator;
        this.showHeader$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
        this.showMedia$delegate = hydrator.hydratedStateOf("showMedia", Boolean.valueOf(((DisableFlagsModel) disableFlagsInteractor.disableFlags.$$delegate_0.getValue()).isQuickSettingsEnabled() && ((Boolean) mediaCarouselInteractor.hasActiveMedia.$$delegate_0.getValue()).booleanValue()), LatestConflatedKt.flatMapLatestConflated(disableFlagsInteractor.disableFlags, new NotificationsShadeOverlayContentViewModel$showMedia$2(this, null)));
        Boolean bool = (Boolean) windowRootViewBlurInteractor.isBlurCurrentlySupported.getValue();
        bool.booleanValue();
        this.isTransparencyEnabled$delegate = hydrator.hydratedStateOf("transparencyEnabled", bool, windowRootViewBlurInteractor.isBlurCurrentlySupported);
        this.alignmentOnWideScreens$delegate = hydrator.hydratedStateOf("horizontalAlignment", Alignment.Companion.getStart(), notificationStackAppearanceInteractor.notificationStackHorizontalAlignment);
        this.mediaUiBehavior = new MediaUiBehavior(true, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 10);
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
            boolean r0 = r6 instanceof com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$1 r0 = (com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$1 r0 = new com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$1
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
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2 r6 = new com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
