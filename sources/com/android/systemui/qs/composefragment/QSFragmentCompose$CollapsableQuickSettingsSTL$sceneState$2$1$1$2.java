package com.android.systemui.qs.composefragment;

import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class QSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$2 extends PropertyReference0Impl {
    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
    public final Object get() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = (QSFragmentComposeViewModel) this.receiver;
        return Boolean.valueOf(qSFragmentComposeViewModel.inFirstPageViewModel.inFirstPage$receiver.inFirstPage$receiver.inFirstPage && (qSFragmentComposeViewModel.qqsMediaInRowViewModel.getShouldMediaShowInRow() || !qSFragmentComposeViewModel.qsMediaInRowViewModel.getShouldMediaShowInRow()));
    }
}
