package com.android.systemui.controls.management;

import android.content.Context;
import android.os.UserHandle;
import com.android.settingslib.applications.ServiceListing;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsListingControllerImpl$changeUser$1 implements Runnable {
    public /* synthetic */ Object $newUser;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ControlsListingControllerImpl this$0;

    public /* synthetic */ ControlsListingControllerImpl$changeUser$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (this.this$0.userChangeInProgress.decrementAndGet() == 0) {
                    this.this$0.currentUserId = ((UserHandle) this.$newUser).getIdentifier();
                    Context contextCreateContextAsUser = this.this$0.context.createContextAsUser((UserHandle) this.$newUser, 0);
                    ControlsListingControllerImpl controlsListingControllerImpl = this.this$0;
                    controlsListingControllerImpl.serviceListing = (ServiceListing) controlsListingControllerImpl.serviceListingBuilder.invoke(contextCreateContextAsUser);
                    ControlsListingControllerImpl controlsListingControllerImpl2 = this.this$0;
                    ServiceListing serviceListing = controlsListingControllerImpl2.serviceListing;
                    serviceListing.mCallbacks.add(controlsListingControllerImpl2.serviceListingCallback);
                    this.this$0.serviceListing.setListening(true);
                    this.this$0.serviceListing.reload();
                }
                break;
            default:
                if (this.this$0.userChangeInProgress.get() <= 0) {
                    this.this$0.updateServices((List) this.$newUser);
                    break;
                }
                break;
        }
    }
}
