package com.android.systemui.qs.composefragment;

import com.android.systemui.plugins.qs.QS;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$setListenerCollections$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSFragmentCompose f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$IntRef f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSFragmentCompose qSFragmentCompose = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        Ref$IntRef ref$IntRef = this.f$2;
        QS.ScrollListener scrollListener = (QS.ScrollListener) qSFragmentCompose.scrollListener.getValue();
        if (scrollListener != null) {
            scrollListener.onQsPanelScrollChanged(qSFragmentCompose.scrollState.value$delegate.getIntValue());
        }
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            Object obj = ref$ObjectRef.element;
            QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
            if (qSFragmentComposeViewModel == null) {
                qSFragmentComposeViewModel = null;
            }
            if (!Intrinsics.areEqual(obj, Boolean.valueOf(qSFragmentComposeViewModel.getQqsMediaVisible()))) {
                QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose.viewModel;
                if (qSFragmentComposeViewModel2 == null) {
                    qSFragmentComposeViewModel2 = null;
                }
                ref$ObjectRef.element = Boolean.valueOf(qSFragmentComposeViewModel2.getQqsMediaVisible());
                Consumer consumer = (Consumer) qSFragmentCompose.collapsedMediaVisibilityChangedListener.getValue();
                if (consumer != null) {
                    QSFragmentComposeViewModel qSFragmentComposeViewModel3 = qSFragmentCompose.viewModel;
                    if (qSFragmentComposeViewModel3 == null) {
                        qSFragmentComposeViewModel3 = null;
                    }
                    consumer.accept(Boolean.valueOf(qSFragmentComposeViewModel3.getQqsMediaVisible()));
                }
            }
        } else {
            Consumer consumer2 = (Consumer) qSFragmentCompose.collapsedMediaVisibilityChangedListener.getValue();
            if (consumer2 != null) {
                QSFragmentComposeViewModel qSFragmentComposeViewModel4 = qSFragmentCompose.viewModel;
                if (qSFragmentComposeViewModel4 == null) {
                    qSFragmentComposeViewModel4 = null;
                }
                consumer2.accept(Boolean.valueOf(qSFragmentComposeViewModel4.getQqsMediaVisible()));
            }
        }
        int i = ref$IntRef.element;
        QSFragmentComposeViewModel qSFragmentComposeViewModel5 = qSFragmentCompose.viewModel;
        if (qSFragmentComposeViewModel5 == null) {
            qSFragmentComposeViewModel5 = null;
        }
        if (i != qSFragmentComposeViewModel5.getQqsHeight()) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel6 = qSFragmentCompose.viewModel;
            ref$IntRef.element = (qSFragmentComposeViewModel6 != null ? qSFragmentComposeViewModel6 : null).getQqsHeight();
            QS.QqsHeightListener qqsHeightListener = (QS.QqsHeightListener) qSFragmentCompose.qqsHeightListener.getValue();
            if (qqsHeightListener != null) {
                qqsHeightListener.onQqsHeightChanged();
            }
        }
        return Unit.INSTANCE;
    }
}
