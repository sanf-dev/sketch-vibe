package in.sketchub.app.ui.models;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ProjectTypeResponse {
    private ArrayList<HashMap<String, String>> categories;
    private String message;
    private String status;
    private String status_code;

    public String getMessage() {
        return this.message;
    }

    public String getStatusCode() {
        return this.status_code;
    }

    public String getStatus() {
        return this.status;
    }

    public ArrayList<HashMap<String, String>> getCategories() {
        return this.categories;
    }
}
