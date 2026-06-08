package com.android.systemui.people;

import android.content.SharedPreferences;
import com.android.systemui.people.widget.PeopleTileKey;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SharedPreferencesHelper {
    public static void setPeopleTileKey(SharedPreferences sharedPreferences, PeopleTileKey peopleTileKey) {
        String str = peopleTileKey.mShortcutId;
        int i = peopleTileKey.mUserId;
        String str2 = peopleTileKey.mPackageName;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("shortcut_id", str);
        editorEdit.putInt("user_id", i);
        editorEdit.putString("package_name", str2);
        editorEdit.apply();
    }
}
