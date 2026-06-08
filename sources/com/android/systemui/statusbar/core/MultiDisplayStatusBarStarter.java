package com.android.systemui.statusbar.core;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.PluginDependencyProvider;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.data.repository.LightBarControllerStoreImpl;
import com.android.systemui.statusbar.data.repository.PrivacyDotWindowControllerStoreImpl;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractorImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractorImpl$configurationListener$1;
import com.android.systemui.statusbar.events.PrivacyDotWindowController;
import com.android.systemui.statusbar.events.PrivacyDotWindowController$stop$1;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarStarter implements CoreStartable {
    public CoroutineScope applicationScope;
    public DisplayRepositoryImpl displayRepository;
    public LightBarControllerStoreImpl lightBarControllerStore;
    public MultiDisplayStatusBarOrchestratorStore multiDisplayStatusBarOrchestratorStore;
    public PrivacyDotWindowControllerStoreImpl privacyDotWindowControllerStore;
    public StatusBarInitializerStore statusBarInitializerStore;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03481 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C03481 c03481 = new C03481(3, (Continuation) obj3);
                c03481.L$0 = (Set) obj;
                c03481.L$1 = (Set) obj2;
                return c03481.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Set set = (Set) this.L$0;
                Set set2 = (Set) this.L$1;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return SetsKt.minus(set2, (Iterable) set);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MultiDisplayStatusBarStarter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(MultiDisplayStatusBarStarter multiDisplayStatusBarStarter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = multiDisplayStatusBarStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object value = this.this$0.displayRepository.$$delegate_1.getDisplayIdsWithSystemDecorations().getValue();
                    this.L$0 = null;
                    this.label = 1;
                    if (flowCollector.emit(value, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ MultiDisplayStatusBarStarter this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                PrivacyDotWindowController privacyDotWindowController;
                MultiDisplayStatusBarStarter multiDisplayStatusBarStarter = this.this$0;
                Iterator it = ((Set) obj).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    StatusBarOrchestrator statusBarOrchestrator = (StatusBarOrchestrator) multiDisplayStatusBarStarter.multiDisplayStatusBarOrchestratorStore.forDisplay(iIntValue);
                    if (statusBarOrchestrator != null) {
                        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
                            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
                        }
                        statusBarOrchestrator.startJob = CoroutineTracingKt.launchTraced$default(statusBarOrchestrator.coroutineScope, null, statusBarOrchestrator.mainContext, null, new StatusBarOrchestrator$start$1(statusBarOrchestrator, null), 5);
                        StatusBarInitializer statusBarInitializer = statusBarOrchestrator.statusBarInitializer;
                        StatusBarOrchestrator$setUpAutoHide$1 statusBarOrchestrator$setUpAutoHide$1 = new StatusBarOrchestrator$setUpAutoHide$1();
                        statusBarOrchestrator$setUpAutoHide$1.this$0 = statusBarOrchestrator;
                        VarHandle.storeStoreFence();
                        StatusBarInitializerImpl statusBarInitializerImpl = (StatusBarInitializerImpl) statusBarInitializer;
                        statusBarInitializerImpl.statusBarViewUpdatedListener = statusBarOrchestrator$setUpAutoHide$1;
                        HomeStatusBarComponent homeStatusBarComponent = statusBarInitializerImpl.component;
                        if (homeStatusBarComponent != null) {
                            statusBarOrchestrator$setUpAutoHide$1.onStatusBarViewUpdated(homeStatusBarComponent.getPhoneStatusBarViewController(), homeStatusBarComponent.getPhoneStatusBarTransitions());
                        }
                        ((StatusBarWindowControllerImpl) statusBarOrchestrator.statusBarWindowController).attach();
                        PluginDependencyProvider pluginDependencyProvider = statusBarOrchestrator.pluginDependencyProvider;
                        pluginDependencyProvider.allowPluginDependency(DarkIconDispatcher.class);
                        pluginDependencyProvider.allowPluginDependency(StatusBarStateController.class);
                        AutoHideController autoHideController = statusBarOrchestrator.autoHideController;
                        StatusBarOrchestrator$setUpAutoHide$1 statusBarOrchestrator$setUpAutoHide$12 = new StatusBarOrchestrator$setUpAutoHide$1();
                        statusBarOrchestrator$setUpAutoHide$12.this$0 = statusBarOrchestrator;
                        VarHandle.storeStoreFence();
                        ((AutoHideControllerImpl) autoHideController).mStatusBar = statusBarOrchestrator$setUpAutoHide$12;
                        StatusBarIconRefreshInteractorImpl statusBarIconRefreshInteractorImpl = (StatusBarIconRefreshInteractorImpl) statusBarOrchestrator.statusBarIconRefreshInteractor;
                        StatusBarConfigurationController statusBarConfigurationController = statusBarIconRefreshInteractorImpl.statusBarConfigurationController;
                        StatusBarIconRefreshInteractorImpl$configurationListener$1 statusBarIconRefreshInteractorImpl$configurationListener$1 = statusBarIconRefreshInteractorImpl.configurationListener;
                        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
                        configurationControllerImpl.getClass();
                        configurationControllerImpl.addCallback((ConfigurationController.ConfigurationListener) statusBarIconRefreshInteractorImpl$configurationListener$1);
                    }
                    StatusBarInitializer statusBarInitializer2 = (StatusBarInitializer) multiDisplayStatusBarStarter.statusBarInitializerStore.forDisplay(iIntValue);
                    if (statusBarInitializer2 != null) {
                        ((StatusBarInitializerImpl) statusBarInitializer2).start();
                    }
                    if (iIntValue != 0 && (privacyDotWindowController = (PrivacyDotWindowController) multiDisplayStatusBarStarter.privacyDotWindowControllerStore.forDisplay(iIntValue)) != null) {
                        Executor executor = privacyDotWindowController.uiExecutor;
                        PrivacyDotWindowController$stop$1 privacyDotWindowController$stop$1 = new PrivacyDotWindowController$stop$1(1);
                        privacyDotWindowController$stop$1.this$0 = privacyDotWindowController;
                        VarHandle.storeStoreFence();
                        executor.execute(privacyDotWindowController$stop$1);
                    }
                    multiDisplayStatusBarStarter.lightBarControllerStore.forDisplay(iIntValue);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MultiDisplayStatusBarStarter.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(MultiDisplayStatusBarStarter.this.displayRepository.$$delegate_1.getDisplayIdsWithSystemDecorations(), new C03481(3, null)), new AnonymousClass2(MultiDisplayStatusBarStarter.this, null));
                MultiDisplayStatusBarStarter multiDisplayStatusBarStarter = MultiDisplayStatusBarStarter.this;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = multiDisplayStatusBarStarter;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart.collect(anonymousClass3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
