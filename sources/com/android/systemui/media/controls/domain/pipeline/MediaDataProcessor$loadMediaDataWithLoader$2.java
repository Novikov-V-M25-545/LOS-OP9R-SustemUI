package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.data.repository.MediaDataRepository;
import com.android.systemui.media.controls.domain.pipeline.MediaDataLoader;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.MediaLogger$$ExternalSyntheticLambda0;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.util.Assert;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaDataProcessor$loadMediaDataWithLoader$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isConvertingToActive;
    final /* synthetic */ boolean $isNewlyActiveEntry;
    final /* synthetic */ String $key;
    final /* synthetic */ String $oldKey;
    final /* synthetic */ StatusBarNotification $sbn;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ MediaDataProcessor this$0;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor$loadMediaDataWithLoader$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $key;
        final /* synthetic */ MediaData $mediaData;
        final /* synthetic */ String $oldKey;
        int label;
        final /* synthetic */ MediaDataProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaDataProcessor mediaDataProcessor, String str, String str2, MediaData mediaData, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mediaDataProcessor;
            this.$key = str;
            this.$oldKey = str2;
            this.$mediaData = mediaData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$key, this.$oldKey, this.$mediaData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MediaDataProcessor mediaDataProcessor = this.this$0;
            String str = this.$key;
            String str2 = this.$oldKey;
            MediaData mediaData = this.$mediaData;
            MediaDataRepository mediaDataRepository = mediaDataProcessor.mediaDataRepository;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "MediaDataProcessor#onMediaDataLoaded");
            }
            try {
                Assert.isMainThread();
                if (((Map) mediaDataRepository.mediaEntries.$$delegate_0.getValue()).containsKey(str)) {
                    mediaDataRepository.addMediaEntry(mediaData, str);
                    mediaDataProcessor.notifyMediaDataLoaded(str, str2, mediaData);
                }
                return Unit.INSTANCE;
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDataProcessor$loadMediaDataWithLoader$2(StatusBarNotification statusBarNotification, MediaDataProcessor mediaDataProcessor, String str, String str2, Continuation continuation, boolean z, boolean z2) {
        super(2, continuation);
        this.this$0 = mediaDataProcessor;
        this.$key = str;
        this.$sbn = statusBarNotification;
        this.$isConvertingToActive = z;
        this.$isNewlyActiveEntry = z2;
        this.$oldKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaDataProcessor mediaDataProcessor = this.this$0;
        String str = this.$key;
        return new MediaDataProcessor$loadMediaDataWithLoader$2(this.$sbn, mediaDataProcessor, str, this.$oldKey, continuation, this.$isConvertingToActive, this.$isNewlyActiveEntry);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaDataProcessor$loadMediaDataWithLoader$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long activeTimestamp;
        Object objLoadMediaData;
        InstanceId instanceIdNewInstanceId;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            activeTimestamp = MediaProcessingHelperKt.getActiveTimestamp(this.this$0.systemClock);
            MediaDataLoader mediaDataLoader = (MediaDataLoader) this.this$0.mediaDataLoader.get();
            String str = this.$key;
            StatusBarNotification statusBarNotification = this.$sbn;
            boolean z = this.$isConvertingToActive;
            this.J$0 = activeTimestamp;
            this.label = 1;
            objLoadMediaData = mediaDataLoader.loadMediaData(str, statusBarNotification, z, this);
            if (objLoadMediaData != coroutineSingletons) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        activeTimestamp = this.J$0;
        ResultKt.throwOnFailure(obj);
        objLoadMediaData = obj;
        long j = activeTimestamp;
        MediaDataLoader.MediaDataLoaderResult mediaDataLoaderResult = (MediaDataLoader.MediaDataLoaderResult) objLoadMediaData;
        if (mediaDataLoaderResult == null) {
            Log.d("MediaDataProcessor", "No result from loadMediaData");
            return unit;
        }
        int i2 = mediaDataLoaderResult.playbackLocation;
        int i3 = mediaDataLoaderResult.appUid;
        MediaControllerFactory mediaControllerFactory = this.this$0.mediaControllerFactory;
        MediaSession.Token token = mediaDataLoaderResult.token;
        token.getClass();
        MediaController mediaControllerCreate = mediaControllerFactory.create(token);
        MediaData mediaData = (MediaData) ((Map) this.this$0.mediaDataRepository.mediaEntries.$$delegate_0.getValue()).get(this.$key);
        if (mediaData == null || (instanceIdNewInstanceId = mediaData.instanceId) == null) {
            instanceIdNewInstanceId = this.this$0.logger.instanceIdSequence.newInstanceId();
        }
        InstanceId instanceId = instanceIdNewInstanceId;
        long j2 = mediaData != null ? mediaData.createdTimestampMillis : 0L;
        Runnable runnable = mediaData != null ? mediaData.resumeAction : null;
        boolean z2 = mediaData != null && mediaData.hasCheckedForResume;
        boolean z3 = mediaData != null ? mediaData.active : true;
        MediaData mediaData2 = new MediaData(this.$sbn.getNormalizedUserId(), true, mediaDataLoaderResult.appName, mediaDataLoaderResult.appIcon, mediaDataLoaderResult.artist, mediaDataLoaderResult.song, mediaDataLoaderResult.artworkIcon, mediaDataLoaderResult.actionIcons, mediaDataLoaderResult.actionsToShowInCompact, mediaDataLoaderResult.semanticActions, this.$sbn.getPackageName(), mediaDataLoaderResult.token, mediaDataLoaderResult.clickIntent, mediaDataLoaderResult.device, z3, runnable, mediaDataLoaderResult.playbackLocation, this.$key, z2, mediaDataLoaderResult.isPlaying, !this.$sbn.isOngoing(), j, j2, instanceId, mediaDataLoaderResult.appUid, mediaDataLoaderResult.isExplicit, null, 268713984);
        if (MediaProcessingHelperKt.isSameMediaData(this.this$0.context, mediaControllerCreate, mediaData2, mediaData)) {
            MediaLogger mediaLogger = this.this$0.mediaLogger;
            String str2 = this.$key;
            LogBuffer logBuffer = mediaLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("MediaLog", LogLevel.DEBUG, new MediaLogger$$ExternalSyntheticLambda0(2), null);
            ((LogMessageImpl) logMessageObtain).str1 = str2;
            logBuffer.commit(logMessageObtain);
            return unit;
        }
        if (this.$isNewlyActiveEntry) {
            MediaDataProcessor mediaDataProcessor = this.this$0;
            String packageName = this.$sbn.getPackageName();
            MediaUiEventLogger mediaUiEventLogger = mediaDataProcessor.logger;
            MediaDataRepository mediaDataRepository = mediaDataProcessor.mediaDataRepository;
            if (((Map) mediaDataRepository.mediaEntries.$$delegate_0.getValue()).size() == 1) {
                mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.MEDIA_CAROUSEL_SINGLE_PLAYER, i3, packageName, instanceId);
            } else if (((Map) mediaDataRepository.mediaEntries.$$delegate_0.getValue()).size() == 2) {
                mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.MEDIA_CAROUSEL_MULTIPLE_PLAYERS, i3, packageName, instanceId);
            }
            this.this$0.logger.logActiveMediaAdded(i3, this.$sbn.getPackageName(), instanceId, i2);
        } else if (mediaData == null || i2 != mediaData.playbackLocation) {
            this.this$0.logger.logPlaybackLocationChange(i3, this.$sbn.getPackageName(), instanceId, i2);
        }
        MediaDataProcessor mediaDataProcessor2 = this.this$0;
        CoroutineDispatcher coroutineDispatcher = mediaDataProcessor2.mainDispatcher;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(mediaDataProcessor2, this.$key, this.$oldKey, mediaData2, null);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.L$5 = null;
        this.J$0 = j;
        this.J$1 = j2;
        this.I$0 = z2 ? 1 : 0;
        this.I$1 = z3 ? 1 : 0;
        this.label = 2;
        coroutineSingletons = coroutineSingletons;
        return BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutineSingletons ? coroutineSingletons : unit;
    }
}
