package androidx.compose.ui.autofill;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import androidx.collection.MutableIntSet;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.spatial.RectManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidAutofillManager {
    public MutableIntSet currentlyDisplayedIDs;
    public String packageName;
    public boolean pendingAutofillCommit;
    public PlatformAutofillManagerImpl platformAutofillManager;
    public RectManager rectManager;
    public Rect reusableRect;
    public AutofillId rootAutofillId;
    public SemanticsOwner semanticsOwner;
    public AndroidComposeView view;

    public final void onFocusChanged(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        LayoutNode layoutNodeRequireLayoutNode;
        SemanticsConfiguration semanticsConfiguration;
        LayoutNode layoutNodeRequireLayoutNode2;
        SemanticsConfiguration semanticsConfiguration2;
        if (focusTargetNode != null && (layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(focusTargetNode)) != null && (semanticsConfiguration2 = layoutNodeRequireLayoutNode2.getSemanticsConfiguration()) != null && semanticsConfiguration2.props.contains(SemanticsActions.OnAutofillText)) {
            this.platformAutofillManager.platformAndroidManager.notifyViewExited(this.view, layoutNodeRequireLayoutNode2.semanticsId);
        }
        if (focusTargetNode2 == null || (layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode2)) == null || (semanticsConfiguration = layoutNodeRequireLayoutNode.getSemanticsConfiguration()) == null || !semanticsConfiguration.props.contains(SemanticsActions.OnAutofillText)) {
            return;
        }
        final int i = layoutNodeRequireLayoutNode.semanticsId;
        this.rectManager.rects.withRect(i, new Function4() { // from class: androidx.compose.ui.autofill.AndroidAutofillManager$onFocusChanged$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                int iIntValue3 = ((Number) obj3).intValue();
                int iIntValue4 = ((Number) obj4).intValue();
                AndroidAutofillManager androidAutofillManager = this.this$0;
                PlatformAutofillManagerImpl platformAutofillManagerImpl = androidAutofillManager.platformAutofillManager;
                platformAutofillManagerImpl.platformAndroidManager.notifyViewEntered(androidAutofillManager.view, i, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
                return Unit.INSTANCE;
            }
        });
    }

    public final void requestAutofill$ui_release(final LayoutNode layoutNode) {
        this.rectManager.rects.withRect(layoutNode.semanticsId, new Function4() { // from class: androidx.compose.ui.autofill.AndroidAutofillManager$requestAutofill$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                this.this$0.reusableRect.set(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
                AndroidAutofillManager androidAutofillManager = this.this$0;
                PlatformAutofillManagerImpl platformAutofillManagerImpl = androidAutofillManager.platformAutofillManager;
                platformAutofillManagerImpl.platformAndroidManager.requestAutofill(androidAutofillManager.view, ((LayoutNode) layoutNode).semanticsId, androidAutofillManager.reusableRect);
                return Unit.INSTANCE;
            }
        });
    }
}
