package com.android.settingslib.media.session;

import android.media.session.MediaSessionManager;
import android.os.UserHandle;
import androidx.concurrent.futures.DirectExecutor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class MediaSessionManagerExtKt$activeMediaChanges$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaSessionManager $this_activeMediaChanges;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSessionManagerExtKt$activeMediaChanges$1(MediaSessionManager mediaSessionManager, Continuation continuation) {
        super(2, continuation);
        this.$this_activeMediaChanges = mediaSessionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaSessionManagerExtKt$activeMediaChanges$1 mediaSessionManagerExtKt$activeMediaChanges$1 = new MediaSessionManagerExtKt$activeMediaChanges$1(this.$this_activeMediaChanges, continuation);
        mediaSessionManagerExtKt$activeMediaChanges$1.L$0 = obj;
        return mediaSessionManagerExtKt$activeMediaChanges$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaSessionManagerExtKt$activeMediaChanges$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaSessionManagerExtKt$activeMediaChanges$1$listener$1 mediaSessionManagerExtKt$activeMediaChanges$1$listener$1 = new MediaSessionManagerExtKt$activeMediaChanges$1$listener$1();
            mediaSessionManagerExtKt$activeMediaChanges$1$listener$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_activeMediaChanges.addOnActiveSessionsChangedListener(null, UserHandle.of(UserHandle.myUserId()), DirectExecutor.INSTANCE, mediaSessionManagerExtKt$activeMediaChanges$1$listener$1);
            MediaSessionManager mediaSessionManager = this.$this_activeMediaChanges;
            MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0 mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0 = new MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0(0);
            mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0.f$0 = mediaSessionManager;
            mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0.f$1 = mediaSessionManagerExtKt$activeMediaChanges$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, mediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
