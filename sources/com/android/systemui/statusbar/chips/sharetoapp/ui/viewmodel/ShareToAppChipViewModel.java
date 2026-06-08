package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import android.content.Context;
import com.android.internal.logging.InstanceId;
import com.android.systemui.CoreStartable;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository$special$$inlined$map$1;
import com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.sharetoapp.ui.view.EndGenericShareToAppDialogDelegate;
import com.android.systemui.statusbar.chips.sharetoapp.ui.view.EndShareScreenToAppDialogDelegate;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShareToAppChipViewModel implements CoreStartable {
    public static final DialogCuj DIALOG_CUJ = new DialogCuj(111, "Share to app");
    public static final DialogCuj DIALOG_CUJ_AUDIO_ONLY = new DialogCuj(111, "Share to app audio only");
    public static final String TAG = StringsKt.padEnd$default(20, "ShareToAppVM");
    public final StateFlowImpl _stopDialogToShow;
    public final ReadonlyStateFlow chip;
    public final ChipTransitionHelper chipTransitionHelper;
    public final Context context;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    public final InstanceId instanceId;
    public final ReadonlyStateFlow internalChip;
    public final LogBuffer logger;
    public final MediaProjectionChipInteractor mediaProjectionChipInteractor;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow stopDialogDueToCallEndedState;
    public final ReadonlyStateFlow stopDialogToShow;
    public final SystemClock systemClock;
    public final StatusBarChipsUiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$createGenericShareToAppDialogDelegate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ShareToAppChipViewModel.access$stopProjectingFromDialog((ShareToAppChipViewModel) this.receiver);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$createShareScreenToAppDialogDelegate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C07831 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ShareToAppChipViewModel.access$stopProjectingFromDialog((ShareToAppChipViewModel) this.receiver);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07841 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C03461 implements FlowCollector {
            public /* synthetic */ ShareToAppChipViewModel this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0._stopDialogToShow.setValue((MediaProjectionStopDialogModel) obj);
                return Unit.INSTANCE;
            }
        }

        public C07841(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShareToAppChipViewModel.this.new C07841(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C07841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShareToAppChipViewModel shareToAppChipViewModel = ShareToAppChipViewModel.this;
                ReadonlyStateFlow readonlyStateFlow = shareToAppChipViewModel.stopDialogDueToCallEndedState;
                C03461 c03461 = new C03461();
                c03461.this$0 = shareToAppChipViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c03461, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public ShareToAppChipViewModel(CoroutineScope coroutineScope, Context context, MediaProjectionChipInteractor mediaProjectionChipInteractor, SystemClock systemClock, EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, DialogTransitionAnimator dialogTransitionAnimator, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        this.scope = coroutineScope;
        this.context = context;
        this.mediaProjectionChipInteractor = mediaProjectionChipInteractor;
        this.systemClock = systemClock;
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.logger = logBuffer;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.instanceId = statusBarChipsUiEventLogger.instanceIdSequence.newInstanceId();
        MediaProjectionStopDialogModel.Hidden hidden = MediaProjectionStopDialogModel.Hidden.INSTANCE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(hidden);
        this._stopDialogToShow = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.stopDialogToShow = readonlyStateFlow;
        MediaProjectionManagerRepository$special$$inlined$map$1 mediaProjectionManagerRepository$special$$inlined$map$1 = mediaProjectionChipInteractor.projectionStartedDuringCallAndActivePostCallEvent;
        ReadonlyStateFlow readonlyStateFlow2 = mediaProjectionChipInteractor.projection;
        this.stopDialogDueToCallEndedState = FlowKt.stateIn(com.android.systemui.util.kotlin.FlowKt.sample(mediaProjectionManagerRepository$special$$inlined$map$1, readonlyStateFlow2, new ShareToAppChipViewModel$stopDialogDueToCallEndedState$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), hidden);
        ShareToAppChipViewModel$special$$inlined$map$1 shareToAppChipViewModel$special$$inlined$map$1 = new ShareToAppChipViewModel$special$$inlined$map$1();
        shareToAppChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow2;
        shareToAppChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(shareToAppChipViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.Lazily, new OngoingActivityChipModel.Inactive(3));
        this.internalChip = readonlyStateFlowStateIn;
        ChipTransitionHelper chipTransitionHelper = new ChipTransitionHelper(coroutineScope);
        this.chipTransitionHelper = chipTransitionHelper;
        this.chip = FlowKt.stateIn(FlowKt.flowCombine(chipTransitionHelper.createChipFlow(readonlyStateFlowStateIn), readonlyStateFlow, new ShareToAppChipViewModel$chip$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new OngoingActivityChipModel.Inactive(3));
    }

    public static final void access$onStopDialogDismissed(ShareToAppChipViewModel shareToAppChipViewModel) {
        LogBuffer logBuffer = shareToAppChipViewModel.logger;
        logBuffer.commit(logBuffer.obtain(TAG, LogLevel.INFO, new ShareToAppChipViewModel$$ExternalSyntheticLambda0(0), null));
        StateFlowImpl stateFlowImpl = shareToAppChipViewModel._stopDialogToShow;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, MediaProjectionStopDialogModel.Hidden.INSTANCE);
    }

    public static final void access$stopProjectingFromDialog(ShareToAppChipViewModel shareToAppChipViewModel) {
        LogBuffer logBuffer = shareToAppChipViewModel.logger;
        logBuffer.commit(logBuffer.obtain(TAG, LogLevel.INFO, new ShareToAppChipViewModel$$ExternalSyntheticLambda0(1), null));
        shareToAppChipViewModel.chipTransitionHelper.onActivityStoppedFromDialog();
        shareToAppChipViewModel.mediaProjectionChipInteractor.stopProjecting();
    }

    public final EndGenericShareToAppDialogDelegate createGenericShareToAppDialogDelegate(Context context, ProjectionChipModel.Projecting projecting) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0, this, ShareToAppChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog()V", 0);
        EndGenericShareToAppDialogDelegate endGenericShareToAppDialogDelegate = new EndGenericShareToAppDialogDelegate();
        endGenericShareToAppDialogDelegate.endMediaProjectionDialogHelper = this.endMediaProjectionDialogHelper;
        endGenericShareToAppDialogDelegate.context = context;
        endGenericShareToAppDialogDelegate.stopAction = anonymousClass1;
        endGenericShareToAppDialogDelegate.state = projecting;
        VarHandle.storeStoreFence();
        return endGenericShareToAppDialogDelegate;
    }

    public final EndShareScreenToAppDialogDelegate createShareScreenToAppDialogDelegate(Context context, ProjectionChipModel.Projecting projecting) {
        C07831 c07831 = new C07831(0, this, ShareToAppChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog()V", 0);
        EndShareScreenToAppDialogDelegate endShareScreenToAppDialogDelegate = new EndShareScreenToAppDialogDelegate();
        endShareScreenToAppDialogDelegate.endMediaProjectionDialogHelper = this.endMediaProjectionDialogHelper;
        endShareScreenToAppDialogDelegate.context = context;
        endShareScreenToAppDialogDelegate.stopAction = c07831;
        endShareScreenToAppDialogDelegate.state = projecting;
        VarHandle.storeStoreFence();
        return endShareScreenToAppDialogDelegate;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new C07841(null), 3);
    }
}
