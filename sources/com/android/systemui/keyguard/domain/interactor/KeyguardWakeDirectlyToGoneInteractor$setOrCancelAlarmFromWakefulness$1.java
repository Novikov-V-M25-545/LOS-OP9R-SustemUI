package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.FlowKt;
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
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ KeyguardWakeDirectlyToGoneInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Boolean bool = (Boolean) obj2;
            bool.booleanValue();
            return new Pair((WakefulnessModel) obj, bool);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardWakeDirectlyToGoneInteractor this$0;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                int r13 = r11.$r8$classId
                switch(r13) {
                    case 0: goto L1c;
                    default: goto L5;
                }
            L5:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                r12.getClass()
                com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor r11 = r11.this$0
                com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r11 = r11.repository
                kotlinx.coroutines.flow.StateFlowImpl r11 = r11._canIgnoreAuthAndReturnToGone
                java.lang.Boolean r12 = java.lang.Boolean.FALSE
                r11.getClass()
                r13 = 0
                r11.updateState(r13, r12)
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L1c:
                kotlin.Pair r12 = (kotlin.Pair) r12
                java.lang.Object r13 = r12.component1()
                com.android.systemui.power.shared.model.WakefulnessModel r13 = (com.android.systemui.power.shared.model.WakefulnessModel) r13
                java.lang.Object r12 = r12.component2()
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor r11 = r11.this$0
                boolean r0 = r13.isAwake()
                r11.isAwake = r0
                com.android.systemui.user.domain.interactor.SelectedUserInteractor r1 = r11.selectedUserInteractor
                if (r0 != 0) goto La6
                if (r12 == 0) goto La6
                int r12 = r1.getSelectedUserId()
                com.android.systemui.util.settings.SecureSettings r0 = r11.secureSettings
                java.lang.String r2 = "lock_screen_lock_after_timeout"
                r3 = 5000(0x1388, float:7.006E-42)
                int r0 = r0.getIntForUser(r3, r2, r12)
                long r2 = (long) r0
                com.android.internal.widget.LockPatternUtils r0 = r11.lockPatternUtils
                android.app.admin.DevicePolicyManager r0 = r0.getDevicePolicyManager()
                r4 = 0
                long r5 = r0.getMaximumTimeToLock(r4, r12)
                r7 = 0
                int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r0 > 0) goto L5d
                goto L76
            L5d:
                com.android.systemui.util.settings.SystemSettingsImpl r0 = r11.systemSettings
                java.lang.String r9 = "screen_off_timeout"
                r10 = 30000(0x7530, float:4.2039E-41)
                int r12 = r0.getIntForUser(r10, r9, r12)
                long r9 = (long) r12
                long r9 = java.lang.Math.max(r9, r7)
                long r5 = r5 - r9
                long r2 = java.lang.Math.min(r5, r2)
                long r2 = java.lang.Math.max(r2, r7)
            L76:
                com.android.systemui.power.shared.model.WakeSleepReason r12 = r13.lastSleepReason
                com.android.systemui.power.shared.model.WakeSleepReason r13 = com.android.systemui.power.shared.model.WakeSleepReason.TIMEOUT
                if (r12 != r13) goto L80
                int r13 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r13 > 0) goto L99
            L80:
                com.android.systemui.power.shared.model.WakeSleepReason r13 = com.android.systemui.power.shared.model.WakeSleepReason.POWER_BUTTON
                if (r12 != r13) goto Lae
                int r12 = r1.getSelectedUserId()
                com.android.internal.widget.LockPatternUtils r13 = r11.lockPatternUtils
                boolean r13 = r13.getPowerButtonInstantlyLocks(r12)
                if (r13 != 0) goto Lae
                com.android.internal.widget.LockPatternUtils r13 = r11.lockPatternUtils
                boolean r12 = r13.isSecure(r12)
                if (r12 != 0) goto L99
                goto Lae
            L99:
                com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r11 = r11.repository
                kotlinx.coroutines.flow.StateFlowImpl r11 = r11._canIgnoreAuthAndReturnToGone
                java.lang.Boolean r12 = java.lang.Boolean.TRUE
                r11.getClass()
                r11.updateState(r4, r12)
                goto Lae
            La6:
                if (r0 == 0) goto Lae
                int r12 = r11.timeoutCounter
                int r12 = r12 + 1
                r11.timeoutCounter = r12
            Lae:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1.AnonymousClass5.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1(KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardWakeDirectlyToGoneInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DistinctFlowImpl distinctFlowImplDistinctUntilChangedBy$FlowKt__DistinctKt = FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(this.this$0.powerInteractor.detailedWakefulness, new KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1$$ExternalSyntheticLambda0(0), FlowKt__DistinctKt.defaultAreEquivalent);
            KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0.transitionInteractor;
            SceneKey sceneKey = Scenes.Communal;
            KeyguardState.Companion companion = KeyguardState.Companion;
            keyguardTransitionInteractor.getClass();
            KeyguardState.GONE.checkValidState();
            StateFlow stateFlow = keyguardTransitionInteractor.currentKeyguardState;
            KeyguardTransitionInteractor$special$$inlined$filter$2 keyguardTransitionInteractor$special$$inlined$filter$2 = new KeyguardTransitionInteractor$special$$inlined$filter$2(1);
            keyguardTransitionInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = stateFlow;
            VarHandle.storeStoreFence();
            SafeFlow safeFlowSample = FlowKt.sample(distinctFlowImplDistinctUntilChangedBy$FlowKt__DistinctKt, kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$special$$inlined$filter$2), AnonymousClass4.INSTANCE);
            KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor = this.this$0;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(0);
            anonymousClass5.this$0 = keyguardWakeDirectlyToGoneInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (safeFlowSample.collect(anonymousClass5, this) == coroutineSingletons) {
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
