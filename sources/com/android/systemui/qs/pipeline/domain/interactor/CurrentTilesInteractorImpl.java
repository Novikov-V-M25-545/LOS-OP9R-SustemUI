package com.android.systemui.qs.pipeline.domain.interactor;

import android.content.ComponentName;
import android.content.Intent;
import android.os.UserHandle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSFactory;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.external.CustomTileStatePersisterImpl;
import com.android.systemui.qs.external.TileLifecycleManager;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticLambda0;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedSharedPrefsRepository;
import com.android.systemui.qs.pipeline.data.repository.HsuTilesRepository;
import com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepositoryImpl;
import com.android.systemui.qs.pipeline.data.repository.MinimumTilesResourceRepository;
import com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.QSPipelineFlagsRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserModeImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CurrentTilesInteractorImpl implements CurrentTilesInteractor {
    public final StateFlowImpl _currentSpecsAndTiles;
    public final StateFlowImpl _userContext;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow currentTiles;
    public final StateFlowImpl currentUser;
    public final CustomTileAddedRepository customTileAddedRepository;
    public final CustomTileStatePersisterImpl customTileStatePersister;
    public final QSPipelineFlagsRepository featureFlags;
    public final HsuTilesRepository hsuTilesRepository;
    public final InstalledTilesComponentRepositoryImpl installedTilesComponentRepository;
    public final QSPipelineLogger logger;
    public final CoroutineDispatcher mainDispatcher;
    public final MinimumTilesResourceRepository minimumTilesRepository;
    public final RetailModeSettingsRepository retailModeRepository;
    public final CoroutineScope scope;
    public final Map specsToTiles;
    public final QSFactory tileFactory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass56 tileLifecycleManagerFactory;
    public final TileSpecSettingsRepository tileSpecRepository;
    public final Flow userAndTiles;
    public final ReadonlyStateFlow userContext;
    public final ReadonlyStateFlow userId;
    public final UserRepositoryImpl userRepository;
    public final UserTracker userTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TileOrNotInstalled {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class NotInstalled implements TileOrNotInstalled {
            public static final NotInstalled INSTANCE = new NotInstalled();
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Tile implements TileOrNotInstalled {
            public QSTile tile;

            public final boolean equals(Object obj) {
                return (obj instanceof Tile) && Intrinsics.areEqual(this.tile, ((Tile) obj).tile);
            }

            public final int hashCode() {
                return this.tile.hashCode();
            }

            public final String toString() {
                return "Tile(tile=" + this.tile + ")";
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$addTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $position;
        final /* synthetic */ TileSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TileSpec tileSpec, int i, Continuation continuation) {
            super(2, continuation);
            this.$spec = tileSpec;
            this.$position = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new AnonymousClass1(this.$spec, this.$position, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
        
            if (r1.addTile(r6, r3, r4, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4f
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L36
            L1c:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r6 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.this
                kotlinx.coroutines.flow.ReadonlyStateFlow r6 = r6.currentTiles
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$addTile$1$invokeSuspend$$inlined$filter$1 r1 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$addTile$1$invokeSuspend$$inlined$filter$1
                r1.<init>()
                r1.$this_unsafeTransform$inlined = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                r5.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r5, r1)
                if (r6 != r0) goto L36
                goto L4e
            L36:
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r6 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.this
                com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository r1 = r6.tileSpecRepository
                com.android.systemui.user.data.repository.UserRepositoryImpl r6 = r6.userRepository
                android.content.pm.UserInfo r6 = r6.getSelectedUserInfo()
                int r6 = r6.id
                com.android.systemui.qs.pipeline.shared.TileSpec r3 = r5.$spec
                int r4 = r5.$position
                r5.label = r2
                java.lang.Object r5 = r1.addTile(r6, r3, r4, r5)
                if (r5 != r0) goto L4f
            L4e:
                return r0
            L4f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$removeTiles$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Collection $specs;
        final /* synthetic */ int $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Collection collection, Continuation continuation) {
            super(2, continuation);
            this.$user = i;
            this.$specs = collection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new AnonymousClass2(this.$user, this.$specs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TileSpecSettingsRepository tileSpecSettingsRepository = CurrentTilesInteractorImpl.this.tileSpecRepository;
                int i2 = this.$user;
                Collection collection = this.$specs;
                this.label = 1;
                if (tileSpecSettingsRepository.removeTiles(i2, collection, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$resetTiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07311 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public C07311(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new C07311(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07311) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List currentTilesSpecs;
            int i;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                currentTilesSpecs = CurrentTilesInteractorImpl.this.getCurrentTilesSpecs();
                int iIntValue = ((Number) CurrentTilesInteractorImpl.this.currentUser.getValue()).intValue();
                TileSpecSettingsRepository tileSpecSettingsRepository = CurrentTilesInteractorImpl.this.tileSpecRepository;
                this.L$0 = currentTilesSpecs;
                this.I$0 = iIntValue;
                this.label = 1;
                Object objResetToDefault = tileSpecSettingsRepository.resetToDefault(iIntValue, this);
                if (objResetToDefault == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i = iIntValue;
                obj = objResetToDefault;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                currentTilesSpecs = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List listMinus = CollectionsKt.minus((Iterable) currentTilesSpecs, (Iterable) obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listMinus) {
                if (obj2 instanceof TileSpec.CustomTileSpec) {
                    arrayList.add(obj2);
                }
            }
            CurrentTilesInteractorImpl currentTilesInteractorImpl = CurrentTilesInteractorImpl.this;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                currentTilesInteractorImpl.onCustomTileRemoved(i, ((TileSpec.CustomTileSpec) obj3).componentName);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$setTiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07322 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $specs;
        final /* synthetic */ int $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07322(int i, List list, Continuation continuation) {
            super(2, continuation);
            this.$user = i;
            this.$specs = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new C07322(this.$user, this.$specs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07322) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TileSpecSettingsRepository tileSpecSettingsRepository = CurrentTilesInteractorImpl.this.tileSpecRepository;
                int i2 = this.$user;
                List list = this.$specs;
                this.label = 1;
                if (tileSpecSettingsRepository.setTiles(i2, list, this) == coroutineSingletons) {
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

    public CurrentTilesInteractorImpl(TileSpecSettingsRepository tileSpecSettingsRepository, InstalledTilesComponentRepositoryImpl installedTilesComponentRepositoryImpl, UserRepositoryImpl userRepositoryImpl, MinimumTilesResourceRepository minimumTilesResourceRepository, RetailModeSettingsRepository retailModeSettingsRepository, CustomTileStatePersisterImpl customTileStatePersisterImpl, Lazy lazy, QSFactory qSFactory, CustomTileAddedRepository customTileAddedRepository, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass56 anonymousClass56, UserTracker userTracker, HeadlessSystemUserModeImpl headlessSystemUserModeImpl, HsuTilesRepository hsuTilesRepository, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CoroutineScope coroutineScope, QSPipelineLogger qSPipelineLogger, QSPipelineFlagsRepository qSPipelineFlagsRepository) {
        this.tileSpecRepository = tileSpecSettingsRepository;
        this.installedTilesComponentRepository = installedTilesComponentRepositoryImpl;
        this.userRepository = userRepositoryImpl;
        this.minimumTilesRepository = minimumTilesResourceRepository;
        this.retailModeRepository = retailModeSettingsRepository;
        this.customTileStatePersister = customTileStatePersisterImpl;
        this.tileFactory = qSFactory;
        this.customTileAddedRepository = customTileAddedRepository;
        this.tileLifecycleManagerFactory = anonymousClass56;
        this.userTracker = userTracker;
        this.hsuTilesRepository = hsuTilesRepository;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.scope = coroutineScope;
        this.logger = qSPipelineLogger;
        this.featureFlags = qSPipelineFlagsRepository;
        EmptyList emptyList = EmptyList.INSTANCE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(emptyList);
        this._currentSpecsAndTiles = stateFlowImplMutableStateFlow;
        this.currentTiles = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.specsToTiles = new LinkedHashMap();
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(Integer.valueOf(userTrackerImpl.getUserId()));
        this.currentUser = stateFlowImplMutableStateFlow2;
        this.userId = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(userTrackerImpl.getUserContext());
        this._userContext = stateFlowImplMutableStateFlow3;
        this.userContext = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        this.userAndTiles = FlowKt.flowOn(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(FlowKt.distinctUntilChanged(FlowKt.transformLatest(stateFlowImplMutableStateFlow2, new CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1(this, null))), new UserTilesAndComponents(-1, emptyList, EmptySet.INSTANCE), new CurrentTilesInteractorImpl$userAndTiles$2(3, null)), coroutineDispatcher2);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new CurrentTilesInteractorImpl$startTileCollection$1(this, null), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$createTile(com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r7, com.android.systemui.qs.pipeline.shared.TileSpec r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r0 = r7.logger
            com.android.systemui.log.LogBuffer r1 = r0.tileListLogBuffer
            boolean r2 = r9 instanceof com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1
            if (r2 == 0) goto L17
            r2 = r9
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1 r2 = (com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1 r2 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1
            r2.<init>(r7, r9)
        L1c:
            java.lang.Object r9 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 2
            r6 = 0
            if (r4 == 0) goto L55
            r8 = 1
            if (r4 == r8) goto L3b
            if (r4 != r5) goto L33
            java.lang.Object r7 = r2.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r7 = (com.android.systemui.qs.pipeline.shared.TileSpec) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6b
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.Object r8 = r2.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = (com.android.systemui.qs.pipeline.shared.TileSpec) r8
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L58
            com.android.systemui.qs.pipeline.data.repository.HsuTilesRepository r9 = r7.hsuTilesRepository
            com.android.systemui.qs.pipeline.data.model.AllowedTiles r9 = r9.allowedTiles
            boolean r9 = r9.isTileAllowed(r8)
            if (r9 != 0) goto L58
            return r6
        L55:
            kotlin.ResultKt.throwOnFailure(r9)
        L58:
            kotlinx.coroutines.CoroutineDispatcher r9 = r7.mainDispatcher
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$tile$1 r4 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$tile$1
            r4.<init>(r7, r8, r6)
            r2.L$0 = r8
            r2.label = r5
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r4, r2)
            if (r9 != r3) goto L6a
            return r3
        L6a:
            r7 = r8
        L6b:
            com.android.systemui.plugins.qs.QSTile r9 = (com.android.systemui.plugins.qs.QSTile) r9
            java.lang.String r8 = "QSTileListLog"
            if (r9 != 0) goto L8b
            com.android.systemui.log.core.LogLevel r9 = com.android.systemui.log.core.LogLevel.VERBOSE
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0 r0 = new com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0
            r2 = 21
            r0.<init>(r2)
            com.android.systemui.log.core.LogMessage r8 = r1.obtain(r8, r9, r0, r6)
            java.lang.String r7 = r7.toString()
            r9 = r8
            com.android.systemui.log.LogMessageImpl r9 = (com.android.systemui.log.LogMessageImpl) r9
            r9.str1 = r7
            r1.commit(r8)
            return r6
        L8b:
            boolean r2 = r9.isAvailable()
            if (r2 != 0) goto L9a
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$TileDestroyedReason r8 = com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger.TileDestroyedReason.NEW_TILE_NOT_AVAILABLE
            r0.logTileDestroyed(r7, r8)
            r9.destroy()
            return r6
        L9a:
            com.android.systemui.log.core.LogLevel r0 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0 r2 = new com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0
            r3 = 16
            r2.<init>(r3)
            com.android.systemui.log.core.LogMessage r8 = r1.obtain(r8, r0, r2, r6)
            java.lang.String r7 = r7.toString()
            r0 = r8
            com.android.systemui.log.LogMessageImpl r0 = (com.android.systemui.log.LogMessageImpl) r0
            r0.str1 = r7
            r1.commit(r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.access$createTile(com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl, com.android.systemui.qs.pipeline.shared.TileSpec, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void addTile(TileSpec tileSpec, int i) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, this.backgroundDispatcher, null, new AnonymousClass1(tileSpec, i, null), 5);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("CurrentTileInteractorImpl:");
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("User: ", this.userId.$$delegate_0.getValue(), printWriter);
        Iterable iterable = (Iterable) this.currentTiles.$$delegate_0.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileModel) it.next()).tile);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof Dumpable) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ((Dumpable) obj2).dump(printWriter, strArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dumpProto(com.android.systemui.dump.nano.SystemUIProtoDump r12) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.dumpProto(com.android.systemui.dump.nano.SystemUIProtoDump):void");
    }

    public final void onCustomTileRemoved(int i, ComponentName componentName) {
        TileLifecycleManager tileLifecycleManagerCreate = this.tileLifecycleManagerFactory.create(new Intent().setComponent(componentName), UserHandle.of(i));
        tileLifecycleManagerCreate.onStopListening();
        tileLifecycleManagerCreate.onTileRemoved();
        this.customTileStatePersister.sharedPreferences.edit().remove(componentName.flattenToString() + ":" + i).apply();
        ((UserFileManagerImpl) ((CustomTileAddedSharedPrefsRepository) this.customTileAddedRepository).userFileManager).getSharedPreferences$1(i, "tiles_prefs").edit().putBoolean(componentName.flattenToString(), false).apply();
        DelayableExecutor delayableExecutor = tileLifecycleManagerCreate.mExecutor;
        TileLifecycleManager$$ExternalSyntheticLambda0 tileLifecycleManager$$ExternalSyntheticLambda0 = new TileLifecycleManager$$ExternalSyntheticLambda0(3);
        tileLifecycleManager$$ExternalSyntheticLambda0.f$0 = tileLifecycleManagerCreate;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(tileLifecycleManager$$ExternalSyntheticLambda0);
    }

    public final void removeTiles(Collection collection) {
        Set set = CollectionsKt.toSet(getCurrentTilesSpecs());
        int iIntValue = ((Number) this.currentUser.getValue()).intValue();
        Set set2 = set;
        Collection collection2 = collection;
        Set setIntersect = CollectionsKt.intersect(set2, collection2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setIntersect) {
            if (obj instanceof TileSpec.CustomTileSpec) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            onCustomTileRemoved(iIntValue, ((TileSpec.CustomTileSpec) obj2).componentName);
        }
        if (CollectionsKt.intersect(set2, collection2).isEmpty()) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(iIntValue, collection, null), 7);
    }

    public final void resetTiles() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C07311(null), 7);
    }

    public final void setTiles(List list) {
        List currentTilesSpecs = getCurrentTilesSpecs();
        int iIntValue = ((Number) this.currentUser.getValue()).intValue();
        if (currentTilesSpecs.equals(list)) {
            return;
        }
        List listMinus = CollectionsKt.minus((Iterable) currentTilesSpecs, (Iterable) list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMinus) {
            if (obj instanceof TileSpec.CustomTileSpec) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            onCustomTileRemoved(iIntValue, ((TileSpec.CustomTileSpec) obj2).componentName);
        }
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C07322(iIntValue, list, null), 7);
    }
}
