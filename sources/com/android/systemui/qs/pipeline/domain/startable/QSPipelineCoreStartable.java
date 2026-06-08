package com.android.systemui.qs.pipeline.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.qs.pipeline.domain.interactor.AccessibilityTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor;
import com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPipelineCoreStartable implements CoreStartable {
    public final AccessibilityTilesInteractor accessibilityTilesInteractor;
    public final AutoAddInteractor autoAddInteractor;
    public final CurrentTilesInteractor currentTilesInteractor;
    public final CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader;
    public final RestoreReconciliationInteractor restoreReconciliationInteractor;
    public final QSSettingsPackageRepository settingsPackageRepository;

    public QSPipelineCoreStartable(CurrentTilesInteractor currentTilesInteractor, AccessibilityTilesInteractor accessibilityTilesInteractor, AutoAddInteractor autoAddInteractor, QSSettingsPackageRepository qSSettingsPackageRepository, RestoreReconciliationInteractor restoreReconciliationInteractor, CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader) {
        this.currentTilesInteractor = currentTilesInteractor;
        this.accessibilityTilesInteractor = accessibilityTilesInteractor;
        this.autoAddInteractor = autoAddInteractor;
        this.settingsPackageRepository = qSSettingsPackageRepository;
        this.restoreReconciliationInteractor = restoreReconciliationInteractor;
        this.customTileAddedRepositoryUpgrader = customTileAddedRepositoryUpgrader;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CurrentTilesInteractor currentTilesInteractor = this.currentTilesInteractor;
        this.accessibilityTilesInteractor.init(currentTilesInteractor);
        this.autoAddInteractor.init(currentTilesInteractor);
        this.settingsPackageRepository.init();
        this.restoreReconciliationInteractor.start();
        this.customTileAddedRepositoryUpgrader.start(((CurrentTilesInteractorImpl) currentTilesInteractor).userId);
    }
}
