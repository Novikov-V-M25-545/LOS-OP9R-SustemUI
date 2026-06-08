package com.android.systemui.controls.start;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.data.repository.PackageChangeRepositoryImpl;
import com.android.systemui.common.data.repository.PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1;
import com.android.systemui.common.domain.interactor.PackageChangeInteractor;
import com.android.systemui.common.domain.interactor.PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1;
import com.android.systemui.common.domain.interactor.PackageChangeInteractor$packageChangedInternal$$inlined$filter$1;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import com.android.systemui.controls.ui.ControlsUiControllerImpl;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsStartable implements CoreStartable {
    public final AuthorizedPanelsRepositoryImpl authorizedPanelsRepository;
    public final CoroutineDispatcher bgDispatcher;
    public final BroadcastDispatcher broadcastDispatcher;
    public final ControlsComponent controlsComponent;
    public final Executor executor;
    public final PackageChangeInteractor packageChangeInteractor;
    public Job packageJob;
    public final CoroutineScope scope;
    public final SelectedComponentRepositoryImpl selectedComponentRepository;
    public final UserManager userManager;
    public final UserTracker userTracker;
    public final ControlsStartable$userTrackerCallback$1 userTrackerCallback;

    /* JADX INFO: renamed from: com.android.systemui.controls.start.ControlsStartable$onBootCompleted$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ ControlsStartable $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            ControlsStartable.access$startForUser(this.$tmp0);
        }
    }

    public ControlsStartable(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Executor executor, ControlsComponent controlsComponent, UserTracker userTracker, AuthorizedPanelsRepositoryImpl authorizedPanelsRepositoryImpl, SelectedComponentRepositoryImpl selectedComponentRepositoryImpl, PackageChangeInteractor packageChangeInteractor, UserManager userManager, BroadcastDispatcher broadcastDispatcher) {
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.executor = executor;
        this.controlsComponent = controlsComponent;
        this.userTracker = userTracker;
        this.authorizedPanelsRepository = authorizedPanelsRepositoryImpl;
        this.selectedComponentRepository = selectedComponentRepositoryImpl;
        this.packageChangeInteractor = packageChangeInteractor;
        this.userManager = userManager;
        this.broadcastDispatcher = broadcastDispatcher;
        ControlsStartable$userTrackerCallback$1 controlsStartable$userTrackerCallback$1 = new ControlsStartable$userTrackerCallback$1();
        controlsStartable$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsStartable$userTrackerCallback$1;
    }

    public static final void access$startForUser(final ControlsStartable controlsStartable) {
        Flow flowTransformLatest;
        ControlsServiceInfo controlsServiceInfo;
        Object obj;
        UserTracker userTracker = controlsStartable.userTracker;
        ControlsComponent controlsComponent = controlsStartable.controlsComponent;
        ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) ((ControlsListingController) controlsComponent.controlsListingController.get());
        PackageManager packageManager = controlsListingControllerImpl.context.getPackageManager();
        Intent intent = new Intent("android.service.controls.ControlsProviderService");
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) controlsListingControllerImpl.userTracker;
        List listQueryIntentServicesAsUser = packageManager.queryIntentServicesAsUser(intent, PackageManager.ResolveInfoFlags.of(786564), userTrackerImpl.getUserHandle());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listQueryIntentServicesAsUser, 10));
        Iterator it = listQueryIntentServicesAsUser.iterator();
        while (it.hasNext()) {
            arrayList.add(new ControlsServiceInfo(userTrackerImpl.getUserContext(), ((ResolveInfo) it.next()).serviceInfo));
        }
        controlsListingControllerImpl.updateServices(arrayList);
        SelectedComponentRepositoryImpl selectedComponentRepositoryImpl = controlsStartable.selectedComponentRepository;
        if (selectedComponentRepositoryImpl.getSharedPreferencesForUser(((UserTrackerImpl) selectedComponentRepositoryImpl.userTracker).getUserId()).getBoolean("should_add_default_panel", true)) {
            if (Intrinsics.areEqual(((ControlsUiControllerImpl) ((ControlsControllerImpl) ((ControlsController) controlsComponent.controlsController.get())).uiController).getPreferredSelectedItem(Favorites.getAllStructures()), SelectedItem.EMPTY_SELECTION)) {
                List currentServices = ((ControlsListingControllerImpl) ((ControlsListingController) controlsComponent.controlsListingController.get())).getCurrentServices();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : currentServices) {
                    if (((ControlsServiceInfo) obj2).panelActivity != null) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it2 = ArraysKt.toSet(controlsStartable.authorizedPanelsRepository.context.getResources().getStringArray(R.array.config_controlsPreferredPackages)).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        controlsServiceInfo = null;
                        break;
                    }
                    String str = (String) it2.next();
                    int size = arrayList2.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList2.get(i);
                        i++;
                        if (Intrinsics.areEqual(((ControlsServiceInfo) obj).componentName.getPackageName(), str)) {
                            break;
                        }
                    }
                    controlsServiceInfo = (ControlsServiceInfo) obj;
                    if (controlsServiceInfo != null) {
                        break;
                    }
                }
                if (controlsServiceInfo != null) {
                    ((ControlsControllerImpl) ((ControlsController) controlsComponent.controlsController.get())).setPreferredSelection(new SelectedItem.PanelItem(controlsServiceInfo.componentName, controlsServiceInfo.loadLabel()));
                }
            }
        }
        UserTrackerImpl userTrackerImpl2 = (UserTrackerImpl) userTracker;
        if (controlsStartable.userManager.isUserUnlocked(userTrackerImpl2.getUserId())) {
            controlsStartable.bindToPanelInternal();
        } else {
            BroadcastDispatcher.registerReceiver$default(controlsStartable.broadcastDispatcher, new BroadcastReceiver() { // from class: com.android.systemui.controls.start.ControlsStartable$bindToPanel$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent2) {
                    ControlsStartable controlsStartable2 = this.this$0;
                    if (controlsStartable2.userManager.isUserUnlocked(((UserTrackerImpl) controlsStartable2.userTracker).getUserId())) {
                        this.this$0.bindToPanelInternal();
                        this.this$0.broadcastDispatcher.unregisterReceiver(this);
                    }
                }
            }, new IntentFilter("android.intent.action.USER_UNLOCKED"), controlsStartable.executor, userTrackerImpl2.getUserHandle(), 0, 48);
        }
        Job job = controlsStartable.packageJob;
        if (job != null) {
            job.cancel(null);
        }
        PackageChangeInteractor packageChangeInteractor = controlsStartable.packageChangeInteractor;
        UserHandle userHandle = userTrackerImpl2.getUserHandle();
        packageChangeInteractor.getClass();
        if (Intrinsics.areEqual(userHandle, UserHandle.CURRENT)) {
            flowTransformLatest = FlowKt.transformLatest(packageChangeInteractor.userInteractor.selectedUser, new PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1(null, packageChangeInteractor, null));
        } else {
            PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1 packageChangeRepositoryImpl$packageChanged$$inlined$filter$1PackageChanged = ((PackageChangeRepositoryImpl) packageChangeInteractor.packageChangeRepository).packageChanged(userHandle);
            PackageChangeInteractor$packageChangedInternal$$inlined$filter$1 packageChangeInteractor$packageChangedInternal$$inlined$filter$1 = new PackageChangeInteractor$packageChangedInternal$$inlined$filter$1();
            packageChangeInteractor$packageChangedInternal$$inlined$filter$1.$this_unsafeTransform$inlined = packageChangeRepositoryImpl$packageChanged$$inlined$filter$1PackageChanged;
            packageChangeInteractor$packageChangedInternal$$inlined$filter$1.$packageName$inlined = null;
            VarHandle.storeStoreFence();
            flowTransformLatest = packageChangeInteractor$packageChangedInternal$$inlined$filter$1;
        }
        ControlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1 controlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1 = new ControlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1();
        controlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        ControlsStartable$monitorPackageUninstall$$inlined$filter$1 controlsStartable$monitorPackageUninstall$$inlined$filter$1 = new ControlsStartable$monitorPackageUninstall$$inlined$filter$1();
        controlsStartable$monitorPackageUninstall$$inlined$filter$1.$this_unsafeTransform$inlined = controlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1;
        controlsStartable$monitorPackageUninstall$$inlined$filter$1.this$0 = controlsStartable;
        VarHandle.storeStoreFence();
        controlsStartable.packageJob = FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(controlsStartable$monitorPackageUninstall$$inlined$filter$1, new ControlsStartable$monitorPackageUninstall$2(controlsStartable, null)), controlsStartable.bgDispatcher), controlsStartable.scope);
    }

    public final void bindToPanelInternal() {
        Object obj;
        ControlsComponent controlsComponent = this.controlsComponent;
        SelectedItem preferredSelectedItem = ((ControlsUiControllerImpl) ((ControlsControllerImpl) ((ControlsController) controlsComponent.controlsController.get())).uiController).getPreferredSelectedItem(Favorites.getAllStructures());
        List currentServices = ((ControlsListingControllerImpl) ((ControlsListingController) controlsComponent.controlsListingController.get())).getCurrentServices();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : currentServices) {
            if (((ControlsServiceInfo) obj2).panelActivity != null) {
                arrayList.add(obj2);
            }
        }
        if (preferredSelectedItem instanceof SelectedItem.PanelItem) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (Intrinsics.areEqual(((ControlsServiceInfo) obj).componentName, ((SelectedItem.PanelItem) preferredSelectedItem).componentName)) {
                    break;
                }
            }
            if (obj != null) {
                ControlsController controlsController = (ControlsController) controlsComponent.controlsController.get();
                ((ControlsControllerImpl) controlsController).bindingController.retrieveLifecycleManager(((SelectedItem.PanelItem) preferredSelectedItem).componentName).bindService(true, true);
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        if (this.controlsComponent.featureEnabled) {
            Executor executor = this.executor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$tmp0 = this;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
            ((UserTrackerImpl) this.userTracker).addCallback(this.userTrackerCallback, this.executor);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
