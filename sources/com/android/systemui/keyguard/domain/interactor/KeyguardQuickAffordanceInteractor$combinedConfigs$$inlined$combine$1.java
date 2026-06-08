package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 implements Flow {
    public /* synthetic */ Object $configs$inlined;
    public /* synthetic */ Object $flowArray$inlined;
    public /* synthetic */ KeyguardQuickAffordancePosition $position$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardQuickAffordanceInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flowArray;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    return new KeyguardQuickAffordanceConfig.LockScreenState[this.$flowArray.length];
                default:
                    return new Object[this.$flowArray.length];
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ List $configs$inlined;
        final /* synthetic */ KeyguardQuickAffordancePosition $position$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ KeyguardQuickAffordanceInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, List list, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, KeyguardQuickAffordancePosition keyguardQuickAffordancePosition) {
            super(3, continuation);
            this.$configs$inlined = list;
            this.this$0 = keyguardQuickAffordanceInteractor;
            this.$position$inlined = keyguardQuickAffordancePosition;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) obj3, this.$configs$inlined, this.this$0, this.$position$inlined);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardQuickAffordanceConfig.LockScreenState[] lockScreenStateArr = (KeyguardQuickAffordanceConfig.LockScreenState[]) objArr;
                int length = lockScreenStateArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    }
                    if (lockScreenStateArr[i2] instanceof KeyguardQuickAffordanceConfig.LockScreenState.Visible) {
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    KeyguardQuickAffordanceConfig.LockScreenState.Visible visible = (KeyguardQuickAffordanceConfig.LockScreenState.Visible) lockScreenStateArr[i2];
                    String key = ((KeyguardQuickAffordanceConfig) this.$configs$inlined.get(i2)).getKey();
                    KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor = this.this$0;
                    String slotId = this.$position$inlined.toSlotId();
                    keyguardQuickAffordanceInteractor.getClass();
                    Icon icon = visible.icon;
                    ActivationState activationState = visible.activationState;
                    KeyguardQuickAffordanceModel.Visible visible2 = new KeyguardQuickAffordanceModel.Visible();
                    visible2.configKey = slotId + "::" + key;
                    visible2.icon = icon;
                    visible2.activationState = activationState;
                    VarHandle.storeStoreFence();
                    obj2 = visible2;
                } else {
                    obj2 = KeyguardQuickAffordanceModel.Hidden.INSTANCE;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flowCollector.emit(obj2, this) == coroutineSingletons) {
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

    public /* synthetic */ KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow[] flowArr = (Flow[]) this.$flowArray$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.$flowArray = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(continuation, anonymousClass2, new AnonymousClass3(null, (List) this.$configs$inlined, this.this$0, this.$position$inlined), flowCollector, flowArr);
                return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : unit;
            default:
                ReadonlyStateFlow readonlyStateFlow = (ReadonlyStateFlow) this.$flowArray$inlined;
                String str = (String) this.$configs$inlined;
                KeyguardQuickAffordancePosition keyguardQuickAffordancePosition = this.$position$inlined;
                KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor = this.this$0;
                KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2 keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2 = new KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2();
                keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.$overrideAffordanceId$inlined = str;
                keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.$position$inlined = keyguardQuickAffordancePosition;
                keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.this$0 = keyguardQuickAffordanceInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
        }
    }
}
