package com.android.systemui.statusbar.chips.screenrecord.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository;
import com.android.systemui.screenrecord.data.repository.ScreenRecordRepositoryImpl;
import com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordChipInteractor {
    public static final String TAG = StringsKt.padEnd$default(20, "ScreenRecord");
    public final LogBuffer logger;
    public final CoroutineScope scope;
    public final ScreenRecordRepositoryImpl screenRecordRepository;
    public final ReadonlyStateFlow screenRecordState;
    public final ReadonlyStateFlow shouldAssumeIsRecording;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$stopRecording$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenRecordChipInteractor.this.new AnonymousClass1(continuation);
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
                ScreenRecordRepositoryImpl screenRecordRepositoryImpl = ScreenRecordChipInteractor.this.screenRecordRepository;
                this.label = 1;
                if (screenRecordRepositoryImpl.stopRecording(4, this) == coroutineSingletons) {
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

    public ScreenRecordChipInteractor(CoroutineScope coroutineScope, ScreenRecordRepositoryImpl screenRecordRepositoryImpl, MediaProjectionManagerRepository mediaProjectionManagerRepository, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.screenRecordRepository = screenRecordRepositoryImpl;
        this.logger = logBuffer;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.transformLatest(screenRecordRepositoryImpl.screenRecordState, new ScreenRecordChipInteractor$shouldAssumeIsRecording$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.shouldAssumeIsRecording = readonlyStateFlowStateIn;
        this.screenRecordState = FlowKt.stateIn(FlowKt.combine(screenRecordRepositoryImpl.screenRecordState, mediaProjectionManagerRepository.mediaProjectionState, readonlyStateFlowStateIn, new ScreenRecordChipInteractor$screenRecordState$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ScreenRecordChipModel.DoingNothing.INSTANCE);
    }

    public final void stopRecording() {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }
}
