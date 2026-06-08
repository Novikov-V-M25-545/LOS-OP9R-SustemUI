package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalHubKt$Umo$1$1 implements Function1 {
    public /* synthetic */ String $showNextActionLabel;
    public /* synthetic */ String $showPreviousActionLabel;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$Umo$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $viewModel;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    ((BaseCommunalViewModel) this.$viewModel).onShowNextMedia();
                    return Boolean.TRUE;
                case 1:
                    BaseCommunalViewModel.changeScene$default((BaseCommunalViewModel) this.$viewModel, CommunalScenes.Blank, "closed by accessibility", null, 12);
                    return Boolean.TRUE;
                case 2:
                    BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.$viewModel;
                    baseCommunalViewModel.setSelectedKey(null);
                    baseCommunalViewModel.onOpenWidgetEditor(false);
                    return Boolean.TRUE;
                case 3:
                    ((BaseCommunalViewModel) this.$viewModel).onShowPreviousMedia();
                    return Boolean.TRUE;
                case 4:
                    ((BaseCommunalViewModel) this.$viewModel).setSelectedKey(null);
                    return Boolean.TRUE;
                default:
                    return Float.valueOf(((Number) ((State) this.$viewModel).getValue()).floatValue());
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.$showNextActionLabel;
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$viewModel = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        CustomAccessibilityAction customAccessibilityAction = new CustomAccessibilityAction(str, anonymousClass1);
        String str2 = this.$showPreviousActionLabel;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(3);
        anonymousClass12.$viewModel = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setCustomActions((SemanticsConfiguration) obj, Arrays.asList(customAccessibilityAction, new CustomAccessibilityAction(str2, anonymousClass12)));
        return Unit.INSTANCE;
    }
}
