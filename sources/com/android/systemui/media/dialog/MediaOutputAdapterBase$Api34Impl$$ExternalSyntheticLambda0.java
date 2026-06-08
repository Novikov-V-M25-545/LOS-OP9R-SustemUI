package com.android.systemui.media.dialog;

import android.view.View;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaOutputAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ MediaDevice f$1;

    public /* synthetic */ MediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((MediaSwitchingController) this.f$0).tryToLaunchInAppRoutingIntent(view, this.f$1.getId());
                break;
            case 1:
                ((MediaOutputAdapter.MediaDeviceViewHolder) this.f$0).onItemClick(this.f$1);
                break;
            case 2:
                ((MediaOutputAdapter.MediaDeviceViewHolder) this.f$0).onItemClick(this.f$1);
                break;
            case 3:
                ((MediaOutputAdapter.MediaDeviceViewHolder) this.f$0).onItemClick(this.f$1);
                break;
            default:
                ((MediaOutputAdapter.MediaDeviceViewHolder) this.f$0).onItemClick(this.f$1);
                break;
        }
    }
}
