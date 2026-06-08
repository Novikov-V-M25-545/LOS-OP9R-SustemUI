package com.android.systemui.notetask;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.UserHandle;
import com.android.systemui.notetask.NoteTaskBubblesController;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskBubblesController$NoteTaskBubblesService$onBind$1 extends Binder implements INoteTaskBubblesService {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final /* synthetic */ NoteTaskBubblesController.NoteTaskBubblesService this$0;

    public NoteTaskBubblesController$NoteTaskBubblesService$onBind$1(NoteTaskBubblesController.NoteTaskBubblesService noteTaskBubblesService) {
        this.this$0 = noteTaskBubblesService;
        attachInterface(this, "com.android.systemui.notetask.INoteTaskBubblesService");
    }

    @Override // com.android.systemui.notetask.INoteTaskBubblesService
    public final boolean areBubblesAvailable() {
        return this.this$0.mOptionalBubbles.isPresent();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.notetask.INoteTaskBubblesService");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.notetask.INoteTaskBubblesService");
            return true;
        }
        if (i == 1) {
            boolean zAreBubblesAvailable = areBubblesAvailable();
            parcel2.writeNoException();
            parcel2.writeBoolean(zAreBubblesAvailable);
        } else {
            if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
            UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
            Icon icon = (Icon) parcel.readTypedObject(Icon.CREATOR);
            NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior = (NoteTaskBubbleExpandBehavior) parcel.readTypedObject(NoteTaskBubbleExpandBehavior.CREATOR);
            parcel.enforceNoDataAvail();
            showOrHideNoteBubble(intent, userHandle, icon, noteTaskBubbleExpandBehavior);
            parcel2.writeNoException();
        }
        return true;
    }

    @Override // com.android.systemui.notetask.INoteTaskBubblesService
    public final void showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
        NoteTaskBubblesController.NoteTaskBubblesService noteTaskBubblesService = this.this$0;
        Optional optional = noteTaskBubblesService.mOptionalBubbles;
        NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1 noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1 = new NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1();
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$intent = intent;
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$userHandle = userHandle;
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$icon = icon;
        VarHandle.storeStoreFence();
        NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2 noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2 = new NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2();
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2.this$0 = this;
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2.$intent = intent;
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2.this$1 = noteTaskBubblesService;
        noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2.$icon = icon;
        VarHandle.storeStoreFence();
        optional.ifPresentOrElse(noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1, noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
