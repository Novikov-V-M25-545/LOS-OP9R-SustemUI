package com.android.systemui.settings;

import android.content.Context;
import com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface UserTracker extends UserContextProvider {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        default void onBeforeUserSwitching() {
        }

        default void onUserChanging(int i) {
        }

        default void onBeforeUserSwitching(int i, UserTrackerImpl$handleUserSwitchingCoroutines$2.AnonymousClass2.AnonymousClass1 anonymousClass1) {
            onBeforeUserSwitching();
            anonymousClass1.run();
        }

        default void onUserChanging(int i, Context context, Runnable runnable) {
            onUserChanging(i);
            runnable.run();
        }

        default void onProfilesChanged(List list) {
        }

        default void onUserChanged(int i, Context context) {
        }
    }
}
