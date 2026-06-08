package com.android.systemui.communal.widgets;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteCallbackList;
import android.os.UserHandle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleService;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.communal.data.repository.CommunalWidgetRepository;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManagerService extends LifecycleService {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final CommunalAppWidgetHost appWidgetHost;
    public final CommunalWidgetHost communalWidgetHost;
    public final Logger logger;
    public final WidgetListenerRegistry widgetListenersRegistry;
    public final CommunalWidgetRepository widgetRepository;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WidgetListenerRegistry extends RemoteCallbackList {
        public Map jobs;

        @Override // android.os.RemoteCallbackList
        public final void kill() {
            synchronized (this.jobs) {
                try {
                    Iterator it = this.jobs.values().iterator();
                    while (it.hasNext()) {
                        ((Job) it.next()).cancel(null);
                    }
                    this.jobs.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            super.kill();
        }

        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(IInterface iInterface) {
            IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener = (IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener) iInterface;
            synchronized (this.jobs) {
                Job job = (Job) TypeIntrinsics.asMutableMap(this.jobs).remove(iGlanceableHubWidgetsListener);
                if (job != null) {
                    job.cancel(null);
                }
            }
            super.onCallbackDied(iGlanceableHubWidgetsListener);
        }

        @Override // android.os.RemoteCallbackList
        public final boolean unregister(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
            synchronized (this.jobs) {
                Job job = (Job) TypeIntrinsics.asMutableMap(this.jobs).remove(iGlanceableHubWidgetsListener);
                if (job != null) {
                    job.cancel(null);
                }
            }
            return super.unregister(iGlanceableHubWidgetsListener);
        }
    }

    public GlanceableHubWidgetManagerService(CommunalWidgetRepository communalWidgetRepository, CommunalAppWidgetHost communalAppWidgetHost, CommunalWidgetHost communalWidgetHost, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper, LogBuffer logBuffer) {
        this.widgetRepository = communalWidgetRepository;
        this.appWidgetHost = communalAppWidgetHost;
        this.communalWidgetHost = communalWidgetHost;
        glanceableHubMultiUserHelper.getClass();
        this.logger = new Logger(logBuffer, "GlanceableHubWidgetManagerService");
        WidgetListenerRegistry widgetListenerRegistry = new WidgetListenerRegistry();
        widgetListenerRegistry.jobs = new LinkedHashMap();
        VarHandle.storeStoreFence();
        this.widgetListenersRegistry = widgetListenerRegistry;
    }

    public static final void access$addWidgetInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, ComponentName componentName, UserHandle userHandle, int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback iConfigureWidgetCallback) {
        GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1;
        if (componentName == null) {
            throw new IllegalStateException("Provider cannot be null");
        }
        if (userHandle == null) {
            throw new IllegalStateException("User cannot be null");
        }
        if (iConfigureWidgetCallback != null) {
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 = new GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1();
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1.$callback = iConfigureWidgetCallback;
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1.this$0 = glanceableHubWidgetManagerService;
            VarHandle.storeStoreFence();
        } else {
            glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 = null;
        }
        glanceableHubWidgetManagerService.widgetRepository.addWidget(componentName, userHandle, Integer.valueOf(i), glanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1);
    }

    public static final void access$addWidgetsListenerInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
        if (iGlanceableHubWidgetsListener == null) {
            throw new IllegalStateException("Listener cannot be null");
        }
        if (!iGlanceableHubWidgetsListener.asBinder().isBinderAlive()) {
            throw new IllegalStateException("Listener binder is dead");
        }
        Job jobLaunchIn = FlowKt.launchIn(FlowKt.onEach(glanceableHubWidgetManagerService.widgetRepository.getCommunalWidgets(), new GlanceableHubWidgetManagerService$addWidgetsListenerInternal$job$1(iGlanceableHubWidgetsListener, glanceableHubWidgetManagerService, null)), LifecycleKt.getCoroutineScope(glanceableHubWidgetManagerService.dispatcher.registry));
        WidgetListenerRegistry widgetListenerRegistry = glanceableHubWidgetManagerService.widgetListenersRegistry;
        if (!widgetListenerRegistry.register(iGlanceableHubWidgetsListener)) {
            ((JobSupport) jobLaunchIn).cancel(null);
            return;
        }
        synchronized (widgetListenerRegistry.jobs) {
            widgetListenerRegistry.jobs.put(iGlanceableHubWidgetsListener, jobLaunchIn);
        }
    }

    public static final void access$resizeWidgetInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int i, int i2, int[] iArr, int[] iArr2) {
        if (iArr == null || iArr2 == null) {
            throw new IllegalStateException("appWidgetIds and ranks cannot be null");
        }
        if (iArr.length != iArr2.length) {
            throw new IllegalStateException("appWidgetIds and ranks must be the same size");
        }
        glanceableHubWidgetManagerService.widgetRepository.resizeWidget(i, i2, MapsKt.toMap(ArraysKt.zip(iArr, iArr2)));
    }

    public static final void access$updateWidgetOrderInternal(GlanceableHubWidgetManagerService glanceableHubWidgetManagerService, int[] iArr, int[] iArr2) {
        if (iArr == null || iArr2 == null) {
            throw new IllegalStateException("appWidgetIds and ranks cannot be null");
        }
        if (iArr.length != iArr2.length) {
            throw new IllegalStateException("appWidgetIds and ranks must be the same size");
        }
        glanceableHubWidgetManagerService.widgetRepository.updateWidgetOrder(MapsKt.toMap(ArraysKt.zip(iArr, iArr2)));
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final IBinder onBind(Intent intent) {
        super.onBind(intent);
        return new WidgetManagerServiceBinder();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        Logger.i$default(this.logger, "Service created", null, 2, null);
        CommunalWidgetHost communalWidgetHost = this.communalWidgetHost;
        CommunalAppWidgetHost communalAppWidgetHost = communalWidgetHost.appWidgetHost;
        synchronized (communalAppWidgetHost.observers) {
            communalAppWidgetHost.observers.add(communalWidgetHost);
        }
        this.appWidgetHost.startListening();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Logger.i$default(this.logger, "Service destroyed", null, 2, null);
        this.appWidgetHost.stopListening();
        CommunalWidgetHost communalWidgetHost = this.communalWidgetHost;
        CommunalAppWidgetHost communalAppWidgetHost = communalWidgetHost.appWidgetHost;
        synchronized (communalAppWidgetHost.observers) {
            communalAppWidgetHost.observers.remove(communalWidgetHost);
        }
        this.widgetListenersRegistry.kill();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WidgetManagerServiceBinder extends Binder implements IGlanceableHubWidgetManagerService {
        public static final /* synthetic */ int $r8$clinit = 0;

        public WidgetManagerServiceBinder() {
            attachInterface(this, "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public final void addWidget(ComponentName componentName, UserHandle userHandle, int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback iConfigureWidgetCallback) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$addWidgetInternal(GlanceableHubWidgetManagerService.this, componentName, userHandle, i, iConfigureWidgetCallback);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public final void addWidgetsListener(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$addWidgetsListenerInternal(GlanceableHubWidgetManagerService.this, iGlanceableHubWidgetsListener);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public final void deleteWidget(int i) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.this.widgetRepository.deleteWidget(i);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
                return true;
            }
            IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener = null;
            IntentSender intentSenderForConfigureActivity = null;
            IGlanceableHubWidgetManagerService.IConfigureWidgetCallback iConfigureWidgetCallback = null;
            IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy = null;
            IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener2 = null;
            switch (i) {
                case 1:
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener)) {
                            IGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy iGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy = new IGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy();
                            iGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy.mRemote = strongBinder;
                            iGlanceableHubWidgetsListener = iGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy;
                        } else {
                            iGlanceableHubWidgetsListener = (IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener) iInterfaceQueryLocalInterface;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    addWidgetsListener(iGlanceableHubWidgetsListener);
                    return true;
                case 2:
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener)) {
                            IGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy iGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy2 = new IGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy();
                            iGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy2.mRemote = strongBinder2;
                            iGlanceableHubWidgetsListener2 = iGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy2;
                        } else {
                            iGlanceableHubWidgetsListener2 = (IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener) iInterfaceQueryLocalInterface2;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    removeWidgetsListener(iGlanceableHubWidgetsListener2);
                    return true;
                case 3:
                    int i3 = parcel.readInt();
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null) {
                        IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener");
                        if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy)) {
                            iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy = new IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy();
                            iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote = strongBinder3;
                        } else {
                            iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy = (IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy) iInterfaceQueryLocalInterface3;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        GlanceableHubWidgetManagerService glanceableHubWidgetManagerService = GlanceableHubWidgetManagerService.this;
                        if (iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy == null) {
                            int i4 = GlanceableHubWidgetManagerService.$r8$clinit;
                            throw new IllegalStateException("Listener cannot be null");
                        }
                        CommunalAppWidgetHost communalAppWidgetHost = glanceableHubWidgetManagerService.appWidgetHost;
                        GlanceableHubWidgetManagerService$createListener$1 glanceableHubWidgetManagerService$createListener$1 = new GlanceableHubWidgetManagerService$createListener$1();
                        glanceableHubWidgetManagerService$createListener$1.$listener = iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy;
                        glanceableHubWidgetManagerService$createListener$1.this$0 = glanceableHubWidgetManagerService;
                        VarHandle.storeStoreFence();
                        communalAppWidgetHost.setListener(i3, glanceableHubWidgetManagerService$createListener$1);
                        return true;
                    } finally {
                    }
                case 4:
                    int i5 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    long jClearCallingIdentity2 = Binder.clearCallingIdentity();
                    try {
                        GlanceableHubWidgetManagerService.this.appWidgetHost.removeListener(i5);
                        return true;
                    } finally {
                    }
                case 5:
                    ComponentName componentName = (ComponentName) parcel.readTypedObject(ComponentName.CREATOR);
                    UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
                    int i6 = parcel.readInt();
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null) {
                        IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback");
                        if (iInterfaceQueryLocalInterface4 == null || !(iInterfaceQueryLocalInterface4 instanceof IGlanceableHubWidgetManagerService.IConfigureWidgetCallback)) {
                            IGlanceableHubWidgetManagerService$IConfigureWidgetCallback$Stub$Proxy iGlanceableHubWidgetManagerService$IConfigureWidgetCallback$Stub$Proxy = new IGlanceableHubWidgetManagerService$IConfigureWidgetCallback$Stub$Proxy();
                            iGlanceableHubWidgetManagerService$IConfigureWidgetCallback$Stub$Proxy.mRemote = strongBinder4;
                            iConfigureWidgetCallback = iGlanceableHubWidgetManagerService$IConfigureWidgetCallback$Stub$Proxy;
                        } else {
                            iConfigureWidgetCallback = (IGlanceableHubWidgetManagerService.IConfigureWidgetCallback) iInterfaceQueryLocalInterface4;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    addWidget(componentName, userHandle, i6, iConfigureWidgetCallback);
                    return true;
                case 6:
                    int i7 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    deleteWidget(i7);
                    return true;
                case 7:
                    int[] iArrCreateIntArray = parcel.createIntArray();
                    int[] iArrCreateIntArray2 = parcel.createIntArray();
                    parcel.enforceNoDataAvail();
                    updateWidgetOrder(iArrCreateIntArray, iArrCreateIntArray2);
                    return true;
                case 8:
                    int i8 = parcel.readInt();
                    int i9 = parcel.readInt();
                    int[] iArrCreateIntArray3 = parcel.createIntArray();
                    int[] iArrCreateIntArray4 = parcel.createIntArray();
                    parcel.enforceNoDataAvail();
                    resizeWidget(i8, i9, iArrCreateIntArray3, iArrCreateIntArray4);
                    return true;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    int i10 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    long jClearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        GlanceableHubWidgetManagerService glanceableHubWidgetManagerService2 = GlanceableHubWidgetManagerService.this;
                        int i11 = GlanceableHubWidgetManagerService.$r8$clinit;
                        try {
                            intentSenderForConfigureActivity = glanceableHubWidgetManagerService2.appWidgetHost.getIntentSenderForConfigureActivity(i10, 0);
                            break;
                        } catch (IntentSender.SendIntentException e) {
                            Logger logger = glanceableHubWidgetManagerService2.logger;
                            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(0);
                            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
                            logMessageObtain.setStr1(e.getLocalizedMessage());
                            logger.getBuffer().commit(logMessageObtain);
                            break;
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity3);
                        parcel2.writeNoException();
                        parcel2.writeTypedObject(intentSenderForConfigureActivity, 1);
                        return true;
                    } finally {
                    }
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public final void removeWidgetsListener(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService glanceableHubWidgetManagerService = GlanceableHubWidgetManagerService.this;
                if (iGlanceableHubWidgetsListener != null) {
                    glanceableHubWidgetManagerService.widgetListenersRegistry.unregister(iGlanceableHubWidgetsListener);
                } else {
                    int i = GlanceableHubWidgetManagerService.$r8$clinit;
                    glanceableHubWidgetManagerService.getClass();
                    throw new IllegalStateException("Listener cannot be null");
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public final void resizeWidget(int i, int i2, int[] iArr, int[] iArr2) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$resizeWidgetInternal(GlanceableHubWidgetManagerService.this, i, i2, iArr, iArr2);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
        public final void updateWidgetOrder(int[] iArr, int[] iArr2) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                GlanceableHubWidgetManagerService.access$updateWidgetOrderInternal(GlanceableHubWidgetManagerService.this, iArr, iArr2);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
