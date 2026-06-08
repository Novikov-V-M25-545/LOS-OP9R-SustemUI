package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.scene.data.repository.DualShadeEducationRepository;
import com.android.systemui.scene.data.repository.DualShadeEducationRepository$Companion$Keys;
import com.android.systemui.scene.shared.model.Overlays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DualShadeEducationInteractor$showTooltipsAsNeeded$2 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ DualShadeEducationInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DualShadeEducationInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02991 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03001 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ DualShadeEducationInteractor this$0;

                /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03011 extends SuspendLambda implements Function1 {
                    int label;
                    final /* synthetic */ DualShadeEducationInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03011(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                        super(1, continuation);
                        this.this$0 = dualShadeEducationInteractor;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Continuation continuation) {
                        return new C03011(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ((C03011) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        Unit unit = Unit.INSTANCE;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            DualShadeEducationRepository dualShadeEducationRepository = this.this$0.repository;
                            this.label = 1;
                            Object objPersist = dualShadeEducationRepository.persist(DualShadeEducationRepository$Companion$Keys.EverShownQuickSettingsShade, this);
                            if (objPersist != coroutineSingletons) {
                                objPersist = unit;
                            }
                            if (objPersist != coroutineSingletons) {
                            }
                        }
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj);
                        DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                        OverlayKey overlayKey = Overlays.QuickSettingsShade;
                        OverlayKey overlayKey2 = Overlays.NotificationsShade;
                        this.label = 2;
                        return DualShadeEducationInteractor.access$showTooltip(dualShadeEducationInteractor, overlayKey, overlayKey2, this) == coroutineSingletons ? coroutineSingletons : unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03001(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                    super(1, continuation);
                    this.this$0 = dualShadeEducationInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C03001(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C03001) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                        OverlayKey overlayKey = Overlays.QuickSettingsShade;
                        C03011 c03011 = new C03011(dualShadeEducationInteractor, null);
                        this.label = 1;
                        if (DualShadeEducationInteractor.access$repeatWhenOverlayShown(dualShadeEducationInteractor, overlayKey, c03011, this) == coroutineSingletons) {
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
            public C02991(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02991(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02991) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    OverlayKey overlayKey = Overlays.NotificationsShade;
                    C03001 c03001 = new C03001(dualShadeEducationInteractor, null);
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$repeatWhenTooltipStillNeedsToBeShown(dualShadeEducationInteractor, overlayKey, c03001, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03021 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ DualShadeEducationInteractor this$0;

                /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltipsAsNeeded$2$1$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03031 extends SuspendLambda implements Function1 {
                    int label;
                    final /* synthetic */ DualShadeEducationInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03031(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                        super(1, continuation);
                        this.this$0 = dualShadeEducationInteractor;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Continuation continuation) {
                        return new C03031(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ((C03031) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        Unit unit = Unit.INSTANCE;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            DualShadeEducationRepository dualShadeEducationRepository = this.this$0.repository;
                            this.label = 1;
                            Object objPersist = dualShadeEducationRepository.persist(DualShadeEducationRepository$Companion$Keys.EverShownNotificationsShade, this);
                            if (objPersist != coroutineSingletons) {
                                objPersist = unit;
                            }
                            if (objPersist != coroutineSingletons) {
                            }
                        }
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj);
                        DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                        OverlayKey overlayKey = Overlays.NotificationsShade;
                        OverlayKey overlayKey2 = Overlays.QuickSettingsShade;
                        this.label = 2;
                        return DualShadeEducationInteractor.access$showTooltip(dualShadeEducationInteractor, overlayKey, overlayKey2, this) == coroutineSingletons ? coroutineSingletons : unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03021(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                    super(1, continuation);
                    this.this$0 = dualShadeEducationInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C03021(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C03021) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                        OverlayKey overlayKey = Overlays.NotificationsShade;
                        C03031 c03031 = new C03031(dualShadeEducationInteractor, null);
                        this.label = 1;
                        if (DualShadeEducationInteractor.access$repeatWhenOverlayShown(dualShadeEducationInteractor, overlayKey, c03031, this) == coroutineSingletons) {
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
            public AnonymousClass2(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    OverlayKey overlayKey = Overlays.QuickSettingsShade;
                    C03021 c03021 = new C03021(dualShadeEducationInteractor, null);
                    this.label = 1;
                    if (DualShadeEducationInteractor.access$repeatWhenTooltipStillNeedsToBeShown(dualShadeEducationInteractor, overlayKey, c03021, this) == coroutineSingletons) {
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
        public AnonymousClass1(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dualShadeEducationInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C02991(this.this$0, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualShadeEducationInteractor$showTooltipsAsNeeded$2(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
        super(1, continuation);
        this.this$0 = dualShadeEducationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DualShadeEducationInteractor$showTooltipsAsNeeded$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DualShadeEducationInteractor$showTooltipsAsNeeded$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(this, anonymousClass1) == coroutineSingletons) {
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
