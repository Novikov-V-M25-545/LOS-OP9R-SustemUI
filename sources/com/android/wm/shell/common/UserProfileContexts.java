package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.SparseArray;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserProfileContexts {
    public Context baseContext;
    public SparseArray currentProfilesContext;
    public ShellController shellController;
    public int shellUserId;
    public Context userContext;

    /* JADX INFO: renamed from: com.android.wm.shell.common.UserProfileContexts$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ UserProfileContexts $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            UserProfileContexts userProfileContexts = this.$tmp0;
            ShellController shellController = userProfileContexts.shellController;
            UserProfileContexts$onInit$1 userProfileContexts$onInit$1 = new UserProfileContexts$onInit$1();
            userProfileContexts$onInit$1.this$0 = userProfileContexts;
            VarHandle.storeStoreFence();
            shellController.addUserChangeListener(userProfileContexts$onInit$1);
            int currentUser = ActivityManager.getCurrentUser();
            UserManager userManager = (UserManager) userProfileContexts.baseContext.getSystemService(UserManager.class);
            userProfileContexts.userContext = userProfileContexts.baseContext.createContextAsUser(UserHandle.of(currentUser), 0);
            userProfileContexts.updateProfilesContexts(userManager.getProfiles(currentUser));
        }
    }

    public final Context getOrCreate(int i) {
        Context context = (Context) this.currentProfilesContext.get(i);
        if (context != null) {
            return context;
        }
        Context contextCreateContextAsUser = this.baseContext.createContextAsUser(UserHandle.of(i), 0);
        this.currentProfilesContext.set(i, contextCreateContextAsUser);
        return contextCreateContextAsUser;
    }

    public final void updateProfilesContexts(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UserInfo userInfo = (UserInfo) it.next();
            if (!this.currentProfilesContext.contains(userInfo.id)) {
                this.currentProfilesContext.put(userInfo.id, this.baseContext.createContextAsUser(userInfo.getUserHandle(), 0));
            }
        }
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = this.currentProfilesContext.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.currentProfilesContext.keyAt(i);
            if (iKeyAt != this.shellUserId) {
                if (list.isEmpty()) {
                    listBuilderCreateListBuilder.add(Integer.valueOf(iKeyAt));
                } else {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((UserInfo) it2.next()).id == iKeyAt) {
                            break;
                        }
                    }
                    listBuilderCreateListBuilder.add(Integer.valueOf(iKeyAt));
                }
            }
        }
        ListIterator listIterator = listBuilderCreateListBuilder.build().listIterator(0);
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                return;
            }
            this.currentProfilesContext.remove(((Number) itr.next()).intValue());
        }
    }
}
