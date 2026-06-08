package com.android.systemui.media.remedia.data.repository;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import androidx.compose.runtime.snapshots.StateListIterator;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import java.lang.invoke.VarHandle;
import java.util.ListIterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaController $controller;
    final /* synthetic */ MediaDataModel $dataModel;
    final /* synthetic */ MediaMetadata $metadata;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1(MediaRepositoryImpl mediaRepositoryImpl, MediaMetadata mediaMetadata, MediaDataModel mediaDataModel, MediaController mediaController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaRepositoryImpl;
        this.$metadata = mediaMetadata;
        this.$dataModel = mediaDataModel;
        this.$controller = mediaController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1(this.this$0, this.$metadata, this.$dataModel, this.$controller, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaMetadata mediaMetadata;
        MediaRepositoryImpl mediaRepositoryImpl;
        Mutex mutex;
        MediaDataModel mediaDataModel;
        MediaController mediaController;
        long j;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaRepositoryImpl mediaRepositoryImpl2 = this.this$0;
            MutexImpl mutexImpl = mediaRepositoryImpl2.mediaMutex;
            mediaMetadata = this.$metadata;
            MediaDataModel mediaDataModel2 = this.$dataModel;
            MediaController mediaController2 = this.$controller;
            this.L$0 = mutexImpl;
            this.L$1 = mediaMetadata;
            this.L$2 = mediaRepositoryImpl2;
            this.L$3 = mediaDataModel2;
            this.L$4 = mediaController2;
            this.I$0 = 0;
            this.label = 1;
            if (mutexImpl.lock(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mediaRepositoryImpl = mediaRepositoryImpl2;
            mutex = mutexImpl;
            mediaDataModel = mediaDataModel2;
            mediaController = mediaController2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaController = (MediaController) this.L$4;
            mediaDataModel = (MediaDataModel) this.L$3;
            mediaRepositoryImpl = (MediaRepositoryImpl) this.L$2;
            mediaMetadata = (MediaMetadata) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (mediaMetadata != null) {
            try {
                j = mediaMetadata.getLong("android.media.metadata.DURATION");
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        } else {
            j = 0;
        }
        ListIterator listIterator = mediaRepositoryImpl.currentMedia.listIterator();
        while (true) {
            StateListIterator stateListIterator = (StateListIterator) listIterator;
            if (!stateListIterator.hasNext()) {
                next = null;
                break;
            }
            next = stateListIterator.next();
            if (Intrinsics.areEqual(((MediaDataModel) next).instanceId, mediaDataModel.instanceId)) {
                break;
            }
        }
        MediaDataModel mediaDataModel3 = (MediaDataModel) next;
        if (mediaDataModel3 != null) {
            MediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0 mediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0 = new MediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0();
            mediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0.f$0 = mediaController;
            mediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0.f$1 = j;
            VarHandle.storeStoreFence();
            MediaRepositoryImpl.access$updateMediaModelInStateLocked(mediaRepositoryImpl, mediaDataModel3, mediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0);
        }
        mutex.unlock(null);
        return Unit.INSTANCE;
    }
}
