package androidx.compose.ui.semantics;

import android.view.autofill.AutofillValue;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableObjectList;
import androidx.compose.ui.autofill.AndroidAutofillManager;
import androidx.compose.ui.autofill.ContentDataType;
import androidx.compose.ui.autofill.PlatformAutofillManagerImpl;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SemanticsOwner {
    public MutableObjectList listeners;
    public MutableIntObjectMap nodes;
    public EmptySemanticsModifier outerSemanticsNode;
    public LayoutNode rootNode;

    public final SemanticsNode getUnmergedRootSemanticsNode() {
        return new SemanticsNode(this.outerSemanticsNode, false, this.rootNode, new SemanticsConfiguration());
    }

    public final void notifySemanticsChange$ui_release(LayoutNode layoutNode, SemanticsConfiguration semanticsConfiguration) {
        AnnotatedString annotatedString;
        AnnotatedString annotatedString2;
        MutableObjectList mutableObjectList = this.listeners;
        Object[] objArr = mutableObjectList.content;
        int i = mutableObjectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            AndroidAutofillManager androidAutofillManager = (AndroidAutofillManager) objArr[i2];
            MutableIntSet mutableIntSet = androidAutofillManager.currentlyDisplayedIDs;
            AndroidComposeView androidComposeView = androidAutofillManager.view;
            PlatformAutofillManagerImpl platformAutofillManagerImpl = androidAutofillManager.platformAutofillManager;
            SemanticsConfiguration semanticsConfiguration2 = layoutNode.getSemanticsConfiguration();
            int i3 = layoutNode.semanticsId;
            String str = null;
            String str2 = (semanticsConfiguration == null || (annotatedString2 = (AnnotatedString) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.InputText)) == null) ? null : annotatedString2.text;
            if (semanticsConfiguration2 != null && (annotatedString = (AnnotatedString) SemanticsConfigurationKt.getOrNull(semanticsConfiguration2, SemanticsProperties.InputText)) != null) {
                str = annotatedString.text;
            }
            if (str2 != str) {
                if (str2 == null) {
                    platformAutofillManagerImpl.notifyViewVisibilityChanged(androidComposeView, i3, true);
                } else if (str == null) {
                    platformAutofillManagerImpl.notifyViewVisibilityChanged(androidComposeView, i3, false);
                } else {
                    ContentDataType contentDataType = (ContentDataType) SemanticsConfigurationKt.getOrNull(semanticsConfiguration2, SemanticsProperties.ContentDataType);
                    ContentDataType.Companion.getClass();
                    if (Intrinsics.areEqual(contentDataType, ContentDataType.Companion.Text)) {
                        platformAutofillManagerImpl.platformAndroidManager.notifyValueChanged(androidComposeView, i3, AutofillValue.forText(str.toString()));
                    }
                }
            }
            boolean z = semanticsConfiguration != null && semanticsConfiguration.props.contains(SemanticsProperties.ContentType);
            boolean z2 = semanticsConfiguration2 != null && semanticsConfiguration2.props.contains(SemanticsProperties.ContentType);
            if (z != z2) {
                if (z2) {
                    mutableIntSet.add(i3);
                } else {
                    mutableIntSet.remove(i3);
                }
            }
        }
    }
}
