package com.android.systemui.controls.controller;

import android.app.PendingIntent;
import android.app.backup.BackupManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.UserHandle;
import android.service.controls.Control;
import android.util.Log;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl.LoadSubscriber;
import com.android.systemui.controls.controller.ControlsProviderLifecycleManager;
import com.android.systemui.controls.management.ControlsFavoritingActivity$loadControls$1$1;
import com.android.systemui.controls.management.ControlsFavoritingActivity$loadControls$1$2;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import com.android.systemui.controls.ui.ControlsUiController;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl$seedFavorites$2;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsControllerImpl implements Dumpable, ControlsController {
    public final AuthorizedPanelsRepositoryImpl authorizedPanelsRepository;
    public final AuxiliaryPersistenceWrapper auxiliaryPersistenceWrapper;
    public final ControlsBindingControllerImpl bindingController;
    public final Context context;
    public UserHandle currentUser;
    public final DelayableExecutor executor;
    public final ControlsListingController listingController;
    public final ControlsFavoritePersistenceWrapper persistenceWrapper;
    public final ControlsControllerImpl$restoreFinishedReceiver$1 restoreFinishedReceiver;
    public final List seedingCallbacks = new ArrayList();
    public boolean seedingInProgress;
    public final SelectedComponentRepositoryImpl selectedComponentRepository;
    public final ControlsUiController uiController;
    public boolean userChanging;
    public final UserFileManager userFileManager;
    public UserStructure userStructure;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public /* synthetic */ ControlsControllerImpl this$0;

        @Override // java.util.function.Supplier
        public final Object get() {
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            return new ControlsFavoritePersistenceWrapper(controlsControllerImpl.userStructure.file, controlsControllerImpl.executor, new BackupManager(this.this$0.userStructure.userContext));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$loadForComponent$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ControlsBindingController$LoadCallback {
        public /* synthetic */ ComponentName $componentName;
        public /* synthetic */ ControlsFavoritingActivity$loadControls$1$1 $dataCallback;
        public /* synthetic */ ControlsControllerImpl this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
            ComponentName componentName = this.$componentName;
            ControlsFavoritingActivity$loadControls$1$1 controlsFavoritingActivity$loadControls$1$1 = this.$dataCallback;
            ControlsControllerImpl$addFavorite$1 controlsControllerImpl$addFavorite$1 = new ControlsControllerImpl$addFavorite$1(2);
            controlsControllerImpl$addFavorite$1.$componentName = componentName;
            controlsControllerImpl$addFavorite$1.$structureName = (List) obj;
            controlsControllerImpl$addFavorite$1.this$0 = controlsControllerImpl;
            controlsControllerImpl$addFavorite$1.$controlInfo = controlsFavoritingActivity$loadControls$1$1;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$addFavorite$1);
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingController$LoadCallback
        public final void error(String str) {
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
            ComponentName componentName = this.$componentName;
            ControlsFavoritingActivity$loadControls$1$1 controlsFavoritingActivity$loadControls$1$1 = this.$dataCallback;
            ControlsControllerImpl$refreshStatus$1 controlsControllerImpl$refreshStatus$1 = new ControlsControllerImpl$refreshStatus$1(1);
            controlsControllerImpl$refreshStatus$1.$componentName = componentName;
            controlsControllerImpl$refreshStatus$1.$control = controlsFavoritingActivity$loadControls$1$1;
            controlsControllerImpl$refreshStatus$1.this$0 = controlsControllerImpl;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$refreshStatus$1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$startSeeding$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06371 implements ControlsBindingController$LoadCallback {
        public /* synthetic */ DeviceControlsControllerImpl$seedFavorites$2 $callback;
        public /* synthetic */ ComponentName $componentName;
        public /* synthetic */ boolean $didAnyFail;
        public /* synthetic */ List $remaining;
        public /* synthetic */ ControlsControllerImpl this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
            DeviceControlsControllerImpl$seedFavorites$2 deviceControlsControllerImpl$seedFavorites$2 = this.$callback;
            ComponentName componentName = this.$componentName;
            List list = this.$remaining;
            boolean z = this.$didAnyFail;
            ControlsControllerImpl$startSeeding$1$accept$1 controlsControllerImpl$startSeeding$1$accept$1 = new ControlsControllerImpl$startSeeding$1$accept$1();
            controlsControllerImpl$startSeeding$1$accept$1.$controls = (List) obj;
            controlsControllerImpl$startSeeding$1$accept$1.this$0 = controlsControllerImpl;
            controlsControllerImpl$startSeeding$1$accept$1.$callback = deviceControlsControllerImpl$seedFavorites$2;
            controlsControllerImpl$startSeeding$1$accept$1.$componentName = componentName;
            controlsControllerImpl$startSeeding$1$accept$1.$remaining = list;
            controlsControllerImpl$startSeeding$1$accept$1.$didAnyFail = z;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$startSeeding$1$accept$1);
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingController$LoadCallback
        public final void error(String str) {
            Log.e("ControlsControllerImpl", "Unable to seed favorites: " + str);
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
            DeviceControlsControllerImpl$seedFavorites$2 deviceControlsControllerImpl$seedFavorites$2 = this.$callback;
            ComponentName componentName = this.$componentName;
            List list = this.$remaining;
            ControlsControllerImpl$addFavorite$1 controlsControllerImpl$addFavorite$1 = new ControlsControllerImpl$addFavorite$1(3);
            controlsControllerImpl$addFavorite$1.$structureName = deviceControlsControllerImpl$seedFavorites$2;
            controlsControllerImpl$addFavorite$1.$componentName = componentName;
            controlsControllerImpl$addFavorite$1.this$0 = controlsControllerImpl;
            controlsControllerImpl$addFavorite$1.$controlInfo = list;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$addFavorite$1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.BroadcastReceiver, com.android.systemui.controls.controller.ControlsControllerImpl$restoreFinishedReceiver$1] */
    public ControlsControllerImpl(Context context, DelayableExecutor delayableExecutor, ControlsUiController controlsUiController, SelectedComponentRepositoryImpl selectedComponentRepositoryImpl, ControlsBindingControllerImpl controlsBindingControllerImpl, ControlsListingController controlsListingController, UserFileManager userFileManager, UserTracker userTracker, AuthorizedPanelsRepositoryImpl authorizedPanelsRepositoryImpl, Optional optional, DumpManager dumpManager) {
        this.context = context;
        this.executor = delayableExecutor;
        this.uiController = controlsUiController;
        this.selectedComponentRepository = selectedComponentRepositoryImpl;
        this.bindingController = controlsBindingControllerImpl;
        this.listingController = controlsListingController;
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        this.authorizedPanelsRepository = authorizedPanelsRepositoryImpl;
        this.userChanging = true;
        UserHandle userHandle = ((UserTrackerImpl) userTracker).getUserHandle();
        this.currentUser = userHandle;
        this.userStructure = new UserStructure(context, userHandle, userFileManager);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.persistenceWrapper = (ControlsFavoritePersistenceWrapper) optional.orElseGet(anonymousClass1);
        this.auxiliaryPersistenceWrapper = new AuxiliaryPersistenceWrapper(new ControlsFavoritePersistenceWrapper(this.userStructure.auxiliaryFile, delayableExecutor, null));
        ?? r1 = new BroadcastReceiver() { // from class: com.android.systemui.controls.controller.ControlsControllerImpl$restoreFinishedReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (intent.getIntExtra("android.intent.extra.USER_ID", -10000) == this.this$0.currentUser.getIdentifier()) {
                    ControlsControllerImpl controlsControllerImpl = this.this$0;
                    DelayableExecutor delayableExecutor2 = controlsControllerImpl.executor;
                    ControlsControllerImpl$restoreFinishedReceiver$1$onReceive$1 controlsControllerImpl$restoreFinishedReceiver$1$onReceive$1 = new ControlsControllerImpl$restoreFinishedReceiver$1$onReceive$1();
                    controlsControllerImpl$restoreFinishedReceiver$1$onReceive$1.this$0 = controlsControllerImpl;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor2).execute(controlsControllerImpl$restoreFinishedReceiver$1$onReceive$1);
                }
            }
        };
        this.restoreFinishedReceiver = r1;
        new ContentObserver() { // from class: com.android.systemui.controls.controller.ControlsControllerImpl$settingObserver$1
            {
                super(null);
            }

            public final void onChange(boolean z, Collection collection, int i, int i2) {
                ControlsControllerImpl controlsControllerImpl = this.this$0;
                if (controlsControllerImpl.userChanging || i2 != controlsControllerImpl.currentUser.getIdentifier()) {
                    return;
                }
                this.this$0.resetFavorites();
            }
        };
        ControlsControllerImpl$listingCallback$1 controlsControllerImpl$listingCallback$1 = new ControlsControllerImpl$listingCallback$1();
        controlsControllerImpl$listingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerDumpable(this);
        resetFavorites();
        this.userChanging = false;
        context.registerReceiver(r1, new IntentFilter("com.android.systemui.backup.RESTORE_FINISHED"), "com.android.systemui.permission.SELF", null, 4);
        ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) controlsListingController;
        controlsListingControllerImpl.getClass();
        controlsListingControllerImpl.addCallback((ControlsListingController.ControlsListingCallback) controlsControllerImpl$listingCallback$1);
    }

    public final boolean confirmAvailability() {
        if (!this.userChanging) {
            return true;
        }
        Log.w("ControlsControllerImpl", "Controls not available while user is changing");
        return false;
    }

    public final ControlStatus createRemovedStatus(ComponentName componentName, ControlInfo controlInfo, CharSequence charSequence, boolean z) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(componentName.getPackageName());
        return new ControlStatus(new Control.StatelessBuilder(controlInfo.controlId, PendingIntent.getActivity(this.context, componentName.hashCode(), intent, 67108864)).setTitle(controlInfo.controlTitle).setSubtitle(controlInfo.controlSubtitle).setStructure(charSequence).setDeviceType(controlInfo.deviceType).build(), componentName, true, z);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ControlsController state:");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  Changing users: ", this.userChanging);
        printWriter.println("  Current user: " + this.currentUser.getIdentifier());
        printWriter.println("  Favorites:");
        for (StructureInfo structureInfo : Favorites.getAllStructures()) {
            printWriter.println("    " + structureInfo);
            Iterator it = structureInfo.controls.iterator();
            while (it.hasNext()) {
                printWriter.println("      " + ((ControlInfo) it.next()));
            }
        }
        printWriter.println(this.bindingController.toString());
    }

    public final void loadForComponent(ComponentName componentName, ControlsFavoritingActivity$loadControls$1$1 controlsFavoritingActivity$loadControls$1$1, ControlsFavoritingActivity$loadControls$1$2 controlsFavoritingActivity$loadControls$1$2) {
        if (!confirmAvailability()) {
            int i = 1;
            if (this.userChanging) {
                ControlsControllerImpl$addFavorite$1 controlsControllerImpl$addFavorite$1 = new ControlsControllerImpl$addFavorite$1(i);
                controlsControllerImpl$addFavorite$1.this$0 = this;
                controlsControllerImpl$addFavorite$1.$componentName = componentName;
                controlsControllerImpl$addFavorite$1.$structureName = controlsFavoritingActivity$loadControls$1$1;
                controlsControllerImpl$addFavorite$1.$controlInfo = controlsFavoritingActivity$loadControls$1$2;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) this.executor).executeDelayed(controlsControllerImpl$addFavorite$1, 500L, TimeUnit.MILLISECONDS);
            }
            EmptyList emptyList = EmptyList.INSTANCE;
            ControlsControllerKt$createLoadDataObject$1 controlsControllerKt$createLoadDataObject$1 = new ControlsControllerKt$createLoadDataObject$1();
            controlsControllerKt$createLoadDataObject$1.allControls = emptyList;
            controlsControllerKt$createLoadDataObject$1.favoritesIds = emptyList;
            controlsControllerKt$createLoadDataObject$1.errorOnLoad = true;
            VarHandle.storeStoreFence();
            controlsFavoritingActivity$loadControls$1$1.accept(controlsControllerKt$createLoadDataObject$1);
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$componentName = componentName;
        anonymousClass2.$dataCallback = controlsFavoritingActivity$loadControls$1$1;
        VarHandle.storeStoreFence();
        ControlsBindingControllerImpl controlsBindingControllerImpl = this.bindingController;
        ControlsBindingControllerImpl.LoadSubscriber loadSubscriber = controlsBindingControllerImpl.loadSubscriber;
        ControlsBindingControllerImpl.LoadSubscriber loadSubscriber2 = controlsBindingControllerImpl.new LoadSubscriber(anonymousClass2, 100000L);
        controlsBindingControllerImpl.loadSubscriber = loadSubscriber2;
        ControlsProviderLifecycleManager controlsProviderLifecycleManagerRetrieveLifecycleManager = controlsBindingControllerImpl.retrieveLifecycleManager(componentName);
        DelayableExecutor delayableExecutor = controlsProviderLifecycleManagerRetrieveLifecycleManager.executor;
        int i2 = 0;
        ControlsProviderLifecycleManager$maybeBindAndLoad$1 controlsProviderLifecycleManager$maybeBindAndLoad$1 = new ControlsProviderLifecycleManager$maybeBindAndLoad$1(i2);
        controlsProviderLifecycleManager$maybeBindAndLoad$1.this$0 = controlsProviderLifecycleManagerRetrieveLifecycleManager;
        controlsProviderLifecycleManager$maybeBindAndLoad$1.$subscriber = loadSubscriber2;
        VarHandle.storeStoreFence();
        controlsProviderLifecycleManagerRetrieveLifecycleManager.onLoadCanceller = ((ExecutorImpl) delayableExecutor).executeDelayed(controlsProviderLifecycleManager$maybeBindAndLoad$1, 20L, TimeUnit.SECONDS);
        controlsProviderLifecycleManagerRetrieveLifecycleManager.invokeOrQueue(new ControlsProviderLifecycleManager.Load(controlsProviderLifecycleManagerRetrieveLifecycleManager, loadSubscriber2, i2));
        ControlsBindingControllerImpl$LoadSubscriber$loadCancel$1 controlsBindingControllerImpl$LoadSubscriber$loadCancel$1 = new ControlsBindingControllerImpl$LoadSubscriber$loadCancel$1();
        controlsBindingControllerImpl$LoadSubscriber$loadCancel$1.this$0 = loadSubscriber2;
        VarHandle.storeStoreFence();
        controlsFavoritingActivity$loadControls$1$2.this$0.cancelLoadRunnable = controlsBindingControllerImpl$LoadSubscriber$loadCancel$1;
    }

    public final void resetFavorites() {
        Map map = Favorites.favMap;
        Favorites.favMap = MapsKt.emptyMap();
        List favorites = this.persistenceWrapper.readFavorites();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : favorites) {
            ComponentName componentName = ((StructureInfo) obj).componentName;
            Object arrayList = linkedHashMap.get(componentName);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(componentName, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Favorites.favMap = linkedHashMap;
        List allStructures = Favorites.getAllStructures();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allStructures, 10));
        Iterator it = allStructures.iterator();
        while (it.hasNext()) {
            arrayList2.add(((StructureInfo) it.next()).componentName.getPackageName());
        }
        this.authorizedPanelsRepository.addAuthorizedPanels(CollectionsKt.toSet(arrayList2));
    }

    public final void seedFavoritesForComponents(List list, DeviceControlsControllerImpl$seedFavorites$2 deviceControlsControllerImpl$seedFavorites$2) {
        if (this.seedingInProgress || list.isEmpty()) {
            return;
        }
        if (confirmAvailability()) {
            this.seedingInProgress = true;
            startSeeding(list, deviceControlsControllerImpl$seedFavorites$2, false);
            return;
        }
        if (!this.userChanging) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                deviceControlsControllerImpl$seedFavorites$2.accept(new SeedResponse(((ComponentName) it.next()).getPackageName(), false));
            }
            return;
        }
        ControlsControllerImpl$refreshStatus$1 controlsControllerImpl$refreshStatus$1 = new ControlsControllerImpl$refreshStatus$1(2);
        controlsControllerImpl$refreshStatus$1.this$0 = this;
        controlsControllerImpl$refreshStatus$1.$componentName = list;
        controlsControllerImpl$refreshStatus$1.$control = deviceControlsControllerImpl$seedFavorites$2;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.executor).executeDelayed(controlsControllerImpl$refreshStatus$1, 500L, TimeUnit.MILLISECONDS);
    }

    public final void setPreferredSelection(SelectedItem.PanelItem panelItem) {
        String string = panelItem.name.toString();
        ComponentName componentName = panelItem.componentName;
        SelectedComponentRepositoryImpl selectedComponentRepositoryImpl = this.selectedComponentRepository;
        selectedComponentRepositoryImpl.getSharedPreferencesForUser(((UserTrackerImpl) selectedComponentRepositoryImpl.userTracker).getUserId()).edit().putString("controls_component", componentName != null ? componentName.flattenToString() : null).putString("controls_structure", string).putBoolean("controls_is_panel", true).apply();
    }

    public final void startSeeding(List list, DeviceControlsControllerImpl$seedFavorites$2 deviceControlsControllerImpl$seedFavorites$2, boolean z) {
        int i = 1;
        if (list.isEmpty()) {
            boolean z2 = !z;
            this.seedingInProgress = false;
            Iterator it = this.seedingCallbacks.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Boolean.valueOf(z2));
            }
            this.seedingCallbacks.clear();
            return;
        }
        ComponentName componentName = (ComponentName) list.get(0);
        Log.d("ControlsControllerImpl", "Beginning request to seed favorites for: " + componentName);
        List listDrop = CollectionsKt.drop(list, 1);
        C06371 c06371 = new C06371();
        c06371.this$0 = this;
        c06371.$callback = deviceControlsControllerImpl$seedFavorites$2;
        c06371.$componentName = componentName;
        c06371.$remaining = listDrop;
        c06371.$didAnyFail = z;
        VarHandle.storeStoreFence();
        ControlsBindingControllerImpl controlsBindingControllerImpl = this.bindingController;
        ControlsBindingControllerImpl.LoadSubscriber loadSubscriber = controlsBindingControllerImpl.loadSubscriber;
        ControlsBindingControllerImpl.LoadSubscriber loadSubscriber2 = controlsBindingControllerImpl.new LoadSubscriber(c06371, 36L);
        controlsBindingControllerImpl.loadSubscriber = loadSubscriber2;
        ControlsProviderLifecycleManager controlsProviderLifecycleManagerRetrieveLifecycleManager = controlsBindingControllerImpl.retrieveLifecycleManager(componentName);
        DelayableExecutor delayableExecutor = controlsProviderLifecycleManagerRetrieveLifecycleManager.executor;
        ControlsProviderLifecycleManager$maybeBindAndLoad$1 controlsProviderLifecycleManager$maybeBindAndLoad$1 = new ControlsProviderLifecycleManager$maybeBindAndLoad$1(i);
        controlsProviderLifecycleManager$maybeBindAndLoad$1.this$0 = controlsProviderLifecycleManagerRetrieveLifecycleManager;
        controlsProviderLifecycleManager$maybeBindAndLoad$1.$subscriber = loadSubscriber2;
        VarHandle.storeStoreFence();
        controlsProviderLifecycleManagerRetrieveLifecycleManager.onLoadCanceller = ((ExecutorImpl) delayableExecutor).executeDelayed(controlsProviderLifecycleManager$maybeBindAndLoad$1, 20L, TimeUnit.SECONDS);
        controlsProviderLifecycleManagerRetrieveLifecycleManager.invokeOrQueue(new ControlsProviderLifecycleManager.Load(controlsProviderLifecycleManagerRetrieveLifecycleManager, loadSubscriber2, i));
    }

    public static /* synthetic */ void getAuxiliaryPersistenceWrapper$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getRestoreFinishedReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getSettingObserver$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
