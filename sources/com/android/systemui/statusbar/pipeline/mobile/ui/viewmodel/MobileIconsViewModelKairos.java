package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.content.Context;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileIconsViewModelKairos implements KairosActivatable {
    public final /* synthetic */ KairosBuilderImpl $$delegate_0;
    public final State activeSubscriptionId;
    public final AirplaneModeInteractor airplaneModeInteractor;
    public final ConnectivityConstants constants;
    public final Incremental icons;
    public final MobileIconsInteractorKairosImpl interactor;
    public final MobileViewLogger logger;
    public final State subscriptionIds;

    public MobileIconsViewModelKairos(MobileViewLogger mobileViewLogger, VerboseMobileViewLogger verboseMobileViewLogger, MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants, TableLogBufferFactoryImpl tableLogBufferFactoryImpl, Context context) {
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.$$delegate_0 = kairosBuilderImplKairosBuilder;
        this.logger = mobileViewLogger;
        this.interactor = mobileIconsInteractorKairosImpl;
        this.airplaneModeInteractor = airplaneModeInteractor;
        this.constants = connectivityConstants;
        int i = 0;
        this.activeSubscriptionId = StateKt.map(mobileIconsInteractorKairosImpl.activeDataIconInteractor, new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(i));
        int i2 = 1;
        this.subscriptionIds = StateKt.map(mobileIconsInteractorKairosImpl.filteredSubscriptions, new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(i2));
        MobileIconsViewModelKairos$$ExternalSyntheticLambda2 mobileIconsViewModelKairos$$ExternalSyntheticLambda2 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda2(i);
        mobileIconsViewModelKairos$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.icons = kairosBuilderImplKairosBuilder.buildIncremental(mobileIconsViewModelKairos$$ExternalSyntheticLambda2);
        MobileIconsViewModelKairos$$ExternalSyntheticLambda2 mobileIconsViewModelKairos$$ExternalSyntheticLambda22 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda2(i2);
        mobileIconsViewModelKairos$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        kairosBuilderImplKairosBuilder.buildState(mobileIconsViewModelKairos$$ExternalSyntheticLambda22);
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }
}
