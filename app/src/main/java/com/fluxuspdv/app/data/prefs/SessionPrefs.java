package com.fluxuspdv.app.data.prefs;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Gerencia sessão do Supabase Auth: token, email, dados do perfil.
 */
public class SessionPrefs {

    private static final String PREFS_NAME = "fluxus_session";
    private static final String KEY_ACCESS_TOKEN = "access_token";
    private static final String KEY_REFRESH_TOKEN = "refresh_token";
    private static final String KEY_OWNER_EMAIL = "owner_email";
    private static final String KEY_FULL_NAME = "full_name";
    private static final String KEY_LOGIN = "login";
    private static final String KEY_CURRENT_USER_LOCAL_ID = "current_user_local_id";
    private static final String KEY_CURRENT_USERNAME = "current_username";
    private static final String KEY_DEVICE_ID = "device_id";

    private final SharedPreferences prefs;

    public SessionPrefs(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // --- Token ---

    public void saveTokens(String accessToken, String refreshToken) {
        prefs.edit()
                .putString(KEY_ACCESS_TOKEN, accessToken)
                .putString(KEY_REFRESH_TOKEN, refreshToken)
                .apply();
    }

    public String getAccessToken() {
        return prefs.getString(KEY_ACCESS_TOKEN, null);
    }

    public String getRefreshToken() {
        return prefs.getString(KEY_REFRESH_TOKEN, null);
    }

    public boolean isLoggedIn() {
        return getAccessToken() != null && getOwnerEmail() != null;
    }

    // --- Perfil ---

    public void saveProfile(String ownerEmail, String fullName, String login) {
        prefs.edit()
                .putString(KEY_OWNER_EMAIL, ownerEmail)
                .putString(KEY_FULL_NAME, fullName)
                .putString(KEY_LOGIN, login)
                .apply();
    }

    public String getOwnerEmail() {
        return prefs.getString(KEY_OWNER_EMAIL, null);
    }

    public String getFullName() {
        return prefs.getString(KEY_FULL_NAME, "");
    }

    public String getLogin() {
        return prefs.getString(KEY_LOGIN, "");
    }

    // --- Usuário local (operador) ---

    public void setCurrentUser(long localId, String username) {
        prefs.edit()
                .putLong(KEY_CURRENT_USER_LOCAL_ID, localId)
                .putString(KEY_CURRENT_USERNAME, username)
                .apply();
    }

    public long getCurrentUserLocalId() {
        return prefs.getLong(KEY_CURRENT_USER_LOCAL_ID, 0);
    }

    public String getCurrentUsername() {
        return prefs.getString(KEY_CURRENT_USERNAME, "");
    }

    // --- Device ID ---

    public void setDeviceId(String deviceId) {
        prefs.edit().putString(KEY_DEVICE_ID, deviceId).apply();
    }

    public String getDeviceId() {
        return prefs.getString(KEY_DEVICE_ID, null);
    }

    // --- Logout ---

    public void clear() {
        prefs.edit().clear().apply();
    }
}
