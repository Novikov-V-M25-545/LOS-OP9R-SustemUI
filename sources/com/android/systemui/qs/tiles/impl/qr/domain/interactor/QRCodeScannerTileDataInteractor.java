package com.android.systemui.qs.tiles.impl.qr.domain.interactor;

import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.qr.domain.model.QRCodeScannerTileModel;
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
public final class QRCodeScannerTileDataInteractor implements QSTileDataInteractor {
    public CoroutineContext bgCoroutineContext;
    public QRCodeScannerController qrController;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.qr.domain.interactor.QRCodeScannerTileDataInteractor$tileData$1, reason: invalid class name */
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
            AnonymousClass1 anonymousClass1 = QRCodeScannerTileDataInteractor.this.new AnonymousClass1(continuation);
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
                QRCodeScannerTileDataInteractor.this.qrController.registerQRCodeScannerChangeObservers(0);
                QRCodeScannerTileDataInteractor qRCodeScannerTileDataInteractor = QRCodeScannerTileDataInteractor.this;
                QRCodeScannerTileDataInteractor$tileData$1$callback$1 qRCodeScannerTileDataInteractor$tileData$1$callback$1 = new QRCodeScannerTileDataInteractor$tileData$1$callback$1();
                qRCodeScannerTileDataInteractor$tileData$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                qRCodeScannerTileDataInteractor$tileData$1$callback$1.this$0 = qRCodeScannerTileDataInteractor;
                VarHandle.storeStoreFence();
                qRCodeScannerTileDataInteractor.qrController.addCallback((QRCodeScannerController.Callback) qRCodeScannerTileDataInteractor$tileData$1$callback$1);
                QRCodeScannerTileDataInteractor qRCodeScannerTileDataInteractor2 = QRCodeScannerTileDataInteractor.this;
                QRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new QRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = qRCodeScannerTileDataInteractor2;
                qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = qRCodeScannerTileDataInteractor$tileData$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.qr.domain.interactor.QRCodeScannerTileDataInteractor$tileData$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = QRCodeScannerTileDataInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QRCodeScannerController qRCodeScannerController = QRCodeScannerTileDataInteractor.this.qrController;
                Intent intent = qRCodeScannerController.mIntent;
                if (!qRCodeScannerController.isAbleToLaunchScannerActivity() || intent == null) {
                    obj2 = QRCodeScannerTileModel.TemporarilyUnavailable.INSTANCE;
                } else {
                    QRCodeScannerTileModel.Available available = new QRCodeScannerTileModel.Available();
                    available.intent = intent;
                    VarHandle.storeStoreFence();
                    obj2 = available;
                }
                this.L$0 = null;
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

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(this.qrController.isCameraAvailable()));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), new AnonymousClass2(null)), this.bgCoroutineContext);
    }
}
