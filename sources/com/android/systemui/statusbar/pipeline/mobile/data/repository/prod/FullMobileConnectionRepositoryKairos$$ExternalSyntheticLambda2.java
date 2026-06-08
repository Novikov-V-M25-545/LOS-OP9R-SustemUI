package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.app.viewcapture.data.ViewNode;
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
public final /* synthetic */ class FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateInit f$0;
    public /* synthetic */ FullMobileConnectionRepositoryKairos f$1;

    public /* synthetic */ FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                StateInit stateInit = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(10);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44.f$0 = fullMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                boolean z = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44), stateInit, fullMobileConnectionRepositoryKairos.tableLogBuffer, "", "isInService");
                break;
            case 1:
                StateInit stateInit2 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos2 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(8);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442.f$0 = fullMobileConnectionRepositoryKairos2;
                VarHandle.storeStoreFence();
                boolean z2 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442), stateInit2, fullMobileConnectionRepositoryKairos2.tableLogBuffer, "", "primaryLevel");
                break;
            case 2:
                StateInit stateInit3 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos3 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda443 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(13);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda443.f$0 = fullMobileConnectionRepositoryKairos3;
                VarHandle.storeStoreFence();
                boolean z3 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda443), stateInit3, fullMobileConnectionRepositoryKairos3.tableLogBuffer, "", "satelliteLevel");
                break;
            case 3:
                StateInit stateInit4 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos4 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda444 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(3);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda444.f$0 = fullMobileConnectionRepositoryKairos4;
                VarHandle.storeStoreFence();
                boolean z4 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda444), stateInit4, fullMobileConnectionRepositoryKairos4.tableLogBuffer, "");
                break;
            case 4:
                StateInit stateInit5 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos5 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda445 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(1);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda445.f$0 = fullMobileConnectionRepositoryKairos5;
                VarHandle.storeStoreFence();
                boolean z5 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda445), stateInit5, fullMobileConnectionRepositoryKairos5.tableLogBuffer, "");
                break;
            case 5:
                StateInit stateInit6 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos6 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda446 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(9);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda446.f$0 = fullMobileConnectionRepositoryKairos6;
                VarHandle.storeStoreFence();
                boolean z6 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda446), stateInit6, fullMobileConnectionRepositoryKairos6.tableLogBuffer, "", "carrierNetworkChangeActive");
                break;
            case 6:
                StateInit stateInit7 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos7 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda447 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(11);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda447.f$0 = fullMobileConnectionRepositoryKairos7;
                VarHandle.storeStoreFence();
                boolean z7 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda447), stateInit7, fullMobileConnectionRepositoryKairos7.tableLogBuffer, "");
                break;
            case 7:
                StateInit stateInit8 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos8 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda448 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(14);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda448.f$0 = fullMobileConnectionRepositoryKairos8;
                VarHandle.storeStoreFence();
                boolean z8 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda448), stateInit8, fullMobileConnectionRepositoryKairos8.tableLogBuffer, "", "dataEnabled");
                break;
            case 8:
                StateInit stateInit9 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos9 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda449 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(15);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda449.f$0 = fullMobileConnectionRepositoryKairos9;
                VarHandle.storeStoreFence();
                boolean z9 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda449), stateInit9, fullMobileConnectionRepositoryKairos9.tableLogBuffer, "", "inflate");
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                StateInit stateInit10 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos10 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4410 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(18);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4410.f$0 = fullMobileConnectionRepositoryKairos10;
                VarHandle.storeStoreFence();
                boolean z10 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4410), stateInit10, fullMobileConnectionRepositoryKairos10.tableLogBuffer, "", "allowSlice");
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                StateInit stateInit11 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos11 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4411 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(19);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4411.f$0 = fullMobileConnectionRepositoryKairos11;
                VarHandle.storeStoreFence();
                boolean z11 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4411), stateInit11, fullMobileConnectionRepositoryKairos11.tableLogBuffer, "intent");
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                StateInit stateInit12 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos12 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4412 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(12);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4412.f$0 = fullMobileConnectionRepositoryKairos12;
                VarHandle.storeStoreFence();
                boolean z12 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4412), stateInit12, fullMobileConnectionRepositoryKairos12.tableLogBuffer, "sub");
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                StateInit stateInit13 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos13 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4413 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(20);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4413.f$0 = fullMobileConnectionRepositoryKairos13;
                VarHandle.storeStoreFence();
                boolean z13 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4413), stateInit13, fullMobileConnectionRepositoryKairos13.tableLogBuffer, "", "emergencyOnly");
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                StateInit stateInit14 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos14 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4414 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(5);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4414.f$0 = fullMobileConnectionRepositoryKairos14;
                VarHandle.storeStoreFence();
                boolean z14 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4414), stateInit14, fullMobileConnectionRepositoryKairos14.tableLogBuffer, "", "roaming");
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                StateInit stateInit15 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos15 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4415 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(0);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4415.f$0 = fullMobileConnectionRepositoryKairos15;
                VarHandle.storeStoreFence();
                boolean z15 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logStringDiffsForTable$default((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4415), stateInit15, fullMobileConnectionRepositoryKairos15.tableLogBuffer);
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                StateInit stateInit16 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos16 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4416 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(2);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4416.f$0 = fullMobileConnectionRepositoryKairos16;
                VarHandle.storeStoreFence();
                boolean z16 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4416), stateInit16, fullMobileConnectionRepositoryKairos16.tableLogBuffer, "", "isNtn");
                break;
            case 16:
                StateInit stateInit17 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos17 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4417 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(4);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4417.f$0 = fullMobileConnectionRepositoryKairos17;
                VarHandle.storeStoreFence();
                boolean z17 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4417), stateInit17, fullMobileConnectionRepositoryKairos17.tableLogBuffer, "", "isGsm");
                break;
            default:
                StateInit stateInit18 = this.f$0;
                FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos18 = this.f$1;
                FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4418 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(16);
                fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4418.f$0 = fullMobileConnectionRepositoryKairos18;
                VarHandle.storeStoreFence();
                boolean z18 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda4418), stateInit18, fullMobileConnectionRepositoryKairos18.tableLogBuffer, "", "cdmaLevel");
                break;
        }
        return unit;
    }
}
