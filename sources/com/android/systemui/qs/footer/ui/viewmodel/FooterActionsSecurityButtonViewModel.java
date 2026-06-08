package com.android.systemui.qs.footer.ui.viewmodel;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsSecurityButtonViewModel implements FooterTextButtonViewModel {
    public Icon icon;
    public FunctionReferenceImpl onClick;
    public String text;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FooterActionsSecurityButtonViewModel)) {
            return false;
        }
        FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = (FooterActionsSecurityButtonViewModel) obj;
        return this.icon.equals(footerActionsSecurityButtonViewModel.icon) && Intrinsics.areEqual(this.text, footerActionsSecurityButtonViewModel.text) && Intrinsics.areEqual(this.onClick, footerActionsSecurityButtonViewModel.onClick);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
    public final Function2 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icon.hashCode() * 31, this.text, 31);
        FunctionReferenceImpl functionReferenceImpl = this.onClick;
        return Boolean.hashCode(false) + ((iM + (functionReferenceImpl == null ? 0 : functionReferenceImpl.hashCode())) * 31);
    }

    public final String toString() {
        return "FooterActionsSecurityButtonViewModel(icon=" + this.icon + ", text=" + this.text + ", onClick=" + this.onClick + ", hasNewChanges=false)";
    }
}
