package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.data.repository.CommunalPrefsRepositoryImpl;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalPrefsInteractor {
    public final CoroutineScope bgScope;
    public final ReadonlyStateFlow isCtaDismissed;
    public final ReadonlyStateFlow isHubOnboardingDismissed;
    public final CommunalPrefsRepositoryImpl repository;
    public final UserTracker userTracker;

    public CommunalPrefsInteractor(CoroutineScope coroutineScope, CommunalPrefsRepositoryImpl communalPrefsRepositoryImpl, SelectedUserInteractor selectedUserInteractor, UserTracker userTracker, TableLogBuffer tableLogBuffer) {
        this.bgScope = coroutineScope;
        this.repository = communalPrefsRepositoryImpl;
        this.userTracker = userTracker;
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.transformLatest(selectedUserInteractor.selectedUserInfo, new CommunalPrefsInteractor$special$$inlined$flatMapLatest$1(null, this)), tableLogBuffer, "", "isCtaDismissed", false);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        this.isCtaDismissed = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = selectedUserInteractor.selectedUserInfo;
        this.isHubOnboardingDismissed = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.transformLatest(userRepositoryImpl$special$$inlined$map$2, new CommunalPrefsInteractor$special$$inlined$flatMapLatest$2(null, this)), tableLogBuffer, "", "isHubOnboardingDismissed", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.transformLatest(userRepositoryImpl$special$$inlined$map$2, new CommunalPrefsInteractor$special$$inlined$flatMapLatest$3(null, this)), tableLogBuffer, "", "isDreamButtonTooltipDismissed", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
    }
}
