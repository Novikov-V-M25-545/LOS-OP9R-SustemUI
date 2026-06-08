package com.android.systemui.notetask;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskInitializer$handleKeyGestureEvent$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NoteTaskInitializer this$0;

    public /* synthetic */ NoteTaskInitializer$handleKeyGestureEvent$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NoteTaskController noteTaskController = this.this$0.controller;
                NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.TAIL_BUTTON;
                if (noteTaskController.isEnabled) {
                    noteTaskController.showNoteTaskAsUser(noteTaskEntryPoint, noteTaskController.getUserForHandlingNotesTaking(noteTaskEntryPoint));
                    break;
                }
                break;
            default:
                NoteTaskController noteTaskController2 = this.this$0.controller;
                NoteTaskEntryPoint noteTaskEntryPoint2 = NoteTaskEntryPoint.KEYBOARD_SHORTCUT;
                if (noteTaskController2.isEnabled) {
                    noteTaskController2.showNoteTaskAsUser(noteTaskEntryPoint2, noteTaskController2.getUserForHandlingNotesTaking(noteTaskEntryPoint2));
                    break;
                }
                break;
        }
    }
}
