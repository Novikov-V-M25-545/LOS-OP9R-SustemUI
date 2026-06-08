package com.android.systemui.dreams.suppression;

import android.os.PowerManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.dreams.suppression.data.repository.NoOpActivityRecognitionRepository;
import com.android.systemui.dreams.suppression.shared.model.DreamSuppression$InVehicle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamSuppressionStartable implements CoreStartable {
    public final NoOpActivityRecognitionRepository activityRecognitionRepository;
    public final BatteryInteractor batteryInteractor;
    public final CoroutineScope bgScope;
    public StandaloneCoroutine inVehicleJob;
    public final Logger logger;
    public final PowerManager powerManager;

    /* JADX INFO: renamed from: com.android.systemui.dreams.suppression.DreamSuppressionStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DreamSuppressionStartable.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                DreamSuppressionStartable dreamSuppressionStartable = DreamSuppressionStartable.this;
                if (dreamSuppressionStartable.inVehicleJob == null) {
                    Logger.i$default(dreamSuppressionStartable.logger, "Starting in-vehicle detection", null, 2, null);
                    dreamSuppressionStartable.inVehicleJob = BuildersKt.launch$default(dreamSuppressionStartable.bgScope, null, null, new DreamSuppressionStartable$startInVehicleDetection$1(dreamSuppressionStartable, null), 3);
                }
            } else {
                DreamSuppressionStartable dreamSuppressionStartable2 = DreamSuppressionStartable.this;
                if (dreamSuppressionStartable2.inVehicleJob != null) {
                    Logger.i$default(dreamSuppressionStartable2.logger, "Stopping in-vehicle detection", null, 2, null);
                    StandaloneCoroutine standaloneCoroutine = dreamSuppressionStartable2.inVehicleJob;
                    if (standaloneCoroutine != null) {
                        standaloneCoroutine.cancel(null);
                    }
                    dreamSuppressionStartable2.inVehicleJob = null;
                    dreamSuppressionStartable2.powerManager.suppressAmbientDisplay("DreamSuppression.".concat(DreamSuppression$InVehicle.class.getSimpleName()), false);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public DreamSuppressionStartable(CoroutineScope coroutineScope, NoOpActivityRecognitionRepository noOpActivityRecognitionRepository, BatteryInteractor batteryInteractor, PowerManager powerManager, LogBuffer logBuffer) {
        this.bgScope = coroutineScope;
        this.activityRecognitionRepository = noOpActivityRecognitionRepository;
        this.batteryInteractor = batteryInteractor;
        this.powerManager = powerManager;
        this.logger = new Logger(logBuffer, "DreamSuppressionStartable");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        FlowKt.launchIn(FlowKt.onEach(this.batteryInteractor.isCharging, new AnonymousClass1(null)), this.bgScope);
    }
}
