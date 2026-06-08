package com.android.settingslib.inputmethod;

import android.R;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.PrimarySwitchPreference;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class InputMethodPreference extends PrimarySwitchPreference implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AlertDialog mDialog;
    public final InputMethodInfo mImi;
    public final int mUserId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnSavePreferenceListener {
    }

    public InputMethodPreference(Context context, InputMethodInfo inputMethodInfo, CharSequence charSequence, boolean z, OnSavePreferenceListener onSavePreferenceListener, int i) {
        super(context, null);
        this.mEnableSwitch = true;
        this.mDialog = null;
        this.mPersistent = false;
        this.mImi = inputMethodInfo;
        setKey(inputMethodInfo.getId());
        setTitle(charSequence);
        String settingsActivity = inputMethodInfo.getSettingsActivity();
        if (TextUtils.isEmpty(settingsActivity)) {
            this.mIntent = null;
        } else {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setClassName(inputMethodInfo.getPackageName(), settingsActivity);
            this.mIntent = intent;
        }
        context = i != UserHandle.myUserId() ? this.mContext.createContextAsUser(UserHandle.of(i), 0) : context;
        Object obj = InputMethodSettingValuesWrapper.sInstanceMapLock;
        int userId = context.getUserId();
        synchronized (InputMethodSettingValuesWrapper.sInstanceMapLock) {
            try {
                SparseArray sparseArray = InputMethodSettingValuesWrapper.sInstanceMap;
                if (sparseArray.size() == 0) {
                    sparseArray.put(userId, new InputMethodSettingValuesWrapper(context));
                } else if (sparseArray.indexOfKey(userId) >= 0) {
                } else {
                    sparseArray.put(context.getUserId(), new InputMethodSettingValuesWrapper(context));
                }
            } finally {
            }
        }
        this.mUserId = i;
        if (inputMethodInfo.isSystem()) {
            int i2 = InputMethodAndSubtypeUtil.$r8$clinit;
            if (!inputMethodInfo.isAuxiliaryIme()) {
                int subtypeCount = inputMethodInfo.getSubtypeCount();
                for (int i3 = 0; i3 < subtypeCount; i3++) {
                    InputMethodSubtype subtypeAt = inputMethodInfo.getSubtypeAt(i3);
                    if ("keyboard".equalsIgnoreCase(subtypeAt.getMode()) && subtypeAt.isAsciiCapable()) {
                        break;
                    }
                }
            }
        }
        this.mOnClickListener = this;
        this.mOnChangeListener = this;
    }

    public final boolean isTv$2() {
        return (this.mContext.getResources().getConfiguration().uiMode & 15) == 4;
    }

    @Override // com.android.settingslib.PrimarySwitchPreference, com.android.settingslib.RestrictedPreference, com.android.settingslib.widget.TwoTargetPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        CompoundButton compoundButton = this.mSwitch;
        if (compoundButton != null) {
            InputMethodPreference$$ExternalSyntheticLambda5 inputMethodPreference$$ExternalSyntheticLambda5 = new InputMethodPreference$$ExternalSyntheticLambda5();
            inputMethodPreference$$ExternalSyntheticLambda5.f$0 = this;
            inputMethodPreference$$ExternalSyntheticLambda5.f$1 = compoundButton;
            VarHandle.storeStoreFence();
            compoundButton.setOnClickListener(inputMethodPreference$$ExternalSyntheticLambda5);
        }
        ImageView imageView = (ImageView) preferenceViewHolder.itemView.findViewById(R.id.icon);
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.secondary_app_icon_size);
        if (imageView == null || dimensionPixelSize <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        layoutParams.width = dimensionPixelSize;
        imageView.setLayoutParams(layoutParams);
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        if (this.mSwitch != null && this.mChecked) {
            setChecked(false);
            throw null;
        }
        if (this.mImi.isSystem()) {
            if (this.mImi.getServiceInfo().directBootAware || isTv$2()) {
                setChecked(true);
                throw null;
            }
            if (!isTv$2()) {
                showDirectBootWarnDialog();
            }
            return false;
        }
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mDialog.dismiss();
        }
        Context context = this.mContext;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setCancelable(true);
        builder.setTitle(R.string.dialog_alert_title);
        builder.setMessage(context.getString(com.android.wm.shell.R.string.ime_security_warning, this.mImi.getServiceInfo().applicationInfo.loadLabel(context.getPackageManager())));
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda0 = new InputMethodPreference$$ExternalSyntheticLambda0(2);
        inputMethodPreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(R.string.ok, inputMethodPreference$$ExternalSyntheticLambda0);
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda02 = new InputMethodPreference$$ExternalSyntheticLambda0(3);
        inputMethodPreference$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setNegativeButton(R.string.cancel, inputMethodPreference$$ExternalSyntheticLambda02);
        InputMethodPreference$$ExternalSyntheticLambda4 inputMethodPreference$$ExternalSyntheticLambda4 = new InputMethodPreference$$ExternalSyntheticLambda4();
        inputMethodPreference$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setOnCancelListener(inputMethodPreference$$ExternalSyntheticLambda4);
        AlertDialog alertDialogCreate = builder.create();
        this.mDialog = alertDialogCreate;
        alertDialogCreate.show();
        return false;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final void onPreferenceClick(Preference preference) {
        Context context = this.mContext;
        try {
            Intent intent = this.mIntent;
            if (intent != null) {
                context.startActivityAsUser(intent, UserHandle.of(this.mUserId));
            }
        } catch (ActivityNotFoundException e) {
            Log.d("InputMethodPreference", "IME's Settings Activity Not Found", e);
            Toast.makeText(context, context.getString(com.android.wm.shell.R.string.failed_to_open_app_settings_toast, this.mImi.loadLabel(context.getPackageManager())), 1).show();
        }
    }

    public final void showDirectBootWarnDialog() {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mDialog.dismiss();
        }
        Context context = this.mContext;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setCancelable(true);
        builder.setMessage(context.getText(com.android.wm.shell.R.string.direct_boot_unaware_dialog_message));
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda0 = new InputMethodPreference$$ExternalSyntheticLambda0(0);
        inputMethodPreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(R.string.ok, inputMethodPreference$$ExternalSyntheticLambda0);
        InputMethodPreference$$ExternalSyntheticLambda0 inputMethodPreference$$ExternalSyntheticLambda02 = new InputMethodPreference$$ExternalSyntheticLambda0(1);
        inputMethodPreference$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        builder.setNegativeButton(R.string.cancel, inputMethodPreference$$ExternalSyntheticLambda02);
        AlertDialog alertDialogCreate = builder.create();
        this.mDialog = alertDialogCreate;
        alertDialogCreate.show();
    }
}
