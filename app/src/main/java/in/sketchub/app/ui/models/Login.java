package in.sketchub.app.ui.models;

/* JADX INFO: loaded from: classes2.dex */
public class Login {
    private String email;
    private String login;
    private String password;
    private String sha256;

    public Login() {
    }

    public Login(String str, String str2, String str3) {
        this.email = str;
        this.password = str2;
        this.login = str3;
    }

    public void setSha256(String str) {
        this.sha256 = str;
    }
}
