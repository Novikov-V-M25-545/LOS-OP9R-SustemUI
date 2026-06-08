package com.android.systemui.qs.panels.ui.compose.toolbar;

import android.content.SharedPreferences;
import androidx.compose.material3.TooltipStateImpl;
import com.android.systemui.qs.panels.data.repository.QSPreferencesRepository;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ TooltipStateImpl f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ EditModeButtonViewModel f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TooltipStateImpl tooltipStateImpl = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        EditModeButtonViewModel editModeButtonViewModel = this.f$2;
        if (tooltipStateImpl.isVisible()) {
            BuildersKt.launch$default(coroutineScope, null, null, new EditModeButtonKt$EditModeButton$2$4$1$1(tooltipStateImpl, null), 3);
        }
        QSPreferencesRepository qSPreferencesRepository = editModeButtonViewModel.qsPreferencesInteractor.repo;
        SharedPreferences.Editor editorEdit = qSPreferencesRepository.getSharedPrefs(qSPreferencesRepository.userRepository.getSelectedUserInfo().id).edit();
        editorEdit.putBoolean("edit_tooltip_shown", true);
        editorEdit.apply();
        return Unit.INSTANCE;
    }
}
