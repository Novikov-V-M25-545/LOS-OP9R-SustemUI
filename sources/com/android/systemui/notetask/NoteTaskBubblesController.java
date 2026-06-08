package com.android.systemui.notetask;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.android.internal.infra.ServiceConnector;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskBubblesController {
    public final CoroutineDispatcher bgDispatcher;
    public final ServiceConnector serviceConnector;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoteTaskBubblesService extends Service {
        public final Optional mOptionalBubbles;

        public NoteTaskBubblesService(Optional optional) {
            this.mOptionalBubbles = optional;
        }

        @Override // android.app.Service
        public final IBinder onBind(Intent intent) {
            return new NoteTaskBubblesController$NoteTaskBubblesService$onBind$1(this);
        }
    }

    public NoteTaskBubblesController(Context context, CoroutineDispatcher coroutineDispatcher) {
        this.bgDispatcher = coroutineDispatcher;
        this.serviceConnector = new ServiceConnector.Impl(context, new Intent(context, (Class<?>) NoteTaskBubblesService.class), 1073741857, 0, NoteTaskBubblesController$serviceConnector$1.INSTANCE);
    }
}
