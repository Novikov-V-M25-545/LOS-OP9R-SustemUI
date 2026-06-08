package com.android.systemui.controls.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import com.android.systemui.controls.ui.ControlsActivity$$ExternalSyntheticLambda0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsSettingsDialogManagerImpl implements ControlsSettingsDialogManager {
    public final ActivityStarter activityStarter;
    public final ControlsSettingsRepository controlsSettingsRepository;
    public AlertDialog dialog;
    public final Function2 dialogProvider;
    public final SecureSettings secureSettings;
    public final UserFileManager userFileManager;
    public final UserTracker userTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DialogListener implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {
        public int attempts;
        public ControlsActivity$$ExternalSyntheticLambda0 onComplete;
        public SharedPreferences prefs;
        public /* synthetic */ ControlsSettingsDialogManagerImpl this$0;

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            if (dialogInterface == null) {
                return;
            }
            if (this.attempts < 2) {
                this.prefs.edit().putInt("show_settings_attempts", this.attempts + 1).apply();
            }
            this.onComplete.invoke();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (dialogInterface == null) {
                return;
            }
            if (i == -1) {
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("lockscreen_allow_trivial_controls");
                if (!((Boolean) ((ControlsSettingsRepositoryImpl) this.this$0.controlsSettingsRepository).canShowControlsInLockscreen.$$delegate_0.getValue()).booleanValue()) {
                    listMutableListOf.add("lockscreen_show_controls");
                }
                ControlsSettingsDialogManagerImpl controlsSettingsDialogManagerImpl = this.this$0;
                ControlsActivity$$ExternalSyntheticLambda0 controlsActivity$$ExternalSyntheticLambda0 = this.onComplete;
                controlsSettingsDialogManagerImpl.getClass();
                ControlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1 controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1 = new ControlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1();
                controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1.$settings = listMutableListOf;
                controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1.$onComplete = controlsActivity$$ExternalSyntheticLambda0;
                controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1.this$0 = controlsSettingsDialogManagerImpl;
                VarHandle.storeStoreFence();
                ActivityStarter activityStarter = controlsSettingsDialogManagerImpl.activityStarter;
                ControlsSettingsDialogManagerImpl$maybeShowDialog$1 controlsSettingsDialogManagerImpl$maybeShowDialog$1 = new ControlsSettingsDialogManagerImpl$maybeShowDialog$1(1);
                controlsSettingsDialogManagerImpl$maybeShowDialog$1.this$0 = controlsActivity$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                activityStarter.dismissKeyguardThenExecute(controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1, controlsSettingsDialogManagerImpl$maybeShowDialog$1, true);
            } else {
                this.onComplete.invoke();
            }
            if (this.attempts != 2) {
                this.prefs.edit().putInt("show_settings_attempts", 2).apply();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsDialog extends AlertDialog {
        public SettingsDialog(int i, Context context) {
            super(context, i);
        }
    }

    public ControlsSettingsDialogManagerImpl(SecureSettings secureSettings, UserFileManager userFileManager, ControlsSettingsRepository controlsSettingsRepository, UserTracker userTracker, ActivityStarter activityStarter, Function2 function2) {
        this.secureSettings = secureSettings;
        this.userFileManager = userFileManager;
        this.controlsSettingsRepository = controlsSettingsRepository;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.dialogProvider = function2;
    }

    public ControlsSettingsDialogManagerImpl(SecureSettings secureSettings, UserFileManager userFileManager, ControlsSettingsRepository controlsSettingsRepository, UserTracker userTracker, ActivityStarter activityStarter) {
        this(secureSettings, userFileManager, controlsSettingsRepository, userTracker, activityStarter, new ControlsSettingsDialogManagerImpl$$ExternalSyntheticLambda0());
    }
}
