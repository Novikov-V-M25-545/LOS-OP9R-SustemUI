package com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.accessibility.hearingaid.HearingDevicesChecker;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HearingDevicesTileDataInteractor implements QSTileDataInteractor {
    public CoroutineContext backgroundContext;
    public BluetoothControllerImpl bluetoothController;
    public HearingDevicesChecker hearingDevicesChecker;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor.HearingDevicesTileDataInteractor$tileData$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = HearingDevicesTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor = HearingDevicesTileDataInteractor.this;
                HearingDevicesTileDataInteractor$tileData$1$callback$1 hearingDevicesTileDataInteractor$tileData$1$callback$1 = new HearingDevicesTileDataInteractor$tileData$1$callback$1();
                hearingDevicesTileDataInteractor$tileData$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                hearingDevicesTileDataInteractor$tileData$1$callback$1.this$0 = hearingDevicesTileDataInteractor;
                VarHandle.storeStoreFence();
                hearingDevicesTileDataInteractor.bluetoothController.addCallback(hearingDevicesTileDataInteractor$tileData$1$callback$1);
                HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor2 = HearingDevicesTileDataInteractor.this;
                HearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new HearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = hearingDevicesTileDataInteractor2;
                hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = hearingDevicesTileDataInteractor$tileData$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), this.backgroundContext));
    }
}
