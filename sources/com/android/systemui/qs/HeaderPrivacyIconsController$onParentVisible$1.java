package com.android.systemui.qs;

import android.content.Context;
import android.view.View;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyChipEvent;
import com.android.systemui.privacy.PrivacyDialog;
import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.PrivacyDialogController$showDialog$1;
import com.android.systemui.privacy.PrivacyDialogControllerV2;
import com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1;
import com.android.systemui.privacy.PrivacyDialogV2;
import com.android.systemui.qs.HeaderPrivacyIconsController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeaderPrivacyIconsController$onParentVisible$1 implements View.OnClickListener {
    public /* synthetic */ HeaderPrivacyIconsController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (((DeviceProvisionedControllerImpl) this.this$0.deviceProvisionedController).deviceProvisioned.get()) {
            this.this$0.uiEventLogger.log(PrivacyChipEvent.ONGOING_INDICATORS_CHIP_CLICK);
            HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
            if (!headerPrivacyIconsController.safetyCenterEnabled) {
                PrivacyDialogController privacyDialogController = headerPrivacyIconsController.privacyDialogController;
                Context context = headerPrivacyIconsController.shadeDialogContextInteractor.getContext();
                PrivacyDialog privacyDialog = privacyDialogController.dialog;
                if (privacyDialog != null) {
                    privacyDialog.dismiss();
                }
                Executor executor = privacyDialogController.backgroundExecutor;
                PrivacyDialogController$showDialog$1 privacyDialogController$showDialog$1 = new PrivacyDialogController$showDialog$1();
                privacyDialogController$showDialog$1.this$0 = privacyDialogController;
                privacyDialogController$showDialog$1.$context = context;
                VarHandle.storeStoreFence();
                executor.execute(privacyDialogController$showDialog$1);
                return;
            }
            if (!((FeatureFlagsClassicDebug) headerPrivacyIconsController.featureFlags).isEnabledInternal(Flags.ENABLE_NEW_PRIVACY_DIALOG)) {
                HeaderPrivacyIconsController headerPrivacyIconsController2 = this.this$0;
                Executor executor2 = headerPrivacyIconsController2.backgroundExecutor;
                HeaderPrivacyIconsController.AnonymousClass1 anonymousClass1 = new HeaderPrivacyIconsController.AnonymousClass1(1);
                anonymousClass1.this$0 = headerPrivacyIconsController2;
                VarHandle.storeStoreFence();
                executor2.execute(anonymousClass1);
                return;
            }
            HeaderPrivacyIconsController headerPrivacyIconsController3 = this.this$0;
            PrivacyDialogControllerV2 privacyDialogControllerV2 = headerPrivacyIconsController3.privacyDialogControllerV2;
            Context context2 = headerPrivacyIconsController3.shadeDialogContextInteractor.getContext();
            OngoingPrivacyChip ongoingPrivacyChip = this.this$0.privacyChip;
            PrivacyDialogV2 privacyDialogV2 = privacyDialogControllerV2.dialog;
            if (privacyDialogV2 != null) {
                privacyDialogV2.dismiss();
            }
            Executor executor3 = privacyDialogControllerV2.backgroundExecutor;
            PrivacyDialogControllerV2$showDialog$1 privacyDialogControllerV2$showDialog$1 = new PrivacyDialogControllerV2$showDialog$1();
            privacyDialogControllerV2$showDialog$1.this$0 = privacyDialogControllerV2;
            privacyDialogControllerV2$showDialog$1.$context = context2;
            privacyDialogControllerV2$showDialog$1.$privacyChip = ongoingPrivacyChip;
            VarHandle.storeStoreFence();
            executor3.execute(privacyDialogControllerV2$showDialog$1);
        }
    }
}
