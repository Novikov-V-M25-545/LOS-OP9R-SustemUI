package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.content.res.Resources;
import androidx.collection.MutableObjectList;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.text.TextRange;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ TextFieldSelectionManager f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Context f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ClipEntry clipEntry;
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Context context = this.f$2;
        TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
        textContextMenuBuilderScope.separator();
        MutableObjectList mutableObjectList = textContextMenuBuilderScope.components;
        TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$8$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, TextContextMenuItems.Cut, !TextRange.m676getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection) && ((Boolean) textFieldSelectionManager.editable$delegate.getValue()).booleanValue(), new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1(textFieldSelectionManager, null));
        TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$8$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, TextContextMenuItems.Copy, !TextRange.m676getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection), new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2(textFieldSelectionManager, null));
        TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$8$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, TextContextMenuItems.Paste, ((Boolean) textFieldSelectionManager.editable$delegate.getValue()).booleanValue() && (clipEntry = (ClipEntry) textFieldSelectionManager.clipEntry$delegate.getValue()) != null && clipEntry.clipData.getDescription().hasMimeType("text/*"), new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3(textFieldSelectionManager, null));
        TextContextMenuItems textContextMenuItems = TextContextMenuItems.SelectAll;
        boolean z = TextRange.m677getLengthimpl(textFieldSelectionManager.getValue$foundation().selection) != textFieldSelectionManager.getValue$foundation().annotatedString.text.length();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2(0);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda22 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2(1);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda22.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        Resources resources = context.getResources();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6(0);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda22;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6.f$1 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2;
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
            mutableObjectList.add(textContextMenuItem);
        }
        TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.Autofill;
        boolean z2 = ((Boolean) textFieldSelectionManager.editable$delegate.getValue()).booleanValue() && TextRange.m676getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection);
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda23 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2(2);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda23.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        Resources resources2 = context.getResources();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda62 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6(0);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda62.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda23;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda62.f$1 = null;
        VarHandle.storeStoreFence();
        if (z2) {
            Object key2 = textContextMenuItems2.getKey();
            String string2 = resources2.getString(textContextMenuItems2.m193getStringId9Hzcbyc());
            int iM192getDrawableId3I4p1mQ2 = textContextMenuItems2.m192getDrawableId3I4p1mQ();
            TextContextMenuItem textContextMenuItem2 = new TextContextMenuItem(key2);
            textContextMenuItem2.label = string2;
            textContextMenuItem2.leadingIcon = iM192getDrawableId3I4p1mQ2;
            textContextMenuItem2.onClick = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda62;
            VarHandle.storeStoreFence();
            mutableObjectList.add(textContextMenuItem2);
        }
        textContextMenuBuilderScope.separator();
        return Unit.INSTANCE;
    }
}
