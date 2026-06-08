package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.view.Display;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureRecentTaskInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureRecentTaskInteractor$special$$inlined$map$1;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.domain.interactor.Status;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordDetailsTargetViewModel extends HydratedActivatable {
    public final StateFlowImpl _currentTarget;
    public final StateFlowImpl _items;
    public final StateFlowImpl _selectedIndex;
    public final ParcelableSnapshotMutableState canChangeTarget$delegate;
    public final ParcelableSnapshotMutableState currentTarget$delegate;
    public final Display display;
    public final ParcelableSnapshotMutableState items$delegate;
    public final ScreenCaptureLabelInteractor labelInteractor;
    public final ScreenCaptureRecentTaskInteractor screenCaptureRecentTaskInteractor;
    public final ParcelableSnapshotMutableState selectedAppName$delegate;
    public final ParcelableSnapshotMutableState selectedIndex$delegate;
    public final DerivedSnapshotState shouldShowAppSelector$delegate;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ RecordDetailsTargetViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03081 extends SuspendLambda implements Function3 {
                /* synthetic */ int I$0;
                /* synthetic */ Object L$0;
                int label;

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int iIntValue = ((Number) obj2).intValue();
                    C03081 c03081 = new C03081(3, (Continuation) obj3);
                    c03081.L$0 = (List) obj;
                    c03081.I$0 = iIntValue;
                    return c03081.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    List list = (List) this.L$0;
                    int i = this.I$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (list != null) {
                        return (RecordDetailsTargetItemViewModel) CollectionsKt.getOrNull(i, list);
                    }
                    return null;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03092 extends SuspendLambda implements Function2 {
                int I$0;
                /* synthetic */ Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                final /* synthetic */ RecordDetailsTargetViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03092(RecordDetailsTargetViewModel recordDetailsTargetViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = recordDetailsTargetViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C03092 c03092 = new C03092(this.this$0, continuation);
                    c03092.L$0 = obj;
                    return c03092;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03092) create((RecordDetailsTargetItemViewModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Result resultM2648boximpl;
                    RecordDetailsTargetViewModel recordDetailsTargetViewModel;
                    ScreenCaptureRecentTask screenCaptureRecentTask;
                    Object objM2541loadLabelgIAlus;
                    RecordDetailsTargetViewModel recordDetailsTargetViewModel2;
                    RecordDetailsTargetItemViewModel recordDetailsTargetItemViewModel = (RecordDetailsTargetItemViewModel) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        resultM2648boximpl = null;
                        RecordDetailsTargetItemViewModel.SingleApp singleApp = recordDetailsTargetItemViewModel instanceof RecordDetailsTargetItemViewModel.SingleApp ? (RecordDetailsTargetItemViewModel.SingleApp) recordDetailsTargetItemViewModel : null;
                        recordDetailsTargetViewModel = this.this$0;
                        if (singleApp != null && (screenCaptureRecentTask = singleApp.task) != null) {
                            ScreenCaptureLabelInteractor screenCaptureLabelInteractor = recordDetailsTargetViewModel.labelInteractor;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = recordDetailsTargetViewModel;
                            this.I$0 = 0;
                            this.label = 1;
                            objM2541loadLabelgIAlus = screenCaptureLabelInteractor.m2541loadLabelgIAlus(screenCaptureRecentTask, this);
                            if (objM2541loadLabelgIAlus == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            recordDetailsTargetViewModel2 = recordDetailsTargetViewModel;
                        }
                        recordDetailsTargetViewModel.selectedAppName$delegate.setValue(resultM2648boximpl);
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    recordDetailsTargetViewModel2 = (RecordDetailsTargetViewModel) this.L$3;
                    ResultKt.throwOnFailure(obj);
                    objM2541loadLabelgIAlus = ((Result) obj).m2650unboximpl();
                    resultM2648boximpl = Result.m2648boximpl(objM2541loadLabelgIAlus);
                    recordDetailsTargetViewModel = recordDetailsTargetViewModel2;
                    recordDetailsTargetViewModel.selectedAppName$delegate.setValue(resultM2648boximpl);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RecordDetailsTargetViewModel recordDetailsTargetViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recordDetailsTargetViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    RecordDetailsTargetViewModel recordDetailsTargetViewModel = this.this$0;
                    FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.flowCombine(recordDetailsTargetViewModel._items, recordDetailsTargetViewModel._selectedIndex, new C03081(3, null)), new C03092(this.this$0, null));
                    StateFlowImpl stateFlowImpl = this.this$0._currentTarget;
                    this.label = 1;
                    if (flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach.collect(stateFlowImpl, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03102 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ RecordDetailsTargetViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03102(RecordDetailsTargetViewModel recordDetailsTargetViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recordDetailsTargetViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03102(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03102) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                RecordDetailsTargetViewModel recordDetailsTargetViewModel = this.this$0;
                ScreenCaptureRecentTaskInteractor$special$$inlined$map$1 screenCaptureRecentTaskInteractor$special$$inlined$map$1 = recordDetailsTargetViewModel.screenCaptureRecentTaskInteractor.recentTasks;
                StateFlowImpl stateFlowImpl = recordDetailsTargetViewModel._items;
                this.label = 1;
                RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2 recordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2 = new RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2();
                recordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = stateFlowImpl;
                recordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.this$0 = recordDetailsTargetViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = screenCaptureRecentTaskInteractor$special$$inlined$map$1.collect(recordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = RecordDetailsTargetViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "RecordDetailsTargetViewModel#_currentTarget", null, null, new AnonymousClass1(RecordDetailsTargetViewModel.this, null), 6);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, "RecordDetailsTargetViewModel#_items", null, null, new C03102(RecordDetailsTargetViewModel.this, null), 6);
        }
    }

    public RecordDetailsTargetViewModel(Display display, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureRecentTaskInteractor screenCaptureRecentTaskInteractor, ScreenCaptureLabelInteractor screenCaptureLabelInteractor) {
        super(false);
        this.display = display;
        this.screenCaptureRecentTaskInteractor = screenCaptureRecentTaskInteractor;
        this.labelInteractor = screenCaptureLabelInteractor;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._selectedIndex = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._items = stateFlowImplMutableStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._currentTarget = stateFlowImplMutableStateFlow3;
        StateFlow stateFlow = screenRecordingServiceInteractor.status;
        RecordDetailsTargetViewModel$special$$inlined$map$1 recordDetailsTargetViewModel$special$$inlined$map$1 = new RecordDetailsTargetViewModel$special$$inlined$map$1();
        recordDetailsTargetViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        Status status = (Status) stateFlow.getValue();
        this.canChangeTarget$delegate = this.hydrator.hydratedStateOf("RecordDetailsTargetViewModel#canChangeTarget", Boolean.valueOf((status instanceof Status.Stopped) || (status instanceof Status.Initial)), recordDetailsTargetViewModel$special$$inlined$map$1);
        Hydrator hydrator = this.hydrator;
        hydrator.getClass();
        this.currentTarget$delegate = hydrator.hydratedStateOf("RecordDetailsTargetViewModel#currentTarget", stateFlowImplMutableStateFlow3.getValue(), stateFlowImplMutableStateFlow3);
        Hydrator hydrator2 = this.hydrator;
        hydrator2.getClass();
        this.items$delegate = hydrator2.hydratedStateOf("RecordDetailsTargetViewModel#items", stateFlowImplMutableStateFlow2.getValue(), stateFlowImplMutableStateFlow2);
        this.selectedIndex$delegate = this.hydrator.hydratedStateOf("RecordDetailsTargetViewModel#selectedIndex", 0, FlowKt.flowCombine(stateFlowImplMutableStateFlow, stateFlowImplMutableStateFlow2, new RecordDetailsTargetViewModel$selectedIndex$2(3, null)));
        RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 recordDetailsTargetViewModel$$ExternalSyntheticLambda0 = new RecordDetailsTargetViewModel$$ExternalSyntheticLambda0();
        recordDetailsTargetViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowAppSelector$delegate = SnapshotStateKt.derivedStateOf(recordDetailsTargetViewModel$$ExternalSyntheticLambda0);
        this.selectedAppName$delegate = SnapshotStateKt.mutableStateOf$default(null);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public final Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
