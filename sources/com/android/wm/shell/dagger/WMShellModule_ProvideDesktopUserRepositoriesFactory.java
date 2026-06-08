package com.android.wm.shell.dagger;

import android.content.pm.UserInfo;
import android.os.UserManager;
import android.window.DesktopModeFlags;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DesktopUserRepositories$desktopRepoByUserId$1;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopUserRepositoriesFactory implements Provider {
    public static DesktopUserRepositories provideDesktopUserRepositories(ShellInit shellInit, ShellController shellController, DesktopPersistentRepository desktopPersistentRepository, DesktopRepositoryInitializerImpl desktopRepositoryInitializerImpl, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, UserManager userManager, DesktopState desktopState, DesktopConfig desktopConfig) {
        DesktopUserRepositories desktopUserRepositories = new DesktopUserRepositories();
        desktopUserRepositories.shellController = shellController;
        desktopUserRepositories.persistentRepository = desktopPersistentRepository;
        desktopUserRepositories.repositoryInitializer = desktopRepositoryInitializerImpl;
        desktopUserRepositories.mainCoroutineScope = coroutineScope;
        desktopUserRepositories.bgCoroutineScope = coroutineScope2;
        desktopUserRepositories.userManager = userManager;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        desktopUserRepositories.userIdToProfileIdsMap = linkedHashMap;
        desktopUserRepositories.desktopRepoByUserId = new DesktopUserRepositories$desktopRepoByUserId$1(desktopUserRepositories, desktopConfig);
        desktopUserRepositories.userId = shellController.mUserId;
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_HSUM.isTrue()) {
            Integer numValueOf = Integer.valueOf(desktopUserRepositories.userId);
            List profiles = userManager.getProfiles(desktopUserRepositories.userId);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(profiles, 10));
            Iterator it = profiles.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
            }
            linkedHashMap.put(numValueOf, arrayList);
        }
        if (!desktopState.canEnterDesktopMode()) {
            VarHandle.storeStoreFence();
            return desktopUserRepositories;
        }
        DesktopUserRepositories.AnonymousClass2 anonymousClass2 = new DesktopUserRepositories.AnonymousClass2();
        anonymousClass2.$tmp0 = desktopUserRepositories;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass2, desktopUserRepositories);
        VarHandle.storeStoreFence();
        return desktopUserRepositories;
    }
}
