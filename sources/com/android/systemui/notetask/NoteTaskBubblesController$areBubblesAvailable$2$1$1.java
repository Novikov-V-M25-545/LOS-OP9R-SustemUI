package com.android.systemui.notetask;

import com.android.internal.infra.ServiceConnector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskBubblesController$areBubblesAvailable$2$1$1 implements ServiceConnector.Job {
    public static final NoteTaskBubblesController$areBubblesAvailable$2$1$1 INSTANCE = new NoteTaskBubblesController$areBubblesAvailable$2$1$1();

    public final Object run(Object obj) {
        return Boolean.valueOf(((INoteTaskBubblesService) obj).areBubblesAvailable());
    }
}
