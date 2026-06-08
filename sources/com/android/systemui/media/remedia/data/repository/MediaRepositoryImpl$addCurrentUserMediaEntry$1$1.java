package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.UpdateArtInfoModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaRepositoryImpl$addCurrentUserMediaEntry$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $data;
    final /* synthetic */ UpdateArtInfoModel $updateModel;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$addCurrentUserMediaEntry$1$1(MediaRepositoryImpl mediaRepositoryImpl, MediaData mediaData, UpdateArtInfoModel updateArtInfoModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaRepositoryImpl;
        this.$data = mediaData;
        this.$updateModel = updateArtInfoModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$addCurrentUserMediaEntry$1$1(this.this$0, this.$data, this.$updateModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$addCurrentUserMediaEntry$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        MediaRepositoryImpl mediaRepositoryImpl;
        Mutex mutex;
        MediaData mediaData;
        UpdateArtInfoModel updateArtInfoModel;
        int i;
        Throwable th;
        Mutex mutex2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mediaRepositoryImpl = this.this$0;
                mutex = mediaRepositoryImpl.mediaMutex;
                mediaData = this.$data;
                UpdateArtInfoModel updateArtInfoModel2 = this.$updateModel;
                this.L$0 = mutex;
                this.L$1 = mediaRepositoryImpl;
                this.L$2 = mediaData;
                this.L$3 = updateArtInfoModel2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex.lock(this) != coroutineSingletons) {
                    updateArtInfoModel = updateArtInfoModel2;
                    i = 0;
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = this.I$0;
            updateArtInfoModel = (UpdateArtInfoModel) this.L$3;
            mediaData = (MediaData) this.L$2;
            mediaRepositoryImpl = (MediaRepositoryImpl) this.L$1;
            Mutex mutex3 = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 2;
            if (MediaRepositoryImpl.access$addToSortedMediaLocked(mediaRepositoryImpl, mediaData, updateArtInfoModel, this) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock(null);
            throw th;
        }
    }
}
