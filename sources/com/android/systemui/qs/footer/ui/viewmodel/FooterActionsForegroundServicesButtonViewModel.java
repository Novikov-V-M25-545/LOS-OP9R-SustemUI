package com.android.systemui.qs.footer.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsForegroundServicesButtonViewModel implements FooterTextButtonViewModel {
    public boolean displayText;
    public int foregroundServicesCount;
    public boolean hasNewChanges;
    public Icon.Resource icon;
    public FooterActionsViewModelKt$$ExternalSyntheticLambda0 onClick;
    public String text;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FooterActionsForegroundServicesButtonViewModel)) {
            return false;
        }
        FooterActionsForegroundServicesButtonViewModel footerActionsForegroundServicesButtonViewModel = (FooterActionsForegroundServicesButtonViewModel) obj;
        return this.foregroundServicesCount == footerActionsForegroundServicesButtonViewModel.foregroundServicesCount && Intrinsics.areEqual(this.text, footerActionsForegroundServicesButtonViewModel.text) && this.displayText == footerActionsForegroundServicesButtonViewModel.displayText && this.hasNewChanges == footerActionsForegroundServicesButtonViewModel.hasNewChanges && this.onClick.equals(footerActionsForegroundServicesButtonViewModel.onClick) && this.icon.equals(footerActionsForegroundServicesButtonViewModel.icon);
    }

    @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
    public final Function2 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        return this.icon.hashCode() + ((this.onClick.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.foregroundServicesCount) * 31, this.text, 31), 31, this.displayText), 31, this.hasNewChanges)) * 31);
    }

    public final String toString() {
        int i = this.foregroundServicesCount;
        String str = this.text;
        boolean z = this.displayText;
        boolean z2 = this.hasNewChanges;
        FooterActionsViewModelKt$$ExternalSyntheticLambda0 footerActionsViewModelKt$$ExternalSyntheticLambda0 = this.onClick;
        Icon.Resource resource = this.icon;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "FooterActionsForegroundServicesButtonViewModel(foregroundServicesCount=", ", text=", str, ", displayText=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", hasNewChanges=", ", onClick=", sbM, z, z2);
        sbM.append(footerActionsViewModelKt$$ExternalSyntheticLambda0);
        sbM.append(", icon=");
        sbM.append(resource);
        sbM.append(")");
        return sbM.toString();
    }
}
