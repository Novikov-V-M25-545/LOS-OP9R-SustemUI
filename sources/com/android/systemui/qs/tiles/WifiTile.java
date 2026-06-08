package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProviderImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileDataInteractor;
import com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel;
import com.android.systemui.qs.tiles.impl.wifi.ui.mapper.WifiTileMapper;
import com.android.systemui.qs.tiles.impl.wifi.ui.mapper.WifiTileMapper$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SignalIcon;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiTile extends QSTileImpl {
    public final ActivityStarter activityStarter;
    public final QSTileConfig config;
    public final WifiTileDataInteractor dataInteractor;
    public final FalsingManager falsingManager;
    public final StatusBarStateController statusBarStateController;
    public final WifiTileMapper tileMapper;
    public QSTileState tileState;
    public final WifiTileUserActionInteractor userActionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.WifiTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.WifiTile$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02871 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ WifiTile this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.tiles.WifiTile$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02881 implements FlowCollector {
                public /* synthetic */ WifiTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((WifiTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02871(WifiTile wifiTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = wifiTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02871(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02871) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    WifiTile wifiTile = this.this$0;
                    C02881 c02881 = new C02881();
                    c02881.this$0 = wifiTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (((FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1) flowTileData).collect(c02881, this) == coroutineSingletons) {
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
            return WifiTile.this.new AnonymousClass1(continuation);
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
                WifiTile wifiTile = WifiTile.this;
                LifecycleRegistry lifecycleRegistry = wifiTile.mLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C02871 c02871 = new C02871(wifiTile, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleRegistry, state, c02871, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.WifiTile$handleClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07391 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07391(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WifiTile.this.new C07391(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WifiTileUserActionInteractor wifiTileUserActionInteractor = WifiTile.this.userActionInteractor;
                Expandable expandable = this.$expandable;
                this.label = 1;
                if (wifiTileUserActionInteractor.handleClick(expandable, this) == coroutineSingletons) {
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

    public WifiTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProviderImpl qSTileConfigProviderImpl, WifiTileDataInteractor wifiTileDataInteractor, WifiTileMapper wifiTileMapper, WifiTileUserActionInteractor wifiTileUserActionInteractor) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.falsingManager = falsingManager;
        this.statusBarStateController = statusBarStateController;
        this.activityStarter = activityStarter;
        this.dataInteractor = wifiTileDataInteractor;
        this.tileMapper = wifiTileMapper;
        this.userActionInteractor = wifiTileUserActionInteractor;
        this.config = qSTileConfigProviderImpl.getConfig("wifi");
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return this.userActionInteractor.longClickIntent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(this.config.uiConfig.getLabelRes());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, new C07391(expandable, null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        WifiRepository wifiRepository = this.userActionInteractor.wifiRepository;
        if (((Boolean) wifiRepository.isWifiEnabled().getValue()).booleanValue()) {
            wifiRepository.disableWifi();
        } else {
            wifiRepository.enableWifi();
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        Integer num;
        WifiTileModel wifiTileModel = obj instanceof WifiTileModel ? (WifiTileModel) obj : null;
        if (wifiTileModel == null) {
            return;
        }
        WifiTileMapper wifiTileMapper = this.tileMapper;
        Resources resources = wifiTileMapper.resources;
        Resources.Theme theme = wifiTileMapper.theme;
        QSTileUIConfig qSTileUIConfig = this.config.uiConfig;
        WifiTileMapper$$ExternalSyntheticLambda0 wifiTileMapper$$ExternalSyntheticLambda0 = new WifiTileMapper$$ExternalSyntheticLambda0();
        wifiTileMapper$$ExternalSyntheticLambda0.f$0 = wifiTileMapper;
        wifiTileMapper$$ExternalSyntheticLambda0.f$1 = wifiTileModel;
        VarHandle.storeStoreFence();
        QSTileState qSTileStateBuild = QSTileState.Companion.build(resources, theme, qSTileUIConfig, wifiTileMapper$$ExternalSyntheticLambda0);
        this.tileState = qSTileStateBuild;
        if (state != null) {
            state.state = qSTileStateBuild.activationState.getLegacyState();
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            Icon icon = qSTileState.icon;
            Icon.Loaded loaded = icon instanceof Icon.Loaded ? (Icon.Loaded) icon : null;
            state.icon = (loaded == null || (num = loaded.resId) == null) ? new SignalIcon(SignalDrawable.getState(0, 4, false)) : QSTileImpl.maybeLoadResourceIcon(num.intValue(), this.mContext);
            QSTileState qSTileState2 = this.tileState;
            state.label = (qSTileState2 == null ? null : qSTileState2).label;
            state.secondaryLabel = (qSTileState2 == null ? null : qSTileState2).secondaryLabel;
            state.contentDescription = (qSTileState2 == null ? null : qSTileState2).contentDescription;
            state.expandedAccessibilityClassName = (qSTileState2 == null ? null : qSTileState2).expandedAccessibilityClassName;
            if (qSTileState2 == null) {
                qSTileState2 = null;
            }
            state.handlesSecondaryClick = qSTileState2.supportedActions.contains(QSTileState.UserAction.TOGGLE_CLICK);
            QSTileState qSTileState3 = this.tileState;
            state.handlesLongClick = (qSTileState3 != null ? qSTileState3 : null).supportedActions.contains(QSTileState.UserAction.LONG_CLICK);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        this.dataInteractor.getClass();
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 1;
        return state;
    }
}
