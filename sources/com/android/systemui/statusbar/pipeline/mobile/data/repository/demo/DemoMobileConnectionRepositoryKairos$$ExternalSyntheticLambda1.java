package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateInit f$0;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$1;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                StateInit stateInit = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(11);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                boolean z = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31), stateInit, demoMobileConnectionRepositoryKairos.tableLogBuffer, "", "isInService");
                break;
            case 1:
                StateInit stateInit2 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos2 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(12);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312.f$0 = demoMobileConnectionRepositoryKairos2;
                VarHandle.storeStoreFence();
                boolean z2 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312), stateInit2, demoMobileConnectionRepositoryKairos2.tableLogBuffer, "");
                break;
            case 2:
                StateInit stateInit3 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos3 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(3);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313.f$0 = demoMobileConnectionRepositoryKairos3;
                VarHandle.storeStoreFence();
                boolean z3 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313), stateInit3, demoMobileConnectionRepositoryKairos3.tableLogBuffer, "", "carrierNetworkChangeActive");
                break;
            case 3:
                StateInit stateInit4 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos4 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(14);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314.f$0 = demoMobileConnectionRepositoryKairos4;
                VarHandle.storeStoreFence();
                boolean z4 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314), stateInit4, demoMobileConnectionRepositoryKairos4.tableLogBuffer, "", "carrierId");
                break;
            case 4:
                StateInit stateInit5 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos5 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda315 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(15);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda315.f$0 = demoMobileConnectionRepositoryKairos5;
                VarHandle.storeStoreFence();
                boolean z5 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda315), stateInit5, demoMobileConnectionRepositoryKairos5.tableLogBuffer, "", "roaming");
                break;
            case 5:
                StateInit stateInit6 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos6 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda316 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(17);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda316.f$0 = demoMobileConnectionRepositoryKairos6;
                VarHandle.storeStoreFence();
                boolean z6 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logStringDiffsForTable$default((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda316), stateInit6, demoMobileConnectionRepositoryKairos6.tableLogBuffer);
                break;
            case 6:
                StateInit stateInit7 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos7 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda317 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(16);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda317.f$0 = demoMobileConnectionRepositoryKairos7;
                VarHandle.storeStoreFence();
                boolean z7 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda317), stateInit7, demoMobileConnectionRepositoryKairos7.tableLogBuffer, "", "cdmaLevel");
                break;
            case 7:
                StateInit stateInit8 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos8 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda318 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(13);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda318.f$0 = demoMobileConnectionRepositoryKairos8;
                VarHandle.storeStoreFence();
                boolean z8 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda318), stateInit8, demoMobileConnectionRepositoryKairos8.tableLogBuffer, "", "primaryLevel");
                break;
            default:
                StateInit stateInit9 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos9 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda319 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(7);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda319.f$0 = demoMobileConnectionRepositoryKairos9;
                VarHandle.storeStoreFence();
                boolean z9 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda319), stateInit9, demoMobileConnectionRepositoryKairos9.tableLogBuffer, "", "satelliteLevel");
                break;
        }
        return unit;
    }
}
