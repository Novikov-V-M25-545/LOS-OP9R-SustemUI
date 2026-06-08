package com.android.systemui.communal.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.data.repository.CommunalTutorialDisabledRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalTutorialInteractor {
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final CommunalTutorialDisabledRepositoryImpl communalTutorialRepository;
    public final ReadonlyStateFlow isTutorialAvailable;
    public final Flow tutorialStateToUpdate;

    public CommunalTutorialInteractor(CoroutineScope coroutineScope, CommunalTutorialDisabledRepositoryImpl communalTutorialDisabledRepositoryImpl, KeyguardInteractor keyguardInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalInteractor communalInteractor, TableLogBuffer tableLogBuffer) {
        this.communalTutorialRepository = communalTutorialDisabledRepositoryImpl;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.isTutorialAvailable = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.combine(communalInteractor.isCommunalAvailable, keyguardInteractor.isKeyguardVisible, communalTutorialDisabledRepositoryImpl.tutorialSettingState, new CommunalTutorialInteractor$isTutorialAvailable$1(4, null)), tableLogBuffer, "", "isTutorialAvailable", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.tutorialStateToUpdate = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.transformLatest(communalTutorialDisabledRepositoryImpl.tutorialSettingState, new CommunalTutorialInteractor$special$$inlined$flatMapLatest$1(null, communalInteractor, this))));
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new CommunalTutorialInteractor$listenForTransitionToUpdateTutorialState$1(this, null), 7);
    }
}
