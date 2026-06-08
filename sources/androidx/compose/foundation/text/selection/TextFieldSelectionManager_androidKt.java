package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldSelectionManager_androidKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void addBasicTextFieldTextContextMenuComponents$lambda$8$textFieldSuspendItem(TextContextMenuBuilderScope textContextMenuBuilderScope, CoroutineScope coroutineScope, Context context, TextContextMenuItems textContextMenuItems, boolean z, Function1 function1) {
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5(0);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5.f$0 = coroutineScope;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5.f$1 = (SuspendLambda) function1;
        VarHandle.storeStoreFence();
        Resources resources = context.getResources();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6(0);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6.f$1 = null;
        VarHandle.storeStoreFence();
        if (z) {
            Object key = textContextMenuItems.getKey();
            String string = resources.getString(textContextMenuItems.m193getStringId9Hzcbyc());
            int iM192getDrawableId3I4p1mQ = textContextMenuItems.m192getDrawableId3I4p1mQ();
            TextContextMenuItem textContextMenuItem = new TextContextMenuItem(key);
            textContextMenuItem.label = string;
            textContextMenuItem.leadingIcon = iM192getDrawableId3I4p1mQ;
            textContextMenuItem.onClick = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6;
            VarHandle.storeStoreFence();
            textContextMenuBuilderScope.components.add(textContextMenuItem);
        }
    }
}
