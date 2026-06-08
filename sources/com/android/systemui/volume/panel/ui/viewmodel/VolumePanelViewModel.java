package com.android.systemui.volume.panel.ui.viewmodel;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.systemui.volume.domain.startable.AudioModeLoggerStartable;
import com.android.systemui.volume.panel.domain.interactor.ComponentsInteractorImpl;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayout;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentStateKt;
import com.android.wm.shell.R;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelViewModel implements Dumpable {
    public ReadonlyStateFlow componentsLayout;
    public DumpManager dumpManager;
    public VolumePanelLogger logger;
    public DaggerReferenceGlobalRootComponent.VolumePanelComponentImpl volumePanelComponent;
    public VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;
    public ReadonlyStateFlow volumePanelState;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumePanelViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((Unit) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VolumePanelViewModel.this.volumePanelGlobalStateInteractor.setVisible(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public BroadcastDispatcher broadcastDispatcher;
        public ConfigurationController configurationController;
        public Context context;
        public DaggerReferenceGlobalRootComponent.VolumePanelComponentFactory daggerComponentFactory;
        public DumpManager dumpManager;
        public VolumePanelLogger logger;
        public VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;

        public final VolumePanelViewModel create(CoroutineScope coroutineScope) {
            Resources resources = this.context.getResources();
            DaggerReferenceGlobalRootComponent.VolumePanelComponentFactory volumePanelComponentFactory = this.daggerComponentFactory;
            ConfigurationController configurationController = this.configurationController;
            BroadcastDispatcher broadcastDispatcher = this.broadcastDispatcher;
            DumpManager dumpManager = this.dumpManager;
            VolumePanelLogger volumePanelLogger = this.logger;
            VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor = this.volumePanelGlobalStateInteractor;
            VolumePanelViewModel volumePanelViewModel = new VolumePanelViewModel();
            volumePanelViewModel.dumpManager = dumpManager;
            volumePanelViewModel.logger = volumePanelLogger;
            volumePanelViewModel.volumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
            DaggerReferenceGlobalRootComponent.VolumePanelComponentImpl volumePanelComponentImpl = (DaggerReferenceGlobalRootComponent.VolumePanelComponentImpl) volumePanelComponentFactory.create(volumePanelViewModel, coroutineScope);
            volumePanelViewModel.volumePanelComponent = volumePanelComponentImpl;
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new VolumePanelViewModel$volumePanelState$1(resources, null));
            VolumePanelViewModel$special$$inlined$map$1 volumePanelViewModel$special$$inlined$map$1 = new VolumePanelViewModel$special$$inlined$map$1();
            volumePanelViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
            volumePanelViewModel$special$$inlined$map$1.$resources$inlined = resources;
            volumePanelViewModel$special$$inlined$map$1.this$0 = volumePanelViewModel;
            VarHandle.storeStoreFence();
            CoroutineScope coroutineScope2 = volumePanelComponentImpl.scope;
            VolumePanelState volumePanelState = new VolumePanelState(resources.getConfiguration().orientation, resources.getBoolean(R.bool.volume_panel_is_large_screen));
            StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
            ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(volumePanelViewModel$special$$inlined$map$1, coroutineScope2, startedEagerly, volumePanelState);
            volumePanelViewModel.volumePanelState = readonlyStateFlowStateIn;
            volumePanelViewModel.componentsLayout = FlowKt.stateIn(FlowKt.flowCombine(((ComponentsInteractorImpl) volumePanelComponentImpl.componentsInteractor()).components, readonlyStateFlowStateIn, new VolumePanelViewModel$componentsLayout$1(volumePanelViewModel, null)), volumePanelComponentImpl.scope, startedEagerly, null);
            BuildersKt.launch(volumePanelComponentImpl.scope, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new VolumePanelViewModel$special$$inlined$launchAndDispose$default$1(volumePanelViewModel, null));
            Iterator it = volumePanelComponentImpl.volumePanelStartables().iterator();
            while (it.hasNext()) {
                ((AudioModeLoggerStartable) it.next()).start();
            }
            FlowKt.launchIn(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("com.android.systemui.action.DISMISS_VOLUME_PANEL_DIALOG"), null, 14), volumePanelViewModel.new AnonymousClass3(null)), volumePanelViewModel.volumePanelComponent.scope);
            VarHandle.storeStoreFence();
            return volumePanelViewModel;
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) throws IOException {
        String string;
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("volumePanelState=", this.volumePanelState.$$delegate_0.getValue(), printWriter);
        ComponentsLayout componentsLayout = (ComponentsLayout) this.componentsLayout.$$delegate_0.getValue();
        if (componentsLayout != null) {
            final int i = 0;
            String strJoinToString$default = CollectionsKt.joinToString$default(componentsLayout.headerComponents, null, null, null, new Function1() { // from class: com.android.systemui.volume.panel.ui.layout.ComponentsLayoutKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ComponentState componentState = (ComponentState) obj;
                    switch (i) {
                    }
                    return ComponentStateKt.toLogString(componentState);
                }
            }, 31);
            final int i2 = 1;
            String strJoinToString$default2 = CollectionsKt.joinToString$default(componentsLayout.contentComponents, null, null, null, new Function1() { // from class: com.android.systemui.volume.panel.ui.layout.ComponentsLayoutKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ComponentState componentState = (ComponentState) obj;
                    switch (i2) {
                    }
                    return ComponentStateKt.toLogString(componentState);
                }
            }, 31);
            final int i3 = 2;
            String strJoinToString$default3 = CollectionsKt.joinToString$default(componentsLayout.footerComponents, null, null, null, new Function1() { // from class: com.android.systemui.volume.panel.ui.layout.ComponentsLayoutKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ComponentState componentState = (ComponentState) obj;
                    switch (i3) {
                    }
                    return ComponentStateKt.toLogString(componentState);
                }
            }, 31);
            String logString = ComponentStateKt.toLogString(componentsLayout.bottomBarComponent);
            StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("( headerComponents=", strJoinToString$default, " contentComponents=", strJoinToString$default2, " footerComponents=");
            sbM.append(strJoinToString$default3);
            sbM.append(" bottomBarComponent=");
            sbM.append(logString);
            sbM.append(" )");
            string = sbM.toString();
        } else {
            string = null;
        }
        FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "componentsLayout=", string);
    }
}
