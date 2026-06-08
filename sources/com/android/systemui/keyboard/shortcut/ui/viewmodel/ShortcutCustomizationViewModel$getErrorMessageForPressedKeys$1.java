package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortcutCustomizationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1(ShortcutCustomizationViewModel shortcutCustomizationViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = shortcutCustomizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return ShortcutCustomizationViewModel.access$getErrorMessageForPressedKeys(this.this$0, null, this);
    }
}
