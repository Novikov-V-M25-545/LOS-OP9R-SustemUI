package com.android.systemui.keyguard.domain.interactor;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.SceneKey;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.shared.model.DismissAction$None;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDismissActionInteractor extends ExclusiveActivatable {
    public final ReadonlyStateFlow dismissAction;
    public final KeyguardDismissInteractor dismissInteractor;
    public final KeyguardDismissActionInteractor$special$$inlined$map$2 finishedTransitionToGone;
    public final SafeFlow isOnShadeWhileUnlocked;
    public final KeyguardLogger keyguardLogger;
    public final PrimaryBouncerInteractor primaryBouncerInteractor;
    public final KeyguardRepositoryImpl repository;
    public final ReadonlyStateFlow willAnimateDismissActionOnLockscreen;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$1, reason: invalid class name */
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
            KeyguardDismissActionInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ KeyguardDismissActionInteractor this$0;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass3 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ KeyguardDismissActionInteractor this$0;

                public /* synthetic */ AnonymousClass3(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                            keyguardDismissActionInteractor.keyguardLogger.buffer.log("KeyguardDismissAction", LogLevel.DEBUG, "finishedTransitionToGone", null);
                            Object objAccess$runDismissAction = KeyguardDismissActionInteractor.access$runDismissAction(keyguardDismissActionInteractor, continuation);
                            if (objAccess$runDismissAction != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                break;
                            }
                            break;
                        case 1:
                            KeyguardDismissActionInteractor keyguardDismissActionInteractor2 = this.this$0;
                            keyguardDismissActionInteractor2.keyguardLogger.buffer.log("KeyguardDismissAction", LogLevel.DEBUG, "eventsThatRequireKeyguardDismissal", null);
                            Object objAccess$runDismissAction2 = KeyguardDismissActionInteractor.access$runDismissAction(keyguardDismissActionInteractor2, continuation);
                            if (objAccess$runDismissAction2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                break;
                            }
                            break;
                        default:
                            this.this$0.keyguardLogger.buffer.log("KeyguardDismissAction", LogLevel.DEBUG, "updatedDismissAction=" + ((DismissAction$None) obj), null);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardDismissActionInteractor keyguardDismissActionInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardDismissActionInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                    KeyguardDismissActionInteractor$special$$inlined$map$2 keyguardDismissActionInteractor$special$$inlined$map$2 = keyguardDismissActionInteractor.finishedTransitionToGone;
                    SafeFlow safeFlow = keyguardDismissActionInteractor.isOnShadeWhileUnlocked;
                    KeyguardDismissActionInteractor$special$$inlined$map$2 keyguardDismissActionInteractor$special$$inlined$map$22 = new KeyguardDismissActionInteractor$special$$inlined$map$2(i2);
                    keyguardDismissActionInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = safeFlow;
                    VarHandle.storeStoreFence();
                    KeyguardDismissActionInteractor$special$$inlined$map$2 keyguardDismissActionInteractor$special$$inlined$map$23 = new KeyguardDismissActionInteractor$special$$inlined$map$2(2);
                    keyguardDismissActionInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = keyguardDismissActionInteractor$special$$inlined$map$22;
                    VarHandle.storeStoreFence();
                    ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(keyguardDismissActionInteractor$special$$inlined$map$2, keyguardDismissActionInteractor$special$$inlined$map$23);
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor2 = this.this$0;
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
                    anonymousClass3.this$0 = keyguardDismissActionInteractor2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelLimitedFlowMergeMerge.collect(anonymousClass3, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01482 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ KeyguardDismissActionInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01482(KeyguardDismissActionInteractor keyguardDismissActionInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardDismissActionInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01482(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01482) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                    KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$1 = keyguardDismissActionInteractor.dismissInteractor.dismissKeyguardRequestWithImmediateDismissAction;
                    AnonymousClass1.AnonymousClass3 anonymousClass3 = new AnonymousClass1.AnonymousClass3(i2);
                    anonymousClass3.this$0 = keyguardDismissActionInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (keyguardDismissInteractor$special$$inlined$map$1.collect(anonymousClass3, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ KeyguardDismissActionInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(KeyguardDismissActionInteractor keyguardDismissActionInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardDismissActionInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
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
                    KeyguardDismissActionInteractor keyguardDismissActionInteractor = this.this$0;
                    ReadonlyStateFlow readonlyStateFlow = keyguardDismissActionInteractor.repository.dismissAction;
                    AnonymousClass1.AnonymousClass3 anonymousClass3 = new AnonymousClass1.AnonymousClass3(2);
                    anonymousClass3.this$0 = keyguardDismissActionInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(anonymousClass3, this) == coroutineSingletons) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = KeyguardDismissActionInteractor.this.new AnonymousClass2(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(KeyguardDismissActionInteractor.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C01482(KeyguardDismissActionInteractor.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(KeyguardDismissActionInteractor.this, null), 3);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public KeyguardDismissActionInteractor(KeyguardRepositoryImpl keyguardRepositoryImpl, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardDismissInteractor keyguardDismissInteractor, CoroutineScope coroutineScope, KeyguardLogger keyguardLogger, PrimaryBouncerInteractor primaryBouncerInteractor) {
        this.repository = keyguardRepositoryImpl;
        this.dismissInteractor = keyguardDismissInteractor;
        this.keyguardLogger = keyguardLogger;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        ReadonlyStateFlow readonlyStateFlow = keyguardRepositoryImpl.dismissAction;
        this.dismissAction = readonlyStateFlow;
        KeyguardDismissActionInteractor$special$$inlined$map$2 keyguardDismissActionInteractor$special$$inlined$map$2 = new KeyguardDismissActionInteractor$special$$inlined$map$2(0);
        keyguardDismissActionInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.willAnimateDismissActionOnLockscreen = FlowKt.stateIn(keyguardDismissActionInteractor$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        SceneKey sceneKey = Scenes.Communal;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE));
        KeyguardDismissActionInteractor$special$$inlined$map$2 keyguardDismissActionInteractor$special$$inlined$map$22 = new KeyguardDismissActionInteractor$special$$inlined$map$2(3);
        keyguardDismissActionInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        KeyguardDismissActionInteractor$special$$inlined$map$2 keyguardDismissActionInteractor$special$$inlined$map$23 = new KeyguardDismissActionInteractor$special$$inlined$map$2(4);
        keyguardDismissActionInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = keyguardDismissActionInteractor$special$$inlined$map$22;
        VarHandle.storeStoreFence();
        this.finishedTransitionToGone = keyguardDismissActionInteractor$special$$inlined$map$23;
        this.isOnShadeWhileUnlocked = FlowKt.flow(new KeyguardDismissActionInteractor$isOnShadeWhileUnlocked$2(2, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$runDismissAction(com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor r7, kotlin.coroutines.Continuation r8) {
        /*
            r7.getClass()
            com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r0 = r7.repository
            boolean r1 = r8 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1
            if (r1 == 0) goto L18
            r1 = r8
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1 r1 = (com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.label = r2
            goto L1d
        L18:
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1 r1 = new com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$runDismissAction$1
            r1.<init>(r7, r8)
        L1d:
            java.lang.Object r8 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L3f
            if (r3 != r6) goto L37
            java.lang.Object r2 = r1.L$1
            com.android.systemui.keyguard.shared.model.KeyguardDone r2 = (com.android.systemui.keyguard.shared.model.KeyguardDone) r2
            java.lang.Object r1 = r1.L$0
            com.android.systemui.keyguard.shared.model.DismissAction$None r1 = (com.android.systemui.keyguard.shared.model.DismissAction$None) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L79
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r0.dismissAction
            kotlinx.coroutines.flow.StateFlow r8 = r8.$$delegate_0
            java.lang.Object r8 = r8.getValue()
            com.android.systemui.keyguard.shared.model.DismissAction$None r8 = (com.android.systemui.keyguard.shared.model.DismissAction$None) r8
            com.android.systemui.keyguard.shared.model.KeyguardDone r3 = com.android.systemui.keyguard.shared.model.KeyguardDone.IMMEDIATE
            com.android.systemui.keyguard.shared.model.DismissAction$None r3 = com.android.systemui.keyguard.shared.model.DismissAction$None.INSTANCE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
            if (r3 != 0) goto L88
            r8.getClass()
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor r8 = r7.dismissInteractor
            r1.L$0 = r5
            r1.L$1 = r5
            r1.label = r6
            r8.getClass()
            com.android.systemui.keyguard.shared.model.KeyguardDone r3 = com.android.systemui.keyguard.shared.model.KeyguardDone.IMMEDIATE
            com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r8 = r8.keyguardRepository
            kotlinx.coroutines.flow.SharedFlowImpl r8 = r8._keyguardDone
            java.lang.Object r8 = r8.emit(r3, r1)
            if (r8 != r2) goto L71
            goto L72
        L71:
            r8 = r4
        L72:
            if (r8 != r2) goto L75
            goto L76
        L75:
            r8 = r4
        L76:
            if (r8 != r2) goto L79
            return r2
        L79:
            com.android.systemui.keyguard.shared.model.DismissAction$None r8 = com.android.systemui.keyguard.shared.model.DismissAction$None.INSTANCE
            r0.getClass()
            com.android.systemui.keyguard.shared.model.DismissAction$None r8 = com.android.systemui.keyguard.shared.model.DismissAction$None.INSTANCE
            kotlinx.coroutines.flow.StateFlowImpl r0 = r0._dismissAction
            r0.getClass()
            r0.updateState(r5, r8)
        L88:
            com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor r7 = r7.primaryBouncerInteractor
            com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl r7 = r7.repository
            kotlinx.coroutines.flow.StateFlowImpl r7 = r7._keyguardAuthenticatedBiometrics
            r7.setValue(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor.access$runDismissAction(com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor, kotlin.coroutines.Continuation):java.lang.Object");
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
            boolean r0 = r5 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$1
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
            com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2 r5 = new com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor$onActivated$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
