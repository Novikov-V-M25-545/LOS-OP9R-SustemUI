package com.android.systemui.backup;

import android.app.backup.BackupAgentHelper;
import android.app.backup.BackupDataInputStream;
import android.app.backup.BackupDataOutput;
import android.app.backup.FileBackupHelper;
import android.app.people.IPeopleManager;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.ServiceManager;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import androidx.datastore.preferences.PreferenceDataStoreFile;
import com.android.systemui.communal.data.backup.CommunalBackupHelper;
import com.android.systemui.communal.data.backup.CommunalBackupUtils;
import com.android.systemui.communal.domain.backup.CommunalPrefsBackupHelper;
import com.android.systemui.inputdevice.tutorial.domain.backup.TutorialSchedulerBackupHelper;
import com.android.systemui.keyguard.domain.backup.KeyguardQuickAffordanceBackupHelper;
import com.android.systemui.people.widget.PeopleBackupHelper;
import com.android.systemui.qs.panels.domain.backup.QSPreferencesBackupHelper;
import com.android.wm.shell.R;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class BackupHelper extends BackupAgentHelper {
    public static final Object controlsDataLock = new Object();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoOverwriteFileBackupHelper extends FileBackupHelper {
        public BackupHelper context;
        public Map fileNamesAndPostProcess;
        public Object lock;

        @Override // android.app.backup.FileBackupHelper, android.app.backup.BackupHelper
        public final void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
            synchronized (this.lock) {
                super.performBackup(parcelFileDescriptor, backupDataOutput, parcelFileDescriptor2);
            }
        }

        @Override // android.app.backup.FileBackupHelper, android.app.backup.BackupHelper
        public final void restoreEntity(BackupDataInputStream backupDataInputStream) {
            Log.d("BackupHelper", "Starting restore for " + backupDataInputStream.getKey() + " for user " + this.context.getUserId());
            if (Environment.buildPath(this.context.getFilesDir(), new String[]{backupDataInputStream.getKey()}).exists()) {
                Log.w("BackupHelper", "File " + backupDataInputStream.getKey() + " already exists. Skipping restore.");
                return;
            }
            synchronized (this.lock) {
                String str = "File restore: " + backupDataInputStream.getKey();
                boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled) {
                    Trace.traceBegin(4096L, str);
                }
                try {
                    super.restoreEntity(backupDataInputStream);
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                    Log.d("BackupHelper", "Finishing restore for " + backupDataInputStream.getKey() + " for user " + this.context.getUserId() + ". Starting postProcess.");
                    String key = backupDataInputStream.getKey();
                    StringBuilder sb = new StringBuilder("Postprocess: ");
                    sb.append(key);
                    String string = sb.toString();
                    zIsTagEnabled = Trace.isTagEnabled(4096L);
                    if (zIsTagEnabled) {
                        Trace.traceBegin(4096L, string);
                    }
                    try {
                        Function0 function0 = (Function0) this.fileNamesAndPostProcess.get(backupDataInputStream.getKey());
                        if (function0 != null) {
                            function0.invoke();
                        }
                        Log.d("BackupHelper", "Finishing postprocess for " + backupDataInputStream.getKey() + " for user " + this.context.getUserId() + ".");
                    } finally {
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    }
                } finally {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                }
            }
        }
    }

    public final void onCreate(UserHandle userHandle) {
        File file;
        File file2;
        File file3;
        File file4;
        super.onCreate(userHandle);
        int identifier = userHandle.getIdentifier();
        if (new UserHandle(identifier).isSystem()) {
            file = new File("controls_favorites.xml");
        } else {
            file = new File(("__USER_" + identifier + "_").concat("controls_favorites.xml"));
        }
        String path = file.getPath();
        BackupHelperKt$$ExternalSyntheticLambda0 backupHelperKt$$ExternalSyntheticLambda0 = new BackupHelperKt$$ExternalSyntheticLambda0();
        backupHelperKt$$ExternalSyntheticLambda0.f$0 = identifier;
        backupHelperKt$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        Pair pair = new Pair(path, backupHelperKt$$ExternalSyntheticLambda0);
        Map mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        Object obj = controlsDataLock;
        String[] strArr = (String[]) mapSingletonMap.keySet().toArray(new String[0]);
        NoOverwriteFileBackupHelper noOverwriteFileBackupHelper = new NoOverwriteFileBackupHelper(this, (String[]) Arrays.copyOf(strArr, strArr.length));
        noOverwriteFileBackupHelper.lock = obj;
        noOverwriteFileBackupHelper.context = this;
        noOverwriteFileBackupHelper.fileNamesAndPostProcess = mapSingletonMap;
        VarHandle.storeStoreFence();
        addHelper("systemui.files_no_overwrite", noOverwriteFileBackupHelper);
        int i = PeopleBackupHelper.$r8$clinit;
        List listSingletonList = Collections.singletonList("shared_backup");
        listSingletonList.getClass();
        PeopleBackupHelper peopleBackupHelper = new PeopleBackupHelper(this, (String[]) listSingletonList.toArray(new String[0]));
        peopleBackupHelper.mContext = this;
        peopleBackupHelper.mUserHandle = userHandle;
        peopleBackupHelper.mPackageManager = getPackageManager();
        peopleBackupHelper.mIPeopleManager = IPeopleManager.Stub.asInterface(ServiceManager.getService("people"));
        peopleBackupHelper.mAppWidgetManager = AppWidgetManager.getInstance(this);
        VarHandle.storeStoreFence();
        addHelper("systemui.people.shared_preferences", peopleBackupHelper);
        int identifier2 = userHandle.getIdentifier();
        if (new UserHandle(identifier2).isSystem()) {
            file2 = new File("quick_affordance_selections");
        } else {
            file2 = new File(("__USER_" + identifier2 + "_").concat("quick_affordance_selections"));
        }
        KeyguardQuickAffordanceBackupHelper keyguardQuickAffordanceBackupHelper = new KeyguardQuickAffordanceBackupHelper(this, file2.getPath());
        keyguardQuickAffordanceBackupHelper.context = this;
        VarHandle.storeStoreFence();
        addHelper("systemui.keyguard.quickaffordance.shared_preferences", keyguardQuickAffordanceBackupHelper);
        int identifier3 = userHandle.getIdentifier();
        if (new UserHandle(identifier3).isSystem()) {
            file3 = new File("quick_settings_prefs");
        } else {
            file3 = new File(("__USER_" + identifier3 + "_").concat("quick_settings_prefs"));
        }
        addHelper("systemui.qs.shared_preferences", new QSPreferencesBackupHelper(this, file3.getPath()));
        Context applicationContext = getApplicationContext();
        addHelper("systemui.inputdevice.tutorial_data_store", new TutorialSchedulerBackupHelper(applicationContext, new String[]{PreferenceDataStoreFile.preferencesDataStoreFile(applicationContext, "TutorialScheduler").getAbsolutePath()}));
        if (getResources().getBoolean(R.bool.config_communalServiceEnabled) || getResources().getBoolean(android.R.bool.config_hideNavBarForKeyboard)) {
            int identifier4 = userHandle.getIdentifier();
            if (new UserHandle(identifier4).isSystem()) {
                file4 = new File("communal_hub_prefs");
            } else {
                file4 = new File(("__USER_" + identifier4 + "_").concat("communal_hub_prefs"));
            }
            addHelper("systemui.communal.shared_preferences", new CommunalPrefsBackupHelper(this, file4.getPath()));
            CommunalBackupUtils communalBackupUtils = new CommunalBackupUtils(this);
            CommunalBackupHelper communalBackupHelper = new CommunalBackupHelper();
            communalBackupHelper.userHandle = userHandle;
            communalBackupHelper.communalBackupUtils = communalBackupUtils;
            VarHandle.storeStoreFence();
            addHelper("systemui.communal_state", communalBackupHelper);
        }
    }

    @Override // android.app.backup.BackupAgent
    public final void onRestoreFinished() {
        super.onRestoreFinished();
        Intent intent = new Intent("com.android.systemui.backup.RESTORE_FINISHED");
        intent.setPackage(getPackageName());
        intent.putExtra("android.intent.extra.USER_ID", getUserId());
        intent.setFlags(1073741824);
        sendBroadcastAsUser(intent, UserHandle.SYSTEM, "com.android.systemui.permission.SELF");
    }
}
