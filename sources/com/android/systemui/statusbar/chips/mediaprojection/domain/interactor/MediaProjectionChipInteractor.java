package com.android.systemui.statusbar.chips.mediaprojection.domain.interactor;

import android.content.pm.PackageManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository$special$$inlined$map$1;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionChipInteractor {
    public static final String TAG = StringsKt.padEnd$default(20, "MediaProjection");
    public final LogBuffer logger;
    public final MediaProjectionManagerRepository mediaProjectionRepository;
    public final PackageManager packageManager;
    public final ReadonlyStateFlow projection;
    public final MediaProjectionManagerRepository$special$$inlined$map$1 projectionStartedDuringCallAndActivePostCallEvent;
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor$stopProjecting$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaProjectionChipInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaProjectionManagerRepository mediaProjectionManagerRepository = MediaProjectionChipInteractor.this.mediaProjectionRepository;
                this.label = 1;
                if (mediaProjectionManagerRepository.stopProjecting(this) == coroutineSingletons) {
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

    public MediaProjectionChipInteractor(CoroutineScope coroutineScope, MediaProjectionManagerRepository mediaProjectionManagerRepository, PackageManager packageManager, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.mediaProjectionRepository = mediaProjectionManagerRepository;
        this.packageManager = packageManager;
        this.logger = logBuffer;
        this.projectionStartedDuringCallAndActivePostCallEvent = mediaProjectionManagerRepository.projectionStartedDuringCallAndActivePostCallEvent;
        ReadonlyStateFlow readonlyStateFlow = mediaProjectionManagerRepository.mediaProjectionState;
        MediaProjectionChipInteractor$special$$inlined$map$1 mediaProjectionChipInteractor$special$$inlined$map$1 = new MediaProjectionChipInteractor$special$$inlined$map$1();
        mediaProjectionChipInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        mediaProjectionChipInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.projection = FlowKt.stateIn(mediaProjectionChipInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ProjectionChipModel.NotProjecting.INSTANCE);
    }

    public final void stopProjecting() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }
}
