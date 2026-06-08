package com.android.systemui.statusbar.policy.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepository$ProvisionedTimestamp;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceProvisioningRepositoryImpl implements CoreStartable {
    public final CoroutineScope bgCoroutineScope;
    public final DeviceProvisionedController deviceProvisionedController;
    public final SharedPreferences prefs;
    public final SystemClock systemClock;
    public final Flow isDeviceProvisioned = FlowConflatedKt.conflatedCallbackFlow(new DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1(this, null));
    public DeviceProvisioningRepository$ProvisionedTimestamp provisionedTimestamp = DeviceProvisioningRepository$ProvisionedTimestamp.Unknown.INSTANCE;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04551 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04551 c04551 = new C04551(2, continuation);
                c04551.L$0 = obj;
                return c04551;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04551) create((WithPrev) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                WithPrev withPrev = (WithPrev) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boolean.valueOf(!((Boolean) withPrev.previousValue).booleanValue() && ((Boolean) withPrev.newValue).booleanValue());
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceProvisioningRepositoryImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SafeFlow safeFlowPairwise = FlowKt.pairwise(DeviceProvisioningRepositoryImpl.this.isDeviceProvisioned);
                C04551 c04551 = new C04551(2, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.FlowKt.firstOrNull(safeFlowPairwise, c04551, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DeviceProvisioningRepositoryImpl.this.systemClock.getClass();
            Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
            DeviceProvisioningRepositoryImpl.this.prefs.edit().putLong("device_provisioned_timestamp", instantOfEpochMilli.toEpochMilli()).apply();
            DeviceProvisioningRepositoryImpl.this.provisionedTimestamp = new DeviceProvisioningRepository$ProvisionedTimestamp.AtInstant(instantOfEpochMilli);
            return Unit.INSTANCE;
        }
    }

    public DeviceProvisioningRepositoryImpl(Context context, CoroutineScope coroutineScope, SystemClock systemClock, DeviceProvisionedController deviceProvisionedController) {
        this.bgCoroutineScope = coroutineScope;
        this.systemClock = systemClock;
        this.deviceProvisionedController = deviceProvisionedController;
        this.prefs = context.getSharedPreferences(context.getPackageName(), 0);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (!((DeviceProvisionedControllerImpl) this.deviceProvisionedController).deviceProvisioned.get()) {
            this.provisionedTimestamp = DeviceProvisioningRepository$ProvisionedTimestamp.NotProvisioned.INSTANCE;
            BuildersKt.launch$default(this.bgCoroutineScope, null, null, new AnonymousClass1(null), 3);
        } else {
            long j = this.prefs.getLong("device_provisioned_timestamp", 0L);
            if (j != 0) {
                this.provisionedTimestamp = new DeviceProvisioningRepository$ProvisionedTimestamp.AtInstant(Instant.ofEpochMilli(j));
            } else {
                this.provisionedTimestamp = DeviceProvisioningRepository$ProvisionedTimestamp.Unknown.INSTANCE;
            }
        }
    }
}
