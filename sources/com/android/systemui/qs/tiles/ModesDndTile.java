package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.notification.modes.ZenMode;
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
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesDndTileModel;
import com.android.systemui.qs.tiles.impl.modes.ui.ModesDndTileMapper;
import com.android.systemui.qs.tiles.impl.modes.ui.ModesDndTileMapper$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;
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
public final class ModesDndTile extends QSTileImpl {
    public final QSTileConfig config;
    public final ModesDndTileDataInteractor dataInteractor;
    public final ModesDndTileMapper tileMapper;
    public QSTileState tileState;
    public final ModesDndTileUserActionInteractor userActionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesDndTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesDndTile$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02811 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ModesDndTile this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesDndTile$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02821 implements FlowCollector {
                public /* synthetic */ ModesDndTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((ModesDndTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02811(ModesDndTile modesDndTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = modesDndTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02811(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    ModesDndTile modesDndTile = this.this$0;
                    C02821 c02821 = new C02821();
                    c02821.this$0 = modesDndTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTileData.collect(c02821, this) == coroutineSingletons) {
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
            return ModesDndTile.this.new AnonymousClass1(continuation);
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
                ModesDndTile modesDndTile = ModesDndTile.this;
                LifecycleRegistry lifecycleRegistry = modesDndTile.mLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C02811 c02811 = new C02811(modesDndTile, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleRegistry, state, c02811, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.ModesDndTile$handleClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDndTile.this.new AnonymousClass2(continuation);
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
                ModesDndTileUserActionInteractor modesDndTileUserActionInteractor = ModesDndTile.this.userActionInteractor;
                this.label = 1;
                if (modesDndTileUserActionInteractor.handleClick(this) == coroutineSingletons) {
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

    public ModesDndTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProviderImpl qSTileConfigProviderImpl, ModesDndTileDataInteractor modesDndTileDataInteractor, ModesDndTileMapper modesDndTileMapper, ModesDndTileUserActionInteractor modesDndTileUserActionInteractor) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.dataInteractor = modesDndTileDataInteractor;
        this.tileMapper = modesDndTileMapper;
        this.userActionInteractor = modesDndTileUserActionInteractor;
        this.config = qSTileConfigProviderImpl.getConfig("modes_dnd");
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return this.userActionInteractor.getSettingsIntent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_dnd_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new AnonymousClass2(null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        ModesDndTileModel modesDndTileModel = obj instanceof ModesDndTileModel ? (ModesDndTileModel) obj : null;
        if (modesDndTileModel == null) {
            ModesDndTileDataInteractor modesDndTileDataInteractor = this.dataInteractor;
            boolean z = false;
            Object obj2 = null;
            for (Object obj3 : modesDndTileDataInteractor.zenModeInteractor.zenModeRepository.backend.getModes()) {
                if (((ZenMode) obj3).isManualDnd()) {
                    if (z) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                    }
                    z = true;
                    obj2 = obj3;
                }
            }
            if (!z) {
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            ZenMode zenMode = (ZenMode) obj2;
            boolean zIsActive = zenMode.isActive();
            String strNullIfEmpty = TextUtils.nullIfEmpty(modesDndTileDataInteractor.zenModeDescriptions.getTriggerDescription(zenMode));
            ModesDndTileModel modesDndTileModel2 = new ModesDndTileModel();
            modesDndTileModel2.isActivated = zIsActive;
            modesDndTileModel2.extraStatus = strNullIfEmpty;
            VarHandle.storeStoreFence();
            modesDndTileModel = modesDndTileModel2;
        }
        boolean z2 = modesDndTileModel.isActivated;
        ModesDndTileMapper modesDndTileMapper = this.tileMapper;
        Resources resources = modesDndTileMapper.resources;
        Resources.Theme theme = modesDndTileMapper.theme;
        QSTileUIConfig qSTileUIConfig = this.config.uiConfig;
        ModesDndTileMapper$$ExternalSyntheticLambda0 modesDndTileMapper$$ExternalSyntheticLambda0 = new ModesDndTileMapper$$ExternalSyntheticLambda0();
        modesDndTileMapper$$ExternalSyntheticLambda0.f$0 = modesDndTileModel;
        modesDndTileMapper$$ExternalSyntheticLambda0.f$1 = modesDndTileMapper;
        VarHandle.storeStoreFence();
        QSTileState qSTileStateBuild = QSTileState.Companion.build(resources, theme, qSTileUIConfig, modesDndTileMapper$$ExternalSyntheticLambda0);
        this.tileState = qSTileStateBuild;
        if (booleanState != null) {
            booleanState.value = z2;
            booleanState.state = qSTileStateBuild.activationState.getLegacyState();
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            Icon icon = qSTileState.icon;
            booleanState.icon = icon != null ? QSTileIconKt.asQSTileIcon(icon) : QSTileImpl.maybeLoadResourceIcon(z2 ? R.drawable.qs_dnd_icon_on : R.drawable.qs_dnd_icon_off, this.mContext);
            booleanState.label = getTileLabel();
            QSTileState qSTileState2 = this.tileState;
            booleanState.secondaryLabel = (qSTileState2 == null ? null : qSTileState2).secondaryLabel;
            booleanState.contentDescription = (qSTileState2 == null ? null : qSTileState2).contentDescription;
            booleanState.stateDescription = (qSTileState2 == null ? null : qSTileState2).stateDescription;
            booleanState.expandedAccessibilityClassName = (qSTileState2 != null ? qSTileState2 : null).expandedAccessibilityClassName;
        }
    }
}
