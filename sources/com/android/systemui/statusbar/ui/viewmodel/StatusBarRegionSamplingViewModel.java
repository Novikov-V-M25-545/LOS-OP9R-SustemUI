package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarRegionSamplingInteractorImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarRegionSamplingViewModel extends ExclusiveActivatable {
    public final ReadonlyStateFlow _endSideBounds;
    public final ReadonlyStateFlow _startSideBounds;
    public final View attachStateView;
    public final Executor backgroundExecutor;
    public final int displayId;
    public final ParcelableSnapshotMutableState endSideAppearanceRegionBounds$delegate;
    public final View endSideContainerView;
    public final View endSideIconView;
    public final Flow endSideSampledAppearanceRegion;
    public final ParcelableSnapshotMutableState endSideSamplingBounds$delegate;
    public final Hydrator hydrator;
    public final ReadonlyStateFlow isRegionSamplingEnabled;
    public final Executor mainExecutor;
    public final RegionSamplingHelperFactory regionSamplingHelperFactory;
    public final ParcelableSnapshotMutableState startSideAppearanceRegionBounds$delegate;
    public final View startSideContainerView;
    public final View startSideIconView;
    public final Flow startSideSampledAppearanceRegion;
    public final ParcelableSnapshotMutableState startSideSamplingBounds$delegate;
    public final StatusBarRegionSamplingInteractorImpl statusBarRegionSamplingInteractor;
    public final ChannelFlowTransformLatest topLevelSamplingRegions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Bounds {
        public final Rect appearanceRegion;
        public final Rect sampling;

        public Bounds(Rect rect, Rect rect2) {
            this.sampling = rect;
            this.appearanceRegion = rect2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bounds)) {
                return false;
            }
            Bounds bounds = (Bounds) obj;
            return Intrinsics.areEqual(this.sampling, bounds.sampling) && Intrinsics.areEqual(this.appearanceRegion, bounds.appearanceRegion);
        }

        public final int hashCode() {
            return this.appearanceRegion.hashCode() + (this.sampling.hashCode() * 31);
        }

        public final String toString() {
            return "Bounds(sampling=" + this.sampling + ", appearanceRegion=" + this.appearanceRegion + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultRegionSamplingHelperFactory implements RegionSamplingHelperFactory {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        StatusBarRegionSamplingViewModel create(int i, View view, View view2, View view3, View view4, View view5, RegionSamplingHelperFactory regionSamplingHelperFactory);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface RegionSamplingHelperFactory {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Purpose {
            public static final /* synthetic */ Purpose[] $VALUES;
            public static final Purpose END_SIDE;
            public static final Purpose START_SIDE;

            static {
                Purpose purpose = new Purpose("START_SIDE", 0);
                START_SIDE = purpose;
                Purpose purpose2 = new Purpose("END_SIDE", 1);
                END_SIDE = purpose2;
                Purpose[] purposeArr = {purpose, purpose2};
                $VALUES = purposeArr;
                EnumEntriesKt.enumEntries(purposeArr);
            }

            public static Purpose valueOf(String str) {
                return (Purpose) Enum.valueOf(Purpose.class, str);
            }

            public static Purpose[] values() {
                return (Purpose[]) $VALUES.clone();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SamplingRegion {
        public final Function0 appearanceRegionBounds;
        public final View attachStateView;
        public final Function1 onAppearanceRegionChanged;
        public Boolean regionIsDark;
        public RegionSamplingHelper regionSamplingHelper;
        public final Function0 samplingBounds;

        public SamplingRegion(RegionSamplingHelperFactory.Purpose purpose, View view, Function0 function0, Function0 function02, Function1 function1) {
            this.attachStateView = view;
            this.samplingBounds = function0;
            this.appearanceRegionBounds = function02;
            this.onAppearanceRegionChanged = function1;
        }

        public final void start() {
            StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = StatusBarRegionSamplingViewModel.this;
            RegionSamplingHelperFactory regionSamplingHelperFactory = statusBarRegionSamplingViewModel.regionSamplingHelperFactory;
            View view = this.attachStateView;
            StatusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1 statusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1 = new StatusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1();
            statusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1.this$0 = this;
            VarHandle.storeStoreFence();
            Executor executor = statusBarRegionSamplingViewModel.mainExecutor;
            Executor executor2 = statusBarRegionSamplingViewModel.backgroundExecutor;
            ((DefaultRegionSamplingHelperFactory) regionSamplingHelperFactory).getClass();
            RegionSamplingHelper regionSamplingHelper = new RegionSamplingHelper(view, statusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1, executor, executor2);
            this.regionSamplingHelper = regionSamplingHelper;
            regionSamplingHelper.start((Rect) this.samplingBounds.invoke());
            RegionSamplingHelper regionSamplingHelper2 = this.regionSamplingHelper;
            if (regionSamplingHelper2 != null) {
                regionSamplingHelper2.mWindowVisible = true;
                regionSamplingHelper2.updateSamplingListener();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            StatusBarRegionSamplingViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarRegionSamplingViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C04591 implements FlowCollector {
                public /* synthetic */ StatusBarRegionSamplingViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    List list = (List) obj;
                    StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.this$0;
                    StatusBarRegionSamplingInteractorImpl statusBarRegionSamplingInteractorImpl = statusBarRegionSamplingViewModel.statusBarRegionSamplingInteractor;
                    StatusBarModePerDisplayRepository statusBarModePerDisplayRepository = (StatusBarModePerDisplayRepository) statusBarRegionSamplingInteractorImpl.statusBarModeRepositoryStore.forDisplay(statusBarRegionSamplingViewModel.displayId);
                    if (statusBarModePerDisplayRepository != null) {
                        List listFilterNotNull = CollectionsKt.filterNotNull(list);
                        StateFlowImpl stateFlowImpl = ((StatusBarModePerDisplayRepositoryImpl) statusBarModePerDisplayRepository)._sampledAppearanceRegions;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, listFilterNotNull);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarRegionSamplingViewModel;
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
                    StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.this$0;
                    ChannelFlowTransformLatest channelFlowTransformLatest = statusBarRegionSamplingViewModel.topLevelSamplingRegions;
                    C04591 c04591 = new C04591();
                    c04591.this$0 = statusBarRegionSamplingViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatest.collect(c04591, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04602 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarRegionSamplingViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04602(StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarRegionSamplingViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04602(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C04602) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                Hydrator hydrator = this.this$0.hydrator;
                this.label = 1;
                hydrator.activate(this);
                return coroutineSingletons;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = StatusBarRegionSamplingViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(StatusBarRegionSamplingViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C04602(StatusBarRegionSamplingViewModel.this, null), 3);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public StatusBarRegionSamplingViewModel(int i, View view, View view2, View view3, View view4, View view5, RegionSamplingHelperFactory regionSamplingHelperFactory, StatusBarRegionSamplingInteractorImpl statusBarRegionSamplingInteractorImpl, Executor executor, Executor executor2, CoroutineScope coroutineScope) {
        this.displayId = i;
        this.attachStateView = view;
        this.startSideContainerView = view2;
        this.startSideIconView = view3;
        this.endSideContainerView = view4;
        this.endSideIconView = view5;
        this.regionSamplingHelperFactory = regionSamplingHelperFactory;
        this.statusBarRegionSamplingInteractor = statusBarRegionSamplingInteractorImpl;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
        Hydrator hydrator = new Hydrator("StatusBarRegionSamplingViewModel.hydrator", null);
        this.hydrator = hydrator;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(statusBarRegionSamplingInteractorImpl.isRegionSamplingEnabled, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.isRegionSamplingEnabled = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$_startSideBounds$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new Bounds(new Rect(), new Rect()));
        this._startSideBounds = readonlyStateFlowStateIn2;
        Rect rect = new Rect();
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$1 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(0);
        statusBarRegionSamplingViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.startSideSamplingBounds$delegate = hydrator.hydratedStateOf("StatusBarRegionSamplingViewModel.startSideSamplingBounds", rect, statusBarRegionSamplingViewModel$special$$inlined$map$1);
        Rect rect2 = new Rect();
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$12 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(1);
        statusBarRegionSamplingViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.startSideAppearanceRegionBounds$delegate = hydrator.hydratedStateOf("StatusBarRegionSamplingViewModel.startSideAppearanceRegionBounds", rect2, statusBarRegionSamplingViewModel$special$$inlined$map$12);
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$_endSideBounds$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new Bounds(new Rect(), new Rect()));
        this._endSideBounds = readonlyStateFlowStateIn3;
        Rect rect3 = new Rect();
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$13 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(2);
        statusBarRegionSamplingViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = readonlyStateFlowStateIn3;
        VarHandle.storeStoreFence();
        this.endSideSamplingBounds$delegate = hydrator.hydratedStateOf("StatusBarRegionSamplingViewModel.endSideSamplingBounds", rect3, statusBarRegionSamplingViewModel$special$$inlined$map$13);
        Rect rect4 = new Rect();
        StatusBarRegionSamplingViewModel$special$$inlined$map$1 statusBarRegionSamplingViewModel$special$$inlined$map$14 = new StatusBarRegionSamplingViewModel$special$$inlined$map$1(3);
        statusBarRegionSamplingViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = readonlyStateFlowStateIn3;
        VarHandle.storeStoreFence();
        this.endSideAppearanceRegionBounds$delegate = hydrator.hydratedStateOf("StatusBarRegionSamplingViewModel.endSideAppearanceRegionBounds", rect4, statusBarRegionSamplingViewModel$special$$inlined$map$14);
        this.startSideSampledAppearanceRegion = FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1(this, null));
        this.endSideSampledAppearanceRegion = FlowConflatedKt.conflatedCallbackFlow(new StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1(this, null));
        this.topLevelSamplingRegions = FlowKt.transformLatest(readonlyStateFlowStateIn, new StatusBarRegionSamplingViewModel$special$$inlined$flatMapLatest$1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$1 r0 = (com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$1 r0 = new com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2 r5 = new com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
