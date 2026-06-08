package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.content.Context;
import android.os.UserHandle;
import com.android.internal.logging.InstanceId;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewModelAdapter implements QSTile, Dumpable {
    public final CoroutineScope applicationScope;
    public final QSTile.AdapterState cachedState;
    public final CopyOnWriteArraySet callbacks = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet listeningClients = new CopyOnWriteArraySet();
    public final QSHostAdapter qsHost;
    public final QSTileViewModel qsTileViewModel;
    public Job stateJob;
    public final StandaloneCoroutine tileAdapterJob;
    public final CoroutineDispatcher uiBgDispatcher;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02891 extends SuspendLambda implements Function2 {
            int I$0;
            Object L$0;
            int label;
            final /* synthetic */ QSTileViewModelAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02891(QSTileViewModelAdapter qSTileViewModelAdapter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSTileViewModelAdapter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02891(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsAvailable = this.this$0.qsTileViewModel.isAvailable();
                    QSTileViewModelAdapter qSTileViewModelAdapter = this.this$0;
                    QSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1 qSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1 = new QSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1();
                    qSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1.this$0 = qSTileViewModelAdapter;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.I$0 = 0;
                    this.label = 1;
                    if (stateFlowIsAvailable.collect(qSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSTileViewModelAdapter this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02901 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C02901 c02901 = new C02901(2, continuation);
                    c02901.L$0 = obj;
                    return c02901;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02901) create((QSTileState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    QSTileState qSTileState = (QSTileState) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boolean.valueOf(qSTileState == null);
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02912 implements FlowCollector {
                public static final C02912 INSTANCE = new C02912();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(QSTileViewModelAdapter qSTileViewModelAdapter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSTileViewModelAdapter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow state = this.this$0.qsTileViewModel.getState();
                    C02901 c02901 = new C02901(2, null);
                    FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1 = new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1();
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1.$this_takeWhile$inlined = state;
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1.$predicate$inlined = c02901;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1.collect(C02912.INSTANCE, this) == coroutineSingletons) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = QSTileViewModelAdapter.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new C02891(QSTileViewModelAdapter.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(QSTileViewModelAdapter.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static QSTile.AdapterState mapState(QSTileState qSTileState, QSTileConfig qSTileConfig) {
            QSTile.Icon drawableIcon;
            QSTile.AdapterState adapterState = new QSTile.AdapterState();
            adapterState.spec = qSTileConfig.tileSpec.getSpec();
            adapterState.label = qSTileState.label;
            QSTileState.ActivationState activationState = qSTileState.activationState;
            adapterState.value = activationState == QSTileState.ActivationState.ACTIVE;
            adapterState.secondaryLabel = qSTileState.secondaryLabel;
            adapterState.handlesLongClick = qSTileState.supportedActions.contains(QSTileState.UserAction.LONG_CLICK);
            adapterState.handlesSecondaryClick = qSTileState.supportedActions.contains(QSTileState.UserAction.TOGGLE_CLICK);
            Icon icon = qSTileState.icon;
            if (icon instanceof Icon.Loaded) {
                Icon.Loaded loaded = (Icon.Loaded) icon;
                Integer num = loaded.resId;
                drawableIcon = num == null ? new QSTileImpl.DrawableIcon(loaded.drawable) : new QSTileImpl.DrawableIconWithRes(num.intValue(), loaded.drawable);
            } else if (icon instanceof Icon.Resource) {
                drawableIcon = QSTileImpl.ResourceIcon.get(((Icon.Resource) icon).resId);
            } else {
                if (icon != null) {
                    throw new NoWhenBranchMatchedException();
                }
                drawableIcon = null;
            }
            adapterState.icon = drawableIcon;
            adapterState.state = activationState.getLegacyState();
            adapterState.contentDescription = qSTileState.contentDescription;
            adapterState.stateDescription = qSTileState.stateDescription;
            QSTileState.EnabledState enabledState = QSTileState.EnabledState.ENABLED;
            QSTileState.EnabledState enabledState2 = QSTileState.EnabledState.ENABLED;
            adapterState.disabledByPolicy = false;
            adapterState.expandedAccessibilityClassName = qSTileState.expandedAccessibilityClassName;
            adapterState.isTransient = false;
            QSTileState.SideViewIcon sideViewIcon = qSTileState.sideViewIcon;
            if (sideViewIcon instanceof QSTileState.SideViewIcon.Chevron) {
                adapterState.forceExpandIcon = true;
                return adapterState;
            }
            if (!(sideViewIcon instanceof QSTileState.SideViewIcon.None)) {
                throw new NoWhenBranchMatchedException();
            }
            adapterState.forceExpandIcon = false;
            return adapterState;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$setListening$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07401 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $client;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$setListening$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ QSTileViewModelAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(QSTileViewModelAdapter qSTileViewModelAdapter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSTileViewModelAdapter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((QSTile.AdapterState) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                QSTile.AdapterState adapterState = (QSTile.AdapterState) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (adapterState.copyTo(this.this$0.cachedState)) {
                    Iterator it = this.this$0.callbacks.iterator();
                    while (it.hasNext()) {
                        ((QSTile.Callback) it.next()).onStateChanged(adapterState);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07401(Object obj, Continuation continuation) {
            super(2, continuation);
            this.$client = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSTileViewModelAdapter.this.new C07401(this.$client, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C07401 c07401 = (C07401) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c07401.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (QSTileViewModelAdapter.this.listeningClients.add(this.$client) && QSTileViewModelAdapter.this.listeningClients.size() == 1) {
                QSTileViewModelAdapter qSTileViewModelAdapter = QSTileViewModelAdapter.this;
                FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(qSTileViewModelAdapter.qsTileViewModel.getState());
                QSTileViewModelAdapter qSTileViewModelAdapter2 = QSTileViewModelAdapter.this;
                QSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1 qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1 = new QSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1();
                qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
                qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1.this$0 = qSTileViewModelAdapter2;
                VarHandle.storeStoreFence();
                qSTileViewModelAdapter.stateJob = FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1, new AnonymousClass2(qSTileViewModelAdapter2, null)), QSTileViewModelAdapter.this.uiBgDispatcher), QSTileViewModelAdapter.this.applicationScope);
            }
            return Unit.INSTANCE;
        }
    }

    public QSTileViewModelAdapter(CoroutineScope coroutineScope, QSHostAdapter qSHostAdapter, QSTileViewModel qSTileViewModel, CoroutineDispatcher coroutineDispatcher) {
        this.applicationScope = coroutineScope;
        this.qsHost = qSHostAdapter;
        this.qsTileViewModel = qSTileViewModel;
        this.uiBgDispatcher = coroutineDispatcher;
        this.tileAdapterJob = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        userSwitch(qSHostAdapter.getUserId());
        this.cachedState = new QSTile.AdapterState();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void addCallback(QSTile.Callback callback) {
        if (callback == null) {
            return;
        }
        this.callbacks.add(callback);
        getState().copyTo(this.cachedState);
        callback.onStateChanged(getState());
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void click(Expandable expandable) {
        if (isActionSupported(QSTileState.UserAction.CLICK)) {
            this.qsTileViewModel.onActionPerformed(new QSTileUserAction.Click(expandable));
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void destroy() {
        Job job = this.stateJob;
        if (job != null) {
            job.cancel(null);
        }
        StandaloneCoroutine standaloneCoroutine = this.tileAdapterJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.qsTileViewModel.destroy();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        QSTileViewModel qSTileViewModel = this.qsTileViewModel;
        Dumpable dumpable = qSTileViewModel instanceof Dumpable ? (Dumpable) qSTileViewModel : null;
        if (dumpable != null) {
            dumpable.dump(printWriter, strArr);
            return;
        }
        printWriter.println(getTileSpec() + ": QSTileViewModel isn't dumpable");
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final int getCurrentTileUser() {
        return this.qsTileViewModel.getCurrentTileUser();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final TileDetailsViewModel getDetailsViewModel() {
        return this.qsTileViewModel.getTileDetailsViewModel();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final InstanceId getInstanceId() {
        return this.qsTileViewModel.getConfig().instanceId;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        CharSequence charSequence;
        QSTileViewModel qSTileViewModel = this.qsTileViewModel;
        QSTileUIConfig qSTileUIConfig = qSTileViewModel.getConfig().uiConfig;
        if (qSTileUIConfig instanceof QSTileUIConfig.Empty) {
            QSTileState qSTileState = (QSTileState) qSTileViewModel.getState().getValue();
            return (qSTileState == null || (charSequence = qSTileState.label) == null) ? "" : charSequence;
        }
        if (qSTileUIConfig instanceof QSTileUIConfig.Resource) {
            return this.qsHost.context.getString(((QSTileUIConfig.Resource) qSTileUIConfig).labelRes);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final String getTileSpec() {
        return this.qsTileViewModel.getConfig().tileSpec.getSpec();
    }

    public final boolean isActionSupported(QSTileState.UserAction userAction) {
        Set set;
        QSTileState qSTileState = (QSTileState) this.qsTileViewModel.getState().getValue();
        return (qSTileState == null || (set = qSTileState.supportedActions) == null || !set.contains(userAction)) ? false : true;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return ((Boolean) this.qsTileViewModel.isAvailable().getValue()).booleanValue();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isDestroyed() {
        return !(this.tileAdapterJob != null ? r0.isActive() : false);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isListening() {
        return !this.listeningClients.isEmpty();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isTileReady() {
        return ((QSTileState) this.qsTileViewModel.getState().getValue()) != null;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void longClick(Expandable expandable) {
        if (isActionSupported(QSTileState.UserAction.LONG_CLICK)) {
            this.qsTileViewModel.onActionPerformed(new QSTileUserAction.LongClick(expandable));
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void refreshState() {
        this.qsTileViewModel.forceUpdate();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallback(QSTile.Callback callback) {
        if (callback == null) {
            return;
        }
        this.callbacks.remove(callback);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallbacks() {
        this.callbacks.clear();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void secondaryClick(Expandable expandable) {
        if (isActionSupported(QSTileState.UserAction.TOGGLE_CLICK)) {
            this.qsTileViewModel.onActionPerformed(new QSTileUserAction.ToggleClick(expandable));
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void setListening(Object obj, boolean z) {
        Job job;
        if (obj == null) {
            return;
        }
        if (z) {
            BuildersKt.launch$default(this.applicationScope, this.uiBgDispatcher, null, new C07401(obj, null), 2);
            return;
        }
        this.listeningClients.remove(obj);
        if (!this.listeningClients.isEmpty() || (job = this.stateJob) == null) {
            return;
        }
        job.cancel(null);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void setTileSpec(String str) {
        throw new UnsupportedOperationException("Tile spec is immutable in new tiles");
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void userSwitch(int i) {
        this.qsTileViewModel.onUserChanged(UserHandle.of(i));
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final QSTile.AdapterState getState() {
        QSTileViewModel qSTileViewModel = this.qsTileViewModel;
        QSTileState qSTileState = (QSTileState) qSTileViewModel.getState().getValue();
        if (qSTileState == null) {
            return new QSTile.AdapterState();
        }
        Context context = this.qsHost.context;
        return Companion.mapState(qSTileState, qSTileViewModel.getConfig());
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void setDetailListening(boolean z) {
    }
}
