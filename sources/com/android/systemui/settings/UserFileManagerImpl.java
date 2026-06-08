package com.android.systemui.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.UserInfo;
import android.os.Environment;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserFileManagerImpl implements UserFileManager, CoreStartable {
    public final DelayableExecutor backgroundExecutor;
    public final BroadcastDispatcher broadcastDispatcher;
    public final UserFileManagerImpl$broadcastReceiver$1 broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.settings.UserFileManagerImpl$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.USER_REMOVED")) {
                this.this$0.clearDeletedUserData$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
            }
        }
    };
    public final Context context;
    public final UserManager userManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static File createFile(int i, String str) {
            if (new UserHandle(i).isSystem()) {
                return new File(str);
            }
            return new File(("__USER_" + i + "_").concat(str));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.settings.UserFileManagerImpl$broadcastReceiver$1] */
    public UserFileManagerImpl(Context context, UserManager userManager, BroadcastDispatcher broadcastDispatcher, DelayableExecutor delayableExecutor) {
        this.context = context;
        this.userManager = userManager;
        this.broadcastDispatcher = broadcastDispatcher;
        this.backgroundExecutor = delayableExecutor;
    }

    public static final void access$deleteFiles(UserFileManagerImpl userFileManagerImpl, File file) {
        List aliveUsers = userFileManagerImpl.userManager.getAliveUsers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aliveUsers, 10));
        Iterator it = aliveUsers.iterator();
        while (it.hasNext()) {
            arrayList.add("__USER_" + ((UserInfo) it.next()).id + "_");
        }
        UserFileManagerImpl$deleteFiles$filesToDelete$1 userFileManagerImpl$deleteFiles$filesToDelete$1 = new UserFileManagerImpl$deleteFiles$filesToDelete$1();
        userFileManagerImpl$deleteFiles$filesToDelete$1.$aliveUserFilePrefix = arrayList;
        VarHandle.storeStoreFence();
        File[] fileArrListFiles = file.listFiles(userFileManagerImpl$deleteFiles$filesToDelete$1);
        if (fileArrListFiles == null) {
            Log.i("UserFileManagerImpl", "Empty directory: " + file.getPath());
            return;
        }
        for (File file2 : fileArrListFiles) {
            Log.i("UserFileManagerImpl", "Deleting file: " + file2.getPath());
            try {
                file2.delete();
            } catch (Exception e) {
                Log.e("UserFileManagerImpl", "Deletion failed.", e);
            }
        }
    }

    public static void deleteParentDirsIfEmpty(File file) {
        if (file == null || file.listFiles().length != 0) {
            return;
        }
        File parentFile = file.getParentFile();
        boolean zAreEqual = Intrinsics.areEqual(file.getName(), "UserFileManager");
        file.delete();
        if (zAreEqual) {
            return;
        }
        deleteParentDirsIfEmpty(parentFile);
    }

    public static void migrate(File file, File file2) {
        if (file2.exists()) {
            try {
                File parentFile = file2.getParentFile();
                file2.renameTo(file);
                deleteParentDirsIfEmpty(parentFile);
            } catch (Exception e) {
                Log.e("UserFileManagerImpl", "Failed to rename and delete " + file2.getPath(), e);
            }
        }
    }

    public final void clearDeletedUserData$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        UserFileManagerImpl$clearDeletedUserData$1 userFileManagerImpl$clearDeletedUserData$1 = new UserFileManagerImpl$clearDeletedUserData$1();
        userFileManagerImpl$clearDeletedUserData$1.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.backgroundExecutor).execute(userFileManagerImpl$clearDeletedUserData$1);
    }

    public final File getFile(int i, String str) {
        File file = new File(this.context.getFilesDir(), Companion.createFile(i, str).getPath());
        File fileBuildPath = new UserHandle(i).isSystem() ? null : Environment.buildPath(this.context.getFilesDir(), new String[]{"UserFileManager", String.valueOf(i), "files", str});
        if (fileBuildPath != null) {
            migrate(file, fileBuildPath);
        }
        return file;
    }

    public final SharedPreferences getSharedPreferences$1(int i, String str) {
        File fileCreateFile = Companion.createFile(i, str);
        File fileBuildPath = new UserHandle(i).isSystem() ? null : Environment.buildPath(this.context.getFilesDir(), new String[]{"UserFileManager", String.valueOf(i), "shared_prefs", str.concat(".xml")});
        if (fileBuildPath != null) {
            File fileBuildPath2 = Environment.buildPath(this.context.getDataDir(), new String[]{"shared_prefs", TextUndoManager$$ExternalSyntheticOutline0.m(fileCreateFile.getPath(), ".xml")});
            fileBuildPath2.getClass();
            migrate(fileBuildPath2, fileBuildPath);
        }
        return this.context.getSharedPreferences(fileCreateFile.getPath(), 0);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        clearDeletedUserData$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_REMOVED");
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.broadcastReceiver, intentFilter, this.backgroundExecutor, null, 0, 56);
    }
}
