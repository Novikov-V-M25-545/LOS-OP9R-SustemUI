package com.android.systemui.people.widget;

import android.app.backup.BackupDataOutput;
import android.app.backup.SharedPreferencesBackupHelper;
import android.app.people.IPeopleManager;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.UserHandle;
import android.preference.PreferenceManager;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class PeopleBackupHelper extends SharedPreferencesBackupHelper {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AppWidgetManager mAppWidgetManager;
    public Context mContext;
    public IPeopleManager mIPeopleManager;
    public PackageManager mPackageManager;
    public UserHandle mUserHandle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class SharedFileEntryType {
        public static final /* synthetic */ SharedFileEntryType[] $VALUES;
        public static final SharedFileEntryType CONTACT_URI;
        public static final SharedFileEntryType PEOPLE_TILE_KEY;
        public static final SharedFileEntryType UNKNOWN;
        public static final SharedFileEntryType WIDGET_ID;

        static {
            SharedFileEntryType sharedFileEntryType = new SharedFileEntryType("UNKNOWN", 0);
            UNKNOWN = sharedFileEntryType;
            SharedFileEntryType sharedFileEntryType2 = new SharedFileEntryType("WIDGET_ID", 1);
            WIDGET_ID = sharedFileEntryType2;
            SharedFileEntryType sharedFileEntryType3 = new SharedFileEntryType("PEOPLE_TILE_KEY", 2);
            PEOPLE_TILE_KEY = sharedFileEntryType3;
            SharedFileEntryType sharedFileEntryType4 = new SharedFileEntryType("CONTACT_URI", 3);
            CONTACT_URI = sharedFileEntryType4;
            $VALUES = new SharedFileEntryType[]{sharedFileEntryType, sharedFileEntryType2, sharedFileEntryType3, sharedFileEntryType4};
        }

        public static SharedFileEntryType valueOf(String str) {
            return (SharedFileEntryType) Enum.valueOf(SharedFileEntryType.class, str);
        }

        public static SharedFileEntryType[] values() {
            return (SharedFileEntryType[]) $VALUES.clone();
        }
    }

    public PeopleBackupHelper(Context context, UserHandle userHandle, String[] strArr, PackageManager packageManager, IPeopleManager iPeopleManager) {
        super(context, strArr);
        this.mContext = context;
        this.mUserHandle = userHandle;
        this.mPackageManager = packageManager;
        this.mIPeopleManager = iPeopleManager;
        this.mAppWidgetManager = AppWidgetManager.getInstance(context);
    }

    public static SharedFileEntryType getEntryType(Map.Entry entry) {
        String str = (String) entry.getKey();
        SharedFileEntryType sharedFileEntryType = SharedFileEntryType.UNKNOWN;
        if (str == null) {
            return sharedFileEntryType;
        }
        try {
            Integer.parseInt(str);
            try {
                try {
                    return SharedFileEntryType.WIDGET_ID;
                } catch (Exception unused) {
                    Log.w("PeopleBackupHelper", "Malformed value, skipping:" + entry.getValue());
                    return sharedFileEntryType;
                }
            } catch (Exception unused2) {
                Log.w("PeopleBackupHelper", "Malformed value, skipping:" + entry.getValue());
                return sharedFileEntryType;
            }
        } catch (NumberFormatException unused3) {
            if (PeopleTileKey.fromString(str) != null) {
                return SharedFileEntryType.PEOPLE_TILE_KEY;
            }
            try {
                Uri.parse(str);
                return SharedFileEntryType.CONTACT_URI;
            } catch (Exception unused4) {
                return sharedFileEntryType;
            }
        }
    }

    public static boolean isReadyForRestore(IPeopleManager iPeopleManager, PackageManager packageManager, PeopleTileKey peopleTileKey) {
        if (!PeopleTileKey.isValid(peopleTileKey)) {
            return true;
        }
        try {
            packageManager.getPackageInfoAsUser(peopleTileKey.mPackageName, 0, peopleTileKey.mUserId);
            return iPeopleManager.isConversation(peopleTileKey.mPackageName, peopleTileKey.mUserId, peopleTileKey.mShortcutId);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    public static void updateWidgets(Context context) {
        int[] appWidgetIds;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager == null || (appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) PeopleSpaceWidgetProvider.class))) == null || appWidgetIds.length == 0) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) PeopleSpaceWidgetProvider.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("appWidgetIds", appWidgetIds);
        context.sendBroadcast(intent);
    }

    @Override // android.app.backup.SharedPreferencesBackupHelper, android.app.backup.BackupHelper
    public final void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
        if (defaultSharedPreferences.getAll().isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences("shared_backup", 0).edit();
        editorEdit.clear();
        int identifier = this.mUserHandle.getIdentifier();
        ArrayList arrayList = new ArrayList();
        AppWidgetManager appWidgetManager = this.mAppWidgetManager;
        if (appWidgetManager != null) {
            for (int i : appWidgetManager.getAppWidgetIds(new ComponentName(this.mContext, (Class<?>) PeopleSpaceWidgetProvider.class))) {
                String strValueOf = String.valueOf(i);
                if (this.mContext.getSharedPreferences(strValueOf, 0).getInt("user_id", -1) == identifier) {
                    arrayList.add(strValueOf);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Set<Map.Entry<String, ?>> setEntrySet = defaultSharedPreferences.getAll().entrySet();
        PeopleBackupHelper$$ExternalSyntheticLambda0 peopleBackupHelper$$ExternalSyntheticLambda0 = new PeopleBackupHelper$$ExternalSyntheticLambda0();
        peopleBackupHelper$$ExternalSyntheticLambda0.f$0 = this;
        peopleBackupHelper$$ExternalSyntheticLambda0.f$1 = editorEdit;
        peopleBackupHelper$$ExternalSyntheticLambda0.f$2 = arrayList;
        VarHandle.storeStoreFence();
        setEntrySet.forEach(peopleBackupHelper$$ExternalSyntheticLambda0);
        editorEdit.apply();
        super.performBackup(parcelFileDescriptor, backupDataOutput, parcelFileDescriptor2);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0031 A[SYNTHETIC] */
    @Override // android.app.backup.SharedPreferencesBackupHelper, android.app.backup.BackupHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void restoreEntity(android.app.backup.BackupDataInputStream r13) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.widget.PeopleBackupHelper.restoreEntity(android.app.backup.BackupDataInputStream):void");
    }
}
