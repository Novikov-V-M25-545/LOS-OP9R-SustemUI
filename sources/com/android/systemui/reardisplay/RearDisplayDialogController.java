package com.android.systemui.reardisplay;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.devicestate.DeviceStateManagerGlobal;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RearDisplayDialogController implements CoreStartable, ConfigurationController.ConfigurationListener, CommandQueue.Callbacks {
    public final CommandQueue mCommandQueue;
    public final DeviceStateManager mDeviceStateManager;
    public final DeviceStateManagerCallback mDeviceStateManagerCallback;
    public DeviceStateManagerGlobal mDeviceStateManagerGlobal;
    public LinearLayout mDialogViewContainer;
    public final Executor mExecutor;
    public List mFoldedStates;
    public final LayoutInflater mLayoutInflater;
    public SystemUIDialog mRearDisplayEducationDialog;
    public boolean mServiceNotified = false;
    public boolean mStartedFolded;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceStateManagerCallback implements DeviceStateManager.DeviceStateCallback {
        public /* synthetic */ RearDisplayDialogController this$0;

        public final void onDeviceStateChanged(DeviceState deviceState) {
            if (this.this$0.mStartedFolded && !deviceState.hasProperty(1)) {
                this.this$0.mRearDisplayEducationDialog.dismiss();
                this.this$0.closeOverlayAndNotifyService(false);
            } else {
                if (this.this$0.mStartedFolded || !deviceState.hasProperty(1)) {
                    return;
                }
                this.this$0.mRearDisplayEducationDialog.dismiss();
                this.this$0.closeOverlayAndNotifyService(true);
            }
        }
    }

    public RearDisplayDialogController(CommandQueue commandQueue, Executor executor, Resources resources, LayoutInflater layoutInflater, SystemUIDialog.Factory factory, DeviceStateManager deviceStateManager) {
        DeviceStateManagerCallback deviceStateManagerCallback = new DeviceStateManagerCallback();
        deviceStateManagerCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceStateManagerCallback = deviceStateManagerCallback;
        this.mCommandQueue = commandQueue;
        this.mExecutor = executor;
        this.mLayoutInflater = layoutInflater;
        this.mSystemUIDialogFactory = factory;
        this.mDeviceStateManager = deviceStateManager;
    }

    public final void closeOverlayAndNotifyService(boolean z) {
        this.mServiceNotified = true;
        this.mDeviceStateManagerGlobal.unregisterDeviceStateCallback(this.mDeviceStateManagerCallback);
        this.mDeviceStateManagerGlobal.onStateRequestOverlayDismissed(z);
        this.mDialogViewContainer = null;
    }

    public final View createDialogView(Context context) {
        LayoutInflater layoutInflaterCloneInContext = this.mLayoutInflater.cloneInContext(context);
        View viewInflate = this.mStartedFolded ? layoutInflaterCloneInContext.inflate(R.layout.activity_rear_display_education, (ViewGroup) null) : layoutInflaterCloneInContext.inflate(R.layout.activity_rear_display_education_opened, (ViewGroup) null);
        ((LottieAnimationView) viewInflate.findViewById(R.id.rear_display_folded_animation)).setRepeatCount(-1);
        return viewInflate;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        SystemUIDialog systemUIDialog = this.mRearDisplayEducationDialog;
        if (systemUIDialog == null || !systemUIDialog.isShowing() || this.mDialogViewContainer == null) {
            return;
        }
        View viewCreateDialogView = createDialogView(this.mRearDisplayEducationDialog.getContext());
        this.mDialogViewContainer.removeAllViews();
        this.mDialogViewContainer.addView(viewCreateDialogView);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showRearDisplayDialog(int i) {
        boolean z;
        this.mRearDisplayEducationDialog = this.mSystemUIDialogFactory.create();
        if (this.mFoldedStates == null) {
            this.mFoldedStates = new ArrayList();
            List supportedDeviceStates = this.mDeviceStateManager.getSupportedDeviceStates();
            for (int i2 = 0; i2 < supportedDeviceStates.size(); i2++) {
                DeviceState deviceState = (DeviceState) supportedDeviceStates.get(i2);
                if (deviceState.hasProperty(11)) {
                    this.mFoldedStates.add(Integer.valueOf(deviceState.getIdentifier()));
                }
            }
        }
        int i3 = 0;
        while (true) {
            if (i3 >= ((ArrayList) this.mFoldedStates).size()) {
                z = false;
                break;
            } else {
                if (((Integer) ((ArrayList) this.mFoldedStates).get(i3)).intValue() == i) {
                    z = true;
                    break;
                }
                i3++;
            }
        }
        this.mStartedFolded = z;
        DeviceStateManagerGlobal deviceStateManagerGlobal = DeviceStateManagerGlobal.getInstance();
        this.mDeviceStateManagerGlobal = deviceStateManagerGlobal;
        deviceStateManagerGlobal.registerDeviceStateCallback(this.mDeviceStateManagerCallback, this.mExecutor);
        this.mServiceNotified = false;
        Context context = this.mRearDisplayEducationDialog.getContext();
        View viewCreateDialogView = createDialogView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        this.mDialogViewContainer = linearLayout;
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.mDialogViewContainer.setOrientation(1);
        this.mDialogViewContainer.addView(viewCreateDialogView);
        this.mRearDisplayEducationDialog.setView(this.mDialogViewContainer);
        if (!this.mStartedFolded) {
            SystemUIDialog systemUIDialog = this.mRearDisplayEducationDialog;
            RearDisplayDialogController$$ExternalSyntheticLambda0 rearDisplayDialogController$$ExternalSyntheticLambda0 = new RearDisplayDialogController$$ExternalSyntheticLambda0(0);
            rearDisplayDialogController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            systemUIDialog.setButton(-1, R.string.rear_display_bottom_sheet_confirm, rearDisplayDialogController$$ExternalSyntheticLambda0, true);
        }
        SystemUIDialog systemUIDialog2 = this.mRearDisplayEducationDialog;
        RearDisplayDialogController$$ExternalSyntheticLambda0 rearDisplayDialogController$$ExternalSyntheticLambda02 = new RearDisplayDialogController$$ExternalSyntheticLambda0(1);
        rearDisplayDialogController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog2.setNegativeButton(R.string.rear_display_bottom_sheet_cancel, rearDisplayDialogController$$ExternalSyntheticLambda02, true);
        SystemUIDialog systemUIDialog3 = this.mRearDisplayEducationDialog;
        RearDisplayDialogController$$ExternalSyntheticLambda2 rearDisplayDialogController$$ExternalSyntheticLambda2 = new RearDisplayDialogController$$ExternalSyntheticLambda2();
        rearDisplayDialogController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog3.setOnDismissListener(rearDisplayDialogController$$ExternalSyntheticLambda2);
        this.mRearDisplayEducationDialog.show();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
    }
}
