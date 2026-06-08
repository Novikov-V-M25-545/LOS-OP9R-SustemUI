package com.airbnb.lottie.network;

import java.lang.invoke.VarHandle;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultLottieNetworkFetcher {
    public static DefaultLottieFetchResult fetchSync(String str) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        DefaultLottieFetchResult defaultLottieFetchResult = new DefaultLottieFetchResult();
        defaultLottieFetchResult.connection = httpURLConnection;
        VarHandle.storeStoreFence();
        return defaultLottieFetchResult;
    }
}
