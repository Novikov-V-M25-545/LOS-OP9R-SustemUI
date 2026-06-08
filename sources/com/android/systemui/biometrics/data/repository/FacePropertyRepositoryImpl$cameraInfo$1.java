package com.android.systemui.biometrics.data.repository;

import android.hardware.camera2.CameraManager;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FacePropertyRepositoryImpl$cameraInfo$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $mainExecutor;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FacePropertyRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacePropertyRepositoryImpl$cameraInfo$1(FacePropertyRepositoryImpl facePropertyRepositoryImpl, Executor executor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = facePropertyRepositoryImpl;
        this.$mainExecutor = executor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FacePropertyRepositoryImpl$cameraInfo$1 facePropertyRepositoryImpl$cameraInfo$1 = new FacePropertyRepositoryImpl$cameraInfo$1(this.this$0, this.$mainExecutor, continuation);
        facePropertyRepositoryImpl$cameraInfo$1.L$0 = obj;
        return facePropertyRepositoryImpl$cameraInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FacePropertyRepositoryImpl$cameraInfo$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.hardware.camera2.CameraManager$AvailabilityCallback, com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final FacePropertyRepositoryImpl facePropertyRepositoryImpl = this.this$0;
            ?? r6 = new CameraManager.AvailabilityCallback() { // from class: com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1
                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public final void onPhysicalCameraAvailable(String str, String str2) {
                    Object next;
                    FacePropertyRepositoryImpl facePropertyRepositoryImpl2 = facePropertyRepositoryImpl;
                    facePropertyRepositoryImpl2.currentPhysicalCameraId = str2;
                    Iterator it = facePropertyRepositoryImpl2.cameraInfoList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (Intrinsics.areEqual(str2, ((CameraInfo) next).cameraPhysicalId)) {
                                break;
                            }
                        }
                    }
                    CameraInfo cameraInfo = (CameraInfo) next;
                    String str3 = "Update face sensor location to " + cameraInfo + ".";
                    Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(cameraInfo);
                    if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                        FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", str3, " - downstream canceled or failed.", "FaceSensorPropertyRepositoryImpl", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                    }
                }

                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public final void onPhysicalCameraUnavailable(String str, String str2) {
                    Object next;
                    FacePropertyRepositoryImpl facePropertyRepositoryImpl2 = facePropertyRepositoryImpl;
                    if (facePropertyRepositoryImpl2.currentPhysicalCameraId == null) {
                        Iterator it = facePropertyRepositoryImpl2.cameraInfoList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (!Intrinsics.areEqual(str2, ((CameraInfo) next).cameraPhysicalId)) {
                                    break;
                                }
                            }
                        }
                        CameraInfo cameraInfo = (CameraInfo) next;
                        facePropertyRepositoryImpl.currentPhysicalCameraId = cameraInfo != null ? cameraInfo.cameraPhysicalId : null;
                        String str3 = "Update face sensor location to " + cameraInfo + ".";
                        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(cameraInfo);
                        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", str3, " - downstream canceled or failed.", "FaceSensorPropertyRepositoryImpl", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                        }
                    }
                }
            };
            this.this$0.cameraManager.registerAvailabilityCallback(this.$mainExecutor, (CameraManager.AvailabilityCallback) r6);
            FacePropertyRepositoryImpl facePropertyRepositoryImpl2 = this.this$0;
            FacePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0 facePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0 = new FacePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0();
            facePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0.f$0 = facePropertyRepositoryImpl2;
            facePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0.f$1 = r6;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, facePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
