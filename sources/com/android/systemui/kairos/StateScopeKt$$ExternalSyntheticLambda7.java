package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        switch (this.$r8$classId) {
            case 0:
                NameData nameData = (NameData) this.f$0;
                Events events = (Events) this.f$1;
                StateScope stateScope = (StateScope) obj;
                String[] strArr = {"forTruncate"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag = NameTaggingDisabled.INSTANCE;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
                }
                return SwitchKt.switchEvents(StateScopeKt.holdState(stateScope, fullNameTag, EventsKt.emptyEvents, events), nameData);
            default:
                return ((DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43) this.f$0).invoke((TransactionScope) obj, this.f$1);
        }
    }
}
