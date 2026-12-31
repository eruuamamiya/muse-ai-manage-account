package co.id.eruu.museai;

import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.*;
import android.app.*;
import android.os.*;
import android.view.*;
import android.view.View.*;
import android.widget.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.webkit.*;
import android.animation.*;
import android.view.animation.*;
import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.text.*;
import org.json.*;
import android.widget.LinearLayout;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.app.Activity;
import android.content.SharedPreferences;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class LoginActivity extends AppCompatActivity {
	
	private LinearLayout linear1;
	private WebView linear_webview;
	
	private SharedPreferences sp;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.login);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear_webview = findViewById(R.id.linear_webview);
		linear_webview.getSettings().setJavaScriptEnabled(true);
		linear_webview.getSettings().setSupportZoom(true);
		sp = getSharedPreferences("muse_accounts", Activity.MODE_PRIVATE);
		
		linear_webview.setWebViewClient(new WebViewClient() {
			@Override
			public void onPageStarted(WebView _param1, String _param2, Bitmap _param3) {
				final String _url = _param2;
				
				super.onPageStarted(_param1, _param2, _param3);
			}
			
			@Override
			public void onPageFinished(WebView _param1, String _param2) {
				final String _url = _param2;
				
				super.onPageFinished(_param1, _param2);
			}
		});
	}
	
	private void initializeLogic() {
		setupLoginWebView();
	}
	
	@Override
	public void onDestroy() {
		super.onDestroy();
		pollHandler.removeCallbacks(loginCheckRunnable);
		if (loginWebView != null) {
			    loginWebView.stopLoading();
			    loginWebView.destroy();
			    loginWebView = null;
		}
		
	}
	public void _var_login() {
	}
	private static final String MUSE_URL = "https://muse.ai";
	
	private android.webkit.WebView loginWebView;
	private android.webkit.CookieManager profileCookieManager;
	private String profileId = "";
	private android.os.Handler pollHandler = new android.os.Handler(android.os.Looper.getMainLooper());
	private boolean isCaptured = false;
	private int pageReadyTicks = 0;
	private android.webkit.PermissionRequest pendingPermRequest = null;
	
	private void setupLoginWebView() {
		    profileId = getIntent().getStringExtra("profile_id");
		    if (profileId == null || profileId.trim().isEmpty()) {
			        profileId = "muse_" + java.util.UUID.randomUUID().toString().replace("-", "");
			    }
		
		    if (android.os.Build.VERSION.SDK_INT >= 23) {
			        java.util.ArrayList<String> ask = new java.util.ArrayList<>();
			        if (checkSelfPermission(android.Manifest.permission.CAMERA) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
				            ask.add(android.Manifest.permission.CAMERA);
				        }
			        if (checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
				            ask.add(android.Manifest.permission.RECORD_AUDIO);
				        }
			        if (!ask.isEmpty()) {
				            requestPermissions(ask.toArray(new String[0]), 1004);
				        }
			    }
		
		    loginWebView = new android.webkit.WebView(this);
		    profileCookieManager = android.webkit.CookieManager.getInstance();
		    profileCookieManager.setAcceptCookie(true);
		    if (android.os.Build.VERSION.SDK_INT >= 21) {
			        profileCookieManager.setAcceptThirdPartyCookies(loginWebView, true);
			    }
		
		    android.webkit.WebSettings s = loginWebView.getSettings();
		    s.setJavaScriptEnabled(true);
		    s.setDomStorageEnabled(true);
		    s.setDatabaseEnabled(true);
		    s.setAllowFileAccess(true);
		    s.setAllowContentAccess(true);
		    s.setLoadWithOverviewMode(true);
		    s.setUseWideViewPort(true);
		    s.setMediaPlaybackRequiresUserGesture(false);
		    s.setMixedContentMode(android.webkit.WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
		
		    loginWebView.setWebViewClient(new android.webkit.WebViewClient() {
			        @Override
			        public void onPageFinished(android.webkit.WebView view, String url) {
				            super.onPageFinished(view, url);
				            profileCookieManager.flush();
				            if (!isCaptured) {
					                pollHandler.removeCallbacks(loginCheckRunnable);
					                pollHandler.postDelayed(loginCheckRunnable, 1500);
					            }
				        }
			    });
		    loginWebView.setWebChromeClient(new android.webkit.WebChromeClient() {
			        @Override
			        public void onPermissionRequest(final android.webkit.PermissionRequest request) {
				            runOnUiThread(new Runnable() {
					                @Override
					                public void run() {
						                    if (android.os.Build.VERSION.SDK_INT >= 23) {
							                        java.util.ArrayList<String> needed = new java.util.ArrayList<>();
							                        for (String r : request.getResources()) {
								                            if (android.webkit.PermissionRequest.RESOURCE_VIDEO_CAPTURE.equals(r)
								                                    && checkSelfPermission(android.Manifest.permission.CAMERA)
								                                    != android.content.pm.PackageManager.PERMISSION_GRANTED) {
									                                needed.add(android.Manifest.permission.CAMERA);
									                            }
								                            if (android.webkit.PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(r)
								                                    && checkSelfPermission(android.Manifest.permission.RECORD_AUDIO)
								                                    != android.content.pm.PackageManager.PERMISSION_GRANTED) {
									                                needed.add(android.Manifest.permission.RECORD_AUDIO);
									                            }
								                        }
							                        if (!needed.isEmpty()) {
								                            pendingPermRequest = request;
								                            requestPermissions(needed.toArray(new String[0]), 1004);
								                            return;
								                        }
							                    }
						                    request.grant(request.getResources());
						                }
					            });
				        }
			    });
		
		    linear_webview.removeAllViews();
		    linear_webview.addView(
		        loginWebView,
		        new android.widget.LinearLayout.LayoutParams(
		            android.view.ViewGroup.LayoutParams.MATCH_PARENT,
		            android.view.ViewGroup.LayoutParams.MATCH_PARENT
		        )
		    );
		
		    // Bersihkan storage & cookie lama sampai selesai, baru load halaman login baru
		    android.webkit.WebStorage.getInstance().deleteAllData();
		    if (android.os.Build.VERSION.SDK_INT >= 21) {
			        profileCookieManager.removeAllCookies(new android.webkit.ValueCallback<Boolean>() {
				            @Override
				            public void onReceiveValue(Boolean value) {
					                profileCookieManager.flush();
					                loginWebView.loadUrl(MUSE_URL);
					            }
				        });
			    } else {
			        profileCookieManager.removeAllCookie();
			        profileCookieManager.flush();
			        loginWebView.loadUrl(MUSE_URL);
			    }
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		    if (requestCode == 1004 && pendingPermRequest != null) {
			        boolean allGranted = true;
			        for (int g : grantResults) {
				            if (g != android.content.pm.PackageManager.PERMISSION_GRANTED) {
					                allGranted = false;
					                break;
					            }
				        }
			        if (allGranted) {
				            pendingPermRequest.grant(pendingPermRequest.getResources());
				        } else {
				            pendingPermRequest.deny();
				        }
			        pendingPermRequest = null;
			    }
	}
	{
		
	}
	
	
	public void _cek_login() {
	}
	private final Runnable loginCheckRunnable = new Runnable() {
		    @Override
		    public void run() {
			        if (isCaptured || loginWebView == null || isFinishing()) return;
			        checkLoginAndCapture();
			        if (!isCaptured) {
				            pollHandler.postDelayed(this, 1800);
				        }
			    }
	};
	
	private void checkLoginAndCapture() {
		    if (isCaptured || loginWebView == null) return;
		
		    final String currentUrl = loginWebView.getUrl();
		    if (currentUrl == null || !currentUrl.contains("muse.ai")) return;
		
		    profileCookieManager.flush();
		    String cookie = profileCookieManager.getCookie(currentUrl);
		    if (cookie == null || cookie.trim().isEmpty()) {
			        cookie = profileCookieManager.getCookie(MUSE_URL);
			    }
		    final String finalCookie = (cookie != null) ? cookie : "";
		    if (finalCookie.length() < 20) return;
		
		    String jsCheck = "(function() {"
		        + "var bodyText = (document.body ? document.body.innerText : '').toLowerCase();"
		        + "var isLoginScreen = bodyText.indexOf('login atau buat akun') >= 0"
		        + "  || bodyText.indexOf('nomor ponsel atau email') >= 0"
		        + "  || bodyText.indexOf('masukkan kode anda untuk login') >= 0"
		        + "  || bodyText.indexOf('kirim ulang kode') >= 0"
		        + "  || bodyText.indexOf('ingat perangkat ini') >= 0"
		        + "  || bodyText.indexOf('enter code') >= 0"
		        + "  || bodyText.indexOf('verification code') >= 0;"
		        + "if (isLoginScreen) return 'false';"
		        + "var hasChatInput = !!document.querySelector('textarea[placeholder*=\"Kirim pesan\" i], input[placeholder*=\"Kirim pesan\" i], textarea[placeholder*=\"Message\" i], textarea, [contenteditable=\"true\"]');"
		        + "return hasChatInput ? 'true' : 'false';"
		        + "})();";
		
		    loginWebView.evaluateJavascript(jsCheck, new android.webkit.ValueCallback<String>() {
			        @Override
			        public void onReceiveValue(String value) {
				            if (isCaptured || value == null) return;
				            if (!value.contains("true")) return;
				
				            isCaptured = true;
				            pollHandler.removeCallbacks(loginCheckRunnable);
				            fetchWaifuAvatarAndFinish(finalCookie);
				        }
			    });
	}
	
	private void fetchWaifuAvatarAndFinish(final String finalCookie) {
		    new Thread(new Runnable() {
			        @Override
			        public void run() {
				            String avatarUrl = "";
				            try {
					                java.net.URL url = new java.net.URL("https://api.waifu.best/images");
					                java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
					                conn.setRequestMethod("GET");
					                conn.setConnectTimeout(10000);
					                conn.setReadTimeout(10000);
					                conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Android)");
					                conn.setRequestProperty("Accept", "application/json");
					
					                java.io.BufferedReader br = new java.io.BufferedReader(
					                    new java.io.InputStreamReader(conn.getInputStream())
					                );
					                StringBuilder sb = new StringBuilder();
					                String line;
					                while ((line = br.readLine()) != null) {
						                    sb.append(line);
						                }
					                br.close();
					                conn.disconnect();
					
					                org.json.JSONObject root = new org.json.JSONObject(sb.toString());
					                org.json.JSONArray items = root.optJSONArray("items");
					                if (items != null && items.length() > 0) {
						                    int idx = (items.length() > 1) ? new java.util.Random().nextInt(items.length()) : 0;
						                    avatarUrl = items.getJSONObject(idx).optString("url", "");
						                }
					            } catch (Exception e) {
					                avatarUrl = "";
					            }
				
				            final String finalAvatar = avatarUrl;
				            runOnUiThread(new Runnable() {
					                @Override
					                public void run() {
						                    sp.edit()
						                      .putBoolean("pending_has_new", true)
						                      .putString("pending_profile_id", profileId)
						                      .putString("pending_cookie", finalCookie)
						                      .putString("pending_avatar", finalAvatar)
						                      .commit();
						
						                    finish();
						                }
					            });
				        }
			    }).start();
	}
	{
		
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}