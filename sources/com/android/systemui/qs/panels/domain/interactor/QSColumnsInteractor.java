package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.QSColumnsRepository;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSColumnsInteractor {
    public final ReadonlyStateFlow columns;

    public QSColumnsInteractor(CoroutineScope coroutineScope, QSColumnsRepository qSColumnsRepository, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        this.columns = FlowKt.stateIn(FlowKt.transformLatest(shadeModeInteractorImpl.shadeMode, new QSColumnsInteractor$special$$inlined$flatMapLatest$1(qSColumnsRepository, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Integer.valueOf(qSColumnsRepository.defaultColumns));
    }
}
