package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileSpecSettingsRepository {
    public final BufferedChannel _tilesUpgradePath;
    public final CoroutineScope applicationScope;
    public final QSPipelineLogger logger;
    public final Resources resources;
    public final RetailModeSettingsRepository retailModeRepository;
    public final Lazy retailModeTiles$delegate;
    public final MutexImpl sparseArrayMutex;
    public final BufferedChannel tilesUpgradePath;
    public final SparseArray userTileRepositories;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass41 userTileSpecRepositoryFactory;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.addTile(0, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07191 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07191(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.getTileRepositoryForUser(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07201 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07201(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.maybeGetTileRepositoryForUser(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07211 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C07211(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.prependDefault(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C07221(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.reconcileRestore(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07231 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07231(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.removeTiles(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07241 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C07241(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.resetToDefault(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07251 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07251(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.setTiles(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07261 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C07261(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TileSpecSettingsRepository.this.tilesSpecs(0, this);
        }
    }

    public TileSpecSettingsRepository(Resources resources, QSPipelineLogger qSPipelineLogger, RetailModeSettingsRepository retailModeSettingsRepository, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass41 anonymousClass41, CoroutineScope coroutineScope) {
        this.resources = resources;
        this.logger = qSPipelineLogger;
        this.retailModeRepository = retailModeSettingsRepository;
        this.userTileSpecRepositoryFactory = anonymousClass41;
        this.applicationScope = coroutineScope;
        TileSpecSettingsRepository$$ExternalSyntheticLambda0 tileSpecSettingsRepository$$ExternalSyntheticLambda0 = new TileSpecSettingsRepository$$ExternalSyntheticLambda0();
        tileSpecSettingsRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.retailModeTiles$delegate = LazyKt__LazyJVMKt.lazy(tileSpecSettingsRepository$$ExternalSyntheticLambda0);
        BufferedChannel bufferedChannelChannel$default = ChannelKt.Channel$default(5, 6, null);
        this._tilesUpgradePath = bufferedChannelChannel$default;
        this.tilesUpgradePath = bufferedChannelChannel$default;
        this.sparseArrayMutex = MutexKt.Mutex(false);
        this.userTileRepositories = new SparseArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object addTile(int r7, com.android.systemui.qs.pipeline.shared.TileSpec r8, int r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$addTile$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L45
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r6 = (com.android.systemui.qs.pipeline.shared.TileSpec) r6
            kotlin.ResultKt.throwOnFailure(r10)
            return r5
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            int r9 = r0.I$1
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$0
            r8 = r6
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = (com.android.systemui.qs.pipeline.shared.TileSpec) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L65
        L45:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository r10 = r6.retailModeRepository
            boolean r10 = r10.getInRetailMode()
            if (r10 == 0) goto L51
            goto L8f
        L51:
            boolean r10 = r8 instanceof com.android.systemui.qs.pipeline.shared.TileSpec.Invalid
            if (r10 == 0) goto L56
            return r5
        L56:
            r0.L$0 = r8
            r0.I$0 = r7
            r0.I$1 = r9
            r0.label = r4
            java.lang.Object r10 = r6.maybeGetTileRepositoryForUser(r7, r0)
            if (r10 != r1) goto L65
            goto L8e
        L65:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r10 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r10
            if (r10 == 0) goto L8f
            r6 = 0
            r0.L$0 = r6
            r0.I$0 = r7
            r0.I$1 = r9
            r0.label = r3
            boolean r6 = r8 instanceof com.android.systemui.qs.pipeline.shared.TileSpec.Invalid
            if (r6 == 0) goto L78
        L76:
            r6 = r5
            goto L8c
        L78:
            kotlinx.coroutines.flow.SharedFlowImpl r6 = r10.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$AddTile r7 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$AddTile
            r7.<init>()
            r7.tileSpec = r8
            r7.position = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L76
        L8c:
            if (r6 != r1) goto L8f
        L8e:
            return r1
        L8f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.addTile(int, com.android.systemui.qs.pipeline.shared.TileSpec, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (r6.lock(r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c4, code lost:
    
        if (r6.lock(r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getTileRepositoryForUser(int r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.getTileRepositoryForUser(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object maybeGetTileRepositoryForUser(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07201
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07201) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$maybeGetTileRepositoryForUser$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r5 = r0.I$0
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.MutexImpl r6 = r4.sparseArrayMutex
            r0.L$0 = r6
            r0.I$0 = r5
            r2 = 0
            r0.I$1 = r2
            r0.label = r3
            java.lang.Object r0 = r6.lock(r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = r6
        L4b:
            r6 = 0
            android.util.SparseArray r4 = r4.userTileRepositories     // Catch: java.lang.Throwable -> L58
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L58
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r4 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r4     // Catch: java.lang.Throwable -> L58
            r0.unlock(r6)
            return r4
        L58:
            r4 = move-exception
            r0.unlock(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.maybeGetTileRepositoryForUser(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object prependDefault(int r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07211
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07211) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$prependDefault$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            return r5
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            int r7 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository r8 = r6.retailModeRepository
            boolean r8 = r8.getInRetailMode()
            if (r8 == 0) goto L46
            goto L74
        L46:
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r8 = r6.maybeGetTileRepositoryForUser(r7, r0)
            if (r8 != r1) goto L51
            goto L73
        L51:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r8 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r8
            if (r8 == 0) goto L74
            r0.I$0 = r7
            r0.label = r3
            kotlinx.coroutines.flow.SharedFlowImpl r6 = r8.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$PrependDefault r7 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$PrependDefault
            java.util.List r8 = r8.getDefaultTiles()
            r7.<init>()
            r7.defaultTiles = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L70
            goto L71
        L70:
            r6 = r5
        L71:
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.prependDefault(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object reconcileRestore(com.android.systemui.qs.pipeline.data.model.RestoreData r7, java.util.Set r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07221
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07221) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$reconcileRestore$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            java.util.Set r6 = (java.util.Set) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.qs.pipeline.data.model.RestoreData r6 = (com.android.systemui.qs.pipeline.data.model.RestoreData) r6
            kotlin.ResultKt.throwOnFailure(r9)
            return r5
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$1
            r8 = r6
            java.util.Set r8 = (java.util.Set) r8
            java.lang.Object r6 = r0.L$0
            r7 = r6
            com.android.systemui.qs.pipeline.data.model.RestoreData r7 = (com.android.systemui.qs.pipeline.data.model.RestoreData) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5c
        L4a:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = r7.userId
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r9 = r6.maybeGetTileRepositoryForUser(r9, r0)
            if (r9 != r1) goto L5c
            goto L7f
        L5c:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r9 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r9
            if (r9 == 0) goto L80
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            kotlinx.coroutines.flow.SharedFlowImpl r6 = r9.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$RestoreTiles r9 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$RestoreTiles
            r9.<init>()
            r9.restoreData = r7
            r9.currentAutoAdded = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = r6.emit(r9, r0)
            if (r6 != r1) goto L7c
            goto L7d
        L7c:
            r6 = r5
        L7d:
            if (r6 != r1) goto L80
        L7f:
            return r1
        L80:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.reconcileRestore(com.android.systemui.qs.pipeline.data.model.RestoreData, java.util.Set, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeTiles(int r7, java.util.Collection r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07231
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07231) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$removeTiles$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.util.Collection r6 = (java.util.Collection) r6
            kotlin.ResultKt.throwOnFailure(r9)
            return r5
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$0
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5c
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository r9 = r6.retailModeRepository
            boolean r9 = r9.getInRetailMode()
            if (r9 == 0) goto L4f
            goto L7e
        L4f:
            r0.L$0 = r8
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r9 = r6.maybeGetTileRepositoryForUser(r7, r0)
            if (r9 != r1) goto L5c
            goto L7d
        L5c:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r9 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r9
            if (r9 == 0) goto L7e
            r6 = 0
            r0.L$0 = r6
            r0.I$0 = r7
            r0.label = r3
            kotlinx.coroutines.flow.SharedFlowImpl r6 = r9.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$RemoveTiles r7 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$RemoveTiles
            r7.<init>()
            r7.tileSpecs = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L7a
            goto L7b
        L7a:
            r6 = r5
        L7b:
            if (r6 != r1) goto L7e
        L7d:
            return r1
        L7e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.removeTiles(int, java.util.Collection, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object resetToDefault(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07241
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07241) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$resetToDefault$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.maybeGetTileRepositoryForUser(r6, r0)
            if (r7 != r1) goto L46
            goto L54
        L46:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r7 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r7
            if (r7 == 0) goto L5b
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.resetToDefault(r0)
            if (r7 != r1) goto L55
        L54:
            return r1
        L55:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L5a
            goto L5b
        L5a:
            return r7
        L5b:
            kotlin.collections.EmptyList r5 = kotlin.collections.EmptyList.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.resetToDefault(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object setTiles(int r7, java.util.List r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07251
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07251) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$setTiles$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r9)
            return r5
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$0
            r8 = r6
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5c
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository r9 = r6.retailModeRepository
            boolean r9 = r9.getInRetailMode()
            if (r9 == 0) goto L4f
            goto L7e
        L4f:
            r0.L$0 = r8
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r9 = r6.maybeGetTileRepositoryForUser(r7, r0)
            if (r9 != r1) goto L5c
            goto L7d
        L5c:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r9 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r9
            if (r9 == 0) goto L7e
            r6 = 0
            r0.L$0 = r6
            r0.I$0 = r7
            r0.label = r3
            kotlinx.coroutines.flow.SharedFlowImpl r6 = r9.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$ChangeTiles r7 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$ChangeTiles
            r7.<init>()
            r7.newTiles = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L7a
            goto L7b
        L7a:
            r6 = r5
        L7b:
            if (r6 != r1) goto L7e
        L7d:
            return r1
        L7e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.setTiles(int, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r7 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object tilesSpecs(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07261
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1 r0 = (com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.C07261) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L53
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.getTileRepositoryForUser(r6, r0)
            if (r7 != r1) goto L46
            goto L52
        L46:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r7 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r7
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.tiles(r0)
            if (r7 != r1) goto L53
        L52:
            return r1
        L53:
            kotlinx.coroutines.flow.Flow r7 = (kotlinx.coroutines.flow.Flow) r7
            com.android.systemui.retail.data.repository.impl.RetailModeSettingsRepository r6 = r5.retailModeRepository
            kotlinx.coroutines.flow.ReadonlyStateFlow r6 = r6.retailMode
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$$inlined$flatMapLatest$1 r0 = new com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$tilesSpecs$$inlined$flatMapLatest$1
            r1 = 0
            r0.<init>(r1, r5, r7)
            kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest r5 = kotlinx.coroutines.flow.FlowKt.transformLatest(r6, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.tilesSpecs(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
