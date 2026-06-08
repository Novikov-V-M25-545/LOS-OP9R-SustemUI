package com.android.systemui.qs.panels.domain.startable;

import android.content.SharedPreferences;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.log.core.Logger;
import com.android.systemui.qs.panels.data.repository.QSPreferencesRepository;
import com.android.systemui.qs.panels.domain.interactor.QSPreferencesInteractor;
import com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor;
import com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository;
import com.android.systemui.qs.pipeline.shared.TilesUpgradePath;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPanelsCoreStartable implements CoreStartable {
    public final CoroutineScope backgroundApplicationScope;
    public final QSPreferencesInteractor preferenceInteractor;
    public final TileSpecSettingsRepository tileSpecRepository;
    public final TextFeedbackInteractor toggleTextFeedbackInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.startable.QSPanelsCoreStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.startable.QSPanelsCoreStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C02631 implements FlowCollector {
            public /* synthetic */ QSPanelsCoreStartable this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Pair pair = (Pair) obj;
                TilesUpgradePath tilesUpgradePath = (TilesUpgradePath) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                QSPreferencesRepository qSPreferencesRepository = this.this$0.preferenceInteractor.repo;
                SharedPreferences sharedPrefs = qSPreferencesRepository.getSharedPrefs(iIntValue);
                Lazy lazy = qSPreferencesRepository.logger$delegate;
                if (tilesUpgradePath instanceof TilesUpgradePath.DefaultSet) {
                    QSPreferencesRepository.writeLargeTileSpecs(sharedPrefs, qSPreferencesRepository.defaultLargeTilesRepository.defaultLargeTiles);
                    Logger.i$default((Logger) lazy.getValue(), "Large tiles set to default on init", null, 2, null);
                    QSPreferencesRepository.setLargeTilesDefault(sharedPrefs, true);
                } else if (tilesUpgradePath instanceof TilesUpgradePath.RestoreFromBackup) {
                    if (sharedPrefs.getBoolean("large_tiles_default", false) || !sharedPrefs.contains("large_tiles_specs")) {
                        TilesUpgradePath.RestoreFromBackup restoreFromBackup = (TilesUpgradePath.RestoreFromBackup) tilesUpgradePath;
                        QSPreferencesRepository.writeLargeTileSpecs(sharedPrefs, restoreFromBackup.value);
                        Logger.i$default((Logger) lazy.getValue(), "Tiles restored from backup set to large: " + restoreFromBackup.value, null, 2, null);
                        QSPreferencesRepository.setLargeTilesDefault(sharedPrefs, false);
                    }
                } else {
                    if (!(tilesUpgradePath instanceof TilesUpgradePath.ReadFromSettings)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!sharedPrefs.contains("large_tiles_specs")) {
                        TilesUpgradePath.ReadFromSettings readFromSettings = (TilesUpgradePath.ReadFromSettings) tilesUpgradePath;
                        QSPreferencesRepository.writeLargeTileSpecs(sharedPrefs, readFromSettings.value);
                        Logger.i$default((Logger) lazy.getValue(), "Tiles read from settings set to large: " + readFromSettings.value, null, 2, null);
                        QSPreferencesRepository.setLargeTilesDefault(sharedPrefs, false);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSPanelsCoreStartable.this.new AnonymousClass1(continuation);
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
                ChannelAsFlow channelAsFlowReceiveAsFlow = FlowKt.receiveAsFlow(QSPanelsCoreStartable.this.tileSpecRepository.tilesUpgradePath);
                QSPanelsCoreStartable qSPanelsCoreStartable = QSPanelsCoreStartable.this;
                C02631 c02631 = new C02631();
                c02631.this$0 = qSPanelsCoreStartable;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (channelAsFlowReceiveAsFlow.collect(c02631, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.startable.QSPanelsCoreStartable$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSPanelsCoreStartable.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            TextFeedbackInteractor textFeedbackInteractor = QSPanelsCoreStartable.this.toggleTextFeedbackInteractor;
            this.label = 1;
            textFeedbackInteractor.activate(this);
            return coroutineSingletons;
        }
    }

    public QSPanelsCoreStartable(TileSpecSettingsRepository tileSpecSettingsRepository, QSPreferencesInteractor qSPreferencesInteractor, TextFeedbackInteractor textFeedbackInteractor, CoroutineScope coroutineScope) {
        this.tileSpecRepository = tileSpecSettingsRepository;
        this.preferenceInteractor = qSPreferencesInteractor;
        this.toggleTextFeedbackInteractor = textFeedbackInteractor;
        this.backgroundApplicationScope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, "QSPanelsCoreStartable.startingLargeTiles", null, null, new AnonymousClass1(null), 6);
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, "QSPanelsCoreStartable.activateTextFeedbackInteractor", null, null, new AnonymousClass2(null), 6);
    }
}
