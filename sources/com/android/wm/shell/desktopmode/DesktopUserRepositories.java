package com.android.wm.shell.desktopmode;

import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserManager;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.UserChangeListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopUserRepositories implements UserChangeListener {
    public CoroutineScope bgCoroutineScope;
    public DesktopUserRepositories$desktopRepoByUserId$1 desktopRepoByUserId;
    public CoroutineScope mainCoroutineScope;
    public DesktopPersistentRepository persistentRepository;
    public DesktopRepositoryInitializerImpl repositoryInitializer;
    public ShellController shellController;
    public int userId;
    public Map userIdToProfileIdsMap;
    public UserManager userManager;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopUserRepositories$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements Runnable {
        public /* synthetic */ DesktopUserRepositories $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopUserRepositories desktopUserRepositories = this.$tmp0;
            desktopUserRepositories.repositoryInitializer.initialize(desktopUserRepositories);
            ShellController shellController = desktopUserRepositories.shellController;
            shellController.addUserChangeListener(desktopUserRepositories);
            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue() && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                int i = shellController.mUserId;
                desktopUserRepositories.userId = i;
                Map map = desktopUserRepositories.userIdToProfileIdsMap;
                Integer numValueOf = Integer.valueOf(i);
                List list = shellController.mProfiles;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
                }
                map.put(numValueOf, arrayList);
            }
        }
    }

    public static void logD$5(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopUserRepositories", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void forAllRepositories(Function1 function1) {
        DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$1 = this.desktopRepoByUserId;
        int size = desktopUserRepositories$desktopRepoByUserId$1.size();
        for (int i = 0; i < size; i++) {
            desktopUserRepositories$desktopRepoByUserId$1.keyAt(i);
            function1.invoke((DesktopRepository) desktopUserRepositories$desktopRepoByUserId$1.valueAt(i));
        }
    }

    public final DesktopRepository getCurrent() {
        return this.desktopRepoByUserId.getOrCreate(this.userId);
    }

    public final DesktopRepository getProfile(int i) {
        DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$1 = this.desktopRepoByUserId;
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue()) {
            for (Map.Entry entry : this.userIdToProfileIdsMap.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                if (((List) entry.getValue()).contains(Integer.valueOf(i))) {
                    return desktopUserRepositories$desktopRepoByUserId$1.getOrCreate(iIntValue);
                }
            }
        }
        return desktopUserRepositories$desktopRepoByUserId$1.getOrCreate(i);
    }

    public final Set getRepositoriesWithDeskId(int i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$1 = this.desktopRepoByUserId;
        int size = desktopUserRepositories$desktopRepoByUserId$1.size();
        for (int i2 = 0; i2 < size; i2++) {
            desktopUserRepositories$desktopRepoByUserId$1.keyAt(i2);
            DesktopRepository desktopRepository = (DesktopRepository) desktopUserRepositories$desktopRepoByUserId$1.valueAt(i2);
            if (desktopRepository.getAllDeskIds().contains(Integer.valueOf(i))) {
                linkedHashSet.add(desktopRepository);
            }
        }
        return linkedHashSet;
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        logD$5("onUserChanged previousUserId=%d, newUserId=%d", Integer.valueOf(this.userId), Integer.valueOf(i));
        this.userId = i;
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue()) {
            List aliveUsers = this.userManager.getAliveUsers();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aliveUsers, 10));
            Iterator it = aliveUsers.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
            }
            Set setKeySet = this.userIdToProfileIdsMap.keySet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setKeySet) {
                if (!arrayList.contains(Integer.valueOf(((Number) obj).intValue()))) {
                    arrayList2.add(obj);
                }
            }
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                int iIntValue = ((Number) obj2).intValue();
                this.userIdToProfileIdsMap.remove(Integer.valueOf(iIntValue));
                this.desktopRepoByUserId.remove(iIntValue);
            }
            BuildersKt.launch$default(this.mainCoroutineScope, null, null, new DesktopUserRepositories$sanitizeUsers$2(this, arrayList2, null), 3);
        }
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserProfilesChanged(List list) {
        logD$5("onUserProfilesChanged profiles=%s", list.toString());
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue()) {
            Map map = this.userIdToProfileIdsMap;
            Integer numValueOf = Integer.valueOf(this.userId);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
            }
            map.put(numValueOf, arrayList);
        }
    }
}
