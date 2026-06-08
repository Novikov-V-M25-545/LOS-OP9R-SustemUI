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
import com.android.systemui.qs.QSTileIconKt;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProviderImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileDataInteractor;
import com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1;
import com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import com.android.systemui.qs.tiles.impl.cell.ui.mapper.MobileDataTileMapper;
import com.android.systemui.qs.tiles.impl.cell.ui.mapper.MobileDataTileMapper$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileDataTile extends QSTileImpl {
    public final ActivityStarter activityStarter;
    public final QSTileConfig config;
    public final MobileDataTileDataInteractor dataInteractor;
    public final FalsingManager falsingManager;
    public final Handler mainHandler;
    public final StatusBarStateController statusBarStateController;
    public final MobileDataTileMapper tileMapper;
    public QSTileState tileState;
    public final MobileDataTileUserActionInteractor userActionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.MobileDataTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.MobileDataTile$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02791 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ MobileDataTile this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.tiles.MobileDataTile$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02801 implements FlowCollector {
                public /* synthetic */ MobileDataTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((MobileDataTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02791(MobileDataTile mobileDataTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = mobileDataTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02791(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02791) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MobileDataTileDataInteractor mobileDataTileDataInteractor = this.this$0.dataInteractor;
                    ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(mobileDataTileDataInteractor.mobileIconsInteractor.getActiveDataIconInteractor(), new MobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1(mobileDataTileDataInteractor, null));
                    MobileDataTile mobileDataTile = this.this$0;
                    C02801 c02801 = new C02801();
                    c02801.this$0 = mobileDataTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatestTransformLatest.collect(c02801, this) == coroutineSingletons) {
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
            return MobileDataTile.this.new AnonymousClass1(continuation);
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
                MobileDataTile mobileDataTile = MobileDataTile.this;
                LifecycleRegistry lifecycleRegistry = mobileDataTile.mLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C02791 c02791 = new C02791(mobileDataTile, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleRegistry, state, c02791, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.MobileDataTile$handleClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07361 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07361(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileDataTile.this.new C07361(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07361) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor = MobileDataTile.this.userActionInteractor;
                Expandable expandable = this.$expandable;
                this.label = 1;
                if (mobileDataTileUserActionInteractor.handleClick(expandable, this) == coroutineSingletons) {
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

    public MobileDataTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProviderImpl qSTileConfigProviderImpl, MobileDataTileDataInteractor mobileDataTileDataInteractor, MobileDataTileMapper mobileDataTileMapper, MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mainHandler = handler;
        this.falsingManager = falsingManager;
        this.statusBarStateController = statusBarStateController;
        this.activityStarter = activityStarter;
        this.dataInteractor = mobileDataTileDataInteractor;
        this.tileMapper = mobileDataTileMapper;
        this.userActionInteractor = mobileDataTileUserActionInteractor;
        this.config = qSTileConfigProviderImpl.getConfig("cell");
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
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, new C07361(expandable, null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.Icon drawableIcon;
        MobileDataTileModel mobileDataTileModel = obj instanceof MobileDataTileModel ? (MobileDataTileModel) obj : null;
        if (mobileDataTileModel == null) {
            return;
        }
        MobileDataTileMapper mobileDataTileMapper = this.tileMapper;
        Resources resources = mobileDataTileMapper.resources;
        Resources.Theme theme = mobileDataTileMapper.theme;
        QSTileUIConfig qSTileUIConfig = this.config.uiConfig;
        MobileDataTileMapper$$ExternalSyntheticLambda0 mobileDataTileMapper$$ExternalSyntheticLambda0 = new MobileDataTileMapper$$ExternalSyntheticLambda0();
        mobileDataTileMapper$$ExternalSyntheticLambda0.f$0 = mobileDataTileMapper;
        mobileDataTileMapper$$ExternalSyntheticLambda0.f$1 = mobileDataTileModel;
        VarHandle.storeStoreFence();
        QSTileState qSTileStateBuild = QSTileState.Companion.build(resources, theme, qSTileUIConfig, mobileDataTileMapper$$ExternalSyntheticLambda0);
        this.tileState = qSTileStateBuild;
        if (state != null) {
            state.state = qSTileStateBuild.activationState.getLegacyState();
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            Icon icon = qSTileState.icon;
            if (icon != null) {
                drawableIcon = QSTileIconKt.asQSTileIcon(icon);
            } else {
                int state2 = SignalDrawable.getState(0, 4, false);
                SignalDrawable signalDrawable = new SignalDrawable(this.mContext, this.mainHandler);
                signalDrawable.setLevel(state2);
                drawableIcon = new QSTileImpl.DrawableIcon(signalDrawable);
            }
            state.icon = drawableIcon;
            QSTileState qSTileState2 = this.tileState;
            state.label = (qSTileState2 == null ? null : qSTileState2).label;
            state.contentDescription = (qSTileState2 == null ? null : qSTileState2).contentDescription;
            state.expandedAccessibilityClassName = (qSTileState2 != null ? qSTileState2 : null).expandedAccessibilityClassName;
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
