package com.android.systemui.qs.pipeline.data.repository;

import android.util.SparseArray;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AutoAddSettingRepository {
    public final SparseArray userAutoAddRepositories = new SparseArray();
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass183 userAutoAddRepositoryFactory;

    public AutoAddSettingRepository(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass183 anonymousClass183) {
        this.userAutoAddRepositoryFactory = anonymousClass183;
    }

    public final Object autoAddedTiles(int i, ContinuationImpl continuationImpl) {
        if (!this.userAutoAddRepositories.contains(i)) {
            this.userAutoAddRepositories.put(i, this.userAutoAddRepositoryFactory.create(i));
        }
        return ((UserAutoAddRepository) this.userAutoAddRepositories.get(i)).autoAdded(continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object markTileAdded(int r2, com.android.systemui.qs.pipeline.shared.TileSpec r3, kotlin.coroutines.Continuation r4) {
        /*
            r1 = this;
            android.util.SparseArray r1 = r1.userAutoAddRepositories
            java.lang.Object r1 = r1.get(r2)
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository r1 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            if (r1 == 0) goto L2b
            boolean r0 = r3 instanceof com.android.systemui.qs.pipeline.shared.TileSpec.Invalid
            if (r0 == 0) goto L12
        L10:
            r1 = r2
            goto L26
        L12:
            kotlinx.coroutines.flow.SharedFlowImpl r1 = r1.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$MarkTile r0 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$MarkTile
            r0.<init>()
            r0.tileSpec = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r1 = r1.emit(r0, r4)
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r1 != r3) goto L10
        L26:
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r1 != r3) goto L2b
            return r1
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.AutoAddSettingRepository.markTileAdded(int, com.android.systemui.qs.pipeline.shared.TileSpec, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object unmarkTileAdded(int r2, com.android.systemui.qs.pipeline.shared.TileSpec r3, kotlin.coroutines.Continuation r4) {
        /*
            r1 = this;
            android.util.SparseArray r1 = r1.userAutoAddRepositories
            java.lang.Object r1 = r1.get(r2)
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository r1 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            if (r1 == 0) goto L2b
            boolean r0 = r3 instanceof com.android.systemui.qs.pipeline.shared.TileSpec.Invalid
            if (r0 == 0) goto L12
        L10:
            r1 = r2
            goto L26
        L12:
            kotlinx.coroutines.flow.SharedFlowImpl r1 = r1.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$UnmarkTile r0 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$UnmarkTile
            r0.<init>()
            r0.tileSpec = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r1 = r1.emit(r0, r4)
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r1 != r3) goto L10
        L26:
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r1 != r3) goto L2b
            return r1
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.AutoAddSettingRepository.unmarkTileAdded(int, com.android.systemui.qs.pipeline.shared.TileSpec, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
