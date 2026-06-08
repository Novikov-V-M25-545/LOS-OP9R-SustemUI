package com.android.systemui.dreams.homecontrols;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.service.dreams.DreamService;
import android.window.TaskFragmentCreationParams;
import android.window.TaskFragmentOrganizerToken;
import android.window.WindowContainerTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ServiceLifecycleDispatcher;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dreams.homecontrols.HomeControlsDreamServiceImpl;
import com.android.systemui.dreams.homecontrols.service.TaskFragmentComponent;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsDreamService extends DreamService implements LifecycleOwner {
    public final ServiceLifecycleDispatcher dispatcher = new ServiceLifecycleDispatcher(this);
    public final HomeControlsDreamServiceImpl.Factory factory;
    public final Lazy impl$delegate;

    public HomeControlsDreamService(HomeControlsDreamServiceImpl.Factory factory) {
        this.factory = factory;
        HomeControlsDreamService$$ExternalSyntheticLambda0 homeControlsDreamService$$ExternalSyntheticLambda0 = new HomeControlsDreamService$$ExternalSyntheticLambda0();
        homeControlsDreamService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.impl$delegate = LazyKt__LazyJVMKt.lazy(homeControlsDreamService$$ExternalSyntheticLambda0);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.dispatcher.registry;
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = (HomeControlsDreamServiceImpl) this.impl$delegate.getValue();
        Activity activity = homeControlsDreamServiceImpl.service.getActivity();
        if (activity == null) {
            homeControlsDreamServiceImpl.service.finish();
            return;
        }
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass162 anonymousClass162 = homeControlsDreamServiceImpl.taskFragmentFactory;
        HomeControlsDreamServiceImpl$$ExternalSyntheticLambda0 homeControlsDreamServiceImpl$$ExternalSyntheticLambda0 = new HomeControlsDreamServiceImpl$$ExternalSyntheticLambda0();
        homeControlsDreamServiceImpl$$ExternalSyntheticLambda0.f$0 = homeControlsDreamServiceImpl;
        VarHandle.storeStoreFence();
        HomeControlsDreamServiceImpl$onAttachedToWindow$2 homeControlsDreamServiceImpl$onAttachedToWindow$2 = new HomeControlsDreamServiceImpl$onAttachedToWindow$2(1, homeControlsDreamServiceImpl, HomeControlsDreamServiceImpl.class, "onTaskFragmentInfoChanged", "onTaskFragmentInfoChanged(Landroid/window/TaskFragmentInfo;)V", 0);
        HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1 homeControlsDreamServiceImpl$$ExternalSyntheticLambda1 = new HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1(0);
        homeControlsDreamServiceImpl$$ExternalSyntheticLambda1.f$0 = homeControlsDreamServiceImpl;
        VarHandle.storeStoreFence();
        TaskFragmentComponent taskFragmentComponentCreate = anonymousClass162.create(activity, homeControlsDreamServiceImpl$$ExternalSyntheticLambda0, homeControlsDreamServiceImpl$onAttachedToWindow$2, homeControlsDreamServiceImpl$$ExternalSyntheticLambda1);
        TaskFragmentComponent.Organizer organizer = taskFragmentComponentCreate.organizer;
        TaskFragmentOrganizerToken organizerToken = organizer.getOrganizerToken();
        Binder binder = taskFragmentComponentCreate.fragmentToken;
        IBinder activityToken = taskFragmentComponentCreate.activity.getActivityToken();
        activityToken.getClass();
        organizer.applyTransaction(new WindowContainerTransaction().createTaskFragment(new TaskFragmentCreationParams.Builder(organizerToken, binder, activityToken).setInitialRelativeBounds(new Rect()).setWindowingMode(1).build()), 6, false);
        homeControlsDreamServiceImpl.taskFragmentComponent = taskFragmentComponentCreate;
        ((WakeLock) homeControlsDreamServiceImpl.wakeLock$delegate.getValue()).acquire("HomeControlsDreamServiceImpl");
    }

    @Override // android.service.dreams.DreamService, android.app.Service
    public final void onCreate() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_CREATE);
        super.onCreate();
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_STOP);
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_DESTROY);
        super.onDetachedFromWindow();
        HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = (HomeControlsDreamServiceImpl) this.impl$delegate.getValue();
        ((WakeLock) homeControlsDreamServiceImpl.wakeLock$delegate.getValue()).release("HomeControlsDreamServiceImpl");
        TaskFragmentComponent taskFragmentComponent = homeControlsDreamServiceImpl.taskFragmentComponent;
        if (taskFragmentComponent == null) {
            taskFragmentComponent = null;
        }
        taskFragmentComponent.organizer.unregisterOrganizer();
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStarted() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_START);
        super.onDreamingStarted();
    }
}
