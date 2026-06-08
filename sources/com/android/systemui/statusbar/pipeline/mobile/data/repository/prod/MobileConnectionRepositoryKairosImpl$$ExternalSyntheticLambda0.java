package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.IntentFilter;
import com.android.systemui.accessibility.keygesture.domain.KeyGestureDialogInteractor$$ExternalSyntheticLambda0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.f$0;
                MobileInputLogger mobileInputLogger = (MobileInputLogger) this.f$1;
                return BuildScopeKt.coalescingEvents((BuildScope) obj, TaggingKt.toNameData(TaggingKt.nameTag("BuildScope.coalescingEvents"), "BuildScope.coalescingEvents"), new TelephonyCallbackState(), MobileConnectionRepositoryKairosImpl$callbackEvents$1$1.INSTANCE, new MobileConnectionRepositoryKairosImpl$callbackEvents$1$2(mobileConnectionRepositoryKairosImpl, mobileInputLogger, null));
            default:
                BroadcastDispatcher broadcastDispatcher = (BroadcastDispatcher) this.f$1;
                MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl2 = this.f$0;
                Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.telephony.action.SUBSCRIPTION_CARRIER_IDENTITY_CHANGED"), null, new KeyGestureDialogInteractor$$ExternalSyntheticLambda0(), 14);
                MobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$filter$1 mobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$filter$1 = new MobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$filter$1();
                mobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$filter$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
                mobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$filter$1.this$0 = mobileConnectionRepositoryKairosImpl2;
                VarHandle.storeStoreFence();
                MobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$map$1 mobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$map$1 = new MobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$map$1();
                mobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$map$1.$this_unsafeTransform$inlined = mobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$filter$1;
                VarHandle.storeStoreFence();
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(mobileConnectionRepositoryKairosImpl$carrierId$lambda$44$$inlined$map$1, Integer.valueOf(mobileConnectionRepositoryKairosImpl2.telephonyManager.getSimCarrierId()), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.carrierId"));
        }
    }
}
