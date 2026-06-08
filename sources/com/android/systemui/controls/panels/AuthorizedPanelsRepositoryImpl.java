package com.android.systemui.controls.panels;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.UserHandle;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthorizedPanelsRepositoryImpl implements AuthorizedPanelsRepository {
    public Context context;
    public UserFileManager userFileManager;
    public UserTracker userTracker;

    public final void addAuthorizedPanels(Set set) {
        SharedPreferences sharedPreferencesInstantiateSharedPrefs = instantiateSharedPrefs(((UserTrackerImpl) this.userTracker).getUserHandle());
        Set<String> stringSet = sharedPreferencesInstantiateSharedPrefs.getStringSet("authorized_panels", EmptySet.INSTANCE);
        stringSet.getClass();
        sharedPreferencesInstantiateSharedPrefs.edit().putStringSet("authorized_panels", SetsKt.plus((Set) stringSet, (Iterable) set)).apply();
    }

    public final SharedPreferences instantiateSharedPrefs(UserHandle userHandle) {
        SharedPreferences sharedPreferences$1 = ((UserFileManagerImpl) this.userFileManager).getSharedPreferences$1(userHandle.getIdentifier(), "controls_prefs");
        if (sharedPreferences$1.getStringSet("authorized_panels", null) == null) {
            sharedPreferences$1.edit().putStringSet("authorized_panels", ArraysKt.toSet(this.context.getResources().getStringArray(R.array.config_controlsPreferredPackages))).apply();
        }
        return sharedPreferences$1;
    }
}
