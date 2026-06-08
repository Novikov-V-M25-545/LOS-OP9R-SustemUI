package com.android.systemui.screencapture.common.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureIconInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentTaskViewModel extends HydratedActivatable {
    public final ParcelableSnapshotMutableState icon$delegate;
    public final ScreenCaptureIconInteractor iconInteractor;
    public final ParcelableSnapshotMutableState label$delegate;
    public final ScreenCaptureLabelInteractor labelInteractor;
    public final ScreenCaptureRecentTask task;
    public final ParcelableSnapshotMutableState thumbnail$delegate;
    public final ScreenCaptureThumbnailInteractor thumbnailInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        RecentTaskViewModel create(ScreenCaptureRecentTask screenCaptureRecentTask);
    }

    /* JADX INFO: renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ RecentTaskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RecentTaskViewModel recentTaskViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recentTaskViewModel;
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
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM2650unboximpl;
                RecentTaskViewModel recentTaskViewModel;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTaskViewModel recentTaskViewModel2 = this.this$0;
                    ScreenCaptureIconInteractor screenCaptureIconInteractor = recentTaskViewModel2.iconInteractor;
                    ScreenCaptureRecentTask screenCaptureRecentTask = recentTaskViewModel2.task;
                    this.L$0 = recentTaskViewModel2;
                    this.label = 1;
                    Object objM2540loadIcongIAlus = screenCaptureIconInteractor.m2540loadIcongIAlus(screenCaptureRecentTask, this);
                    if (objM2540loadIcongIAlus == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    objM2650unboximpl = objM2540loadIcongIAlus;
                    recentTaskViewModel = recentTaskViewModel2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    recentTaskViewModel = (RecentTaskViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM2650unboximpl = ((Result) obj).m2650unboximpl();
                }
                recentTaskViewModel.icon$delegate.setValue(Result.m2648boximpl(objM2650unboximpl));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03062 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ RecentTaskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03062(RecentTaskViewModel recentTaskViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recentTaskViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03062(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03062) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM2650unboximpl;
                RecentTaskViewModel recentTaskViewModel;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTaskViewModel recentTaskViewModel2 = this.this$0;
                    ScreenCaptureLabelInteractor screenCaptureLabelInteractor = recentTaskViewModel2.labelInteractor;
                    ScreenCaptureRecentTask screenCaptureRecentTask = recentTaskViewModel2.task;
                    this.L$0 = recentTaskViewModel2;
                    this.label = 1;
                    Object objM2541loadLabelgIAlus = screenCaptureLabelInteractor.m2541loadLabelgIAlus(screenCaptureRecentTask, this);
                    if (objM2541loadLabelgIAlus == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    objM2650unboximpl = objM2541loadLabelgIAlus;
                    recentTaskViewModel = recentTaskViewModel2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    recentTaskViewModel = (RecentTaskViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM2650unboximpl = ((Result) obj).m2650unboximpl();
                }
                recentTaskViewModel.label$delegate.setValue(Result.m2648boximpl(objM2650unboximpl));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ RecentTaskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(RecentTaskViewModel recentTaskViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recentTaskViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM2650unboximpl;
                RecentTaskViewModel recentTaskViewModel;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTaskViewModel recentTaskViewModel2 = this.this$0;
                    ScreenCaptureThumbnailInteractor screenCaptureThumbnailInteractor = recentTaskViewModel2.thumbnailInteractor;
                    ScreenCaptureRecentTask screenCaptureRecentTask = recentTaskViewModel2.task;
                    this.L$0 = recentTaskViewModel2;
                    this.label = 1;
                    Object objM2542loadThumbnailgIAlus = screenCaptureThumbnailInteractor.m2542loadThumbnailgIAlus(screenCaptureRecentTask, this);
                    if (objM2542loadThumbnailgIAlus == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    objM2650unboximpl = objM2542loadThumbnailgIAlus;
                    recentTaskViewModel = recentTaskViewModel2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    recentTaskViewModel = (RecentTaskViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM2650unboximpl = ((Result) obj).m2650unboximpl();
                }
                recentTaskViewModel.thumbnail$delegate.setValue(Result.m2648boximpl(objM2650unboximpl));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = RecentTaskViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(RecentTaskViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03062(RecentTaskViewModel.this, null), 7);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(RecentTaskViewModel.this, null), 7);
        }
    }

    public RecentTaskViewModel(ScreenCaptureRecentTask screenCaptureRecentTask, ScreenCaptureIconInteractor screenCaptureIconInteractor, ScreenCaptureLabelInteractor screenCaptureLabelInteractor, ScreenCaptureThumbnailInteractor screenCaptureThumbnailInteractor) {
        super(false);
        this.task = screenCaptureRecentTask;
        this.iconInteractor = screenCaptureIconInteractor;
        this.labelInteractor = screenCaptureLabelInteractor;
        this.thumbnailInteractor = screenCaptureThumbnailInteractor;
        this.icon$delegate = SnapshotStateKt.mutableStateOf$default(null);
        this.label$delegate = SnapshotStateKt.mutableStateOf$default(null);
        this.thumbnail$delegate = SnapshotStateKt.mutableStateOf$default(null);
        Integer num = screenCaptureRecentTask.backgroundColor;
        if (num == null) {
            int i = Color.$r8$clinit;
        } else {
            long jColor = ColorKt.Color(num.intValue());
            ColorKt.Color(Color.m441getRedimpl(jColor), Color.m440getGreenimpl(jColor), Color.m438getBlueimpl(jColor), 1.0f, Color.m439getColorSpaceimpl(jColor));
        }
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public final Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
