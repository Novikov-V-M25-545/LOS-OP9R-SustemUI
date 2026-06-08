package com.android.systemui.education.domain.interactor;

import android.os.SystemProperties;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.ContextualEducationMetricsLogger;
import com.android.systemui.education.data.repository.UserContextualEducationRepository;
import com.android.systemui.inputdevice.data.repository.UserInputDeviceRepository;
import com.android.systemui.inputdevice.tutorial.data.repository.DeviceType;
import com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.time.Clock;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTouchpadEduInteractor implements CoreStartable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long initialDelayDuration;
    public static final long minIntervalBetweenEdu;
    public static final long usageSessionDuration;
    public final StateFlowImpl _educationTriggered;
    public final CoroutineScope backgroundScope;
    public final Clock clock;
    public final ContextualEducationInteractor contextualEducationInteractor;
    public final ReadonlyStateFlow educationTriggered;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 gestureModelMap;
    public final LauncherProxyService launcherProxyService;
    public final ContextualEducationMetricsLogger metricsLogger;
    public final Flow statsUpdateRequests;
    public final TutorialSchedulerRepository tutorialRepository;
    public final UserInputDeviceRepository userInputDeviceRepository;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StatsUpdateRequest {
        public GestureType gestureType;
        public boolean isTrackpadGesture;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StatsUpdateRequest)) {
                return false;
            }
            StatsUpdateRequest statsUpdateRequest = (StatsUpdateRequest) obj;
            return this.isTrackpadGesture == statsUpdateRequest.isTrackpadGesture && this.gestureType == statsUpdateRequest.gestureType;
        }

        public final int hashCode() {
            return this.gestureType.hashCode() + (Boolean.hashCode(this.isTrackpadGesture) * 31);
        }

        public final String toString() {
            return "StatsUpdateRequest(isTrackpadGesture=" + this.isTrackpadGesture + ", gestureType=" + this.gestureType + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DeviceType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DeviceType deviceType = DeviceType.KEYBOARD;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[GestureType.values().length];
            try {
                iArr2[3] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyboardTouchpadEduInteractor.this.hasInitialDelayElapsed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isMinIntervalForToastEduElapsed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06491 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06491(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyboardTouchpadEduInteractor.this.isMinIntervalForToastEduElapsed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06501(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyboardTouchpadEduInteractor.this.isTargetDeviceConnected(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06511 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            /* JADX WARN: Code restructure failed: missing block: B:64:0x011a, code lost:
            
                if (r0 == r2) goto L65;
             */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(com.android.systemui.education.data.model.GestureEduModel r18, kotlin.coroutines.Continuation r19) {
                /*
                    Method dump skipped, instruction units count: 340
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.C06511.AnonymousClass2.emit(com.android.systemui.education.data.model.GestureEduModel, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C06511(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new C06511(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(keyboardTouchpadEduInteractor.contextualEducationInteractor.eduDeviceConnectionTimeFlow, new KeyboardTouchpadEduInteractor$start$1$invokeSuspend$$inlined$flatMapLatest$1(keyboardTouchpadEduInteractor, null));
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor2 = KeyboardTouchpadEduInteractor.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = keyboardTouchpadEduInteractor2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (channelFlowTransformLatestTransformLatest.collect(anonymousClass2, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor r0 = r7.this$0
                    boolean r1 = r9 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r9
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1 r1 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1 r1 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$2$1$emit$1
                    r1.<init>(r7, r9)
                L1a:
                    java.lang.Object r7 = r1.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r1.label
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    if (r2 == 0) goto L43
                    if (r2 == r5) goto L3b
                    if (r2 != r4) goto L33
                    java.lang.Object r8 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r8
                    kotlin.ResultKt.throwOnFailure(r7)
                    return r6
                L33:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L3b:
                    java.lang.Object r8 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r8
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L67
                L43:
                    kotlin.ResultKt.throwOnFailure(r7)
                    boolean r7 = r8.isConnected
                    if (r7 == 0) goto L8b
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r7 = r0.contextualEducationInteractor
                    r1.L$0 = r3
                    r1.label = r5
                    com.android.systemui.education.data.repository.UserContextualEducationRepository r7 = r7.repository
                    kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest r8 = r7.prefData
                    com.android.systemui.education.data.repository.UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1 r2 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1
                    r2.<init>()
                    r2.$this_unsafeTransform$inlined = r8
                    r2.this$0 = r7
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r1, r2)
                    if (r7 != r9) goto L67
                    goto L8a
                L67:
                    com.android.systemui.education.data.model.EduDeviceConnectionTime r7 = (com.android.systemui.education.data.model.EduDeviceConnectionTime) r7
                    java.time.Instant r7 = r7.touchpadFirstConnectionTime
                    if (r7 != 0) goto L8b
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r7 = r0.contextualEducationInteractor
                    r1.L$0 = r3
                    r1.label = r4
                    com.android.systemui.education.data.repository.UserContextualEducationRepository r8 = r7.repository
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor$$ExternalSyntheticLambda1 r0 = new com.android.systemui.education.domain.interactor.ContextualEducationInteractor$$ExternalSyntheticLambda1
                    r2 = 0
                    r0.<init>(r2)
                    r0.f$0 = r7
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r7 = r8.updateEduDeviceConnectionTime(r0, r1)
                    if (r7 != r9) goto L87
                    goto L88
                L87:
                    r7 = r6
                L88:
                    if (r7 != r9) goto L8b
                L8a:
                    return r9
                L8b:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass2.AnonymousClass1.emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass2(continuation);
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
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                Flow flow = keyboardTouchpadEduInteractor.userInputDeviceRepository.isAnyTouchpadConnectedForUser;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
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

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor r0 = r7.this$0
                    boolean r1 = r9 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r9
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1 r1 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1 r1 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$3$1$emit$1
                    r1.<init>(r7, r9)
                L1a:
                    java.lang.Object r7 = r1.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r1.label
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    if (r2 == 0) goto L43
                    if (r2 == r5) goto L3b
                    if (r2 != r4) goto L33
                    java.lang.Object r8 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r8
                    kotlin.ResultKt.throwOnFailure(r7)
                    return r6
                L33:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L3b:
                    java.lang.Object r8 = r1.L$0
                    com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r8 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r8
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L67
                L43:
                    kotlin.ResultKt.throwOnFailure(r7)
                    boolean r7 = r8.isConnected
                    if (r7 == 0) goto L8a
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r7 = r0.contextualEducationInteractor
                    r1.L$0 = r3
                    r1.label = r5
                    com.android.systemui.education.data.repository.UserContextualEducationRepository r7 = r7.repository
                    kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest r8 = r7.prefData
                    com.android.systemui.education.data.repository.UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1 r2 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$readEduDeviceConnectionTime$$inlined$map$1
                    r2.<init>()
                    r2.$this_unsafeTransform$inlined = r8
                    r2.this$0 = r7
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r1, r2)
                    if (r7 != r9) goto L67
                    goto L89
                L67:
                    com.android.systemui.education.data.model.EduDeviceConnectionTime r7 = (com.android.systemui.education.data.model.EduDeviceConnectionTime) r7
                    java.time.Instant r7 = r7.keyboardFirstConnectionTime
                    if (r7 != 0) goto L8a
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor r7 = r0.contextualEducationInteractor
                    r1.L$0 = r3
                    r1.label = r4
                    com.android.systemui.education.data.repository.UserContextualEducationRepository r8 = r7.repository
                    com.android.systemui.education.domain.interactor.ContextualEducationInteractor$$ExternalSyntheticLambda1 r0 = new com.android.systemui.education.domain.interactor.ContextualEducationInteractor$$ExternalSyntheticLambda1
                    r0.<init>(r5)
                    r0.f$0 = r7
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r7 = r8.updateEduDeviceConnectionTime(r0, r1)
                    if (r7 != r9) goto L86
                    goto L87
                L86:
                    r7 = r6
                L87:
                    if (r7 != r9) goto L8a
                L89:
                    return r9
                L8a:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass3.AnonymousClass1.emit(com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass3(continuation);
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
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                Flow flow = keyboardTouchpadEduInteractor.userInputDeviceRepository.isAnyKeyboardConnectedForUser;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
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

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyboardTouchpadEduInteractor this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objAccess$incrementSignalCount;
                int i = this.$r8$classId;
                int i2 = 3;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        ContextualEducationInteractor contextualEducationInteractor = this.this$0.contextualEducationInteractor;
                        UserContextualEducationRepository userContextualEducationRepository = contextualEducationInteractor.repository;
                        ContextualEducationInteractor$$ExternalSyntheticLambda1 contextualEducationInteractor$$ExternalSyntheticLambda1 = new ContextualEducationInteractor$$ExternalSyntheticLambda1(i2);
                        contextualEducationInteractor$$ExternalSyntheticLambda1.f$0 = contextualEducationInteractor;
                        VarHandle.storeStoreFence();
                        Object objUpdateGestureEduModel = userContextualEducationRepository.updateGestureEduModel((GestureType) obj, contextualEducationInteractor$$ExternalSyntheticLambda1, continuation);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objUpdateGestureEduModel != coroutineSingletons) {
                            objUpdateGestureEduModel = unit;
                        }
                        return objUpdateGestureEduModel == coroutineSingletons ? objUpdateGestureEduModel : unit;
                    default:
                        StatsUpdateRequest statsUpdateRequest = (StatsUpdateRequest) obj;
                        KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = this.this$0;
                        boolean z = statsUpdateRequest.isTrackpadGesture;
                        GestureType gestureType = statsUpdateRequest.gestureType;
                        if (z) {
                            ContextualEducationInteractor contextualEducationInteractor2 = keyboardTouchpadEduInteractor.contextualEducationInteractor;
                            UserContextualEducationRepository userContextualEducationRepository2 = contextualEducationInteractor2.repository;
                            ContextualEducationInteractor$$ExternalSyntheticLambda1 contextualEducationInteractor$$ExternalSyntheticLambda12 = new ContextualEducationInteractor$$ExternalSyntheticLambda1(i2);
                            contextualEducationInteractor$$ExternalSyntheticLambda12.f$0 = contextualEducationInteractor2;
                            VarHandle.storeStoreFence();
                            objAccess$incrementSignalCount = userContextualEducationRepository2.updateGestureEduModel(gestureType, contextualEducationInteractor$$ExternalSyntheticLambda12, continuation);
                            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objAccess$incrementSignalCount != coroutineSingletons2) {
                                objAccess$incrementSignalCount = unit;
                            }
                            if (objAccess$incrementSignalCount != coroutineSingletons2) {
                                return unit;
                            }
                        } else {
                            objAccess$incrementSignalCount = KeyboardTouchpadEduInteractor.access$incrementSignalCount(keyboardTouchpadEduInteractor, gestureType, continuation);
                            if (objAccess$incrementSignalCount != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                return unit;
                            }
                        }
                        return objAccess$incrementSignalCount;
                }
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass4(continuation);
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
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                Flow flow = keyboardTouchpadEduInteractor.contextualEducationInteractor.keyboardShortcutTriggered;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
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

    /* JADX INFO: renamed from: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$start$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardTouchpadEduInteractor.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = KeyboardTouchpadEduInteractor.this;
                Flow flow = keyboardTouchpadEduInteractor.statsUpdateRequests;
                AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(i2);
                anonymousClass1.this$0 = keyboardTouchpadEduInteractor;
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

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.DAYS;
        long duration = DurationKt.toDuration(3, durationUnit);
        int i2 = Duration.$r8$clinit;
        DurationUnit durationUnit2 = DurationUnit.SECONDS;
        usageSessionDuration = DurationKt.toDuration(SystemProperties.getLong("persist.contextual_edu.usage_session_sec", Duration.m2665toLongimpl(duration, durationUnit2)), durationUnit2);
        long duration2 = DurationKt.toDuration(7, durationUnit);
        int i3 = Duration.$r8$clinit;
        DurationUnit durationUnit3 = DurationUnit.SECONDS;
        minIntervalBetweenEdu = DurationKt.toDuration(SystemProperties.getLong("persist.contextual_edu.edu_interval_sec", Duration.m2665toLongimpl(duration2, durationUnit3)), durationUnit3);
        long duration3 = DurationKt.toDuration(7, durationUnit);
        int i4 = Duration.$r8$clinit;
        DurationUnit durationUnit4 = DurationUnit.SECONDS;
        initialDelayDuration = DurationKt.toDuration(SystemProperties.getLong("persist.contextual_edu.initial_delay_sec", Duration.m2665toLongimpl(duration3, durationUnit4)), durationUnit4);
    }

    public KeyboardTouchpadEduInteractor(CoroutineScope coroutineScope, ContextualEducationInteractor contextualEducationInteractor, UserInputDeviceRepository userInputDeviceRepository, TutorialSchedulerRepository tutorialSchedulerRepository, LauncherProxyService launcherProxyService, ContextualEducationMetricsLogger contextualEducationMetricsLogger, Clock clock) {
        this.backgroundScope = coroutineScope;
        this.contextualEducationInteractor = contextualEducationInteractor;
        this.userInputDeviceRepository = userInputDeviceRepository;
        this.tutorialRepository = tutorialSchedulerRepository;
        this.launcherProxyService = launcherProxyService;
        this.metricsLogger = contextualEducationMetricsLogger;
        this.clock = clock;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._educationTriggered = stateFlowImplMutableStateFlow;
        this.educationTriggered = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.statsUpdateRequests = FlowConflatedKt.conflatedCallbackFlow(new KeyboardTouchpadEduInteractor$statsUpdateRequests$1(this, null));
        this.gestureModelMap = FlowKt.combine(contextualEducationInteractor.backGestureModelFlow, contextualEducationInteractor.homeGestureModelFlow, contextualEducationInteractor.overviewGestureModelFlow, contextualEducationInteractor.allAppsGestureModelFlow, new KeyboardTouchpadEduInteractor$gestureModelMap$1(5, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$incrementSignalCount(com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor r10, com.android.systemui.contextualeducation.GestureType r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.access$incrementSignalCount(com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor, com.android.systemui.contextualeducation.GestureType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r8 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object hasInitialDelayElapsed(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1 r0 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1 r0 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$hasInitialDelayElapsed$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r3 = r6.tutorialRepository
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r7 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4e
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r3.getScheduledTutorialLaunchTime(r7, r0)
            if (r8 != r1) goto L4e
            goto L5d
        L4e:
            java.time.Instant r8 = (java.time.Instant) r8
            if (r8 != 0) goto L65
            r8 = 0
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r8 = r3.getNotifiedTime(r7, r0)
            if (r8 != r1) goto L5e
        L5d:
            return r1
        L5e:
            java.time.Instant r8 = (java.time.Instant) r8
            if (r8 != 0) goto L65
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L65:
            java.time.Clock r6 = r6.clock
            java.time.Instant r6 = r6.instant()
            long r0 = com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.initialDelayDuration
            kotlin.time.DurationUnit r7 = kotlin.time.DurationUnit.SECONDS
            long r0 = kotlin.time.Duration.m2665toLongimpl(r0, r7)
            java.time.Instant r7 = r8.plusSeconds(r0)
            boolean r6 = r6.isAfter(r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.hasInitialDelayElapsed(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isMinIntervalForToastEduElapsed(com.android.systemui.contextualeducation.GestureType r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.isMinIntervalForToastEduElapsed(com.android.systemui.contextualeducation.GestureType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r7 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r7 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isTargetDeviceConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.C06501
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1 r0 = (com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.C06501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1 r0 = new com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor$isTargetDeviceConnected$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L59
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.Object r5 = r0.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L71
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            int r6 = r6.ordinal()
            r7 = 0
            com.android.systemui.inputdevice.data.repository.UserInputDeviceRepository r5 = r5.userInputDeviceRepository
            if (r6 == 0) goto L64
            if (r6 != r4) goto L5e
            kotlinx.coroutines.flow.Flow r5 = r5.isAnyTouchpadConnectedForUser
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r0, r5)
            if (r7 != r1) goto L59
            goto L70
        L59:
            com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r7 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r7
            boolean r5 = r7.isConnected
            goto L75
        L5e:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L64:
            kotlinx.coroutines.flow.Flow r5 = r5.isAnyKeyboardConnectedForUser
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r0, r5)
            if (r7 != r1) goto L71
        L70:
            return r1
        L71:
            com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus r7 = (com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus) r7
            boolean r5 = r7.isConnected
        L75:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor.isTargetDeviceConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C06511(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass2(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass3(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass4(null), 7);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass5(null), 7);
    }
}
