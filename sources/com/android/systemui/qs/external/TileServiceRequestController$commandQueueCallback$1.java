package com.android.systemui.qs.external;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import com.android.internal.statusbar.IAddTileResultCallback;
import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileServiceRequestController$commandQueueCallback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ TileServiceRequestController this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void cancelRequestAddTile(String str) {
        TileServiceRequestController$$ExternalSyntheticLambda1 tileServiceRequestController$$ExternalSyntheticLambda1 = this.this$0.dialogCanceller;
        if (tileServiceRequestController$$ExternalSyntheticLambda1 != null) {
            tileServiceRequestController$$ExternalSyntheticLambda1.invoke(str);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void requestAddTile(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, IAddTileResultCallback iAddTileResultCallback) {
        TileServiceRequestController tileServiceRequestController = this.this$0;
        TileServiceRequestController$commandQueueCallback$1$requestAddTile$1 tileServiceRequestController$commandQueueCallback$1$requestAddTile$1 = new TileServiceRequestController$commandQueueCallback$1$requestAddTile$1();
        tileServiceRequestController$commandQueueCallback$1$requestAddTile$1.$callback = iAddTileResultCallback;
        VarHandle.storeStoreFence();
        tileServiceRequestController.requestTileAdd(i, componentName, charSequence, charSequence2, icon, tileServiceRequestController$commandQueueCallback$1$requestAddTile$1);
    }
}
