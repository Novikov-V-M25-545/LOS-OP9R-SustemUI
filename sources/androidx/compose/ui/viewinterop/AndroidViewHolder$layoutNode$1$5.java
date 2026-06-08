package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidViewHolder$layoutNode$1$5 implements MeasurePolicy {
    public /* synthetic */ LayoutNode $layoutNode;
    public /* synthetic */ ViewFactoryHolder $this_run;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ViewFactoryHolder viewFactoryHolder = this.$this_run;
        viewFactoryHolder.measure(AndroidViewHolder.access$obtainMeasureSpec(viewFactoryHolder, 0, i, viewFactoryHolder.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return viewFactoryHolder.getMeasuredHeight();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ViewFactoryHolder viewFactoryHolder = this.$this_run;
        viewFactoryHolder.measure(View.MeasureSpec.makeMeasureSpec(0, 0), AndroidViewHolder.access$obtainMeasureSpec(viewFactoryHolder, 0, i, viewFactoryHolder.getLayoutParams().height));
        return viewFactoryHolder.getMeasuredWidth();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        final ViewFactoryHolder viewFactoryHolder = this.$this_run;
        if (viewFactoryHolder.getChildCount() == 0) {
            return MeasureScope.layout$default(measureScope, Constraints.m728getMinWidthimpl(j), Constraints.m727getMinHeightimpl(j), null, new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        if (Constraints.m728getMinWidthimpl(j) != 0) {
            viewFactoryHolder.getChildAt(0).setMinimumWidth(Constraints.m728getMinWidthimpl(j));
        }
        if (Constraints.m727getMinHeightimpl(j) != 0) {
            viewFactoryHolder.getChildAt(0).setMinimumHeight(Constraints.m727getMinHeightimpl(j));
        }
        viewFactoryHolder.measure(AndroidViewHolder.access$obtainMeasureSpec(viewFactoryHolder, Constraints.m728getMinWidthimpl(j), Constraints.m726getMaxWidthimpl(j), viewFactoryHolder.getLayoutParams().width), AndroidViewHolder.access$obtainMeasureSpec(viewFactoryHolder, Constraints.m727getMinHeightimpl(j), Constraints.m725getMaxHeightimpl(j), viewFactoryHolder.getLayoutParams().height));
        int measuredWidth = viewFactoryHolder.getMeasuredWidth();
        int measuredHeight = viewFactoryHolder.getMeasuredHeight();
        final LayoutNode layoutNode = this.$layoutNode;
        return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AndroidViewHolder_androidKt.access$layoutAccordingTo(viewFactoryHolder, layoutNode);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ViewFactoryHolder viewFactoryHolder = this.$this_run;
        viewFactoryHolder.measure(AndroidViewHolder.access$obtainMeasureSpec(viewFactoryHolder, 0, i, viewFactoryHolder.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return viewFactoryHolder.getMeasuredHeight();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        ViewFactoryHolder viewFactoryHolder = this.$this_run;
        viewFactoryHolder.measure(View.MeasureSpec.makeMeasureSpec(0, 0), AndroidViewHolder.access$obtainMeasureSpec(viewFactoryHolder, 0, i, viewFactoryHolder.getLayoutParams().height));
        return viewFactoryHolder.getMeasuredWidth();
    }
}
