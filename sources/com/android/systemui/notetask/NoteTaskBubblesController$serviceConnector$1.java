package com.android.systemui.notetask;

import android.os.IBinder;
import android.os.IInterface;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NoteTaskBubblesController$serviceConnector$1 implements Function {
    public static final NoteTaskBubblesController$serviceConnector$1 INSTANCE = new NoteTaskBubblesController$serviceConnector$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i = NoteTaskBubblesController$NoteTaskBubblesService$onBind$1.$r8$clinit;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.notetask.INoteTaskBubblesService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof INoteTaskBubblesService)) {
            return (INoteTaskBubblesService) iInterfaceQueryLocalInterface;
        }
        INoteTaskBubblesService$Stub$Proxy iNoteTaskBubblesService$Stub$Proxy = new INoteTaskBubblesService$Stub$Proxy();
        iNoteTaskBubblesService$Stub$Proxy.mRemote = iBinder;
        return iNoteTaskBubblesService$Stub$Proxy;
    }
}
