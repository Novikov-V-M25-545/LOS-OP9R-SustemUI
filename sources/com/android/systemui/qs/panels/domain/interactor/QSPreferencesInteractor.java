package com.android.systemui.qs.panels.domain.interactor;

import android.content.SharedPreferences;
import com.android.systemui.qs.panels.data.repository.QSPreferencesRepository;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPreferencesInteractor {
    public final Flow editTooltipShown;
    public final Flow largeTilesSpecs;
    public final QSPreferencesRepository repo;

    public QSPreferencesInteractor(QSPreferencesRepository qSPreferencesRepository) {
        this.repo = qSPreferencesRepository;
        this.largeTilesSpecs = qSPreferencesRepository.largeTilesSpecs;
        this.editTooltipShown = qSPreferencesRepository.editTooltipShown;
    }

    public final void setLargeTilesSpecs(Set set) {
        QSPreferencesRepository qSPreferencesRepository = this.repo;
        SharedPreferences sharedPrefs = qSPreferencesRepository.getSharedPrefs(qSPreferencesRepository.userRepository.getSelectedUserInfo().id);
        QSPreferencesRepository.writeLargeTileSpecs(sharedPrefs, set);
        QSPreferencesRepository.setLargeTilesDefault(sharedPrefs, false);
    }
}
