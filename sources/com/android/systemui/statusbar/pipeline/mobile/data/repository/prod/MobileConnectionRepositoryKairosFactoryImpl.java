package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepositoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionRepositoryKairosFactoryImpl {
    public final CarrierConfigRepositoryImpl carrierConfigRepo;
    public final MobileConnectionsRepositoryKairosImpl connectionsRepo;
    public final NetworkNameModel.Default defaultNetworkName;
    public final TableLogBufferFactoryImpl logFactory;
    public final CarrierMergedConnectionRepositoryKairos.Factory mergedRepoFactory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass23 mobileRepoFactory;
    public final String networkNameSeparator;
    public final TelephonyManager telephonyManager;

    public MobileConnectionRepositoryKairosFactoryImpl(Context context, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, TableLogBufferFactoryImpl tableLogBufferFactoryImpl, CarrierConfigRepositoryImpl carrierConfigRepositoryImpl, TelephonyManager telephonyManager, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass23 anonymousClass23, CarrierMergedConnectionRepositoryKairos.Factory factory) {
        this.connectionsRepo = mobileConnectionsRepositoryKairosImpl;
        this.logFactory = tableLogBufferFactoryImpl;
        this.carrierConfigRepo = carrierConfigRepositoryImpl;
        this.telephonyManager = telephonyManager;
        this.mobileRepoFactory = anonymousClass23;
        this.mergedRepoFactory = factory;
        this.networkNameSeparator = context.getString(R.string.status_bar_network_name_separator);
        this.defaultNetworkName = new NetworkNameModel.Default(context.getString(android.R.string.lockscreen_glogin_password_hint));
    }
}
