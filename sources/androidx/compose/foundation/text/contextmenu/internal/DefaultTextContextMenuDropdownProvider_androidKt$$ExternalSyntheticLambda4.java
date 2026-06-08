package androidx.compose.foundation.text.contextmenu.internal;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ TextContextMenuData f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ TextContextMenuSession f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextContextMenuData textContextMenuData = this.f$0;
        Context context = this.f$1;
        TextContextMenuSession textContextMenuSession = this.f$2;
        ContextMenuScope contextMenuScope = (ContextMenuScope) obj;
        List list = textContextMenuData.components;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            TextContextMenuComponent textContextMenuComponent = (TextContextMenuComponent) list.get(i);
            ComposableLambda composableLambdaComposableLambdaInstance = null;
            if (textContextMenuComponent instanceof TextContextMenuItem) {
                DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$1 defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$1 = new DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$1();
                TextContextMenuItem textContextMenuItem = (TextContextMenuItem) textContextMenuComponent;
                defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$1.$component = textContextMenuItem;
                VarHandle.storeStoreFence();
                if (textContextMenuItem.leadingIcon != 0) {
                    DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2 defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2 = new DefaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2();
                    defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2.$component = textContextMenuItem;
                    VarHandle.storeStoreFence();
                    composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1930700965, true, defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$2);
                }
                DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda1 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda1 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda1(1);
                defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda1.f$0 = textContextMenuItem;
                defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda1.f$1 = textContextMenuSession;
                VarHandle.storeStoreFence();
                ContextMenuScope.item$default(contextMenuScope, defaultTextContextMenuDropdownProvider_androidKt$DefaultTextContextMenuDropdown$1$1$1$1, composableLambdaComposableLambdaInstance, defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda1, 6);
            } else if (textContextMenuComponent instanceof TextContextMenuTextClassificationItem) {
                TextContextMenuTextClassificationItem textContextMenuTextClassificationItem = (TextContextMenuTextClassificationItem) textContextMenuComponent;
                if (context != null) {
                    int i2 = textContextMenuTextClassificationItem.index;
                    TextClassification textClassification = textContextMenuTextClassificationItem.textClassification;
                    if (i2 < 0) {
                        TextContextMenuHelperApi28$textClassificationItem$1 textContextMenuHelperApi28$textClassificationItem$1 = new TextContextMenuHelperApi28$textClassificationItem$1(0);
                        textContextMenuHelperApi28$textClassificationItem$1.$textClassification = textClassification;
                        VarHandle.storeStoreFence();
                        Drawable icon = textClassification.getIcon();
                        if (icon != null) {
                            TextContextMenuHelperApi28$textClassificationItem$5 textContextMenuHelperApi28$textClassificationItem$5 = new TextContextMenuHelperApi28$textClassificationItem$5(1);
                            textContextMenuHelperApi28$textClassificationItem$5.$action = icon;
                            VarHandle.storeStoreFence();
                            composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1123224187, true, textContextMenuHelperApi28$textClassificationItem$5);
                        }
                        TextContextMenuHelperApi28$$ExternalSyntheticLambda0 textContextMenuHelperApi28$$ExternalSyntheticLambda0 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda0();
                        textContextMenuHelperApi28$$ExternalSyntheticLambda0.f$0 = context;
                        textContextMenuHelperApi28$$ExternalSyntheticLambda0.f$1 = textClassification;
                        VarHandle.storeStoreFence();
                        ContextMenuScope.item$default(contextMenuScope, textContextMenuHelperApi28$textClassificationItem$1, composableLambdaComposableLambdaInstance, textContextMenuHelperApi28$$ExternalSyntheticLambda0, 6);
                    } else {
                        RemoteAction remoteAction = textClassification.getActions().get(i2);
                        boolean z = i2 == 0;
                        TextContextMenuHelperApi28$textClassificationItem$1 textContextMenuHelperApi28$textClassificationItem$12 = new TextContextMenuHelperApi28$textClassificationItem$1(1);
                        textContextMenuHelperApi28$textClassificationItem$12.$textClassification = remoteAction;
                        VarHandle.storeStoreFence();
                        if (z || remoteAction.shouldShowIcon()) {
                            TextContextMenuHelperApi28$textClassificationItem$5 textContextMenuHelperApi28$textClassificationItem$52 = new TextContextMenuHelperApi28$textClassificationItem$5(0);
                            textContextMenuHelperApi28$textClassificationItem$52.$action = remoteAction;
                            VarHandle.storeStoreFence();
                            composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1261173016, true, textContextMenuHelperApi28$textClassificationItem$52);
                        }
                        TextContextMenuHelperApi28$$ExternalSyntheticLambda1 textContextMenuHelperApi28$$ExternalSyntheticLambda1 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda1();
                        textContextMenuHelperApi28$$ExternalSyntheticLambda1.f$0 = remoteAction;
                        VarHandle.storeStoreFence();
                        ContextMenuScope.item$default(contextMenuScope, textContextMenuHelperApi28$textClassificationItem$12, composableLambdaComposableLambdaInstance, textContextMenuHelperApi28$$ExternalSyntheticLambda1, 6);
                    }
                }
            } else if (textContextMenuComponent instanceof TextContextMenuSeparator) {
                contextMenuScope.composables.add(ComposableSingletons$ContextMenuUiKt.f1lambda$1455401925);
            }
        }
        return Unit.INSTANCE;
    }
}
