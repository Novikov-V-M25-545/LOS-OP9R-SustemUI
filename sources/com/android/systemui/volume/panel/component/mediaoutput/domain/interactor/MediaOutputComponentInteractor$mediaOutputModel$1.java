package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.content.Context;
import com.android.systemui.volume.domain.model.AudioOutputDevice;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel;
import com.android.systemui.volume.panel.shared.model.ResultKt$filterData$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaOutputComponentInteractor$mediaOutputModel$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ MediaOutputComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaOutputComponentInteractor$mediaOutputModel$1(MediaOutputComponentInteractor mediaOutputComponentInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = mediaOutputComponentInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        MediaOutputComponentInteractor$mediaOutputModel$1 mediaOutputComponentInteractor$mediaOutputModel$1 = new MediaOutputComponentInteractor$mediaOutputModel$1(this.this$0, (Continuation) obj4);
        mediaOutputComponentInteractor$mediaOutputModel$1.Z$0 = zBooleanValue;
        mediaOutputComponentInteractor$mediaOutputModel$1.Z$1 = zBooleanValue2;
        mediaOutputComponentInteractor$mediaOutputModel$1.L$0 = (AudioOutputDevice) obj3;
        return mediaOutputComponentInteractor$mediaOutputModel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        AudioOutputDevice audioOutputDevice = (AudioOutputDevice) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z2) {
            Context context = this.this$0.context;
            MediaOutputComponentModel.Calling calling = new MediaOutputComponentModel.Calling();
            calling.device = audioOutputDevice;
            calling.isInAudioSharing = z;
            VarHandle.storeStoreFence();
            return FlowKt.flowOf(calling);
        }
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1FilterData = com.android.systemui.volume.panel.shared.model.ResultKt.filterData(this.this$0.sessionWithPlaybackState);
        MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1 mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1 = new MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1();
        mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = resultKt$filterData$$inlined$map$1FilterData;
        mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.$currentAudioDevice$inlined = audioOutputDevice;
        mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.$isInAudioSharing$inlined = z;
        VarHandle.storeStoreFence();
        return mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1;
    }
}
