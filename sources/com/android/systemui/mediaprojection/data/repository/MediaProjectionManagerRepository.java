package com.android.systemui.mediaprojection.data.repository;

import android.hardware.display.DisplayManager;
import android.media.projection.MediaProjectionEvent;
import android.media.projection.MediaProjectionInfo;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.view.ContentRecordingSession;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionManagerRepository {
    public final CoroutineDispatcher backgroundDispatcher;
    public final DisplayManager displayManager;
    public final Handler handler;
    public final LogBuffer logger;
    public final MediaProjectionManager mediaProjectionManager;
    public final MediaProjectionServiceHelper mediaProjectionServiceHelper;
    public final ReadonlyStateFlow mediaProjectionState;
    public final MediaProjectionManagerRepository$special$$inlined$map$1 projectionStartedDuringCallAndActivePostCallEvent;
    public final ActivityTaskManagerTasksRepository tasksRepository;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface CallbackEvent {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class OnMediaProjectionEvent implements CallbackEvent {
            public MediaProjectionEvent event;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof OnMediaProjectionEvent) && Intrinsics.areEqual(this.event, ((OnMediaProjectionEvent) obj).event);
            }

            public final int hashCode() {
                return this.event.hashCode();
            }

            public final String toString() {
                return "OnMediaProjectionEvent(event=" + this.event + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class OnRecordingSessionSet implements CallbackEvent {
            public MediaProjectionInfo info;
            public ContentRecordingSession session;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof OnRecordingSessionSet)) {
                    return false;
                }
                OnRecordingSessionSet onRecordingSessionSet = (OnRecordingSessionSet) obj;
                return Intrinsics.areEqual(this.info, onRecordingSessionSet.info) && Intrinsics.areEqual(this.session, onRecordingSessionSet.session);
            }

            public final int hashCode() {
                int iHashCode = this.info.hashCode() * 31;
                ContentRecordingSession contentRecordingSession = this.session;
                return iHashCode + (contentRecordingSession == null ? 0 : contentRecordingSession.hashCode());
            }

            public final String toString() {
                return "OnRecordingSessionSet(info=" + this.info + ", session=" + this.session + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class OnStart implements CallbackEvent {
            public MediaProjectionInfo info;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof OnStart) && Intrinsics.areEqual(this.info, ((OnStart) obj).info);
            }

            public final int hashCode() {
                MediaProjectionInfo mediaProjectionInfo = this.info;
                if (mediaProjectionInfo == null) {
                    return 0;
                }
                return mediaProjectionInfo.hashCode();
            }

            public final String toString() {
                return "OnStart(info=" + this.info + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class OnStop implements CallbackEvent {
            public static final OnStop INSTANCE = new OnStop();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OnStop);
            }

            public final int hashCode() {
                return 1406453418;
            }

            public final String toString() {
                return "OnStop";
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository$stopProjecting$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $stopReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$stopReason = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionManagerRepository.this.new AnonymousClass2(this.$stopReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogBuffer logBuffer = MediaProjectionManagerRepository.this.logger;
            logBuffer.commit(logBuffer.obtain("MediaProjectionMngrRepo", LogLevel.DEBUG, new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(0), null));
            MediaProjectionManagerRepository.this.mediaProjectionManager.stopActiveProjection(this.$stopReason);
            return Unit.INSTANCE;
        }
    }

    public MediaProjectionManagerRepository(MediaProjectionManager mediaProjectionManager, DisplayManager displayManager, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ActivityTaskManagerTasksRepository activityTaskManagerTasksRepository, MediaProjectionServiceHelper mediaProjectionServiceHelper, LogBuffer logBuffer) {
        this.mediaProjectionManager = mediaProjectionManager;
        this.displayManager = displayManager;
        this.handler = handler;
        this.backgroundDispatcher = coroutineDispatcher;
        this.tasksRepository = activityTaskManagerTasksRepository;
        this.mediaProjectionServiceHelper = mediaProjectionServiceHelper;
        this.logger = logBuffer;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new MediaProjectionManagerRepository$callbackEventsFlow$1(this, null));
        MediaProjectionManagerRepository$special$$inlined$map$1 mediaProjectionManagerRepository$special$$inlined$map$1 = new MediaProjectionManagerRepository$special$$inlined$map$1(2);
        mediaProjectionManagerRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        VarHandle.storeStoreFence();
        this.mediaProjectionState = FlowKt.stateIn(FlowKt.mapLatest(mediaProjectionManagerRepository$special$$inlined$map$1, new MediaProjectionManagerRepository$mediaProjectionState$2(this, null)), coroutineScope, SharingStarted.Companion.Lazily, MediaProjectionState.NotProjecting.INSTANCE);
        MediaProjectionManagerRepository$special$$inlined$map$1 mediaProjectionManagerRepository$special$$inlined$map$12 = new MediaProjectionManagerRepository$special$$inlined$map$1(1);
        mediaProjectionManagerRepository$special$$inlined$map$12.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        VarHandle.storeStoreFence();
        MediaProjectionManagerRepository$special$$inlined$map$1 mediaProjectionManagerRepository$special$$inlined$map$13 = new MediaProjectionManagerRepository$special$$inlined$map$1(0);
        mediaProjectionManagerRepository$special$$inlined$map$13.$this_unsafeTransform$inlined = mediaProjectionManagerRepository$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.projectionStartedDuringCallAndActivePostCallEvent = mediaProjectionManagerRepository$special$$inlined$map$13;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$stateForSession(com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository r7, android.media.projection.MediaProjectionInfo r8, android.view.ContentRecordingSession r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository.access$stateForSession(com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository, android.media.projection.MediaProjectionInfo, android.view.ContentRecordingSession, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object stopProjecting(Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(4, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
