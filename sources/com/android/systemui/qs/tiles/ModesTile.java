package com.android.systemui.qs.tiles;

import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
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
import com.android.systemui.qs.tiles.dialog.ModesDetailsViewModel;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel;
import com.android.systemui.qs.tiles.impl.modes.ui.mapper.ModesTileMapper;
import com.android.systemui.qs.tiles.impl.modes.ui.mapper.ModesTileMapper$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesTile extends QSTileImpl {
    public final QSTileConfig config;
    public final ModesTileDataInteractor dataInteractor;
    public final ModesDialogViewModel modesDialogViewModel;
    public final ModesTileMapper tileMapper;
    public QSTileState tileState;
    public final ModesTileUserActionInteractor userActionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesTile$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02831 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ModesTile this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesTile$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02841 implements FlowCollector {
                public /* synthetic */ ModesTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((ModesTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02831(ModesTile modesTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = modesTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02831(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02831) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    ModesTile modesTile = this.this$0;
                    C02841 c02841 = new C02841();
                    c02841.this$0 = modesTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTileData.collect(c02841, this) == coroutineSingletons) {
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
            return ModesTile.this.new AnonymousClass1(continuation);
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
                ModesTile modesTile = ModesTile.this;
                LifecycleRegistry lifecycleRegistry = modesTile.mLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C02831 c02831 = new C02831(modesTile, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleRegistry, state, c02831, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesTile$handleClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesTile.this.new AnonymousClass2(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ModesTileUserActionInteractor modesTileUserActionInteractor = ModesTile.this.userActionInteractor;
                Expandable expandable = this.$expandable;
                this.label = 1;
                Object objShowDialog = modesTileUserActionInteractor.dialogDelegate.showDialog(expandable, this);
                if (objShowDialog != coroutineSingletons) {
                    objShowDialog = unit;
                }
                if (objShowDialog == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesTile$handleSecondaryClick$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07372 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public C07372(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesTile.this.new C07372(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07372) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (r1.handleToggleClick((com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel) r5, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                java.lang.Object r4 = r4.L$0
                com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel r4 = (com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel) r4
                kotlin.ResultKt.throwOnFailure(r5)
                goto L42
            L14:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1c:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L20:
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.qs.tiles.ModesTile r5 = com.android.systemui.qs.tiles.ModesTile.this
                com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor r5 = r5.dataInteractor
                r4.label = r3
                java.lang.Object r5 = r5.getCurrentTileModel(r4)
                if (r5 != r0) goto L30
                goto L41
            L30:
                com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel r5 = (com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel) r5
                com.android.systemui.qs.tiles.ModesTile r1 = com.android.systemui.qs.tiles.ModesTile.this
                com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileUserActionInteractor r1 = r1.userActionInteractor
                r3 = 0
                r4.L$0 = r3
                r4.label = r2
                java.lang.Object r4 = r1.handleToggleClick(r5, r4)
                if (r4 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.ModesTile.C07372.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ModesTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProviderImpl qSTileConfigProviderImpl, ModesTileDataInteractor modesTileDataInteractor, ModesTileMapper modesTileMapper, ModesTileUserActionInteractor modesTileUserActionInteractor, ModesDialogViewModel modesDialogViewModel) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.dataInteractor = modesTileDataInteractor;
        this.tileMapper = modesTileMapper;
        this.userActionInteractor = modesTileUserActionInteractor;
        this.modesDialogViewModel = modesDialogViewModel;
        this.config = qSTileConfigProviderImpl.getConfig("dnd");
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final TileDetailsViewModel getDetailsViewModel() {
        ModesTile$$ExternalSyntheticLambda0 modesTile$$ExternalSyntheticLambda0 = new ModesTile$$ExternalSyntheticLambda0();
        modesTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ModesDetailsViewModel modesDetailsViewModel = new ModesDetailsViewModel();
        modesDetailsViewModel.onSettingsClick = modesTile$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return modesDetailsViewModel;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return this.userActionInteractor.longClickIntent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        QSTileState qSTileState = this.tileState;
        if (qSTileState == null) {
            qSTileState = null;
        }
        return qSTileState.label;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new AnonymousClass2(expandable, null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new C07372(null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        ModesTileModel modesTileModel = obj instanceof ModesTileModel ? (ModesTileModel) obj : (ModesTileModel) CoroutineTracingKt.runBlockingTraced$default(null, new ModesTile$handleUpdateState$model$1(this, null), 3);
        ModesTileMapper modesTileMapper = this.tileMapper;
        Resources resources = modesTileMapper.resources;
        Resources.Theme theme = modesTileMapper.theme;
        QSTileUIConfig qSTileUIConfig = this.config.uiConfig;
        ModesTileMapper$$ExternalSyntheticLambda0 modesTileMapper$$ExternalSyntheticLambda0 = new ModesTileMapper$$ExternalSyntheticLambda0();
        modesTileMapper$$ExternalSyntheticLambda0.f$0 = modesTileModel;
        modesTileMapper$$ExternalSyntheticLambda0.f$1 = modesTileMapper;
        VarHandle.storeStoreFence();
        this.tileState = QSTileState.Companion.build(resources, theme, qSTileUIConfig, modesTileMapper$$ExternalSyntheticLambda0);
        if (state != null) {
            checkIfRestrictionEnforcedByAdminOnly(state, "no_adjust_volume");
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            state.state = qSTileState.activationState.getLegacyState();
            QSTileState qSTileState2 = this.tileState;
            if (qSTileState2 == null) {
                qSTileState2 = null;
            }
            Icon icon = qSTileState2.icon;
            state.icon = icon != null ? QSTileIconKt.asQSTileIcon(icon) : QSTileImpl.maybeLoadResourceIcon(R.drawable.input_method_switch_item_background, this.mContext);
            state.label = getTileLabel();
            QSTileState qSTileState3 = this.tileState;
            state.secondaryLabel = (qSTileState3 == null ? null : qSTileState3).secondaryLabel;
            state.contentDescription = (qSTileState3 == null ? null : qSTileState3).contentDescription;
            state.expandedAccessibilityClassName = (qSTileState3 != null ? qSTileState3 : null).expandedAccessibilityClassName;
            state.handlesSecondaryClick = true;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.label = this.mContext.getString(com.android.wm.shell.R.string.quick_settings_modes_label);
        state.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.input_method_switch_item_background, this.mContext);
        state.state = 1;
        state.handlesSecondaryClick = true;
        return state;
    }
}
