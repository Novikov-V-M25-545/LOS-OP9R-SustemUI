package androidx.datastore.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SimpleActor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DataStoreImpl$$ExternalSyntheticLambda2 f$0;
    public /* synthetic */ SimpleActor f$1;
    public /* synthetic */ DataStoreImpl$$ExternalSyntheticLambda3 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DataStoreImpl$$ExternalSyntheticLambda2 dataStoreImpl$$ExternalSyntheticLambda2 = this.f$0;
        SimpleActor simpleActor = this.f$1;
        DataStoreImpl$$ExternalSyntheticLambda3 dataStoreImpl$$ExternalSyntheticLambda3 = this.f$2;
        Throwable th = (Throwable) obj;
        dataStoreImpl$$ExternalSyntheticLambda2.invoke(th);
        BufferedChannel bufferedChannel = simpleActor.messageQueue;
        bufferedChannel.closeOrCancelImpl(th, false);
        while (true) {
            Object objM2679getOrNullimpl = ChannelResult.m2679getOrNullimpl(bufferedChannel.mo2675tryReceivePtdJZtk());
            if (objM2679getOrNullimpl == null) {
                return Unit.INSTANCE;
            }
            dataStoreImpl$$ExternalSyntheticLambda3.invoke(objM2679getOrNullimpl, th);
        }
    }
}
