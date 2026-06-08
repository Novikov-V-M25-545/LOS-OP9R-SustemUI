package com.android.systemui.notetask;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.util.Log;
import com.android.systemui.notetask.NoteTaskBubblesController;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2 implements Runnable {
    public /* synthetic */ Icon $icon;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ NoteTaskBubblesController$NoteTaskBubblesService$onBind$1 this$0;
    public /* synthetic */ NoteTaskBubblesController.NoteTaskBubblesService this$1;

    @Override // java.lang.Runnable
    public final void run() {
        NoteTaskBubblesController$NoteTaskBubblesService$onBind$1 noteTaskBubblesController$NoteTaskBubblesService$onBind$1 = this.this$0;
        Intent intent = this.$intent;
        NoteTaskBubblesController.NoteTaskBubblesService noteTaskBubblesService = this.this$1;
        Icon icon = this.$icon;
        boolean z = Build.IS_DEBUGGABLE;
        String simpleName = Reflection.getOrCreateKotlinClass(noteTaskBubblesController$NoteTaskBubblesService$onBind$1.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        if (z) {
            Log.println(3, simpleName, "Failed to show or hide bubble for intent " + intent + ",user " + noteTaskBubblesService.getUser() + ", and icon " + icon + " as bubble is empty.");
        }
    }
}
