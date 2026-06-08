package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTimeoutListener implements MediaDataManager.Listener {
    public final Executor bgExecutor;
    public final MediaTimeoutLogger logger;
    public final DelayableExecutor mainExecutor;
    public final MediaControllerFactory mediaControllerFactory;
    public final Map mediaListeners = new LinkedHashMap();
    public LegacyMediaDataManagerImpl$$ExternalSyntheticLambda2 sessionCallback;
    public LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 stateCallback;
    public final SystemClock systemClock;
    public LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 timeoutCallback;
    public final Executor uiExecutor;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ MediaTimeoutListener this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            if (z) {
                return;
            }
            MediaTimeoutListener mediaTimeoutListener = this.this$0;
            for (Map.Entry entry : mediaTimeoutListener.mediaListeners.entrySet()) {
                String str = (String) entry.getKey();
                PlaybackStateListener playbackStateListener = (PlaybackStateListener) entry.getValue();
                if (playbackStateListener.cancellation != null) {
                    long j = playbackStateListener.expiration;
                    ((SystemClockImpl) mediaTimeoutListener.systemClock).getClass();
                    if (j <= android.os.SystemClock.elapsedRealtime()) {
                        playbackStateListener.expireMediaTimeout(str, "timeout happened while dozing");
                        playbackStateListener.doTimeout();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PlaybackStateListener extends MediaController.Callback {
        public ExecutorImpl.ExecutionToken cancellation;
        public boolean destroyed;
        public long expiration = Long.MAX_VALUE;
        public String key;
        public PlaybackState lastState;
        public MediaController mediaController;
        public Boolean resumption;
        public boolean timedOut;

        /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ Object $data;
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        ((PlaybackStateListener) this.this$0).setMediaData((MediaData) this.$data);
                        break;
                    case 1:
                        PlaybackStateListener playbackStateListener = (PlaybackStateListener) this.this$0;
                        playbackStateListener.processState((PlaybackState) this.$data, true, playbackStateListener.resumption);
                        break;
                    case 2:
                        LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 = ((MediaTimeoutListener) this.$data).timeoutCallback;
                        if (legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 == null) {
                            legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 = null;
                        }
                        PlaybackStateListener playbackStateListener2 = (PlaybackStateListener) this.this$0;
                        legacyMediaDataManagerImpl$$ExternalSyntheticLambda0.invoke(playbackStateListener2.key, Boolean.valueOf(playbackStateListener2.timedOut));
                        break;
                    default:
                        PlaybackStateListener playbackStateListener3 = (PlaybackStateListener) ((MediaTimeoutListener) this.this$0).mediaListeners.get((String) this.$data);
                        if (playbackStateListener3 != null && playbackStateListener3.isPlaying$1()) {
                            MediaTimeoutLogger mediaTimeoutLogger = ((MediaTimeoutListener) this.this$0).logger;
                            String str = (String) this.$data;
                            LogBuffer logBuffer = mediaTimeoutLogger.buffer;
                            LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", LogLevel.DEBUG, new MediaTimeoutLogger$$ExternalSyntheticLambda0(0), null);
                            ((LogMessageImpl) logMessageObtain).str1 = str;
                            logBuffer.commit(logMessageObtain);
                            LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda02 = ((MediaTimeoutListener) this.this$0).timeoutCallback;
                            (legacyMediaDataManagerImpl$$ExternalSyntheticLambda02 != null ? legacyMediaDataManagerImpl$$ExternalSyntheticLambda02 : null).invoke((String) this.$data, Boolean.FALSE);
                            break;
                        }
                        break;
                }
            }
        }

        public PlaybackStateListener(String str, MediaData mediaData) {
            this.key = str;
            Executor executor = MediaTimeoutListener.this.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            anonymousClass1.$data = mediaData;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }

        public final void doTimeout() {
            this.cancellation = null;
            MediaTimeoutLogger mediaTimeoutLogger = MediaTimeoutListener.this.logger;
            String str = this.key;
            LogBuffer logBuffer = mediaTimeoutLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", LogLevel.DEBUG, new MediaTimeoutLogger$$ExternalSyntheticLambda0(7), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
            this.timedOut = true;
            this.expiration = Long.MAX_VALUE;
            LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 = MediaTimeoutListener.this.timeoutCallback;
            (legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 != null ? legacyMediaDataManagerImpl$$ExternalSyntheticLambda0 : null).invoke(this.key, Boolean.TRUE);
        }

        public final void expireMediaTimeout(String str, String str2) {
            ExecutorImpl.ExecutionToken executionToken = this.cancellation;
            if (executionToken != null) {
                LogBuffer logBuffer = MediaTimeoutListener.this.logger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", LogLevel.VERBOSE, new MediaTimeoutLogger$$ExternalSyntheticLambda0(2), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = str;
                logMessageImpl.str2 = str2;
                logBuffer.commit(logMessageObtain);
                executionToken.run();
            }
            this.expiration = Long.MAX_VALUE;
            this.cancellation = null;
        }

        public final boolean isPlaying$1() {
            PlaybackState playbackState = this.lastState;
            if (playbackState != null) {
                return NotificationMediaManager.isPlayingState(playbackState.getState());
            }
            return false;
        }

        @Override // android.media.session.MediaController.Callback
        public final void onPlaybackStateChanged(PlaybackState playbackState) {
            Executor executor = MediaTimeoutListener.this.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            anonymousClass1.$data = playbackState;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            MediaTimeoutLogger mediaTimeoutLogger = MediaTimeoutListener.this.logger;
            String str = this.key;
            LogBuffer logBuffer = mediaTimeoutLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", LogLevel.DEBUG, new MediaTimeoutLogger$$ExternalSyntheticLambda0(5), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
            if (Intrinsics.areEqual(this.resumption, Boolean.TRUE)) {
                Executor executor = MediaTimeoutListener.this.bgExecutor;
                MediaTimeoutListener$PlaybackStateListener$destroy$1 mediaTimeoutListener$PlaybackStateListener$destroy$1 = new MediaTimeoutListener$PlaybackStateListener$destroy$1(1);
                mediaTimeoutListener$PlaybackStateListener$destroy$1.this$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(mediaTimeoutListener$PlaybackStateListener$destroy$1);
                return;
            }
            LegacyMediaDataManagerImpl$$ExternalSyntheticLambda2 legacyMediaDataManagerImpl$$ExternalSyntheticLambda2 = MediaTimeoutListener.this.sessionCallback;
            (legacyMediaDataManagerImpl$$ExternalSyntheticLambda2 != null ? legacyMediaDataManagerImpl$$ExternalSyntheticLambda2 : null).invoke(this.key);
            Executor executor2 = MediaTimeoutListener.this.bgExecutor;
            MediaTimeoutListener$PlaybackStateListener$destroy$1 mediaTimeoutListener$PlaybackStateListener$destroy$12 = new MediaTimeoutListener$PlaybackStateListener$destroy$1(0);
            mediaTimeoutListener$PlaybackStateListener$destroy$12.this$0 = this;
            VarHandle.storeStoreFence();
            executor2.execute(mediaTimeoutListener$PlaybackStateListener$destroy$12);
            ExecutorImpl.ExecutionToken executionToken = this.cancellation;
            if (executionToken != null) {
                executionToken.run();
            }
            this.destroyed = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void processState(android.media.session.PlaybackState r13, boolean r14, java.lang.Boolean r15) {
            /*
                Method dump skipped, instruction units count: 406
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener.PlaybackStateListener.processState(android.media.session.PlaybackState, boolean, java.lang.Boolean):void");
        }

        public final void setMediaData(MediaData mediaData) {
            mediaData.getClass();
            this.destroyed = false;
            MediaController mediaController = this.mediaController;
            if (mediaController != null) {
                mediaController.unregisterCallback(this);
            }
            MediaSession.Token token = mediaData.token;
            MediaController mediaControllerCreate = token != null ? MediaTimeoutListener.this.mediaControllerFactory.create(token) : null;
            this.mediaController = mediaControllerCreate;
            if (mediaControllerCreate != null) {
                mediaControllerCreate.registerCallback(this);
            }
            MediaController mediaController2 = this.mediaController;
            processState(mediaController2 != null ? mediaController2.getPlaybackState() : null, false, Boolean.valueOf(mediaData.resumption));
        }
    }

    public MediaTimeoutListener(MediaControllerFactory mediaControllerFactory, Executor executor, Executor executor2, DelayableExecutor delayableExecutor, MediaTimeoutLogger mediaTimeoutLogger, StatusBarStateControllerImpl statusBarStateControllerImpl, SystemClock systemClock) {
        this.mediaControllerFactory = mediaControllerFactory;
        this.bgExecutor = executor;
        this.uiExecutor = executor2;
        this.mainExecutor = delayableExecutor;
        this.logger = mediaTimeoutLogger;
        this.systemClock = systemClock;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) anonymousClass1);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        Object objRemove;
        PlaybackStateListener playbackStateListener = (PlaybackStateListener) this.mediaListeners.get(str);
        MediaTimeoutLogger mediaTimeoutLogger = this.logger;
        if (playbackStateListener == null) {
            objRemove = null;
        } else {
            if (!playbackStateListener.destroyed) {
                return;
            }
            LogBuffer logBuffer = mediaTimeoutLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("MediaTimeout", LogLevel.DEBUG, new MediaTimeoutLogger$$ExternalSyntheticLambda0(3), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
            objRemove = playbackStateListener;
        }
        if (str2 != null && !Intrinsics.areEqual(str, str2)) {
            objRemove = this.mediaListeners.remove(str2);
            boolean z = objRemove != null;
            LogBuffer logBuffer2 = mediaTimeoutLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("MediaTimeout", LogLevel.DEBUG, new MediaTimeoutLogger$$ExternalSyntheticLambda0(4), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
            logMessageImpl.str1 = str2;
            logMessageImpl.str2 = str;
            logMessageImpl.bool1 = z;
            logBuffer2.commit(logMessageObtain2);
        }
        PlaybackStateListener playbackStateListener2 = (PlaybackStateListener) objRemove;
        if (playbackStateListener2 == null) {
            this.mediaListeners.put(str, new PlaybackStateListener(str, mediaData));
            return;
        }
        Executor executor = this.bgExecutor;
        MediaTimeoutListener$onMediaDataLoaded$2$1 mediaTimeoutListener$onMediaDataLoaded$2$1 = new MediaTimeoutListener$onMediaDataLoaded$2$1();
        mediaTimeoutListener$onMediaDataLoaded$2$1.$it = playbackStateListener2;
        mediaTimeoutListener$onMediaDataLoaded$2$1.this$0 = this;
        mediaTimeoutListener$onMediaDataLoaded$2$1.$key = str;
        mediaTimeoutListener$onMediaDataLoaded$2$1.$data = mediaData;
        VarHandle.storeStoreFence();
        executor.execute(mediaTimeoutListener$onMediaDataLoaded$2$1);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        PlaybackStateListener playbackStateListener = (PlaybackStateListener) this.mediaListeners.remove(str);
        if (playbackStateListener != null) {
            Executor executor = MediaTimeoutListener.this.bgExecutor;
            MediaTimeoutListener$PlaybackStateListener$destroy$1 mediaTimeoutListener$PlaybackStateListener$destroy$1 = new MediaTimeoutListener$PlaybackStateListener$destroy$1(0);
            mediaTimeoutListener$PlaybackStateListener$destroy$1.this$0 = playbackStateListener;
            VarHandle.storeStoreFence();
            executor.execute(mediaTimeoutListener$PlaybackStateListener$destroy$1);
            ExecutorImpl.ExecutionToken executionToken = playbackStateListener.cancellation;
            if (executionToken != null) {
                executionToken.run();
            }
            playbackStateListener.destroyed = true;
        }
    }
}
