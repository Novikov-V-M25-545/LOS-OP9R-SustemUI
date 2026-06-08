package com.android.systemui.flashlight.data.repository;

import android.hardware.camera2.CameraManager;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FlashlightRepositoryImpl$_state$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FlashlightRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightRepositoryImpl$_state$1(FlashlightRepositoryImpl flashlightRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flashlightRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlashlightRepositoryImpl$_state$1 flashlightRepositoryImpl$_state$1 = new FlashlightRepositoryImpl$_state$1(this.this$0, continuation);
        flashlightRepositoryImpl$_state$1.L$0 = obj;
        return flashlightRepositoryImpl$_state$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightRepositoryImpl$_state$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.hardware.camera2.CameraManager$TorchCallback, com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$_state$1$callbackFromSystem$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final FlashlightRepositoryImpl flashlightRepositoryImpl = this.this$0;
            ?? r6 = new CameraManager.TorchCallback() { // from class: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$_state$1$callbackFromSystem$1
                @Override // android.hardware.camera2.CameraManager.TorchCallback
                public final void onTorchModeChanged(String str, boolean z) {
                    Object objMo2676trySendJP2dKIU;
                    Integer numValueOf;
                    Integer num;
                    FlashlightRepositoryImpl.FlashlightInfo flashlightInfo = (FlashlightRepositoryImpl.FlashlightInfo) flashlightRepositoryImpl.flashlightInfo.getValue();
                    if (flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) {
                        FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully = (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) flashlightInfo;
                        String str2 = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.cameraId;
                        if (!Intrinsics.areEqual(str, str2)) {
                            flashlightRepositoryImpl.logger.w(MotionLayout$$ExternalSyntheticOutline0.m("onTorchModeChanged: saved camera id was ", str2, " but flashlight with camera id ", str, " called back."));
                            return;
                        }
                        if (flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.hasAdjustableLevels) {
                            ProducerScope producerScope2 = producerScope;
                            if (z) {
                                numValueOf = Integer.valueOf(flashlightRepositoryImpl.cameraManager.getTorchStrengthLevel(str));
                            } else {
                                FlashlightRepositoryImpl flashlightRepositoryImpl2 = flashlightRepositoryImpl;
                                ConcurrentHashMap concurrentHashMap = flashlightRepositoryImpl2.defaultEnabledLevelForUser;
                                Integer numValueOf2 = Integer.valueOf(flashlightRepositoryImpl2.getCurrentUserId$1());
                                FlashlightRepositoryImpl flashlightRepositoryImpl3 = flashlightRepositoryImpl;
                                Object obj2 = concurrentHashMap.get(numValueOf2);
                                if (obj2 == null) {
                                    Object value = flashlightRepositoryImpl3.flashlightInfo.getValue();
                                    FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully2 = value instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully ? (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) value : null;
                                    Integer numValueOf3 = Integer.valueOf((flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully2 == null || (num = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully2.defaultLevel) == null) ? 1 : num.intValue());
                                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf2, numValueOf3);
                                    obj2 = objPutIfAbsent == null ? numValueOf3 : objPutIfAbsent;
                                }
                                numValueOf = (Integer) obj2;
                            }
                            int iIntValue = numValueOf.intValue();
                            Integer num2 = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.maxLevel;
                            num2.getClass();
                            objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(new FlashlightModel.Available.Level(iIntValue, num2.intValue(), z));
                        } else {
                            objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(new FlashlightModel.Available.Binary(z));
                        }
                        ChannelResult.m2677boximpl(objMo2676trySendJP2dKIU);
                    }
                }

                @Override // android.hardware.camera2.CameraManager.TorchCallback
                public final void onTorchModeUnavailable(String str) {
                    FlashlightRepositoryImpl.FlashlightInfo flashlightInfo = (FlashlightRepositoryImpl.FlashlightInfo) flashlightRepositoryImpl.flashlightInfo.getValue();
                    if ((flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) && Intrinsics.areEqual(str, ((FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) flashlightInfo).cameraId)) {
                        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(FlashlightModel.Unavailable.Temporarily.CameraInUse.INSTANCE);
                    }
                }

                @Override // android.hardware.camera2.CameraManager.TorchCallback
                public final void onTorchStrengthLevelChanged(String str, int i2) {
                    FlashlightRepositoryImpl.FlashlightInfo flashlightInfo = (FlashlightRepositoryImpl.FlashlightInfo) flashlightRepositoryImpl.flashlightInfo.getValue();
                    if (flashlightInfo instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) {
                        FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully = (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) flashlightInfo;
                        Integer num = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.maxLevel;
                        String str2 = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.cameraId;
                        if (!Intrinsics.areEqual(str, str2)) {
                            flashlightRepositoryImpl.logger.w(MotionLayout$$ExternalSyntheticOutline0.m("onTorchStrengthLevelChanged: saved camera id was ", str2, " but flashlight with camera id ", str, " called back."));
                            return;
                        }
                        if (flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.hasAdjustableLevels) {
                            ProducerScope producerScope2 = producerScope;
                            num.getClass();
                            ChannelResult.m2677boximpl(((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(new FlashlightModel.Available.Level(i2, num.intValue(), true)));
                            return;
                        }
                        flashlightRepositoryImpl.logger.w("onTorchStrengthLevelChanged: One of the levels was null or max was below base level. default:" + flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.defaultLevel + ", max:" + num);
                    }
                }
            };
            FlashlightRepositoryImpl flashlightRepositoryImpl2 = this.this$0;
            flashlightRepositoryImpl2.cameraManager.registerTorchCallback(ExecutorsKt.asExecutor(flashlightRepositoryImpl2.bgDispatcher), (CameraManager.TorchCallback) r6);
            FlashlightRepositoryImpl flashlightRepositoryImpl3 = this.this$0;
            FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0 flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0 = new FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0();
            flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0.f$0 = flashlightRepositoryImpl3;
            flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0.f$1 = r6;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
