package com.android.systemui.mediaprojection.data.repository;

import android.media.projection.MediaProjectionEvent;
import android.media.projection.MediaProjectionInfo;
import android.media.projection.MediaProjectionManager;
import android.view.ContentRecordingSession;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1 extends MediaProjectionManager.Callback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public final /* synthetic */ MediaProjectionManagerRepository this$0;

    public MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1(MediaProjectionManagerRepository mediaProjectionManagerRepository, ProducerScope producerScope) {
        this.this$0 = mediaProjectionManagerRepository;
        this.$$this$conflatedCallbackFlow = producerScope;
    }

    public final void onMediaProjectionEvent(MediaProjectionEvent mediaProjectionEvent, MediaProjectionInfo mediaProjectionInfo, ContentRecordingSession contentRecordingSession) {
        LogBuffer logBuffer = this.this$0.logger;
        LogMessage logMessageObtain = logBuffer.obtain("MediaProjectionMngrRepo", LogLevel.DEBUG, new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(3), null);
        ((LogMessageImpl) logMessageObtain).str1 = mediaProjectionEvent.toString();
        logBuffer.commit(logMessageObtain);
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        MediaProjectionManagerRepository.CallbackEvent.OnMediaProjectionEvent onMediaProjectionEvent = new MediaProjectionManagerRepository.CallbackEvent.OnMediaProjectionEvent();
        onMediaProjectionEvent.event = mediaProjectionEvent;
        VarHandle.storeStoreFence();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(onMediaProjectionEvent);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "MediaProjectionMngrRepo", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    public final void onRecordingSessionSet(MediaProjectionInfo mediaProjectionInfo, ContentRecordingSession contentRecordingSession) {
        LogBuffer logBuffer = this.this$0.logger;
        LogMessage logMessageObtain = logBuffer.obtain("MediaProjectionMngrRepo", LogLevel.DEBUG, new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(4), null);
        ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(contentRecordingSession);
        logBuffer.commit(logMessageObtain);
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        MediaProjectionManagerRepository.CallbackEvent.OnRecordingSessionSet onRecordingSessionSet = new MediaProjectionManagerRepository.CallbackEvent.OnRecordingSessionSet();
        onRecordingSessionSet.info = mediaProjectionInfo;
        onRecordingSessionSet.session = contentRecordingSession;
        VarHandle.storeStoreFence();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(onRecordingSessionSet);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "MediaProjectionMngrRepo", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    public final void onStart(MediaProjectionInfo mediaProjectionInfo) {
        LogBuffer logBuffer = this.this$0.logger;
        logBuffer.commit(logBuffer.obtain("MediaProjectionMngrRepo", LogLevel.DEBUG, new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(2), null));
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        MediaProjectionManagerRepository.CallbackEvent.OnStart onStart = new MediaProjectionManagerRepository.CallbackEvent.OnStart();
        onStart.info = mediaProjectionInfo;
        VarHandle.storeStoreFence();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(onStart);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "MediaProjectionMngrRepo", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    public final void onStop(MediaProjectionInfo mediaProjectionInfo) {
        LogBuffer logBuffer = this.this$0.logger;
        logBuffer.commit(logBuffer.obtain("MediaProjectionMngrRepo", LogLevel.DEBUG, new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(1), null));
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(MediaProjectionManagerRepository.CallbackEvent.OnStop.INSTANCE);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "MediaProjectionMngrRepo", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
