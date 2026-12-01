package in.sketchub.app.utils;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationCenter$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ NotificationCenter f$0;

    public /* synthetic */ NotificationCenter$$ExternalSyntheticLambda0(NotificationCenter notificationCenter) {
        this.f$0 = notificationCenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.checkForExpiredNotifications();
    }
}
