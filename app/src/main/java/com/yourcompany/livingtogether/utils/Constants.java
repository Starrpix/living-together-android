package com.yourcompany.livingtogether.utils;

public class Constants {
    // API Configuration
    public static final String API_BASE_URL = "http://your-backend-url.com/api/";
    public static final String SOCKET_URL = "http://your-backend-url.com";

    // SharedPreferences Keys
    public static final String PREF_NAME = "LivingTogetherPrefs";
    public static final String KEY_AUTH_TOKEN = "auth_token";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_USER_EMAIL = "user_email";
    public static final String KEY_USER_NAME = "user_name";
    public static final String KEY_IS_LOGGED_IN = "is_logged_in";

    // Intent Extras Keys
    public static final String EXTRA_ROOM_ID = "room_id";
    public static final String EXTRA_ROOM_NAME = "room_name";
    public static final String EXTRA_USER_ID = "user_id";
    public static final String EXTRA_MESSAGE = "message";

    // Request Codes
    public static final int REQUEST_CODE_LOGIN = 1001;
    public static final int REQUEST_CODE_CREATE_ROOM = 1002;
    public static final int REQUEST_CODE_PICK_IMAGE = 1003;

    // Socket Events
    public static final String EVENT_CONNECT = "connect";
    public static final String EVENT_DISCONNECT = "disconnect";
    public static final String EVENT_MESSAGE_RECEIVED = "message_received";
    public static final String EVENT_USER_JOINED = "user_joined";
    public static final String EVENT_USER_LEFT = "user_left";

    // API Endpoints
    public static final String ENDPOINT_LOGIN = "auth/login";
    public static final String ENDPOINT_REGISTER = "auth/register";
    public static final String ENDPOINT_ROOMS = "rooms";
    public static final String ENDPOINT_MESSAGES = "messages";
    public static final String ENDPOINT_USERS = "users";

    // Database
    public static final String DATABASE_NAME = "living_together_db";
    public static final int DATABASE_VERSION = 1;

    // Permissions
    public static final int PERMISSION_REQUEST_CODE = 2001;

}
