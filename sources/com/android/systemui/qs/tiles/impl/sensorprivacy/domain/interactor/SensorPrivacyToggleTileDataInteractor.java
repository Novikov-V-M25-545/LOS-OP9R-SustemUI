package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.model.SensorPrivacyToggleTileModel;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorPrivacyToggleTileDataInteractor implements QSTileDataInteractor {
    public CoroutineContext bgCoroutineContext;
    public IndividualSensorPrivacyController privacyController;
    public int sensorId;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$availability$1, reason: invalid class name */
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
            AnonymousClass1 anonymousClass1 = SensorPrivacyToggleTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        
            if (r0.emit(r7, r6) == r1) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r6.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L15
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5c
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                java.lang.Object r0 = r6.L$1
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4f
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor r7 = com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor.this
                r6.L$0 = r5
                r6.L$1 = r0
                r6.label = r4
                com.android.systemui.statusbar.policy.IndividualSensorPrivacyController r2 = r7.privacyController
                int r4 = r7.sensorId
                com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl r2 = (com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl) r2
                android.hardware.SensorPrivacyManager r2 = r2.mSensorPrivacyManager
                boolean r2 = r2.supportsSensorToggle(r4)
                if (r2 == 0) goto L4a
                kotlin.coroutines.CoroutineContext r2 = r7.bgCoroutineContext
                com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$isSensorDeviceConfigSet$2 r4 = new com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$isSensorDeviceConfigSet$2
                r4.<init>(r7, r5)
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r6)
                goto L4c
            L4a:
                java.lang.Boolean r7 = java.lang.Boolean.FALSE
            L4c:
                if (r7 != r1) goto L4f
                goto L5b
            L4f:
                r6.L$0 = r5
                r6.L$1 = r5
                r6.label = r3
                java.lang.Object r6 = r0.emit(r7, r6)
                if (r6 != r1) goto L5c
            L5b:
                return r1
            L5c:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$tileData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07441 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C07441(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C07441 c07441 = SensorPrivacyToggleTileDataInteractor.this.new C07441(continuation);
            c07441.L$0 = obj;
            return c07441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07441) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor = SensorPrivacyToggleTileDataInteractor.this;
                SensorPrivacyToggleTileDataInteractor$tileData$1$callback$1 sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1 = new SensorPrivacyToggleTileDataInteractor$tileData$1$callback$1();
                sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1.this$0 = sensorPrivacyToggleTileDataInteractor;
                sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTileDataInteractor.privacyController).addCallback(sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1);
                SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor2 = SensorPrivacyToggleTileDataInteractor.this;
                SensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new SensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = sensorPrivacyToggleTileDataInteractor2;
                sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$tileData$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SensorPrivacyToggleTileDataInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor = SensorPrivacyToggleTileDataInteractor.this;
                boolean zIsSensorBlocked = ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTileDataInteractor.privacyController).isSensorBlocked(sensorPrivacyToggleTileDataInteractor.sensorId);
                SensorPrivacyToggleTileModel sensorPrivacyToggleTileModel = new SensorPrivacyToggleTileModel();
                sensorPrivacyToggleTileModel.isBlocked = zIsSensorBlocked;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(sensorPrivacyToggleTileModel, this) == coroutineSingletons) {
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
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(null)), this.bgCoroutineContext);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new C07441(null)), new AnonymousClass2(null))), this.bgCoroutineContext);
    }
}
