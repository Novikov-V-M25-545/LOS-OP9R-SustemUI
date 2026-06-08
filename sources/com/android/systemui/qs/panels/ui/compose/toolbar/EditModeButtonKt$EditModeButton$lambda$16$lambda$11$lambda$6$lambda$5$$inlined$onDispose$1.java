package com.android.systemui.qs.panels.ui.compose.toolbar;

import android.content.SharedPreferences;
import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.qs.panels.data.repository.QSPreferencesRepository;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditModeButtonKt$EditModeButton$lambda$16$lambda$11$lambda$6$lambda$5$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ EditModeButtonViewModel $receiver$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        QSPreferencesRepository qSPreferencesRepository = this.$receiver$inlined.qsPreferencesInteractor.repo;
        SharedPreferences.Editor editorEdit = qSPreferencesRepository.getSharedPrefs(qSPreferencesRepository.userRepository.getSelectedUserInfo().id).edit();
        editorEdit.putBoolean("edit_tooltip_shown", true);
        editorEdit.apply();
    }
}
