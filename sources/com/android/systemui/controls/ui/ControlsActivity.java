package com.android.systemui.controls.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.service.dreams.IDreamManager;
import android.util.Log;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.management.ControlsAnimations;
import com.android.systemui.controls.management.ControlsAnimations$observerForAnimations$1;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.management.ControlsManagementActivity;
import com.android.systemui.controls.management.ControlsManagementActivityKt;
import com.android.systemui.controls.settings.ControlsSettingsDialogManager;
import com.android.systemui.controls.settings.ControlsSettingsDialogManagerImpl;
import com.android.systemui.controls.settings.ControlsSettingsDialogManagerImpl$maybeShowDialog$1;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.R;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ControlsActivity extends ComponentActivity implements ControlsManagementActivity {
    public final BroadcastDispatcher broadcastDispatcher;
    public ControlsActivity$initBroadcastReceiver$1 broadcastReceiver;
    public final ControlsSettingsDialogManager controlsSettingsDialogManager;
    public final IDreamManager dreamManager;
    public final KeyguardStateController keyguardStateController;
    public final Configuration lastConfiguration = new Configuration();
    public boolean mExitToDream;
    public ViewGroup parent;
    public final ControlsUiController uiController;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsActivity$onStart$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ControlsActivity this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.finishOrReturnToDream();
                    break;
                default:
                    this.this$0.finishOrReturnToDream();
                    break;
            }
        }
    }

    public ControlsActivity(ControlsUiController controlsUiController, BroadcastDispatcher broadcastDispatcher, IDreamManager iDreamManager, FeatureFlags featureFlags, ControlsSettingsDialogManager controlsSettingsDialogManager, KeyguardStateController keyguardStateController) {
        this.uiController = controlsUiController;
        this.broadcastDispatcher = broadcastDispatcher;
        this.dreamManager = iDreamManager;
        this.controlsSettingsDialogManager = controlsSettingsDialogManager;
        this.keyguardStateController = keyguardStateController;
    }

    public final void finishOrReturnToDream() {
        if (this.mExitToDream) {
            try {
                this.mExitToDream = false;
                this.dreamManager.dream();
                return;
            } catch (RemoteException unused) {
            }
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finishOrReturnToDream();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if ((this.lastConfiguration.diff(configuration) & 3200) != 0) {
            ControlsUiControllerImpl controlsUiControllerImpl = (ControlsUiControllerImpl) this.uiController;
            SelectionItem selectionItem = controlsUiControllerImpl.selectionItem;
            if (selectionItem != null) {
                SelectedItem selectedItem = controlsUiControllerImpl.selectedItem;
                if (selectedItem instanceof SelectedItem.StructureItem) {
                    controlsUiControllerImpl.createListView(selectionItem);
                } else {
                    if (!(selectedItem instanceof SelectedItem.PanelItem)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PanelTaskViewController panelTaskViewController = controlsUiControllerImpl.taskViewController;
                    if (panelTaskViewController != null) {
                        panelTaskViewController.taskView.onLocationChanged();
                    } else {
                        ViewGroup viewGroup = controlsUiControllerImpl.parent;
                        ControlsUiControllerImpl.reload$default(controlsUiControllerImpl, viewGroup != null ? viewGroup : null);
                    }
                }
            } else {
                ViewGroup viewGroup2 = controlsUiControllerImpl.parent;
                ControlsUiControllerImpl.reload$default(controlsUiControllerImpl, viewGroup2 != null ? viewGroup2 : null);
            }
        }
        this.lastConfiguration.setTo(configuration);
    }

    /* JADX WARN: Type inference failed for: r8v10, types: [com.android.systemui.controls.ui.ControlsActivity$initBroadcastReceiver$1] */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.lastConfiguration.setTo(getResources().getConfiguration());
        getWindow().addPrivateFlags(536870912);
        setContentView(R.layout.controls_fullscreen);
        ControlsManagementActivityKt.applyInsets(this, R.id.control_detail_root);
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.control_detail_root);
        Window window = getWindow();
        Intent intent = getIntent();
        ControlsAnimations$observerForAnimations$1 controlsAnimations$observerForAnimations$1 = new ControlsAnimations$observerForAnimations$1();
        controlsAnimations$observerForAnimations$1.$view = viewGroup;
        controlsAnimations$observerForAnimations$1.$window = window;
        controlsAnimations$observerForAnimations$1.showAnimation = intent.getBooleanExtra("extra_animate", false);
        viewGroup.setTransitionGroup(true);
        viewGroup.setTransitionAlpha(0.0f);
        if (ControlsAnimations.translationY == -1.0f) {
            ControlsAnimations.translationY = 0.0f;
        }
        VarHandle.storeStoreFence();
        this.lifecycleRegistry.addObserver(controlsAnimations$observerForAnimations$1);
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.controls.ui.ControlsActivity$initBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent2) {
                String action = intent2.getAction();
                if (Intrinsics.areEqual(action, "android.intent.action.SCREEN_OFF") || Intrinsics.areEqual(action, "android.intent.action.DREAMING_STARTED")) {
                    this.this$0.finish();
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.DREAMING_STARTED");
        ControlsActivity$initBroadcastReceiver$1 controlsActivity$initBroadcastReceiver$1 = this.broadcastReceiver;
        if (controlsActivity$initBroadcastReceiver$1 == null) {
            controlsActivity$initBroadcastReceiver$1 = null;
        }
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, controlsActivity$initBroadcastReceiver$1, intentFilter, null, null, 0, 60);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ControlsActivity$initBroadcastReceiver$1 controlsActivity$initBroadcastReceiver$1 = this.broadcastReceiver;
        if (controlsActivity$initBroadcastReceiver$1 == null) {
            controlsActivity$initBroadcastReceiver$1 = null;
        }
        this.broadcastDispatcher.unregisterReceiver(controlsActivity$initBroadcastReceiver$1);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.mExitToDream = getIntent().getBooleanExtra("extra_exit_to_dream", false);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.control_detail_root);
        this.parent = viewGroup;
        if (viewGroup == null) {
            viewGroup = null;
        }
        viewGroup.setAlpha(0.0f);
        int i = 0;
        if (this.keyguardStateController.isUnlocked()) {
            ViewGroup viewGroup2 = this.parent;
            if (viewGroup2 == null) {
                viewGroup2 = null;
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            ((ControlsUiControllerImpl) this.uiController).show(viewGroup2, anonymousClass2, this);
        } else {
            ControlsActivity$$ExternalSyntheticLambda0 controlsActivity$$ExternalSyntheticLambda0 = new ControlsActivity$$ExternalSyntheticLambda0();
            controlsActivity$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ControlsSettingsDialogManagerImpl controlsSettingsDialogManagerImpl = (ControlsSettingsDialogManagerImpl) this.controlsSettingsDialogManager;
            AlertDialog alertDialog = controlsSettingsDialogManagerImpl.dialog;
            ControlsSettingsRepository controlsSettingsRepository = controlsSettingsDialogManagerImpl.controlsSettingsRepository;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            SharedPreferences sharedPreferences$1 = ((UserFileManagerImpl) controlsSettingsDialogManagerImpl.userFileManager).getSharedPreferences$1(((UserTrackerImpl) controlsSettingsDialogManagerImpl.userTracker).getUserId(), "controls_prefs");
            int i2 = sharedPreferences$1.getInt("show_settings_attempts", 0);
            if (i2 >= 2 || (((Boolean) ((ControlsSettingsRepositoryImpl) controlsSettingsRepository).canShowControlsInLockscreen.$$delegate_0.getValue()).booleanValue() && ((Boolean) ((ControlsSettingsRepositoryImpl) controlsSettingsRepository).allowActionOnTrivialControlsInLockscreen.$$delegate_0.getValue()).booleanValue())) {
                controlsActivity$$ExternalSyntheticLambda0.invoke();
            } else {
                ControlsSettingsDialogManagerImpl.DialogListener dialogListener = new ControlsSettingsDialogManagerImpl.DialogListener();
                dialogListener.this$0 = controlsSettingsDialogManagerImpl;
                dialogListener.prefs = sharedPreferences$1;
                dialogListener.attempts = i2;
                dialogListener.onComplete = controlsActivity$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                AlertDialog alertDialog2 = (AlertDialog) controlsSettingsDialogManagerImpl.dialogProvider.invoke(this, Integer.valueOf(R.style.Theme_SystemUI_Dialog));
                alertDialog2.setIcon(R.drawable.ic_lock_locked);
                alertDialog2.setOnCancelListener(dialogListener);
                alertDialog2.setButton(-3, alertDialog2.getContext().getText(R.string.controls_settings_dialog_neutral_button), dialogListener);
                alertDialog2.setButton(-1, alertDialog2.getContext().getText(R.string.controls_settings_dialog_positive_button), dialogListener);
                if (((Boolean) ((ControlsSettingsRepositoryImpl) controlsSettingsRepository).canShowControlsInLockscreen.$$delegate_0.getValue()).booleanValue()) {
                    alertDialog2.setTitle(R.string.controls_settings_trivial_controls_dialog_title);
                    alertDialog2.setMessage(alertDialog2.getContext().getText(R.string.controls_settings_trivial_controls_dialog_message));
                } else {
                    alertDialog2.setTitle(R.string.controls_settings_show_controls_dialog_title);
                    alertDialog2.setMessage(alertDialog2.getContext().getText(R.string.controls_settings_show_controls_dialog_message));
                }
                Window window = alertDialog2.getWindow();
                if (window != null) {
                    window.addSystemFlags(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
                }
                ControlsSettingsDialogManagerImpl$maybeShowDialog$1 controlsSettingsDialogManagerImpl$maybeShowDialog$1 = new ControlsSettingsDialogManagerImpl$maybeShowDialog$1(i);
                controlsSettingsDialogManagerImpl$maybeShowDialog$1.this$0 = controlsSettingsDialogManagerImpl;
                VarHandle.storeStoreFence();
                SystemUIDialog.registerDismissListener(alertDialog2, controlsSettingsDialogManagerImpl$maybeShowDialog$1);
                SystemUIDialog.setDialogSize(alertDialog2);
                SystemUIDialog.setShowForAllUsers(alertDialog2);
                controlsSettingsDialogManagerImpl.dialog = alertDialog2;
                alertDialog2.show();
            }
        }
        ViewGroup viewGroup3 = this.parent;
        ControlsAnimations.enterAnimation(viewGroup3 != null ? viewGroup3 : null).start();
    }

    @Override // android.app.Activity
    public final void onStop() {
        Boolean boolValueOf;
        super.onStop();
        this.mExitToDream = false;
        ViewGroup viewGroup = this.parent;
        if (viewGroup == null) {
            viewGroup = null;
        }
        ControlsUiControllerImpl controlsUiControllerImpl = (ControlsUiControllerImpl) this.uiController;
        ViewGroup viewGroup2 = controlsUiControllerImpl.parent;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        }
        if (Intrinsics.areEqual(viewGroup, viewGroup2)) {
            Log.d("ControlsUiController", "hide()");
            controlsUiControllerImpl.hidden = true;
            ControlsPopupMenu controlsPopupMenu = controlsUiControllerImpl.popup;
            if (controlsPopupMenu != null) {
                controlsPopupMenu.dismissImmediate();
            }
            controlsUiControllerImpl.popup = null;
            Iterator it = controlsUiControllerImpl.controlViewsById.entrySet().iterator();
            while (it.hasNext()) {
                ControlViewHolder controlViewHolder = (ControlViewHolder) ((Map.Entry) it.next()).getValue();
                Dialog dialog = controlViewHolder.lastChallengeDialog;
                if (dialog != null) {
                    dialog.dismiss();
                }
                controlViewHolder.lastChallengeDialog = null;
                Dialog dialog2 = controlViewHolder.visibleDialog;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                controlViewHolder.visibleDialog = null;
            }
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = controlsUiControllerImpl.controlActionCoordinator;
            Context context = controlActionCoordinatorImpl.activityContext;
            if (context == null) {
                context = null;
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                boolValueOf = Boolean.valueOf(activity.isFinishing() || activity.isDestroyed());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                controlActionCoordinatorImpl.dialog = null;
            } else {
                DetailDialog detailDialog = controlActionCoordinatorImpl.dialog;
                if (detailDialog != null && detailDialog.isShowing()) {
                    DetailDialog detailDialog2 = controlActionCoordinatorImpl.dialog;
                    if (detailDialog2 != null) {
                        detailDialog2.dismiss();
                    }
                    controlActionCoordinatorImpl.dialog = null;
                }
            }
            SystemUIDialog systemUIDialog = controlsUiControllerImpl.removeAppDialog;
            if (systemUIDialog != null) {
                systemUIDialog.cancel();
            }
            ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) ((ControlsController) controlsUiControllerImpl.controlsController.get());
            if (controlsControllerImpl.confirmAvailability()) {
                controlsControllerImpl.bindingController.unsubscribe();
            }
            PanelTaskViewController panelTaskViewController = controlsUiControllerImpl.taskViewController;
            if (panelTaskViewController != null) {
                TaskView taskView = panelTaskViewController.taskView;
                taskView.mTaskViewController.removeTaskView(taskView.mTaskViewTaskController, null);
            }
            controlsUiControllerImpl.taskViewController = null;
            controlsUiControllerImpl.controlsById.clear();
            controlsUiControllerImpl.controlViewsById.clear();
            ControlsListingController controlsListingController = (ControlsListingController) controlsUiControllerImpl.controlsListingController.get();
            ControlsUiControllerImpl$createCallback$1 controlsUiControllerImpl$createCallback$1 = controlsUiControllerImpl.listingCallback;
            ((ControlsListingControllerImpl) controlsListingController).removeCallback(controlsUiControllerImpl$createCallback$1 != null ? controlsUiControllerImpl$createCallback$1 : null);
            if (!controlsUiControllerImpl.retainCache) {
                RenderInfo.iconMap.clear();
                RenderInfo.appIconMap.clear();
            }
        }
        viewGroup.removeAllViews();
        AlertDialog alertDialog = ((ControlsSettingsDialogManagerImpl) this.controlsSettingsDialogManager).dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.android.systemui.controls.management.ControlsManagementActivity
    public final Activity getActivity() {
        return this;
    }
}
