package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullMobileConnectionRepositoryKairos f$0;

    public /* synthetic */ FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(6);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44.f$0 = fullMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                boolean z = TaggingKt.TaggingEnabled;
                PartialNameTag partialNameTagM2300boximpl = PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44);
                StateInit stateInit = fullMobileConnectionRepositoryKairos.isCarrierMerged;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, partialNameTagM2300boximpl, stateInit, fullMobileConnectionRepositoryKairos.tableLogBuffer, "", "isCarrierMerged");
                StateInit stateInitCombine = CombineKt.combine(stateInit, fullMobileConnectionRepositoryKairos.activeRepo, new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda51());
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(7);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442.f$0 = fullMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                PartialNameTag partialNameTagM2300boximpl2 = PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442);
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53(0);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53.f$0 = fullMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                ((BuildScopeImpl) buildScope).observe(stateInitCombine, EmptyCoroutineContext.INSTANCE, partialNameTagM2300boximpl2, fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53);
                return Unit.INSTANCE;
            default:
                StateInit stateInit2 = fullMobileConnectionRepositoryKairos.isCarrierMerged;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda443 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(17);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda443.f$0 = fullMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                boolean z2 = TaggingKt.TaggingEnabled;
                PartialNameTag partialNameTagM2300boximpl3 = PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda443);
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda532 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53(1);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda532.f$0 = fullMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
                buildScopeImpl.getClass();
                return BuildScopeKt.mapLatestBuild(buildScopeImpl, TaggingKt.toNameData(partialNameTagM2300boximpl3, "State.mapLatestBuild"), stateInit2, fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda532);
        }
    }
}
