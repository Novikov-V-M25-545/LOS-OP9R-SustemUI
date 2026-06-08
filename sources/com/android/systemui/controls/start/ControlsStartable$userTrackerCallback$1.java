package com.android.systemui.controls.start;

import android.app.backup.BackupManager;
import android.content.Context;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.controls.controller.AuxiliaryPersistenceWrapper;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.ControlsFavoritePersistenceWrapper;
import com.android.systemui.controls.controller.UserStructure;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.management.ControlsListingControllerImpl$changeUser$1;
import com.android.systemui.settings.UserTracker;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsStartable$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ ControlsStartable this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        ControlsStartable controlsStartable = this.this$0;
        ControlsController controlsController = (ControlsController) controlsStartable.controlsComponent.controlsController.get();
        UserHandle userHandleOf = UserHandle.of(i);
        ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) controlsController;
        controlsControllerImpl.userChanging = true;
        if (Intrinsics.areEqual(controlsControllerImpl.currentUser, userHandleOf)) {
            controlsControllerImpl.userChanging = false;
        } else {
            Log.d("ControlsControllerImpl", "Changing to user: " + userHandleOf);
            controlsControllerImpl.currentUser = userHandleOf;
            UserStructure userStructure = new UserStructure(controlsControllerImpl.context, userHandleOf, controlsControllerImpl.userFileManager);
            controlsControllerImpl.userStructure = userStructure;
            ControlsFavoritePersistenceWrapper controlsFavoritePersistenceWrapper = controlsControllerImpl.persistenceWrapper;
            File file = userStructure.file;
            BackupManager backupManager = new BackupManager(controlsControllerImpl.userStructure.userContext);
            controlsFavoritePersistenceWrapper.file = file;
            controlsFavoritePersistenceWrapper.backupManager = backupManager;
            AuxiliaryPersistenceWrapper auxiliaryPersistenceWrapper = controlsControllerImpl.auxiliaryPersistenceWrapper;
            File file2 = controlsControllerImpl.userStructure.auxiliaryFile;
            ControlsFavoritePersistenceWrapper controlsFavoritePersistenceWrapper2 = auxiliaryPersistenceWrapper.persistenceWrapper;
            controlsFavoritePersistenceWrapper2.file = file2;
            controlsFavoritePersistenceWrapper2.backupManager = null;
            auxiliaryPersistenceWrapper.initialize();
            controlsControllerImpl.resetFavorites();
            ControlsBindingControllerImpl controlsBindingControllerImpl = controlsControllerImpl.bindingController;
            if (!Intrinsics.areEqual(userHandleOf, controlsBindingControllerImpl.currentUser)) {
                controlsBindingControllerImpl.unbind();
                controlsBindingControllerImpl.currentUser = userHandleOf;
            }
            ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) controlsControllerImpl.listingController;
            controlsListingControllerImpl.userChangeInProgress.incrementAndGet();
            controlsListingControllerImpl.serviceListing.setListening(false);
            Executor executor = controlsListingControllerImpl.backgroundExecutor;
            ControlsListingControllerImpl$changeUser$1 controlsListingControllerImpl$changeUser$1 = new ControlsListingControllerImpl$changeUser$1(0);
            controlsListingControllerImpl$changeUser$1.this$0 = controlsListingControllerImpl;
            controlsListingControllerImpl$changeUser$1.$newUser = userHandleOf;
            VarHandle.storeStoreFence();
            executor.execute(controlsListingControllerImpl$changeUser$1);
            controlsControllerImpl.userChanging = false;
        }
        ControlsStartable.access$startForUser(controlsStartable);
    }
}
