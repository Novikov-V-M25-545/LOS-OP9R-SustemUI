package com.android.systemui.controls.panels;

import android.content.ComponentName;
import android.content.SharedPreferences;
import android.os.UserHandle;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SelectedComponentRepositoryImpl {
    public final CoroutineDispatcher bgDispatcher;
    public final UserFileManager userFileManager;
    public final UserTracker userTracker;

    public SelectedComponentRepositoryImpl(UserFileManager userFileManager, UserTracker userTracker, CoroutineDispatcher coroutineDispatcher) {
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        this.bgDispatcher = coroutineDispatcher;
    }

    public final SelectedComponentRepository$SelectedComponent getSelectedComponent(UserHandle userHandle) {
        SharedPreferences sharedPreferencesForUser = getSharedPreferencesForUser(Intrinsics.areEqual(userHandle, UserHandle.CURRENT) ? ((UserTrackerImpl) this.userTracker).getUserId() : userHandle.getIdentifier());
        String string = sharedPreferencesForUser.getString("controls_component", null);
        if (string == null) {
            return null;
        }
        String string2 = sharedPreferencesForUser.getString("controls_structure", "");
        string2.getClass();
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(string);
        boolean z = sharedPreferencesForUser.getBoolean("controls_is_panel", false);
        SelectedComponentRepository$SelectedComponent selectedComponentRepository$SelectedComponent = new SelectedComponentRepository$SelectedComponent();
        selectedComponentRepository$SelectedComponent.name = string2;
        selectedComponentRepository$SelectedComponent.componentName = componentNameUnflattenFromString;
        selectedComponentRepository$SelectedComponent.isPanel = z;
        VarHandle.storeStoreFence();
        return selectedComponentRepository$SelectedComponent;
    }

    public final SharedPreferences getSharedPreferencesForUser(int i) {
        return ((UserFileManagerImpl) this.userFileManager).getSharedPreferences$1(i, "controls_prefs");
    }

    public final void removeSelectedComponent() {
        getSharedPreferencesForUser(((UserTrackerImpl) this.userTracker).getUserId()).edit().remove("controls_component").remove("controls_structure").remove("controls_is_panel").apply();
    }
}
