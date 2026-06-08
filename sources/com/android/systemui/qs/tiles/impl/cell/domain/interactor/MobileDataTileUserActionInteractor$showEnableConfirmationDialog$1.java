package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import android.content.DialogInterface;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileDataTileUserActionInteractor$showEnableConfirmationDialog$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ MobileDataTileUserActionInteractor this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        MobileConnectionRepository mobileConnectionRepository = (MobileConnectionRepository) this.this$0.mobileConnectionsRepository.getActiveMobileDataRepository().getValue();
        if (mobileConnectionRepository != null) {
            mobileConnectionRepository.setDataEnabled(true);
        }
    }
}
