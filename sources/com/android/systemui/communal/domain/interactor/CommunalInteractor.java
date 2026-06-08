package com.android.systemui.communal.domain.interactor;

import android.content.IntentFilter;
import android.os.UserManager;
import android.widget.RemoteViews;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.data.model.CommunalMediaModel;
import com.android.systemui.communal.data.model.CommunalSmartspaceTimer;
import com.android.systemui.communal.data.repository.CommunalMediaRepositoryImpl;
import com.android.systemui.communal.data.repository.CommunalSmartspaceRepositoryImpl;
import com.android.systemui.communal.data.repository.CommunalWidgetRepository;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.widgets.EditWidgetsActivityStarterImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalInteractor {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DISCLAIMER_RESET_MILLIS;
    public final StateFlowImpl _editActivityShowing;
    public final StateFlowImpl _editModeOpen;
    public int _firstVisibleItemIndex;
    public int _firstVisibleItemOffset;
    public final StateFlowImpl _isDisclaimerDismissed;
    public final StateFlowImpl _selectedKey;
    public final SharedFlowImpl _userActivity;
    public final ActivityStarter activityStarter;
    public final CoroutineDispatcher bgDispatcher;
    public final CoroutineScope bgScope;
    public final CommunalPrefsInteractor communalPrefsInteractor;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final ChannelFlowTransformLatest communalWidgets;
    public final Lazy ctaTileContent$delegate;
    public final ReadonlyStateFlow desiredScene;
    public final ReadonlyStateFlow dreamFromOccluded;
    public final ReadonlyStateFlow editActivityShowing;
    public final ReadonlyStateFlow editModeOpen;
    public final EditWidgetsActivityStarterImpl editWidgetsActivityStarter;
    public final ReadonlySharedFlow isCommunalAvailable;
    public final ReadonlyStateFlow isCommunalBlurring;
    public final ReadonlyStateFlow isCommunalEnabled;
    public final ReadonlySharedFlow isCommunalShowing;
    public final ReadonlyStateFlow isCommunalVisible;
    public final ReadonlyStateFlow isDisclaimerDismissed;
    public final ReadonlyStateFlow isIdleOnCommunal;
    public final Logger logger;
    public final ManagedProfileController managedProfileController;
    public final CommunalMediaRepositoryImpl mediaRepository;
    public final ReadonlyStateFlow selectedKey;
    public final ReadonlyStateFlow showCommunalFromOccluded;
    public final CommunalSmartspaceRepositoryImpl smartspaceRepository;
    public final List tutorialContent;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 updateOnWorkProfileBroadcastReceived;
    public final ReadonlySharedFlow userActivity;
    public final UserManager userManager;
    public final UserTracker userTracker;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 widgetContent;
    public final CommunalWidgetRepository widgetRepository;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$ongoingContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $isMediaHostVisible;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ CommunalInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, CommunalInteractor communalInteractor, Continuation continuation) {
            super(3, continuation);
            this.$isMediaHostVisible = z;
            this.this$0 = communalInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isMediaHostVisible, this.this$0, (Continuation) obj3);
            anonymousClass1.L$0 = (List) obj;
            anonymousClass1.L$1 = (CommunalMediaModel) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<CommunalSmartspaceTimer> list = (List) this.L$0;
            CommunalMediaModel communalMediaModel = (CommunalMediaModel) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (CommunalSmartspaceTimer communalSmartspaceTimer : list) {
                String str = communalSmartspaceTimer.smartspaceTargetId;
                RemoteViews remoteViews = communalSmartspaceTimer.remoteViews;
                long j = communalSmartspaceTimer.createdTimestampMillis;
                CommunalContentSize.Responsive responsiveM949boximpl = CommunalContentSize.Responsive.m949boximpl(1);
                CommunalContentModel.Smartspace smartspace = new CommunalContentModel.Smartspace();
                smartspace.remoteViews = remoteViews;
                smartspace.createdTimestampMillis = j;
                smartspace.size = responsiveM949boximpl;
                smartspace.key = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("smartspace_", str);
                VarHandle.storeStoreFence();
                arrayList2.add(smartspace);
            }
            arrayList.addAll(arrayList2);
            if (this.$isMediaHostVisible && communalMediaModel.hasAnyMedia) {
                long j2 = communalMediaModel.createdTimestampMillis;
                CommunalContentSize.Responsive responsiveM949boximpl2 = CommunalContentSize.Responsive.m949boximpl(1);
                CommunalContentSize.Responsive responsiveM949boximpl3 = CommunalContentSize.Responsive.m949boximpl(1);
                CommunalContentModel.Umo umo = new CommunalContentModel.Umo();
                umo.createdTimestampMillis = j2;
                umo.size = responsiveM949boximpl2;
                umo.minSize = responsiveM949boximpl3;
                VarHandle.storeStoreFence();
                arrayList.add(umo);
            }
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new CommunalInteractor$ongoingContent$1$invokeSuspend$$inlined$sortByDescending$1());
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$setDisclaimerDismissed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06201 extends SuspendLambda implements Function2 {
        int label;

        public C06201(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalInteractor.this.new C06201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06201) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlowImpl stateFlowImpl = CommunalInteractor.this._isDisclaimerDismissed;
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                long j = CommunalInteractor.DISCLAIMER_RESET_MILLIS;
                this.label = 1;
                if (DelayKt.m2668delayVtjQ1oo(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            StateFlowImpl stateFlowImpl2 = CommunalInteractor.this._isDisclaimerDismissed;
            Boolean bool2 = Boolean.FALSE;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool2);
            return Unit.INSTANCE;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        DISCLAIMER_RESET_MILLIS = DurationKt.toDuration(30, DurationUnit.MINUTES);
    }

    public CommunalInteractor(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, CoroutineDispatcher coroutineDispatcher, BroadcastDispatcher broadcastDispatcher, CommunalWidgetRepository communalWidgetRepository, CommunalPrefsInteractor communalPrefsInteractor, CommunalMediaRepositoryImpl communalMediaRepositoryImpl, CommunalSmartspaceRepositoryImpl communalSmartspaceRepositoryImpl, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalSettingsInteractor communalSettingsInteractor, EditWidgetsActivityStarterImpl editWidgetsActivityStarterImpl, UserTracker userTracker, ActivityStarter activityStarter, UserManager userManager, CommunalSceneInteractor communalSceneInteractor, SceneInteractor sceneInteractor, LogBuffer logBuffer, TableLogBuffer tableLogBuffer, ManagedProfileController managedProfileController) {
        this.bgScope = coroutineScope2;
        this.bgDispatcher = coroutineDispatcher;
        this.widgetRepository = communalWidgetRepository;
        this.communalPrefsInteractor = communalPrefsInteractor;
        this.mediaRepository = communalMediaRepositoryImpl;
        this.smartspaceRepository = communalSmartspaceRepositoryImpl;
        this.editWidgetsActivityStarter = editWidgetsActivityStarterImpl;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.userManager = userManager;
        this.communalSceneInteractor = communalSceneInteractor;
        this.managedProfileController = managedProfileController;
        this.logger = new Logger(logBuffer, "CommunalInteractor");
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._editModeOpen = stateFlowImplMutableStateFlow;
        this.editModeOpen = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._editActivityShowing = stateFlowImplMutableStateFlow2;
        this.editActivityShowing = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._selectedKey = stateFlowImplMutableStateFlow3;
        this.selectedKey = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        ReadonlyStateFlow readonlyStateFlow = communalSettingsInteractor.isCommunalEnabled;
        this.isCommunalEnabled = readonlyStateFlow;
        int i = 0;
        ReadonlySharedFlow readonlySharedFlowShareIn = FlowKt.shareIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.onEach(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(readonlyStateFlow, keyguardInteractor.isKeyguardShowing)), new CommunalInteractor$isCommunalAvailable$1(this, null)), tableLogBuffer, "", "isCommunalAvailable", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 1);
        this.isCommunalAvailable = readonlySharedFlowShareIn;
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isDisclaimerDismissed = stateFlowImplMutableStateFlow4;
        this.isDisclaimerDismissed = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        StateFlow stateFlow = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        CommunalInteractor$special$$inlined$map$2 communalInteractor$special$$inlined$map$2 = new CommunalInteractor$special$$inlined$map$2(2);
        communalInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(communalInteractor$special$$inlined$map$2, readonlySharedFlowShareIn, CommunalInteractor$showCommunalFromOccluded$4.INSTANCE);
        CommunalInteractor$special$$inlined$map$1 communalInteractor$special$$inlined$map$1 = new CommunalInteractor$special$$inlined$map$1(i);
        communalInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        communalInteractor$special$$inlined$map$1.$communalSettingsInteractor$inlined = communalSettingsInteractor;
        VarHandle.storeStoreFence();
        this.showCommunalFromOccluded = FlowKt.stateIn(FlowKt.flowOn(communalInteractor$special$$inlined$map$1, coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        Edge.Companion companion = Edge.Companion;
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, KeyguardState.OCCLUDED, 1));
        CommunalInteractor$special$$inlined$map$2 communalInteractor$special$$inlined$map$22 = new CommunalInteractor$special$$inlined$map$2(i);
        communalInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.dreamFromOccluded = FlowKt.stateIn(communalInteractor$special$$inlined$map$22, coroutineScope, startedEagerly, bool);
        this.desiredScene = communalSceneInteractor.currentScene;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1);
        this._userActivity = sharedFlowImplMutableSharedFlow$default;
        this.userActivity = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
        this.isCommunalShowing = FlowKt.shareIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(FlowKt.flow(new CommunalInteractor$isCommunalShowing$1(2, null)), new CommunalInteractor$special$$inlined$flatMapLatest$1(null, sceneInteractor, this))), new CommunalInteractor$isCommunalShowing$3(this, null)), tableLogBuffer, "", "isCommunalShowing", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 1);
        ReadonlyStateFlow readonlyStateFlow2 = communalSceneInteractor.isCommunalVisible;
        this.isCommunalBlurring = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow2, communalSettingsInteractor.communalBackground, new CommunalInteractor$isCommunalBlurring$1(3, null)), coroutineScope, startedEagerly, bool);
        this.isIdleOnCommunal = communalSceneInteractor.isIdleOnCommunal;
        this.isCommunalVisible = readonlyStateFlow2;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, null, 14), new CommunalInteractor$special$$inlined$emitOnStart$1(2, null));
        this.updateOnWorkProfileBroadcastReceived = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        this.communalWidgets = FlowKt.transformLatest(readonlySharedFlowShareIn, new CommunalInteractor$special$$inlined$flatMapLatest$2(this, null));
        Flow communalWidgets = communalWidgetRepository.getCommunalWidgets();
        CommunalInteractor$special$$inlined$map$1 communalInteractor$special$$inlined$map$12 = new CommunalInteractor$special$$inlined$map$1(1);
        communalInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = communalWidgets;
        communalInteractor$special$$inlined$map$12.$communalSettingsInteractor$inlined = this;
        VarHandle.storeStoreFence();
        this.widgetContent = FlowKt.flowCombine(FlowKt.flowCombine(communalInteractor$special$$inlined$map$12, communalSettingsInteractor.workProfileUserDisallowedByDevicePolicy, new CommunalInteractor$widgetContent$2(this, null)), flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, new CommunalInteractor$widgetContent$3(this, null));
        CommunalInteractor$$ExternalSyntheticLambda0 communalInteractor$$ExternalSyntheticLambda0 = new CommunalInteractor$$ExternalSyntheticLambda0();
        communalInteractor$$ExternalSyntheticLambda0.f$0 = communalSettingsInteractor;
        communalInteractor$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.ctaTileContent$delegate = LazyKt__LazyJVMKt.lazy(communalInteractor$$ExternalSyntheticLambda0);
        CommunalContentModel.Tutorial tutorial = new CommunalContentModel.Tutorial(0, CommunalContentSize.FixedSize.FULL);
        CommunalContentSize.FixedSize fixedSize = CommunalContentSize.FixedSize.THIRD;
        CommunalContentModel.Tutorial tutorial2 = new CommunalContentModel.Tutorial(1, fixedSize);
        CommunalContentModel.Tutorial tutorial3 = new CommunalContentModel.Tutorial(2, fixedSize);
        CommunalContentModel.Tutorial tutorial4 = new CommunalContentModel.Tutorial(3, fixedSize);
        CommunalContentSize.FixedSize fixedSize2 = CommunalContentSize.FixedSize.HALF;
        this.tutorialContent = Arrays.asList(tutorial, tutorial2, tutorial3, tutorial4, new CommunalContentModel.Tutorial(4, fixedSize2), new CommunalContentModel.Tutorial(5, fixedSize2), new CommunalContentModel.Tutorial(6, fixedSize2), new CommunalContentModel.Tutorial(7, fixedSize2));
    }

    public final Flow ongoingContent(boolean z) {
        return FlowKt.flowOn(FlowKt.flowCombine(this.smartspaceRepository.timers, this.mediaRepository.mediaModel, new AnonymousClass1(z, this, null)), this.bgDispatcher);
    }

    public final void setDisclaimerDismissed() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, "CommunalInteractor#setDisclaimerDismissed", null, null, new C06201(null), 6);
    }
}
